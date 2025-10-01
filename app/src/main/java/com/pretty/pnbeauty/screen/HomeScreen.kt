package com.pretty.pnbeauty.screen

import android.annotation.SuppressLint
import android.os.Parcel
import android.os.Parcelable
import android.util.Log
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.ConsoleMessage
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.firestore.Source
import com.google.firebase.firestore.firestore
import com.pretty.pnbeauty.R
import com.pretty.pnbeauty.model.BeautyPackage
import com.pretty.pnbeauty.model.Service
import com.pretty.pnbeauty.shared.CartViewModel
import com.pretty.pnbeauty.ui.theme.HotPink
import com.pretty.pnbeauty.ui.theme.HotPinkDark
import com.pretty.pnbeauty.ui.theme.Pink10
import com.pretty.pnbeauty.ui.theme.Pink80
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.*
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.ui.res.painterResource
import com.pretty.pnbeauty.ui.theme.Pink40
import kotlinx.parcelize.Parcelize


@Composable
fun HomeScreen(navController: NavHostController, cartViewModel: CartViewModel) {
    val scrollState = rememberScrollState()
    val showFab by remember { derivedStateOf { scrollState.value > 200 } }
    val cartItemCount = remember { mutableStateOf(3) }

    Scaffold() { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .background(Color.Transparent)
                .padding(padding)
        ) {
            AnimatedHeader()
            ServedWomen()
//            OfferBannerImage()
            TrendingTreatmentsSection(navController)
            LuxuryCollectionsSection(navController)
//            GoogleReviewsSection()
            TestimonialsSection()
        }
    }
}

@Composable
fun AnimatedHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
            .padding(start = 17.dp, end = 17.dp, bottom = 6.dp)
    ) {
        AsyncImage(
            model = "https://i.postimg.cc/Pr1jsf7H/Whats-App-Image-2025-08-06-at-11-34-51-18ae752e.jpg",
            contentDescription = "Beauty Service",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(2.dp))
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.3f)),
                        startY = 0.6f
                    ),
                    shape = RoundedCornerShape(2.dp)
                )
        )

    }
}

@Composable
fun ServedWomen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Salon at Home",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            color = HotPinkDark,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Star rating",
                tint = Color(0xFFFFD700),
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "4.9/5",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "2500+ women reviews",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = "Location",
                tint = HotPink,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Jamshedpur",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium,
                color = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .background(
                    color = Pink10.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Spa,
                    contentDescription = "Services",
                    tint = HotPink,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "50+ Services Available",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = HotPinkDark
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(2.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color.Transparent, HotPink, Color.Transparent)
                    )
                )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Experience luxury beauty services in the comfort of your home",
            style = MaterialTheme.typography.bodyLarge,
            color = Pink80,
            textAlign = TextAlign.Center,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}





