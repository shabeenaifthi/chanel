CHANEL Compose App
A mock e-commerce mobile application for CHANEL, built with Kotlin and Jetpack Compose for Android. 
The app demonstrates a complete user journey, from browsing products and managing a 
wishlist to a multi-step checkout process, all within a clean, modern UI.


📱Features
Core Functionality
Product Browsing: A home page with promotional cards and a "Bestsellers" list.

Categorized Exclusives: An "Exclusives" screen with tabs for Fragrance, Makeup, and Skincare.

Wishlist Management: Users can add or remove products from a personal wishlist using a star icon.

Shopping Cart: Full cart functionality, including adding, removing, and updating item quantities.

Order Customization: On the cart screen, users can select gift wrapping, add a gift message, and choose complimentary samples.

Multi-Step Checkout: An accordion-style checkout process for Account, Delivery, and Billing.

Mock User Authentication: A dedicated screen for Sign In and Register with an animated background.

Theming: Automatic switching between a custom Light and Dark mode based on device settings.


🎨Design & UI
Material Design 3 Implementation
Follows Android Material Design 3 guidelines for components and layout.

Custom black-and-white color schemes for a sophisticated brand feel in both Light and Dark modes.

Clear typography hierarchy using the Material Type Scale.

Smooth animations for screen transitions and UI state changes.

Optimized for Portrait Mode (Phone)
Login/Register: Centered vertical layout with a dynamic, animated gradient background.

Home Screen: Single-column LazyColumn with a horizontal LazyRow for bestsellers.

Product Details: A detailed view with a persistent bottom app bar for adding to the cart.

Exclusives Screen: A two-column LazyVerticalGrid with a sticky TabRow for category switching.

Cart & Wishlist: Clean, scrollable lists that clearly display product information and actions.

Checkout: A vertically scrolling multi-step accordion layout.



🏗️ Technical Architecture
Technology Stack
Language: Kotlin

UI Framework: Jetpack Compose

Architecture Pattern: MVVM (Model-View-ViewModel)

Navigation: Jetpack Navigation Compose

State Management: ViewModel with StateFlow for centralized, lifecycle-aware state.

Design System: Material Design 3

Asynchronous Operations: Kotlin Coroutines


PROJECT STRUCTURE
app/src/main/java/com/example/chanelcomposeapp/
├── MainActivity.kt                 # App entry point with NavHost & Drawer
├── Navigation.kt                   # Sealed class for navigation routes
├── data/
│   ├── CartItem.kt                 # Data models for Cart & Samples
│   ├── DataSource.kt               # Static sample data for products
│   └── Product.kt                  # Product data model
├── screens/
│   ├── AboutUsScreen.kt            # Static content screen
│   ├── AppScreens.kt               # Placeholder screen
│   ├── CartScreen.kt               # Shopping cart screen
│   ├── CheckoutScreen.kt           # Multi-step checkout screen
│   ├── ExclusivesScreen.kt         # Tabbed product grid screen
│   ├── LoginScreen.kt              # Sign In / Register screen
│   ├── ProductDetailsScreen.kt     # Product detail view
│   └── WishlistScreen.kt           # Wishlist grid screen
├── ui/
│   ├── AnimatedGradientBackground.kt # Composable for the login background
│   └── theme/
│       ├── Color.kt                # Color definitions
│       ├── Theme.kt                # Theme configuration (light/dark)
│       └── Type.kt                 # Typography definitions
└── viewmodels/
    └── CartViewModel.kt            # Central ViewModel for Cart & Wishlist


## 📄 License
This project is developed as part of the COMP50011 - Mobile App Development I course assignment.


📄 Author
Name: [Fathima Shabeena Ifthiqar]
Student CB Number: [CB013368]
Course: [COMP50011 - Mobile App Development I]
Institution: [Staffordshire University]



## 🙏 Acknowledgments
- Material Design 3 Guidelines by Google
- Jetpack Compose Documentation
- Android Developer Documentation
- Course lecturer and teaching assistants

 
