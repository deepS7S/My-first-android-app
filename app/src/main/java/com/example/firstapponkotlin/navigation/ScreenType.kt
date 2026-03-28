package com.example.firstapponkotlin.navigation

sealed class ScreenType {
    object WithoutBottomNav: ScreenType()
    object WithBottomNav: ScreenType()
}
sealed class Screen(val route: String, val screenType: ScreenType){
    object Home: Screen("home", ScreenType.WithBottomNav)
    object Profile: Screen("profile", ScreenType.WithBottomNav)
    object Gallery: Screen("gallery", ScreenType.WithoutBottomNav)

    object NotePad: Screen("notepad", ScreenType.WithoutBottomNav)
    object Balance: Screen("balance", ScreenType.WithoutBottomNav)
    object Splash: Screen("splash", ScreenType.WithoutBottomNav)

}
sealed class NavItem(val title:String, val route: String)
{
    object Home: NavItem("Главная", Screen.Home.route)
    object Profile: NavItem("Профиль", Screen.Profile.route)
    object Gallery: NavItem("Галерея", Screen.Gallery.route)

    object NotePad: NavItem("Заметки", Screen.NotePad.route)
    object Balance: NavItem("Баланс IQ", Screen.Balance.route)
}