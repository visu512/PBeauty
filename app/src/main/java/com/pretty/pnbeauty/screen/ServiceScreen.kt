package com.pretty.pnbeauty.screen

import android.util.Log
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.ktx.firestore
import com.pretty.pnbeauty.model.BeautyPackage
import com.pretty.pnbeauty.model.CartItem
import com.pretty.pnbeauty.model.PackageViewModel
import com.pretty.pnbeauty.model.Service
import com.pretty.pnbeauty.shared.CartViewModel
import com.pretty.pnbeauty.ui.theme.HotPink
import com.pretty.pnbeauty.ui.theme.HotPinkDark
import com.pretty.pnbeauty.ui.theme.Pink10
import com.pretty.pnbeauty.ui.theme.Pink20
import com.pretty.pnbeauty.ui.theme.Pink40
import com.pretty.pnbeauty.ui.theme.Pink80
import kotlinx.coroutines.tasks.await

enum class ContentType {
    SERVICES, PACKAGES
}

data class PackageItem(
    val name: String,
    val imageUrl: String,
    val price: Double
)

data class Category(
    val id: String,
    val name: String,
    val imageUrl: String = ""
)

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class,
    ExperimentalAnimationApi::class
)
@Composable
fun ServiceScreen(
    navController: NavController,
    cartViewModel: CartViewModel,
    packageViewModel: PackageViewModel
) {
    var selectedContent by remember { mutableStateOf(ContentType.SERVICES) }
    var selectedItem by remember { mutableStateOf<Any?>(null) }
    var showRatingDialog by remember { mutableStateOf(false) }
    var userRating by remember { mutableStateOf(0) }
    var showCouponDialog by remember { mutableStateOf(false) }
    var appliedCoupon by remember { mutableStateOf<Offer?>(null) }

    // State variables for service selection
    var showServiceSelection by remember { mutableStateOf(false) }
    var selectedServices by remember { mutableStateOf<List<String>>(emptyList()) }

    var services by remember { mutableStateOf<List<Service>>(emptyList()) }
    var packages by remember { mutableStateOf<List<BeautyPackage>>(emptyList()) }
    var categories by remember { mutableStateOf<List<Category>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var availableOffers by remember { mutableStateOf<List<Offer>>(emptyList()) }

    // State for selected category
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val db = Firebase.firestore
    val context = LocalContext.current

    // Filter services by selected category
    val filteredServices = remember(services, selectedCategory) {
        if (selectedCategory == null || selectedCategory == "all") {
            services
        } else {
            services.filter { it.categoryId == selectedCategory }
        }
    }

    // Load data from Firestore
    LaunchedEffect(selectedContent) {
        isLoading = true
        errorMessage = null

        try {
            // Load categories from Firestore
            val categoriesResult = db.collection("categories").get().await()
            categories = categoriesResult.documents.mapNotNull { doc ->
                try {
                    Category(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        imageUrl = doc.getString("imageUrl") ?: ""
                    )
                } catch (e: Exception) {
                    null
                }
            }

            // Load offers
            val offersResult = db.collection("offers").get().await()
            availableOffers = offersResult.documents.mapNotNull { doc ->
                try {
                    Offer(
                        id = doc.id,
                        name = doc.getString("name") ?: "Special Offer",
                        title = doc.getString("title") ?: "Discount",
                        description = doc.getString("description") ?: "",
                        discountPercentage = doc.getLong("discount")?.toInt() ?: 0,
                        formattedDate = doc.getString("validUntil")?.replace(",", "") ?: "",
                        useCode = doc.getString("validUntil") ?: "",
                        originalPrice = doc.getLong("originalPrice")?.toInt(),
                        discountedPrice = doc.getLong("discountedPrice")?.toInt(),
                        usedCount = doc.getLong("usedCount")?.toInt() ?: 0,
                        remainingCount = doc.getLong("remainingCount")?.toInt() ?: 100,
                        imageUrl = doc.getString("imageUrl") ?: ""
                    )
                } catch (e: Exception) {
                    null
                }
            }

            // services with better error handling
            Log.d("ServiceScreen", "Attempting to load services from Firestore")
            val servicesResult = db.collection("services").get().await()
            Log.d("ServiceScreen", "Found ${servicesResult.documents.size} service documents")

            val loadedServices = mutableListOf<Service>()
            servicesResult.documents.forEach { doc ->
                try {
                    Log.d("ServiceScreen", "Processing document: ${doc.id}")

                    // Debug: Print all fields in the document
                    doc.data?.forEach { (key, value) ->
                        Log.d("ServiceScreen", "Field $key: $value (${value?.javaClass?.simpleName})")
                    }

                    val service = Service(
                        id = doc.id,
                        name = doc.getString("name") ?: "Unnamed Service",
                        description = doc.getString("description") ?: "",
                        price = try {
                            // Handle different price formats
                            when (val priceValue = doc.get("price")) {
                                is Long -> priceValue.toDouble()
                                is Double -> priceValue
                                is String -> priceValue.toDoubleOrNull() ?: 0.0
                                else -> 0.0
                            }
                        } catch (e: Exception) {
                            Log.e("ServiceScreen", "Error parsing price: ${e.message}")
                            0.0
                        },
                        duration = try {
                            when (val timeValue = doc.get("time")) {
                                is Long -> timeValue.toInt()
                                is String -> timeValue.toIntOrNull() ?: 30
                                else -> 30
                            }
                        } catch (e: Exception) {
                            30
                        },
                        rating = doc.getDouble("rating")?.toFloat() ?: 4.8f,
                        imageUrl = doc.getString("imageUrl") ?: "",
                        categoryId = doc.getString("categoryId") ?: "",
                        categoryName = doc.getString("categoryName") ?: ""
                    )

                    Log.d("ServiceScreen", "Successfully parsed service: ${service.name}, Price: ${service.price}")
                    loadedServices.add(service)
                } catch (e: Exception) {
                    Log.e("ServiceScreen", "Error parsing service document ${doc.id}: ${e.message}")
                    e.printStackTrace()
                }
            }

            services = loadedServices
            Log.d("ServiceScreen", "Successfully loaded ${services.size} services")

            // Load packages
            val packagesResult = db.collection("packages").get().await()
            packages = packagesResult.documents.mapNotNull { doc ->
                try {
                    // Items inside package
                    val items = (doc.get("items") as? List<Map<String, Any>>)?.map { item ->
                        PackageItem(
                            name = item["name"] as? String ?: "",
                            imageUrl = item["imageUrl"] as? String ?: "",
                            price = (item["price"] as? Number)?.toDouble()
                                ?: (item["price"] as? String)?.toDoubleOrNull() ?: 0.0
                        )
                    } ?: emptyList()

                    BeautyPackage(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        description = doc.getString("description") ?: "",
                        price = (doc.get("price") as? Number)?.toDouble()
                            ?: (doc.getString("price")?.toDoubleOrNull() ?: 0.0),
                        imageUrl = doc.getString("imageUrl") ?: "",
                        rating = (doc.get("rating") as? Number)?.toFloat() ?: 4.7f,
                        createdAt = doc.getTimestamp("createdAt")?.toDate(),
                        itemsCount = (doc.get("itemsCount") as? Number)?.toInt() ?: items.size,
                        maxServices = (doc.get("maxServices") as? Number)?.toInt() ?: 0,
                        items = items
                    )
                } catch (e: Exception) {
                    null
                }
            }

        } catch (e: Exception) {
            errorMessage = "Failed to load data: ${e.message}"
            Log.e("ServiceScreen", "Error loading data", e)
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Beauty Services & Packages",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                actions = {
                    if (appliedCoupon != null) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text("${appliedCoupon?.discountPercentage}%", fontSize = 10.sp)
                                }
                            }
                        ) {
                            IconButton(onClick = { showCouponDialog = true }) {
                                Icon(
                                    Icons.Default.LocalOffer,
                                    contentDescription = "Coupon",
                                    tint = HotPink
                                )
                            }
                        }
                    } else if (availableOffers.isNotEmpty()) {
                        IconButton(onClick = { showCouponDialog = true }) {
                            Icon(
                                Icons.Outlined.LocalOffer,
                                contentDescription = "Offers",
                                tint = HotPink
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Pink10, Color.White),
                            startY = 0f,
                            endY = 500f
                        )
                    )
            )

            Column(modifier = Modifier.padding(innerPadding)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ContentTypeSelector(
                        selected = selectedContent == ContentType.SERVICES,
                        onClick = { selectedContent = ContentType.SERVICES },
                        text = "Services",
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    ContentTypeSelector(
                        selected = selectedContent == ContentType.PACKAGES,
                        onClick = { selectedContent = ContentType.PACKAGES },
                        text = "Packages",
                        modifier = Modifier.weight(1f)
                    )
                }

                when {
                    isLoading -> LoadingView()
                    errorMessage != null -> ErrorView(errorMessage!!) {
                        isLoading = true; errorMessage = null
                    }

                    selectedContent == ContentType.SERVICES -> {
                        // Show category selector first
                        CategorySelector(
                            categories = categories,
                            selectedCategory = selectedCategory,
                            onCategorySelected = { categoryId ->
                                selectedCategory = categoryId
                            }
                        )

                        ServicesGridView(
                            services = filteredServices,
                            appliedCoupon = appliedCoupon,
                            onServiceSelected = { selectedItem = it },
                            onRateService = { selectedItem = it; showRatingDialog = true },
                            onAddToCart = { service ->
                                val discountPercentage = appliedCoupon?.discountPercentage ?: 0
                                val discountedPrice =
                                    service.price * (100 - discountPercentage) / 100

                                cartViewModel.addToCart(
                                    CartItem(
                                        id = service.id,
                                        productId = service.id,
                                        name = service.name,
                                        price = discountedPrice,
                                        quantity = 1,
                                        persons = 1,
                                        imageUrl = service.imageUrl,
                                        duration = "${service.duration} min",
                                        dateTime = "To be scheduled",
                                        originalPrice = service.price,
                                        isPackage = false,
                                        serviceDuration = service.duration
                                    )
                                )
//                                Toast.makeText(
//                                    context,
//                                    "${service.name} added to cart",
//                                    Toast.LENGTH_SHORT
//                                ).show()
                            }
                        )
                    }

                    selectedContent == ContentType.PACKAGES -> {
                        PackagesListView(
                            packages = packages,
                            appliedCoupon = appliedCoupon,
                            onAddToCart = { pkg ->
                                if (cartViewModel.isItemInCart(pkg.id)) {
                                    return@PackagesListView
                                }

                                cartViewModel.addToCart(
                                    CartItem(
                                        id = pkg.id,
                                        productId = pkg.id,
                                        name = pkg.name,
                                        price = pkg.price,
                                        quantity = 1,
                                        persons = 1,
                                        imageUrl = pkg.imageUrl,
                                        duration = "${pkg.items.sumOf { it.price.toInt() }} min",
                                        dateTime = "To be scheduled",
                                        originalPrice = pkg.price,
                                        isPackage = true,
                                        serviceDuration = pkg.items.sumOf { it.price.toInt() }
                                    )
                                )
                            },
                            onBookPackage = { pkg ->
                                selectedItem = pkg
                                showServiceSelection = true
                            }
                        )
                    }
                }
            }
        }

        // Dialogs here at the end of Scaffold content
        if (showServiceSelection && selectedItem is BeautyPackage) {
            ServiceSelectionDialog(
                services = (selectedItem as BeautyPackage).items.map { it.name },
                onDismiss = { showServiceSelection = false },
                onConfirm = { selected ->
                    selectedServices = selected
                    showServiceSelection = false

                    // Add to cart directly after selection
                    val pkg = selectedItem as BeautyPackage
                    if (cartViewModel.isItemInCart(pkg.id)) {
                        return@ServiceSelectionDialog
                    }

                    cartViewModel.addToCart(
                        CartItem(
                            id = pkg.id,
                            productId = pkg.id,
                            name = pkg.name,
                            price = pkg.price,
                            quantity = 1,
                            persons = 1,
                            imageUrl = pkg.imageUrl,
                            duration = "${pkg.items.sumOf { it.price.toInt() }} min",
                            dateTime = "To be scheduled",
                            originalPrice = pkg.price,
                            isPackage = true,
                            selectedServices = selectedServices.toString(),
                            serviceDuration = pkg.items.sumOf { it.price.toInt() }
                        )
                    )
                }
            )
        }

        if (showRatingDialog && selectedItem != null) {
            RatingDialog(
                itemName = when (selectedItem) {
                    is Service -> (selectedItem as Service).name
                    is BeautyPackage -> (selectedItem as BeautyPackage).name
                    else -> ""
                },
                currentRating = userRating,
                onRatingChanged = { userRating = it },
                onDismiss = { showRatingDialog = false },
                onSubmit = { showRatingDialog = false }
            )
        }

        if (showCouponDialog) {
            CouponDialog(
                offers = availableOffers,
                appliedCoupon = appliedCoupon,
                onDismiss = { showCouponDialog = false },
                onApplyCoupon = { appliedCoupon = it; showCouponDialog = false },
                onRemoveCoupon = { appliedCoupon = null; showCouponDialog = false }
            )
        }
    }
}

