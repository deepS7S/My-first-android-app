package com.example.firstapponkotlin.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapponkotlin.data.entity.User
import com.example.firstapponkotlin.viewmodel.ProfileViewModel
import kotlinx.coroutines.launch



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    currentUserId: Int,
    isAdmin: Boolean
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // состояние для формы
    var email by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isAdminEditing by remember { mutableStateOf(false) } // для редактирования роли админом

    var editingMode by remember { mutableStateOf(false) }
    var editingUserId by remember { mutableStateOf<Int?>(null) } // id редактируемого пользователя
    var selectedTab by remember { mutableIntStateOf(0) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var userToDelete by remember { mutableStateOf<User?>(null) }

    val users by viewModel.allUsers.collectAsState(initial = emptyList())
    val currentUser by viewModel.currentUser.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Если это обычный пользователь, то форма редактирования его профиля
    LaunchedEffect(Unit) {
        if (!isAdmin) {
            // загружаем данные текущего пользователя
            val user = viewModel.getUserById(currentUserId)
            user?.let {
                email = it.email
                fullName = it.fullName
                phone = it.phone ?: ""
                age = it.age?.toString() ?: ""
                password = it.password
            }
        }
    }

    var showAddUserDialog by remember { mutableStateOf(false) }

    val primaryColor = Color(0xFF6200EE)
    val surfaceColor = Color.White
    val backgroundColor = Color(0x3E004ED4)
    val errorColor = Color(0xD0B01700)

    if (showDeleteDialog && userToDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Удаление профиля") },
            text = { Text("Вы уверены, что хотите удалить профиль ${userToDelete?.fullName}?") },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            userToDelete?.let { user ->
                                viewModel.deleteUser(user)
                            }
                            showDeleteDialog = false
                            userToDelete = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = errorColor)
                ) {
                    Text("Удалить", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Отмена")
                }
            }
        )
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Личный кабинет") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),
                    titleContentColor = Color.White
                )
            )
        },

        floatingActionButton = {

            if (isAdmin && selectedTab == 1) {
                FloatingActionButton(
                    onClick = {
                        showAddUserDialog = true
                    },
                    containerColor = Color(0xFF74D451),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Note",
                        tint = Color.White
                    )
                }
            }
            if (editingMode) {
                IconButton(onClick = {
                    editingMode = false
                    editingUserId = null
                    resetForm(
                        onEmailChange = { email = "" },
                        onFullNameChange = { fullName = "" },
                        onPhoneChange = { phone = "" },
                        onAgeChange = { age = "" },
                        onPasswordChange = { password = "" }
                    )
                }) {
                    Icon(Icons.Default.Close, contentDescription = "Отмена", tint = Color.White)
                }
            }




        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x3E004ED4))
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                // Табы только для администратора
                if (isAdmin) {
                    ScrollableTabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = Color.White,
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                    ) {
                        listOf("Мой профиль", "Управление пользователями").forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = { Text(title) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                when {
                    isAdmin && selectedTab == 1 -> {
                        // Список пользователей (админ)
                        UsersListTab(
                            users = users,
                            primaryColor = Color(0xFF6200EE),
                            onEditUser = { user ->
                                // Заполняем форму данными выбранного пользователя
                                email = user.email
                                fullName = user.fullName
                                phone = user.phone ?: ""
                                age = user.age?.toString() ?: ""
                                password = user.password
                                isAdminEditing = user.isAdmin
                                editingMode = true
                                editingUserId = user.id
                                selectedTab = 0 // переключаем на вкладку профиля для редактирования
                            },
                            onDeleteUser = { user ->
                                userToDelete = user
                                showDeleteDialog = true
                            },
                            onViewUser = { user ->
                                scope.launch {
                                    viewModel.loadUserWithDetails(user.id)
                                }
                            }
                        )
                    }
                    else -> {
                        // Форма профиля (для текущего пользователя или админа при редактировании)
                        ProfileForm(
                            email = email,
                            onEmailChange = { email = it },
                            fullName = fullName,
                            onFullNameChange = { fullName = it },
                            phone = phone,
                            onPhoneChange = { phone = it },
                            age = age,
                            onAgeChange = { age = it },
                            password = password,
                            onPasswordChange = { password = it },
                            isAdminCheckbox = if (isAdmin && editingUserId != null) {
                                { isAdminEditing = it }
                            } else null,
                            isAdminValue = isAdminEditing,
                            primaryColor = Color(0xFF6200EE),
                            editingMode = editingMode,
                            onSubmit = {
                                scope.launch {
                                    if (validateForm(email, fullName)) {
                                        val ageInt = age.toIntOrNull()
                                        val targetUserId = editingUserId ?: currentUserId
                                        val existingUser = viewModel.getUserById(targetUserId)
                                        if (existingUser != null) {
                                            val updatedUser = existingUser.copy(
                                                email = email,
                                                fullName = fullName,
                                                phone = phone.ifEmpty { null },
                                                age = ageInt,
                                                password = password,
                                                isAdmin = if (isAdmin && editingUserId != null) isAdminEditing else existingUser.isAdmin
                                            )
                                            viewModel.updateUser(updatedUser)
                                            Toast.makeText(context, "Профиль обновлён", Toast.LENGTH_SHORT).show()
                                        }
                                        resetForm(
                                            onEmailChange = { email = "" },
                                            onFullNameChange = { fullName = "" },
                                            onPhoneChange = { phone = "" },
                                            onAgeChange = { age = "" },
                                            onPasswordChange = { password = "" }
                                        )
                                        editingMode = false
                                        editingUserId = null
                                    } else {
                                        Toast.makeText(context, "Заполните все обязательные поля", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            },
                            onCancel = {
                                editingMode = false
                                editingUserId = null
                                resetForm(
                                    onEmailChange = { email = "" },
                                    onFullNameChange = { fullName = "" },
                                    onPhoneChange = { phone = "" },
                                    onAgeChange = { age = "" },
                                    onPasswordChange = { password = "" }
                                )
                            }
                        )
                    }
                }

                // отображение ошибок и прогресса
                if (error != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.Red.copy(alpha = 0.1f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = error!!, color = Color.Red, modifier = Modifier.padding(12.dp), fontSize = 14.sp)
                    }
                }

                if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.3f)), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF6200EE))
                    }
                }
            }
        }
    }



    if (showAddUserDialog) {
        AddUserDialog(
            onDismiss = { showAddUserDialog = false },
            onConfirm = { newUser ->
                scope.launch {
                    viewModel.insertUser(newUser)
                    Toast.makeText(context, "Пользователь добавлен", Toast.LENGTH_SHORT).show()
                }
            }
        )
    }

    // диалог удаления (как был)
    if (showDeleteDialog && userToDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Удаление профиля") },
            text = { Text("Вы уверены, что хотите удалить профиль ${userToDelete?.fullName}?") },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            userToDelete?.let { user ->
                                viewModel.deleteUser(user)
                            }
                            showDeleteDialog = false
                            userToDelete = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Удалить", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Отмена")
                }
            }
        )
    }
}