@Composable
fun TrendingTreatmentsSection(navController: NavHostController) {
    var services by remember { mutableStateOf<List<Service>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val db = Firebase.firestore
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        try {
            val result = db.collection("services")
                .limit(3)
                .get(Source.SERVER)
                .await()

            services = result.documents.map { doc ->
                val id = doc.id
                val name = doc.getString("name") ?: "Unnamed Service"

                val price = when {
                    doc.getDouble("price") != null -> doc.getDouble("price")!!
                    doc.getString("price")?.toDoubleOrNull() != null -> doc.getString("price")!!
                        .toDouble()

                    else -> 0.0
                }

                val imageUrl = doc.getString("imageUrl") ?: ""

                Service(
                    id = id,
                    name = name,
                    description = "",
                    price = price,
                    duration = 0,
                    rating = 0f,
                    imageUrl = imageUrl,
                    categoryName = "",
                    categoryId = ""
                )
            }
        } catch (e: Exception) {
            Log.e("TrendingTreatments", "Error loading services", e)
//            errorMessage = "Failed to load services"
        } finally {
            isLoading = false
        }
    }

    errorMessage?.let {
        LaunchedEffect(errorMessage) {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            errorMessage = null
        }
    }

    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Trending\n Treatments",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark,
                modifier = Modifier.weight(1f)
            )
            TextButton(
                onClick = {
                    navController.navigate("services") {
                        popUpTo("home") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Pink80
                )
            ) {
                Text("See All")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(3) {
                    Box(
                        modifier = Modifier
                            .width(280.dp)
                            .height(200.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.LightGray.copy(alpha = 0.3f))
                    )
                }
            }
        } else if (services.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("loading error", color = Pink80)
            }
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(services) { service ->
                    ServiceCardHome(
                        service = service,
                        onCardClick = {
                            navController.navigate("services") {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ServiceCardHome(
    service: Service,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(330.dp)
            .height(250.dp)
            .clickable(onClick = onCardClick)
            .shadow(4.dp, shape = RoundedCornerShape(25.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Box(modifier = Modifier.weight(0.7f)) {
                AsyncImage(
                    model = if (service.imageUrl.isNotEmpty()) service.imageUrl else R.drawable.logo,
                    contentDescription = service.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                )
            }

            Column(
                modifier = Modifier
                    .weight(0.3f)
                    .padding(12.dp)
            ) {
                Text(
                    text = service.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "₹${service.price.toInt()}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = HotPinkDark
                )
            }
        }
    }
}

@Composable
fun LuxuryCollectionsSection(navController: NavHostController) {
    var packages by remember { mutableStateOf<List<BeautyPackage>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    val db = Firebase.firestore
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val hotPink = Color(0xFFFF69B4)
    val hotPinkDark = Color(0xFFC71585)
    val pink80 = Color(0xCCFF69B4)
    val pink20 = Color(0x33FF69B4)

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val result = db.collection("packages")
                    .limit(4)
                    .get()
                    .await()

                val packagesResult = db.collection("packages").get().await()
                packages = packagesResult.documents.mapNotNull { doc ->
                    try {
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
                Log.e("LuxuryCollections", "Error loading packages", e)
            } finally {
                isLoading = false
            }
        }
    }

    Column(
        modifier = Modifier.padding(vertical = 24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Premium Packages",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = hotPinkDark,
                modifier = Modifier.weight(1f)
            )

            TextButton(
                onClick = {
                    navController.navigate("services") {
                        popUpTo("home") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Pink80
                )
            ) {
                Text("See All")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Curated packages for complete beauty solutions",
            style = MaterialTheme.typography.bodyMedium,
            color = pink80,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(3) {
                    Box(
                        modifier = Modifier
                            .width(330.dp)
                            .height(240.dp)
                            .padding(4.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.LightGray.copy(alpha = 0.3f))
                    )
                }
            }
        } else if (packages.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(330.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("No packages available", color = pink80)
            }
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(packages) { beautyPackage ->
                    PackageCardHome(
                        beautyPackage = beautyPackage,
                        onCardClick = {
                            navController.navigate("services") {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        hotPink = hotPink,
                        pink20 = pink20
                    )
                }
            }
        }
    }
}

@Composable
fun PackageCardHome(
    beautyPackage: BeautyPackage,
    onCardClick: () -> Unit,
    hotPink: Color,
    pink20: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(330.dp)
            .height(220.dp)
            .clickable(onClick = onCardClick)
            .shadow(4.dp, shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            ) {
                AsyncImage(
                    model = beautyPackage.imageUrl.ifEmpty { R.drawable.logo },
                    contentDescription = beautyPackage.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Rating badge
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(HotPink, shape = RoundedCornerShape(8.dp))
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Rating",
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "%.1f".format(beautyPackage.rating),
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                Text(
                    text = beautyPackage.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = beautyPackage.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "₹${beautyPackage.price.toInt()}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = hotPink
                    )

                    Text(
                        text = "${beautyPackage.itemsCount} services",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}


/// review section
data class Testimonial(
    val id: Int,
    val name: String,
    val initials: String,
    val rating: Int,
    val comment: String,
    val date: String
)

// 30 testimonials with unique IDs
val testimonials = listOf(
    Testimonial(1, "Priya Sharma", "PS", 5, "The best at-home salon experience! The stylist was punctual and did an amazing job with my haircut. Will definitely book again!","1 day ago"),
    Testimonial(2, "Rinki Kumari", "RK", 4, "Great service! The facial was very relaxing and my skin feels amazing. Would have given 5 stars if the products were a bit better.","1 day ago"),
    Testimonial(3, "Ananya Patel", "AP", 5, "Absolutely loved my bridal makeup trial. The artist understood exactly what I wanted and executed it perfectly.","1 day ago"),
    Testimonial(4, "Neha Gupta", "NG", 5, "Regular customer here! Their waxing services are the most painless I've ever experienced. Highly recommend!","1 day ago"),
    Testimonial(5, "Sneha Singh", "SS", 5, "Amazing hair coloring service! The color came out exactly as I wanted and the stylist was very professional.","1 day ago"),
    Testimonial(6, "Meera Desai", "MD", 4, "Good service but slightly delayed. The makeup was excellent though!","1 day ago"),
    Testimonial(7, "Kavita Joshi", "KJ", 5, "Best facial in town! My skin is glowing and the therapist was very knowledgeable.","1 day ago"),
    Testimonial(8, "Divya Reddy", "DR", 5, "Loved the manicure-pedicure service. Very hygienic and professional.","1 day ago"),
    Testimonial(9, "Pooja Mehta", "PM", 4, "Good service overall. Could improve on punctuality.","1 day ago"),
    Testimonial(10, "Anjali Kapoor", "AK", 5, "Excellent bridal package! Everything was perfect from start to finish.","1 day ago"),
    Testimonial(11, "Shweta Iyer", "SI", 5, "Regular customer for threading. Always satisfied with the service.","1 day ago"),
    Testimonial(12, "Tanvi Malhotra", "TM", 4, "Good haircut but waiting time was a bit long.","1 day ago"),
    Testimonial(13, "Nidhi Choudhary", "NC", 5, "Amazing hair spa treatment! My hair feels so soft and healthy.","1 day ago"),
    Testimonial(14, "Isha Agarwal", "IA", 5, "Best beauty service at home! Very convenient and professional.","1 day ago"),
    Testimonial(15, "Riya Sharma", "RS", 4, "Good service but a bit expensive compared to others.","1 day ago"),
    Testimonial(16, "Sonia Verma", "SV", 5, "Loved the makeup service for my party! Got so many compliments.","1 day ago"),
    Testimonial(17, "Maya Singh", "MS", 5, "Excellent facial treatment. Will definitely come back again!","1 day ago"),
    Testimonial(18, "Preeti Kaur", "PK", 4, "Good service overall. Staff was very polite and professional.","1 day ago"),
    Testimonial(19, "Deepika Rani", "DR", 5, "Best eyebrow shaping I've ever had! Perfect symmetry.","1 day ago"),
    Testimonial(20, "Anita Das", "AD", 5, "Amazing service! The beautician arrived on time and did a fantastic job.","1 day ago"),
    Testimonial(21, "Sunita Roy", "SR", 4, "Good facial service. Could use better quality products.","1 day ago"),
    Testimonial(22, "Lipika Mishra", "LM", 5, "Excellent hair treatment! My hair damage is completely gone.","1 day ago"),
    Testimonial(23, "Bhavna Shah", "BS", 5, "Perfect makeup for my wedding day! Thank you so much!","1 day ago"),
    Testimonial(24, "Chhaya Patel", "CP", 4, "Good service but the waiting time was longer than expected.","1 day ago"),
    Testimonial(25, "Diksha Yadav", "DY", 5, "Amazing massage therapy! Very relaxing and professional.","1 day ago"),
    Testimonial(26, "Esha Gupta", "EG", 5, "Best beauty service I've ever experienced at home!","1 day ago"),
    Testimonial(27, "Fatima Khan", "FK", 4, "Good service overall. Staff was courteous and skilled.","1 day ago"),
    Testimonial(28, "Gayatri Singh", "GS", 5, "Excellent facial and cleanup service! My skin is glowing.","1 day ago"),
    Testimonial(29, "Hema Malini", "HM", 5, "Perfect haircut and styling! Exactly what I wanted.","1 day ago"),
    Testimonial(30, "Ishita Joshi", "IJ", 4, "Good service but a bit pricey. Quality was excellent though.","1 day ago")
)

@Composable
fun TestimonialsSection() {
    var visibleCount by remember { mutableStateOf(5) }

    Column(
        Modifier.fillMaxHeight()
    ) {
        Text(
            "What Our Clients Say",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = HotPinkDark,
            modifier = Modifier.padding(horizontal = 24.dp)
        )


        LazyColumn(
            modifier = Modifier
            .height(500.dp)
            .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(testimonials.take(visibleCount)) { testimonial ->
                TestimonialCard(testimonial)
            }

            // Load More button
            if (visibleCount < testimonials.size) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = {
                                visibleCount += 5
                                if (visibleCount > testimonials.size) {
                                    visibleCount = testimonials.size
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HotPink,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Load More Reviews")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("(${testimonials.size - visibleCount} more)")
                        }
                    }
                }
            }
        }

        // Show all loaded message
        if (visibleCount >= testimonials.size) {
            Text(
                text = "All reviews loaded",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
        }
    }
}

@Composable
fun TestimonialCard(testimonial: Testimonial) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header with avatar, name, rating and date
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Avatar with initials
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(HotPink.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        testimonial.initials,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = HotPink
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Name and rating
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        testimonial.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(testimonial.rating) {
                            Icon(
                                painter = painterResource(id = R.drawable.star), //  star icon
                                contentDescription = "Star",
                                tint = Color(0xFFFFC107),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        repeat(5 - testimonial.rating) {
                            Icon(
                                painter = painterResource(id = R.drawable.star), //  star  icon
                                contentDescription = "Star outline",
                                tint = Color(0xFFFFC107),
                                modifier = Modifier.size(16.dp)
                            )
                        }
//                        Spacer(modifier = Modifier.width(8.dp))
//                        Text(
//                            testimonial.date,
//                            style = MaterialTheme.typography.labelSmall,
//                            color = Color.Gray
//                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Comment
            Text(
                testimonial.comment,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

// Helper function to calculate average rating
private fun getAverageRating(testimonials: List<Testimonial>): String {
    if (testimonials.isEmpty()) return "0.0"
    val average = testimonials.map { it.rating }.average()
    return "%.1f".format(average)
}

// Alternative if you don't have star icons, use Material icons
@Composable
fun RatingStars(rating: Int) {
    Row {
        repeat(rating) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Filled star",
                tint = Color(0xFFFFC107),
                modifier = Modifier.size(16.dp)
            )
        }
        repeat(5 - rating) {
            Icon(
                imageVector = Icons.Outlined.Star,
                contentDescription = "Outlined star",
                tint = Color(0xFFFFC107),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}





//@SuppressLint("SetJavaScriptEnabled")
//@Composable
//fun GoogleReviewsSection() {
//    AndroidView(
//        factory = { context ->
//            WebView(context).apply {
//                settings.javaScriptEnabled = true
//                settings.domStorageEnabled = true
//                settings.useWideViewPort = true
//                settings.loadWithOverviewMode = true
//                isVerticalScrollBarEnabled = true
//                overScrollMode = WebView.OVER_SCROLL_IF_CONTENT_SCROLLS
//                scrollBarStyle = WebView.SCROLLBARS_INSIDE_OVERLAY
//                setBackgroundColor(android.graphics.Color.TRANSPARENT)
//
//                webViewClient = WebViewClient()
//
//                //  Elfsight embed script
//                val htmlContent = """
//                    <!DOCTYPE html>
//                    <html>
//                    <head>
//                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
//                        <style>
//                            body {
//                                margin:0;
//                                padding:0;
//                                background: transparent;
//                            }
//                        </style>
//                        <script src="https://apps.elfsight.com/p/platform.js" defer></script>
//                    </head>
//                    <body>
//                        <!-- Replace with your actual widget ID -->
//                        <div class="elfsight-app-1d03a212-ce9a-442a-9e45-6dbb03b37f0f"></div>
//                    </body>
//                    </html>
//                """.trimIndent()
//
//                loadDataWithBaseURL(
//                    "https://apps.elfsight.com",
//                    htmlContent,
//                    "text/html",
//                    "UTF-8",
//                    null
//                )
//            }
//        },
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(500.dp)
//    )
//}