@Composable
fun CategorySelector(
    categories: List<Category>,
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit
) {
    //  "All" category option
    val allCategories = listOf(Category(id = "all", name = "All")) + categories

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(allCategories) { category ->
            CategoryChip(
                category = category,
                isSelected = selectedCategory == category.id,
                onClick = { onCategorySelected(category.id) }
            )
        }
    }
}

@Composable
fun CategoryChip(
    category: Category,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .height(36.dp),
        shape = RoundedCornerShape(16.dp),
        color = if (isSelected) HotPink else Pink10,
        border = BorderStroke(1.dp, if (isSelected) HotPink else Pink40),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (category.imageUrl.isNotEmpty()) {
                AsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = category.name,
                style = MaterialTheme.typography.bodySmall,
                color = if (isSelected) Color.White else HotPinkDark,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@Composable
private fun ServicesGridView(
    services: List<Service>,
    appliedCoupon: Offer?,
    onServiceSelected: (Service) -> Unit,
    onRateService: (Service) -> Unit,
    onAddToCart: (Service) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Column(modifier = Modifier.padding(horizontal = 4.dp)) {
            if (appliedCoupon != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Pink10)
                ) {
                    Row(
                        modifier = Modifier.padding(1.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.LocalOffer,
                            contentDescription = "Coupon",
                            tint = HotPink,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                "Coupon: ${appliedCoupon.useCode}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = HotPinkDark
                            )
                            Text(
                                "${appliedCoupon.discountPercentage}% discount",
                                style = MaterialTheme.typography.labelSmall,
                                color = HotPink
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
            }
        }

        if (services.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(1.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "No services available in this category",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Pink80
                )
            }
        } else {
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(1),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(services) { service ->
                    ServiceGridItem(
                        service = service,
                        appliedCoupon = appliedCoupon,
                        onServiceSelected = { onServiceSelected(service) },
                        onRateService = { onRateService(service) },
                        onAddToCart = { onAddToCart(service) }
                    )
                }
            }
        }
    }
}


