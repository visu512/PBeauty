package com.pretty.pnbeauty.screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ContactSupport
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.pretty.pnbeauty.Order
import com.pretty.pnbeauty.R
import com.pretty.pnbeauty.UserAuthState
import com.pretty.pnbeauty.WhatsAppLoginBottomSheet
import com.pretty.pnbeauty.model.CartItem
import com.pretty.pnbeauty.ui.theme.HotPink
import com.pretty.pnbeauty.ui.theme.HotPinkDark
import com.pretty.pnbeauty.ui.theme.Pink10
import com.pretty.pnbeauty.ui.theme.Pink80
import java.text.SimpleDateFormat
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current
    var expandedItem by remember { mutableStateOf<String?>(null) }
    var showLoginBottomSheet by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }


    fun getGoogleSignInClient(context: Context): GoogleSignInClient {
        val webClientId = context.getString(R.string.default_web_client_id)

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .requestProfile()
            .build()

        return GoogleSignIn.getClient(context, gso)
    }

    // Google Sign In Client
    val googleSignInClient = remember { getGoogleSignInClient(context) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "My Profile",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                actions = {
                    if (!UserAuthState.isLoggedIn) {
                        Text(
                            "Login",
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clickable { showLoginBottomSheet = true },
                            color = HotPink,
                            fontWeight = FontWeight.Medium
                        )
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

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // User Profile Section
                if (UserAuthState.isLoggedIn) {
                    // Get current user from Firebase
                    val currentUser = FirebaseAuth.getInstance().currentUser

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // User profile photo
                        if (currentUser?.photoUrl != null) {
                            AsyncImage(
                                model = currentUser.photoUrl,
                                contentDescription = "Profile Photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = 2.dp,
                                        color = HotPink,
                                        shape = CircleShape
                                    )
                            )
                        } else {
                            Image(
                                painter = rememberAsyncImagePainter(R.drawable.logo),
                                contentDescription = "Profile Photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = 2.dp,
                                        color = HotPink,
                                        shape = CircleShape
                                    )
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // User name
                        Text(
                            currentUser?.displayName
                                ?: UserAuthState.userName.ifEmpty { "PrettyNBeauty User" },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = HotPinkDark
                        )

                        // User email
                        if (!currentUser?.email.isNullOrEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                currentUser?.email ?: UserAuthState.userEmail,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Pink80
                            )
                        }

                        // User phone number
                        if (UserAuthState.userPhoneNumber.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                UserAuthState.userPhoneNumber,
                                style = MaterialTheme.typography.bodyMedium,
                                color = HotPink,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                    }
                } else {
                    // Show welcome message for non-logged in users
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(R.drawable.logo),
                            contentDescription = "Profile Photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .border(
                                    width = 2.dp,
                                    color = HotPink,
                                    shape = CircleShape
                                )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            "Welcome to PrettyNBeauty",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = HotPinkDark
                        )

                        Text(
                            "Book your beauty services with us",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Pink80
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Login button for non-logged in users
//                        Button(
//                            onClick = { showLoginBottomSheet = true },
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(50.dp),
//                            colors = ButtonDefaults.buttonColors(
//                                containerColor = HotPink,
//                                contentColor = Color.White
//                            ),
//                            shape = RoundedCornerShape(12.dp)
//                        ) {
//                            Text("Login to Continue", fontWeight = FontWeight.Bold)
//                        }
                    }
                }


                // Services Section
                ProfileSection(title = "My Services") {
                    ProfileItem(
                        icon = Icons.Default.Spa,
                        title = "Hair Services",
                        isExpanded = expandedItem == "Hair Services",
                        description = "Professional hair treatments including cutting, coloring, and styling. Our expert stylists use premium products for best results.",
                        onClick = {
                            expandedItem =
                                if (expandedItem == "Hair Services") null else "Hair Services"
                        }
                    )
                    ProfileItem(
                        icon = Icons.Default.Face,
                        title = "Skin Care",
                        isExpanded = expandedItem == "Skin Care",
                        description = "Facial treatments and skin therapies tailored to your skin type. Achieve glowing skin with our expert estheticians.",
                        onClick = {
                            expandedItem = if (expandedItem == "Skin Care") null else "Skin Care"
                        }
                    )
                    ProfileItem(
                        icon = Icons.Default.Style,
                        title = "Makeup",
                        isExpanded = expandedItem == "Makeup",
                        description = "Professional makeup services for all occasions. From natural looks to glamorous evening makeup, we've got you covered.",
                        onClick = {
                            expandedItem = if (expandedItem == "Makeup") null else "Makeup"
                        }
                    )
                }

                // Order History section - Only show if user is logged in
                if (UserAuthState.isLoggedIn) {
                    ProfileSection(title = "Booking History") {
                        if (UserAuthState.userOrders.isEmpty()) {
                            Text(
                                text = "No booking history found",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray,
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            UserAuthState.userOrders.forEach { order ->
                                ProfileItem(
                                    icon = Icons.Default.Spa,
                                    title = "Order #${order.orderId.take(8)} - ${order.appointmentDate}",
                                    isExpanded = expandedItem == order.orderId,
                                    description = "Total: ₹${"%.2f".format(order.total)} | Status: ${order.status}",
                                    onClick = {
                                        expandedItem =
                                            if (expandedItem == order.orderId) null else order.orderId
                                    },
                                    expandedContent = {
                                        OrderDetailsContent(order = order)
                                    }
                                )
                            }
                        }
                    }
                }

                // Support section
                ProfileSection(title = "Support") {
                    ProfileItem(
                        icon = Icons.Default.ContactSupport,
                        title = "Contact Us",
                        isExpanded = expandedItem == "Contact Us",
                        description = "Reach at: bookingprettynbeauty@gmail.com. Our team is available 8AM-6PM daily.",
                        onClick = {
                            expandedItem = if (expandedItem == "Contact Us") null else "Contact Us"
                        },
                        expandedContent = {
                            // Add call and WhatsApp options when expanded
                            if (expandedItem == "Contact Us") {
                                Column(
                                    modifier = Modifier
                                        .padding(start = 72.dp, end = 16.dp, bottom = 16.dp)
                                ) {
                                    // Call option
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                // Make phone call
                                                val intent = Intent(Intent.ACTION_DIAL)
                                                intent.data = Uri.parse("tel:+919288302255")
                                                context.startActivity(intent)
                                            }
                                            .padding(vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Call,
                                            contentDescription = "Call",
                                            tint = HotPink,
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Text(
                                            "Call",
                                            color = HotPinkDark,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }

                                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                                    // WhatsApp option
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                // Open WhatsApp
                                                try {
                                                    val intent = Intent(Intent.ACTION_VIEW)
                                                    intent.data =
                                                        Uri.parse("https://wa.me/919288302255")
                                                    context.startActivity(intent)
                                                } catch (e: Exception) {
                                                    Toast
                                                        .makeText(
                                                            context,
                                                            "WhatsApp not installed",
                                                            Toast.LENGTH_SHORT
                                                        )
                                                        .show()
                                                }
                                            }
                                            .padding(vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Whatsapp,
                                            contentDescription = "WhatsApp",
                                            tint = Color(0xFF25D366),
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Text(
                                            "WhatsApp",
                                            color = HotPinkDark,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }

                                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                                    Text(
                                        "Our team is available 9AM-8PM daily",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    )

                    ProfileItem(
                        icon = Icons.Default.Info,
                        title = "About Us",
                        isExpanded = expandedItem == "About Us",
                        description = "PrettyNBeauty has been providing premium beauty services since 2022. We believe in enhancing natural beauty with expert care.",
                        onClick = {
                            expandedItem = if (expandedItem == "About Us") null else "About Us"
                        }
                    )

                    ProfileItem(
                        icon = Icons.Default.Policy,
                        title = "Privacy Policy",
                        isExpanded = expandedItem == "Privacy Policy",
                        description = "We value your privacy. Your personal information is securely stored and never shared with third parties without consent.",
                        onClick = {
                            expandedItem =
                                if (expandedItem == "Privacy Policy") null else "Privacy Policy"
                        }
                    )

                    // Logout Button
                    if (UserAuthState.isLoggedIn) {
                        Button(
                            onClick = { showLogoutDialog = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Red.copy(alpha = 0.1f)
                            )
                        ) {
                            Text(
                                "Logout",
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = Color.Red
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        // Show Google Sign-In Bottom Sheet
        if (showLoginBottomSheet) {
//            PhoneLoginBottomSheet(
//                onDismiss = { showLoginBottomSheet = false },
//                onLoginSuccess = {
//                    showLoginBottomSheet = false
//                    // Reload user data after successful login
//                    val currentUser = Firebase.auth.currentUser
//                    if (currentUser != null) {
////                        loadUserData(currentUser.uid, Firebase.firestore)
//                    }
//                }
//            )

            if (showLoginBottomSheet) {
                if (showLoginBottomSheet) {
                    WhatsAppLoginBottomSheet(
                        onDismiss = { showLoginBottomSheet = false },
                        onLoginSuccess = {
                            showLoginBottomSheet = false
//                            showBookingDialog = true
                        }
                    )
                }
            }
        }

        // Show Logout Confirmation Dialog
        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = {
                    Text("Confirm Logout", color = HotPinkDark)
                },
                text = {
                    Text("Are you sure you want to logout?")
                },
                confirmButton = {
                    Button(
                        onClick = {
                            // Sign out from Firebase and Google
                            FirebaseAuth.getInstance().signOut()
                            googleSignInClient.signOut().addOnCompleteListener {
                                // Clear user state
                                UserAuthState.isLoggedIn = false
                                UserAuthState.userPhoneNumber = ""
                                UserAuthState.userEmail = ""
                                UserAuthState.userName = ""
                                UserAuthState.verificationId = ""
                                UserAuthState.userOrders = emptyList()

                                showLogoutDialog = false
                                Toast.makeText(
                                    context,
                                    "Logged out successfully",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        )
                    ) {
                        Text("Logout")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showLogoutDialog = false }
                    ) {
                        Text("Cancel", color = HotPink)
                    }
                }
            )
        }
    }
}


@Composable
fun OrderDetailsContent(order: Order) {
    Column(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        // Customer details
        Text(
            "Customer: ${order.customerName}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            "Phone: ${order.phone}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            "Appointment: ${order.appointmentDate} at ${order.appointmentTime}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            "Address: ${order.address}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // Services list
        Text(
            "Services (${order.items.size}):",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = HotPinkDark,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        order.items.forEach { item ->
            ServiceItemRow(item = item)
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // Pricing summary
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Subtotal:", style = MaterialTheme.typography.bodySmall)
            Text("₹${"%.2f".format(order.subtotal)}", style = MaterialTheme.typography.bodySmall)
        }

        if (order.discount > 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Discount:", style = MaterialTheme.typography.bodySmall)
                Text(
                    "-₹${"%.2f".format(order.discount)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        if (order.deliveryCharge > 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Delivery Charge:", style = MaterialTheme.typography.bodySmall)
                Text(
                    "₹${"%.2f".format(order.deliveryCharge)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Divider(modifier = Modifier.padding(vertical = 4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Total:",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                "₹${"%.2f".format(order.total)}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark
            )
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Status:", style = MaterialTheme.typography.bodySmall)
            Text(
                order.status,
                style = MaterialTheme.typography.bodySmall,
                color = when (order.status.lowercase()) {
                    "completed" -> Color.Green
                    "cancelled" -> Color.Red
                    "pending" -> Color(0xFFFFA500) // Orange
                    else -> HotPink
                }
            )
        }

        // Show coupon details if applied
        order.coupon?.let { coupon ->
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Coupon Applied:", style = MaterialTheme.typography.bodySmall)
                Text(
                    coupon.code,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Green
                )
            }
        }

        // Order date
        Divider(modifier = Modifier.padding(vertical = 8.dp))
        Text(
            "Order Date: ${
                SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(
                    order.createdAt.toDate()
                )
            }",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray
        )
    }
}

@Composable
fun ServiceItemRow(item: CartItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Service image
        if (item.imageUrl.isNotEmpty()) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
        } else {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Pink10),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Spa,
                    contentDescription = "Service",
                    tint = HotPink,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Service details
        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.name,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium
            )

            if (item.duration.isNotEmpty()) {
                Text(
                    item.duration,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "₹${item.price} × ${item.quantity}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )

                Text(
                    "₹${"%.2f".format(item.price * item.quantity)}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}


@Composable
fun ProfileSection(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark,
                modifier = Modifier.padding(16.dp)
            )

            content()
        }
    }
}

@Composable
fun ProfileItem(
    icon: ImageVector,
    title: String,
    isExpanded: Boolean,
    description: String,
    onClick: () -> Unit,
    expandedContent: @Composable (() -> Unit)? = null
) {
    Column {
        ListItem(
            modifier = Modifier.clickable { onClick() },
            leadingContent = {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = HotPink
                )
            },
            headlineContent = {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = HotPinkDark
                )
            },
            trailingContent = {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ChevronRight,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = Pink80
                )
            }
        )

        AnimatedVisibility(
            visible = isExpanded,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            if (expandedContent != null) {
                expandedContent()
            } else {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(
                        start = 72.dp,
                        end = 16.dp,
                        bottom = 16.dp
                    )
                )
            }
        }

        Divider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 0.5.dp,
            color = Pink10
        )
    }
}


































































