package com.egrocery.app.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.navigation.*
import androidx.navigation.compose.*
import com.droid.groceryapp.ui.screens.BundleDetailsScreen
import com.droid.groceryapp.ui.screens.BundlePageDetailsScreen
import com.droid.groceryapp.ui.screens.CartScreen
import com.droid.groceryapp.ui.screens.CheckoutScreen
import com.droid.groceryapp.ui.screens.CreateMyPackScreen
import com.droid.groceryapp.ui.screens.EmptyCartScreen
import com.droid.groceryapp.ui.screens.EmptyWishlistContent
import com.droid.groceryapp.ui.screens.NewItemsScreen
import com.droid.groceryapp.ui.screens.OnboardingScreen
import com.droid.groceryapp.ui.screens.OrderFailedScreen
import com.droid.groceryapp.ui.screens.OrderSuccessScreen
import com.droid.groceryapp.ui.screens.PopularPackScreen
import com.droid.groceryapp.ui.screens.ProductDetailsScreen
import com.droid.groceryapp.ui.screens.ProfileScreen
import com.droid.groceryapp.ui.screens.SplashScreen1
import com.droid.groceryapp.ui.screens.WelcomeScreen
import com.droid.groceryapp.ui.screens.WishlistScreen
import com.egrocery.app.model.Samples
import com.egrocery.app.model.Screen
import com.egrocery.app.ui.screens.*
import com.egrocery.app.viewmodel.CartViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavGraph(nav: NavHostController) {
    val cartVm: CartViewModel = koinViewModel()
    val cartItems by cartVm.cartItems.collectAsState()

    fun go(route: String) = nav.navigate(route) { launchSingleTop = true }
    fun back()            = nav.popBackStack()

    NavHost(nav, Screen.Splash.route) {

        // ── Splash & onboarding ───────────────────────────────
        composable(Screen.Splash.route) {
            SplashScreen1 { go(Screen.Onboarding.route) }
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen { go(Screen.Welcome.route) }
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onEmail  = { go(Screen.Login.route) },
                onCreate = { go(Screen.SignUp.route) }
            )
        }

        // ── Auth ──────────────────────────────────────────────
        composable(Screen.Login.route) {
            LoginScreen(
                onLogin  = { go(Screen.Home.route) },
                onSignUp = { go(Screen.SignUp.route) },
                onForgot = { go(Screen.ForgotPassword.route) }
            )
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onSignUp = { go(Screen.OtpVerify.route) },
                onLogin  = { go(Screen.Login.route) }
            )
        }
        composable(Screen.OtpVerify.route) {
            OtpScreen(
                onVerify = { go(Screen.Verified.route) },
                onResend = {}
            )
        }
        composable(Screen.Verified.route) {
            VerifiedScreen { go(Screen.Home.route) }
        }
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onSend = { go(Screen.OtpVerify.route) },
                onBack = { back() }
            )
        }
        composable(Screen.NewPassword.route) {
            NewPasswordScreen(
                onDone = { go(Screen.Login.route) },
                onBack = { back() }
            )
        }

        // ── Main / Home ───────────────────────────────────────
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigate        = { go(it) },
                onProductClick    = { go(Screen.ProductDetails.route(it)) },
                onBundleClick     = { go(Screen.BundleDetails.route(it)) },
                onPopularPackClick= { go(Screen.PopularPack.route) },
                onNewItemsClick   = { go(Screen.NewItems.route) },
                cartCount         = cartVm.cartCount
            )
        }

        // ── Product screens ───────────────────────────────────
        composable(Screen.NewItems.route) {
            NewItemsScreen(
                onBack         = { back() },
                onProductClick = { go(Screen.ProductDetails.route(it)) }
            )
        }
        composable(Screen.PopularPack.route) {
            PopularPackScreen(
                onBack         = { back() },
                onBundleClick  = { go(Screen.BundleDetails.route(it)) },
                onCreatePack   = { go(Screen.CreateMyPack.route) }
            )
        }
        composable(
            Screen.BundleDetails.route,
            arguments = listOf(navArgument("bundleId") { type = NavType.StringType })
        ) { back ->
            BundleDetailsScreen(
                bundleId   = back.arguments?.getString("bundleId") ?: "",
                onBack     = { back() },
                onAddToCart= { go(Screen.BundlePageDetails.route) }
            )
        }
        composable(Screen.CreateMyPack.route) {
            CreateMyPackScreen(
                onBack    = { back() },
                onCheckout= { go(Screen.Checkout.route) }
            )
        }
        composable(Screen.BundlePageDetails.route) {
            BundlePageDetailsScreen(
                onBack      = { back() },
                onCreatePack= { go(Screen.CreateMyPack.route) }
            )
        }
        composable(
            Screen.ProductDetails.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { back ->
            val productId = back.arguments?.getString("productId") ?: ""
            ProductDetailsScreen(
                productId  = productId,
                onBack     = { back() },
                onAddToCart= {
                    val p = Samples.products.find { it.id == productId }
                    p?.let { cartVm.addToCart(it) }
                    go(Screen.Cart.route)
                }
            )
        }

        // ── Cart, Checkout, Orders ────────────────────────────
        composable(Screen.Cart.route) {
            CartScreen(
                items       = cartItems,
                onBack      = { back() },
                onNavigate  = { go(it) },
                onCheckout  = { go(Screen.Checkout.route) },
                onQtyChange = { id, qty -> cartVm.updateQty(id, qty) }
            )
        }
        composable(Screen.EmptyCart.route) {
            EmptyCartScreen(
                onBack   = { back() },
                onBrowse = { go(Screen.Home.route) }
            )
        }
        composable(Screen.Wishlist.route) {
            WishlistScreen(
                onBack     = { back() },
                onNavigate = { go(it) }
            )
        }
        composable(Screen.EmptyWishlist.route) {
            EmptyWishlistContent(onBrowse = { go(Screen.Home.route) })
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(
                onBack = { back() },
                onPay  = { go(Screen.OrderSuccess.route) }
            )
        }
        composable(Screen.OrderSuccess.route) {
            cartVm.clearCart()
            OrderSuccessScreen(
                onContinue = { go(Screen.Home.route) },
                onTrack    = { go(Screen.Home.route) }
            )
        }
        composable(Screen.OrderFailed.route) {
            OrderFailedScreen { go(Screen.Checkout.route) }
        }

        // ── Profile ───────────────────────────────────────────
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigate = { go(it) },
                onLogout   = { go(Screen.Login.route) }
            )
        }
    }
}