@Composable
private fun ServiceGridItem(
    service: Service,
    appliedCoupon: Offer?,
    onServiceSelected: () -> Unit,
    onRateService: () -> Unit,
    onAddToCart: () -> Unit
) {
    val discountedPrice = if (appliedCoupon != null) {
        service.price * (100 - appliedCoupon.discountPercentage) / 100
    } else {
        service.price
    }

    Card(
        modifier = Modifier
            .padding(horizontal = 2.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable { onServiceSelected() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Service Image
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Pink10)
            ) {
                if (service.imageUrl.isNotEmpty()) {
                    AsyncImage(
                        model = service.imageUrl,
                        contentDescription = service.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(
                        Icons.Default.Spa,
                        contentDescription = "Service",
                        tint = HotPink,
                        modifier = Modifier
                            .size(30.dp)
                            .align(Alignment.Center)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Service Details + Button
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Service Name + Rating
                Column {
                    Text(
                        service.name,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = "Rating",
                            tint = HotPink,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            "${service.rating}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Price + Duration + Add to Cart Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        if (appliedCoupon != null) {
                            Text(
                                "₹${"%.0f".format(service.price)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                        Text(
                            "₹${"%.0f".format(discountedPrice)}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = HotPink
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            "${service.duration} min",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            modifier = Modifier
                                .background(Pink20, RoundedCornerShape(4.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Button(
                        onClick = onAddToCart,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .width(110.dp)
                            .height(40.dp)
                    ) {
                        Text(
                            "Add to Cart",
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}




@Composable
private fun PackagesListView(
    packages: List<BeautyPackage>,
    appliedCoupon: Offer?,
    onAddToCart: (BeautyPackage) -> Unit,
    onBookPackage: (BeautyPackage) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(16.dp)) {
//                Text(
//                    "Beauty Packages",
//                    style = MaterialTheme.typography.titleMedium,
//                    fontWeight = FontWeight.Bold,
//                    color = HotPinkDark
//                )
//                Spacer(modifier = Modifier.height(4.dp))
//                Text(
//                    "Special packages at discounted rates",
//                    style = MaterialTheme.typography.bodyMedium,
//                    color = Pink80
//                )
                if (appliedCoupon != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Pink10)
                    ) {
                        Row(
                            modifier = Modifier.padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.LocalOffer,
                                contentDescription = "Coupon",
                                tint = HotPink,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    "Coupon: ${appliedCoupon.useCode}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = HotPinkDark
                                )
                                Text(
                                    "${appliedCoupon.discountPercentage}% discount",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HotPink
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        if (packages.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No packages available",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Pink80
                    )
                }
            }
        } else {
            items(packages) { beautyPackage ->
                PackageCard(
                    beautyPackage = beautyPackage,
                    appliedCoupon = appliedCoupon,
                    onAddToCart = { onAddToCart(beautyPackage) },
                    onBookPackage = { onBookPackage(beautyPackage) }
                )
            }
        }
    }
}

@Composable
fun PackageCard(
    beautyPackage: BeautyPackage,
    appliedCoupon: Offer?,
    onAddToCart: (BeautyPackage) -> Unit,
    onBookPackage: (BeautyPackage) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }

    val discountedPrice = if (appliedCoupon != null) {
        beautyPackage.price * (100 - appliedCoupon.discountPercentage) / 100
    } else {
        beautyPackage.price
    }

    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clickable { isExpanded = !isExpanded },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.animateContentSize()) {
            // Package Image
            if (beautyPackage.imageUrl.isNotEmpty()) {
                AsyncImage(
                    model = beautyPackage.imageUrl,
                    contentDescription = beautyPackage.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(Pink10),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Spa,
                        contentDescription = "Package",
                        tint = HotPink,
                        modifier = Modifier.size(60.dp)
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        beautyPackage.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark,
                        maxLines = 1,
                        modifier = Modifier.weight(1f)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = null,
                            tint = HotPink,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            "${beautyPackage.rating}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        if (appliedCoupon != null) {
                            Text(
                                "₹${"%.0f".format(beautyPackage.price)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                        Text(
                            "₹${"%.0f".format(discountedPrice)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = HotPink
                        )
                    }
//                    Text(
//                        "${beautyPackage.items.sumOf { it.price.toInt() }} min",
//                        style = MaterialTheme.typography.bodyMedium,
//                        color = Color.Gray,
//                        modifier = Modifier
//                            .background(Pink20, RoundedCornerShape(4.dp))
//                            .padding(horizontal = 8.dp, vertical = 4.dp)
//                    )
                }

                if (isExpanded) {
                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = Pink20,
                        thickness = 1.dp
                    )
                    Column {
                        Text(
                            beautyPackage.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "Included Services:",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = HotPinkDark
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        beautyPackage.items.forEachIndexed { index, item ->
                            Text(
                                "• ${item.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { onBookPackage(beautyPackage) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = HotPink,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Select Services")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceSelectionDialog(
    services: List<String>,
    onDismiss: () -> Unit,
    onConfirm: (List<String>) -> Unit
) {
    var selectedServices by remember { mutableStateOf(emptySet<String>()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Select Services",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark
            )
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Choose up to 4 services:",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                services.forEach { service ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                selectedServices = if (selectedServices.contains(service)) {
                                    selectedServices - service
                                } else if (selectedServices.size < 4) {
                                    selectedServices + service
                                } else {
                                    selectedServices
                                }
                            }
                    ) {
                        Checkbox(
                            checked = selectedServices.contains(service),
                            onCheckedChange = { checked ->
                                selectedServices = if (checked && selectedServices.size < 4) {
                                    selectedServices + service
                                } else if (!checked) {
                                    selectedServices - service
                                } else {
                                    selectedServices
                                }
                            }
                        )
                        Text(
                            service,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(selectedServices.toList()) },
                enabled = selectedServices.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HotPink,
                    contentColor = Color.White
                )
            ) {
                Text("Add to Cart (${selectedServices.size}/4)")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = HotPink)
            }
        }
    )
}

@Composable
fun CouponDialog(
    offers: List<Offer>,
    appliedCoupon: Offer?,
    onDismiss: () -> Unit,
    onApplyCoupon: (Offer) -> Unit,
    onRemoveCoupon: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (appliedCoupon != null) "Applied Coupon" else "Available Coupons",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark
            )
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                if (appliedCoupon != null) {
                    CouponItem(
                        offer = appliedCoupon,
                        isApplied = true,
                        onApply = {},
                        onRemove = onRemoveCoupon
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                }
                if (offers.isNotEmpty()) {
                    Text(
                        "Available Coupons:",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    offers.filter { it.id != appliedCoupon?.id }.forEach { offer ->
                        CouponItem(
                            offer = offer,
                            isApplied = false,
                            onApply = { onApplyCoupon(offer) },
                            onRemove = {})
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                } else {
                    Text("No coupons available", style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } }
    )
}

@Composable
fun CouponItem(offer: Offer, isApplied: Boolean, onApply: () -> Unit, onRemove: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = if (isApplied) Pink10 else Color.White),
        border = BorderStroke(1.dp, if (isApplied) HotPink else Pink40)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        offer.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark
                    )
                    Text(
                        offer.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Pink80
                    )
                }
                if (isApplied) {
                    Button(
                        onClick = onRemove,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text("Remove")
                    }
                } else {
                    Button(
                        onClick = onApply,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text("Apply")
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                offer.description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Valid Until: ${offer.useCode}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = HotPink
                )
                Text(
                    "${offer.discountPercentage}% OFF",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = HotPink
                )
            }
        }
    }
}

@Composable
fun ErrorView(errorMessage: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            errorMessage,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink,
                contentColor = Color.White
            )
        ) {
            Text("Retry")
        }
    }
}

@Composable
fun LoadingView() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), contentAlignment = Alignment.Center
    ) {
        Text("Loading...", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun RatingDialog(
    itemName: String,
    currentRating: Int,
    onRatingChanged: (Int) -> Unit,
    onDismiss: () -> Unit,
    onSubmit: () -> Unit
) {
    var rating by remember { mutableStateOf(currentRating) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Rate $itemName",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark
            )
        },
        text = {
            Column {
                Text(
                    "How would you rate this service?",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    for (i in 1..5) {
                        Icon(
                            imageVector = if (i <= rating) Icons.Filled.Star else Icons.Outlined.Star,
                            contentDescription = "$i star",
                            tint = HotPink,
                            modifier = Modifier
                                .size(40.dp)
                                .clickable { rating = i }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onRatingChanged(rating); onSubmit() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = HotPink,
                    contentColor = Color.White
                )
            ) {
                Text("Submit")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = HotPink)
            }
        }
    )
}

@Composable
fun ContentTypeSelector(
    selected: Boolean,
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = if (selected) HotPink else Pink10,
        border = BorderStroke(1.dp, if (selected) HotPink else Pink40),
        onClick = onClick
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (selected) Color.White else HotPinkDark,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp),
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}