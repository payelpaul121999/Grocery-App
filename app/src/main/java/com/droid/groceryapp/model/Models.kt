package com.egrocery.app.model

import kotlinx.serialization.Serializable

// ── Screens ───────────────────────────────────────────────────────
sealed class Screen(val route: String) {
    object Splash          : Screen("splash")
    object Onboarding      : Screen("onboarding")
    object Welcome         : Screen("welcome")
    object Login           : Screen("login")
    object SignUp          : Screen("signup")
    object OtpVerify       : Screen("otp_verify")
    object Verified        : Screen("verified")
    object ForgotPassword  : Screen("forgot_password")
    object NewPassword     : Screen("new_password")
    object Home            : Screen("home")
    object NewItems        : Screen("new_items")
    object PopularPack     : Screen("popular_pack")
    object BundleDetails   : Screen("bundle_details/{bundleId}") {
        fun route(id: String) = "bundle_details/$id"
    }
    object CreateMyPack    : Screen("create_my_pack")
    object BundlePageDetails: Screen("bundle_page_details")
    object ProductDetails  : Screen("product_details/{productId}") {
        fun route(id: String) = "product_details/$id"
    }
    object Cart            : Screen("cart")
    object EmptyCart       : Screen("empty_cart")
    object Wishlist        : Screen("wishlist")
    object EmptyWishlist   : Screen("empty_wishlist")
    object Checkout        : Screen("checkout")
    object OrderSuccess    : Screen("order_success")
    object OrderFailed     : Screen("order_failed")
    object Profile         : Screen("profile")
}

// ── Domain models ─────────────────────────────────────────────────
@Serializable
data class Product(
    val id         : String,
    val name       : String,
    val price      : Double,
    val originalPrice: Double = 0.0,
    val unit       : String  = "1 kg",
    val imageUrl   : String  = "",
    val category   : String  = "",
    val rating     : Float   = 4.0f,
    val reviews    : Int     = 0,
    val isNew      : Boolean = false,
    val isFavorite : Boolean = false,
    val description: String  = "",
    val weight     : String  = "",
    val stock      : Int     = 99,
)

@Serializable
data class BundlePack(
    val id         : String,
    val name       : String,
    val price      : Double,
    val originalPrice: Double,
    val imageUrl   : String,
    val items      : List<BundleItem> = emptyList(),
    val size       : String  = "Medium",
    val weight     : String  = "2.5 kg",
    val rating     : Float   = 4.5f,
)

@Serializable
data class BundleItem(
    val name  : String,
    val amount: String,
)

@Serializable
data class CartItem(
    val product  : Product,
    var quantity : Int = 1,
)

@Serializable
data class Address(
    val label  : String,
    val street : String,
    val city   : String,
    val selected: Boolean = false,
)

data class Category(
    val name    : String,
    val icon    : String,
    val color   : androidx.compose.ui.graphics.Color,
)

// ── Sample Data ───────────────────────────────────────────────────
object Samples {

    val categories = listOf(
        "Vegetables", "Fruits", "Meat", "Drinks", "Snacks", "Dairy", "Bakery", "Frozen"
    )

    val products = listOf(
        Product("p1",  "Cauliflower",        12.0,  15.0,  "1 kg",
            "https://images.unsplash.com/photo-1510627489930-0c1b0bfb6785?w=400&q=80",
            "Vegetables", 4.3f, 120, isNew = true,
            description = "Fresh cauliflower from the garden. Rich in vitamins and nutrients.",
            weight = "1 kg"),
        Product("p2",  "Vanilla Ice Cream",  10.0,  14.0,  "500 ml",
            "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=400&q=80",
            "Dairy", 4.7f, 85,
            description = "Creamy vanilla ice cream made from natural ingredients.", weight = "500 ml"),
        Product("p3",  "Flour",              8.0,   10.0,  "2 kg",
            "https://images.unsplash.com/photo-1585478259715-4db10b5c4d36?w=400&q=80",
            "Bakery", 4.1f, 60,
            description = "Premium quality all-purpose flour.", weight = "2 kg"),
        Product("p4",  "Fresh Tomato",       6.0,   8.0,   "1 kg",
            "https://images.unsplash.com/photo-1546470427-f5c19bdf90b8?w=400&q=80",
            "Vegetables", 4.5f, 200, isNew = true,
            description = "Farm fresh tomatoes, perfect for cooking.", weight = "1 kg"),
        Product("p5",  "Neat Sea Tun Cut",   14.0,  18.0,  "500 g",
            "https://images.unsplash.com/photo-1524593166156-312f362cada0?w=400&q=80",
            "Meat", 4.2f, 45,
            description = "Premium quality tuna, freshly cut.", weight = "500 g"),
        Product("p6",  "Broccoli",           9.0,   12.0,  "1 kg",
            "https://images.unsplash.com/photo-1459411621453-7b03977f4bfc?w=400&q=80",
            "Vegetables", 4.6f, 98, isNew = true,
            description = "Fresh green broccoli, high in fibre and vitamins.", weight = "1 kg"),
        Product("p7",  "Cabbage Dropdown",   5.0,   7.0,   "1 pc",
            "https://images.unsplash.com/photo-1594282486552-05b4d80fbb9f?w=400&q=80",
            "Vegetables", 4.0f, 75,
            description = "Fresh crispy cabbage.", weight = "1 pc"),
        Product("p8",  "Cheese Greens",      18.0,  22.0,  "200 g",
            "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d?w=400&q=80",
            "Dairy", 4.4f, 55,
            description = "Aged cheese with a rich green herb flavour.", weight = "200 g"),
        Product("p9",  "Potato",             4.0,   6.0,   "1 kg",
            "https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=400&q=80",
            "Vegetables", 4.1f, 150,
            description = "Farm fresh potatoes.", weight = "1 kg"),
        Product("p10", "Cauliflower Bangladesh", 20.0, 25.0, "1 kg",
            "https://images.unsplash.com/photo-1510627489930-0c1b0bfb6785?w=400&q=80",
            "Vegetables", 4.8f, 200,
            description = "Premium Bangladeshi cauliflower, freshly sourced from organic farms. Always fresh and nutritious. Usually ready to cook or eat raw.",
            weight = "1 kg"),
    )