@Composable
fun ProfileForm(
    email: String,
    onEmailChange: (String) -> Unit,
    fullName: String,
    onFullNameChange: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit,
    age: String,
    onAgeChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    isAdminCheckbox: ((Boolean) -> Unit)? = null,
    isAdminValue: Boolean = false,
    primaryColor: Color,
    editingMode: Boolean,
    onSubmit: () -> Unit,
    onCancel: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(primaryColor.copy(alpha = 0.1f))
                        .align(Alignment.CenterHorizontally),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = "Profile Avatar", tint = primaryColor, modifier = Modifier.size(50.dp))
                }
            }

            item {
                Text(
                    text = if (editingMode) "Редактирование профиля" else "Мой профиль",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {
                OutlinedTextField(
                    value = fullName,
                    onValueChange = onFullNameChange,
                    label = { Text("ФИО *") },
                    placeholder = { Text("Введите ваше ФИО") },
                    leadingIcon = { Icon(Icons.Default.Person, null, tint = primaryColor) },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        focusedLabelColor = primaryColor
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    isError = fullName.isBlank()
                )
            }

            item {
                OutlinedTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    label = { Text("Email *") },
                    placeholder = { Text("Введите ваш email") },
                    leadingIcon = { Icon(Icons.Default.Email, null, tint = primaryColor) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        focusedLabelColor = primaryColor
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    isError = email.isBlank()
                )
            }

            item {
                OutlinedTextField(
                    value = phone,
                    onValueChange = onPhoneChange,
                    label = { Text("Телефон") },
                    placeholder = { Text("+7 (999) 123-45-67") },
                    leadingIcon = { Icon(Icons.Default.Phone, null, tint = primaryColor) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        focusedLabelColor = primaryColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = age,
                    onValueChange = onAgeChange,
                    label = { Text("Возраст") },
                    placeholder = { Text("25") },
                    leadingIcon = { Icon(Icons.Default.DateRange, null, tint = primaryColor) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        focusedLabelColor = primaryColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    label = { Text("Пароль") },
                    placeholder = { Text("Введите пароль") },
                    leadingIcon = { Icon(Icons.Default.Lock, null, tint = primaryColor) },
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        focusedLabelColor = primaryColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (isAdminCheckbox != null) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = isAdminValue,
                            onCheckedChange = isAdminCheckbox
                        )
                        Text("Администратор")
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onSubmit,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                        modifier = Modifier.weight(1f),
                        enabled = fullName.isNotBlank() && email.isNotBlank()
                    ) {
                        Icon(if (editingMode) Icons.Default.Refresh else Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (editingMode) "Обновить" else "Сохранить")
                    }

                    if (editingMode) {
                        OutlinedButton(
                            onClick = onCancel,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Отмена")
                        }
                    }
                }
            }
        }
    }
}