    val bundles = listOf(
        BundlePack("b1", "Bundle Pack",  36.0, 45.0,
            "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400&q=80",
            listOf(BundleItem("Cabbage","1 No"), BundleItem("Tomato","1 No"), BundleItem("Potato","1 No"),
                BundleItem("Passion","1 No"), BundleItem("Meat","1 No"), BundleItem("Tuna Fish","1 No")),
            "Medium", "2.5 kg", 4.5f),
        BundlePack("b2", "Bumper Pack", 42.0, 52.0,
            "https://images.unsplash.com/photo-1610348725531-843dff563e2c?w=400&q=80",
            listOf(BundleItem("Onion","2 No"), BundleItem("Pepper","1 No"), BundleItem("Garlic","1 No")),
            "Large", "3 kg", 4.3f),
        BundlePack("b3", "Our Daily Item", 28.0, 35.0,
            "https://images.unsplash.com/photo-1584568694244-14fbdf83bd30?w=400&q=80",
            listOf(BundleItem("Bread","1 No"), BundleItem("Milk","1 L"), BundleItem("Egg","6 No")),
            "Small", "1.5 kg", 4.6f),
        BundlePack("b4", "Small Potato Pack", 30.0, 38.0,
            "https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=400&q=80",
            emptyList(), "Small", "1 kg", 4.2f),
        BundlePack("b5", "Big Spice Pack", 40.0, 50.0,
            "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=400&q=80",
            emptyList(), "Large", "2 kg", 4.4f),
    )

    val popularBundles = listOf(
        BundlePack("pb1", "Medium Spices Pack", 35.0, 44.0,
            "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=400&q=80", emptyList(), "Medium"),
        BundlePack("pb2", "Small Bundle Pack",  24.0, 30.0,
            "https://images.unsplash.com/photo-1584568694244-14fbdf83bd30?w=400&q=80", emptyList(), "Small"),
        BundlePack("pb3", "Big Vegetable Pack", 42.0, 52.0,
            "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400&q=80", emptyList(), "Large"),
        BundlePack("pb4", "Big Pasta Pack",     38.0, 47.0,
            "https://images.unsplash.com/photo-1608219992759-8d74ed8d76eb?w=400&q=80", emptyList(), "Large"),
        BundlePack("pb5", "Small Potato Pack",  22.0, 28.0,
            "https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=400&q=80", emptyList(), "Small"),
        BundlePack("pb6", "Big Spice Pack",     45.0, 55.0,
            "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=400&q=80", emptyList(), "Large"),
    )

    val addresses = listOf(
        Address("Home Address", "Mirpur DOHS, House# 7/6, Road# 7", "Dhaka 1200", true),
        Address("Office Address", "Gulshan 1, House# 10, Road# 123", "10 Sector Boss Dhaka", false),
    )

    val bundleDetailItems = listOf(
        Triple("Cauliflower From The Garden", "1 kg", "$4"),
        Triple("Tomato Farm From The Farmer", "4 kg", "$8"),
        Triple("Potato Farm The Farmest",     "1 kg", "$3"),
        Triple("Meat From the Kitchen",       "1 kg", "$20"),
        Triple("Tomato From The Best",        "1 kg", "$22"),
    )
}