fun resetForm(
    onEmailChange: (String) -> Unit,
    onFullNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) {
    onEmailChange("")
    onFullNameChange("")
    onPhoneChange("")
    onAgeChange("")
    onPasswordChange("")
}

fun validateForm(email: String, fullName: String): Boolean {
    return email.isNotBlank() && fullName.isNotBlank()
}

@Composable
fun AddUserDialog(
    onDismiss: () -> Unit,
    onConfirm: (User) -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var isAdmin by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Добавить пользователя") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("ФИО *") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email *") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Пароль *") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Телефон") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Возраст") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isAdmin,
                        onCheckedChange = { isAdmin = it }
                    )
                    Text("Администратор")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (fullName.isNotBlank() && email.isNotBlank() && password.isNotBlank()) {
                        val ageInt = age.toIntOrNull()
                        val user = User(
                            fullName = fullName,
                            email = email,
                            password = password,
                            phone = phone.ifEmpty { null },
                            age = ageInt,
                            isAdmin = isAdmin
                        )
                        onConfirm(user)
                        onDismiss()
                    }
                },
                enabled = fullName.isNotBlank() && email.isNotBlank() && password.isNotBlank()
            ) {
                Text("Добавить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}

fun getProfileWord(count: Int): String {
    return when {
        count % 10 == 1 && count % 100 != 11 -> "профиль"
        count % 10 in 2..4 && (count % 100 !in 12..14) -> "профиля"
        else -> "профилей"
    }
}


@Composable
fun UsersListTab(
    users: List<User>,
    primaryColor: Color,
    onEditUser: (User) -> Unit,
    onDeleteUser: (User) -> Unit,
    onViewUser: (User) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Сохраненные профили",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
                Text(
                    text = "${users.size} ${getProfileWord(users.size)}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (users.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Home,
                            null,
                            tint = Color.Gray,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Нет сохраненных профилей",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(users) { user ->
                        UserCard(
                            user = user,
                            primaryColor = primaryColor,
                            onEdit = { onEditUser(user) },
                            onDelete = { onDeleteUser(user) },
                            onView = { onViewUser(user) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UserCard(
    user: User,
    primaryColor: Color,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onView: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = primaryColor.copy(alpha = 0.05f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onView() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(primaryColor.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        null,
                        tint = primaryColor,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = user.fullName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = primaryColor
                    )
                    Text(
                        text = user.email,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            Row {
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.Edit,
                        null,
                        tint = primaryColor,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        null,
                        tint = Color.Red.copy(alpha = 0.7f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}





