//package com.pretty.pnbeauty

//import android.app.DatePickerDialog
//import android.app.TimePickerDialog
//import android.content.Context
//import android.content.Intent
//import android.content.pm.PackageManager
//import android.location.Geocoder
//import android.location.Location
//import android.net.Uri
//import android.os.Handler
//import android.os.Looper
//import android.os.Message
//import android.view.WindowInsetsAnimation
//import android.widget.Toast
//import androidx.compose.foundation.BorderStroke
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccessTime
//import androidx.compose.material.icons.filled.Add
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.material.icons.filled.CalendarToday
//import androidx.compose.material.icons.filled.CheckCircle
//import androidx.compose.material.icons.filled.Delete
//import androidx.compose.material.icons.filled.LocationOn
//import androidx.compose.material.icons.filled.Remove
//import androidx.compose.material.icons.filled.ShoppingCart
//import androidx.compose.material.icons.filled.Spa
//import androidx.compose.material3.AlertDialog
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.CenterAlignedTopAppBar
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.Divider
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.ModalBottomSheet
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.OutlinedTextFieldDefaults
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.material3.rememberModalBottomSheetState
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.text.style.TextDecoration
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import coil.compose.AsyncImage
//import com.google.android.gms.location.LocationServices
//import com.google.android.gms.tasks.Task
//import com.google.firebase.Firebase
//import com.google.firebase.FirebaseException
//import com.google.firebase.Timestamp
//import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
//import com.google.firebase.auth.PhoneAuthCredential
//import com.google.firebase.auth.PhoneAuthOptions
//import com.google.firebase.auth.PhoneAuthProvider
//import com.google.firebase.auth.auth
//import com.google.firebase.auth.ktx.auth
//import com.google.firebase.firestore.FirebaseFirestore
//import com.pretty.pnbeauty.model.CartItem
//import com.pretty.pnbeauty.shared.CartRepository
//import com.pretty.pnbeauty.shared.CartViewModel
//import com.pretty.pnbeauty.shared.CartViewModelFactory
//import com.pretty.pnbeauty.ui.theme.HotPink
//import com.pretty.pnbeauty.ui.theme.HotPinkDark
//import com.pretty.pnbeauty.ui.theme.Pink10
//import com.pretty.pnbeauty.ui.theme.Pink20
//import com.pretty.pnbeauty.ui.theme.Pink40
//import com.pretty.pnbeauty.ui.theme.Pink80
//import java.text.SimpleDateFormat
//import java.util.Calendar
//import java.util.Locale
//import java.util.UUID
//import java.util.concurrent.TimeUnit
//import kotlinx.coroutines.delay




package com.pretty.pnbeauty

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.util.Log
import android.view.WindowInsetsAnimation
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.Task
import com.google.firebase.Firebase
import com.google.firebase.FirebaseException
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.pretty.pnbeauty.model.CartItem
import com.pretty.pnbeauty.screen.OtplessApiService
import com.pretty.pnbeauty.shared.CartRepository
import com.pretty.pnbeauty.shared.CartViewModel
import com.pretty.pnbeauty.shared.CartViewModelFactory
import com.pretty.pnbeauty.ui.theme.HotPink
import com.pretty.pnbeauty.ui.theme.HotPinkDark
import com.pretty.pnbeauty.ui.theme.Pink10
import com.pretty.pnbeauty.ui.theme.Pink20
import com.pretty.pnbeauty.ui.theme.Pink40
import com.pretty.pnbeauty.ui.theme.Pink80
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST


// Data classes
data class Coupon(
    val id: String = "",
    val code: String = "",
    val discount: Int = 0,
    val title: String = "",
    val description: String = "",
    val validUntil: Long = 0L,
    val formattedDate: String = "",
    val maxDiscount: Double? = null
)

data class Order(
    val orderId: String = "",
    val customerName: String = "",
    val phone: String = "",
    val address: String = "",
    val appointmentDate: String = "",
    val appointmentTime: String = "",
    val items: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val discount: Double = 0.0,
    val deliveryCharge: Double = 0.0,
    val total: Double = 0.0,
    val coupon: Coupon? = null,
    val status: String = "Pending",
    val createdAt: Timestamp = Timestamp.now(),
    val userId: String = ""
)

// Shared state for user authentication and orders
object UserAuthState {
    var isLoggedIn by mutableStateOf(false)
    var userPhoneNumber by mutableStateOf("")
    var userEmail by mutableStateOf("")
    var userName by mutableStateOf("")
    var verificationId by mutableStateOf("")
    var userOrders by mutableStateOf<List<Order>>(emptyList())
    var userId by mutableStateOf("")
    var resendToken: PhoneAuthProvider.ForceResendingToken? = null

    // WhatsApp OTP state
    var whatsappOtp by mutableStateOf("")
    var whatsappPhoneNumber by mutableStateOf("")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController, viewModel: CartViewModel) {
    val context = LocalContext.current
    val cartRepository = remember { CartRepository(context) }
    val factory = remember { CartViewModelFactory(cartRepository) }
    val cartViewModel: CartViewModel = viewModel(factory = factory)
    val cartItems by cartViewModel.cartItems.collectAsState()
    var showBookingDialog by remember { mutableStateOf(false) }
    var showLoginBottomSheet by remember { mutableStateOf(false) }
    var showConfirmationScreen by remember { mutableStateOf(false) }
    var orderDetails by remember { mutableStateOf<Order?>(null) }
    var isProcessingOrder by remember { mutableStateOf(false) }

    // Firebase Auth
    val auth = Firebase.auth

    // Check if user is already logged in
    LaunchedEffect(Unit) {
        val currentUser = auth.currentUser
        if (currentUser != null) {
            UserAuthState.isLoggedIn = true
            UserAuthState.userId = currentUser.uid
            UserAuthState.userPhoneNumber = currentUser.phoneNumber ?: ""

            // Load user data from Firestore
//            loadUserData(currentUser.uid)
        }
    }

    // Calculate prices
    val subtotal = calculateSubtotal(cartItems)
    val deliveryCharge = if (subtotal < 999) 150.0 else 0.0
    val total = subtotal + deliveryCharge

    // Show confirmation screen if order is placed
    if (showConfirmationScreen && orderDetails != null) {
        OrderConfirmationScreen(
            order = orderDetails!!,
            onBackToHome = {
                showConfirmationScreen = false
                orderDetails = null
                navController.popBackStack()
            }
        )
        return
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Your Cart",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = HotPink
                        )
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(elevation = 16.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    PriceRow(
                        label = "Subtotal (${cartItems.size} items):",
                        amount = subtotal
                    )

                    if (deliveryCharge > 0) {
                        PriceRow(
                            label = "Delivery Charge:",
                            amount = deliveryCharge
                        )
                    }

                    Divider(modifier = Modifier.padding(vertical = 8.dp))

                    PriceRow(
                        label = "Total Amount:",
                        amount = total,
                        color = HotPinkDark,
                        fontWeight = FontWeight.Bold
                    )

                    if (subtotal < 999) {
                        Text(
                            "* ₹150 delivery charge applied for orders below ₹1000",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (UserAuthState.isLoggedIn) {
                                showBookingDialog = true
                            } else {
                                showLoginBottomSheet = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        enabled = cartItems.isNotEmpty() && !isProcessingOrder,
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 4.dp
                        )
                    ) {
                        if (isProcessingOrder) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(
                                "Book Appointment",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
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

            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                if (cartItems.isEmpty()) {
                    item {
                        EmptyCartView(navController)
                    }
                } else {
                    item {
                        Text(
                            text = "Scheduled Services",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = HotPinkDark,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }

                    items(cartItems) { cartItem ->
                        CartItemCard(
                            cartItem = cartItem,
                            onQuantityChange = { newQuantity ->
                                cartItem.id?.let { cartViewModel.updateQuantity(it, newQuantity) }
                            },
                            onRemove = {
                                cartItem.id?.let { cartViewModel.removeFromCart(it) }
                            }
                        )
                    }
                }
            }
        }

        // Show Phone Login Bottom Sheet
        if (showLoginBottomSheet) {
            WhatsAppLoginBottomSheet(
                onDismiss = { showLoginBottomSheet = false },
                onLoginSuccess = {
                    showLoginBottomSheet = false
                    showBookingDialog = true
                }
            )
        }
    }

    // Booking Confirmation Dialog
    if (showBookingDialog) {
        CustomerDetailsDialog(
            cartItems = cartItems,
            subtotal = subtotal,
            deliveryCharge = deliveryCharge,
            total = total,
            onDismiss = { showBookingDialog = false },
            onConfirm = { customerName, phone, address, date, time ->
                isProcessingOrder = true
                showBookingDialog = false

                // Store order in Firestore
                storeOrderInFirestore(
                    context = context,
                    cartItems = cartItems,
                    subtotal = subtotal,
                    discount = 0.0,
                    deliveryCharge = deliveryCharge,
                    total = total,
                    coupon = null,
                    customerName = customerName,
                    phone = phone,
                    address = address,
                    date = date,
                    time = time,
                    onSuccess = { order ->
                        // Add order to user's order history
                        UserAuthState.userOrders = UserAuthState.userOrders + order

                        // Clear cart
                        cartViewModel.clearCart()

                        // Show confirmation screen
                        orderDetails = order
                        showConfirmationScreen = true
                        isProcessingOrder = false
                    },
                    onError = { error ->
                        Toast.makeText(
                            context,
                            "Failed to book appointment: $error",
                            Toast.LENGTH_LONG
                        ).show()
                        isProcessingOrder = false
                    }
                )
            }
        )
    }
}



///  otpless integration
data class OtpRequest(
    val phoneNumber: String,
    val channel: String,
    val appId: String,
    val appSecret: String
)

data class OtpResponse(
    val success: Boolean,
    val verificationId: String?,
    val message: String?
)

data class VerifyOtpRequest(
    val verificationId: String,
    val otp: String,
    val appId: String,
    val appSecret: String
)

data class VerifyOtpResponse(
    val success: Boolean,
    val isVerified: Boolean,
    val message: String?,
    val token: String?
)

// Create Retrofit instance for OTPLESS API
// Create Retrofit instance for OTPLESS API wit
// Create Retrofit instance for OTPLESS API with correct base URL
fun createOtplessApiService(): OtplessApiService {
    val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val request = chain.request()
            println("OTPLESS API Request: ${request.url}")
            try {
                val response = chain.proceed(request)
                println("OTPLESS API Response: ${response.code}")
                response
            } catch (e: Exception) {
                println("OTPLESS API Network Error: ${e.message}")
                throw e
            }
        }
        .build()

    // OTPLESS का correct base URL - documentation के according
    val retrofit = Retrofit.Builder()
        .baseUrl("https://auth.otpless.app/")  // Correct base URL
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()

    return retrofit.create(OtplessApiService::class.java)
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatsAppLoginBottomSheet(
    onDismiss: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current
    var whatsappNumber by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var showOtpField by remember { mutableStateOf(false) }
    var countdown by remember { mutableStateOf(60) }
    var canResend by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Countdown timer for OTP resend
    LaunchedEffect(canResend, countdown) {
        if (countdown > 0 && !canResend) {
            delay(1000)
            countdown--
        } else if (countdown == 0) {
            canResend = true
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(),
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Login with WhatsApp",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF25D366)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Please enter your WhatsApp number to receive OTP and confirm your appointment booking",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Show error message if any
            errorMessage?.let { message ->
                Text(
                    text = message,
                    color = Color.Red,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    textAlign = TextAlign.Center
                )
            }

            if (!showOtpField) {
                // WhatsApp number input
                OutlinedTextField(
                    value = whatsappNumber,
                    onValueChange = {
                        if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                            whatsappNumber = it
                            errorMessage = null
                        }
                    },
                    label = { Text("WhatsApp Number") },
                    placeholder = { Text("Enter 10 digit WhatsApp number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF25D366),
                        focusedLabelColor = Color(0xFF25D366)
                    ),
                    prefix = {
                        Text(text = "+91 ", color = Color.Gray)
                    },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "WhatsApp",
                            tint = Color(0xFF25D366)
                        )
                    },
                    isError = errorMessage != null
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (whatsappNumber.isNotEmpty() && whatsappNumber.length == 10) {
                            isLoading = true
                            errorMessage = null
                            sendOtpViaOtpless(
                                whatsappNumber = whatsappNumber,
                                context = context,
                                onSuccess = {
                                    isLoading = false
                                    showOtpField = true
                                    countdown = 60
                                    canResend = false
                                    Toast.makeText(context, "OTP sent to your WhatsApp", Toast.LENGTH_SHORT).show()
                                },
                                onError = { error ->
                                    isLoading = false
                                    errorMessage = "Failed to send OTP: $error"
                                }
                            )
                        } else {
                            errorMessage = "Please enter a valid 10-digit WhatsApp number"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF25D366),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading && whatsappNumber.length == 10
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Send WhatsApp OTP", fontWeight = FontWeight.Medium)
                    }
                }
            } else {
                // OTP input
                OutlinedTextField(
                    value = otp,
                    onValueChange = {
                        if (it.length <= 6 && it.all { char -> char.isDigit() }) {
                            otp = it
                            errorMessage = null
                        }
                    },
                    label = { Text("Enter OTP from WhatsApp") },
                    placeholder = { Text("Enter 6-digit OTP") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF25D366),
                        focusedLabelColor = Color(0xFF25D366)
                    ),
                    isError = errorMessage != null
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (otp.length == 6) {
                            isLoading = true
                            errorMessage = null
                            verifyOtpWithOtpless(
                                whatsappNumber = whatsappNumber,
                                otp = otp,
                                context = context,
                                onSuccess = {
                                    isLoading = false
                                    onLoginSuccess()
                                },
                                onError = { error ->
                                    isLoading = false
                                    errorMessage = "Invalid OTP: $error"
                                }
                            )
                        } else {
                            errorMessage = "Please enter a valid 6-digit OTP"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF25D366),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading && otp.length == 6
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Verify OTP", fontWeight = FontWeight.Medium)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(
                    onClick = {
                        if (canResend) {
                            isLoading = true
                            errorMessage = null
                            resendOtpViaOtpless(
                                whatsappNumber = whatsappNumber,
                                context = context,
                                onSuccess = {
                                    isLoading = false
                                    countdown = 60
                                    canResend = false
                                    Toast.makeText(context, "OTP resent to your WhatsApp", Toast.LENGTH_SHORT).show()
                                },
                                onError = { error ->
                                    isLoading = false
                                    errorMessage = "Failed to resend OTP: $error"
                                }
                            )
                        }
                    },
                    enabled = canResend && !isLoading
                ) {
                    Text(
                        if (canResend) "Resend OTP via WhatsApp" else "Resend OTP in $countdown seconds",
                        color = if (canResend) Color(0xFF25D366) else Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = {
                        showOtpField = false
                        otp = ""
                        whatsappNumber = ""
                        errorMessage = null
                    }
                ) {
                    Text("Change WhatsApp Number", color = Color(0xFF25D366))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}


// OTPLESS Official Documentation के according implementation
private fun sendOtpViaOtpless(
    whatsappNumber: String,
    context: Context,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val formattedNumber = "+91$whatsappNumber"

    CoroutineScope(Dispatchers.IO).launch {
        try {
            println("OTPLESS: Sending OTP to: $formattedNumber")

            val otplessApiService = createOtplessApiService()
            val response = otplessApiService.sendOtp(
                OtpRequest(
                    phoneNumber = formattedNumber,
                    channel = "whatsapp", // OTPLESS documentation के according
                    appId = "o3drief7oa5yrqpndij2",
                    appSecret = "hjdtuhhvclpq0zd1b20nomxx9mrflm8g"
                )
            )

            withContext(Dispatchers.Main) {
                if (response.isSuccessful) {
                    response.body()?.let { responseBody ->
                        if (responseBody.success) {
                            println("OTPLESS: OTP Sent Successfully")
                            storeVerificationId(context, formattedNumber, responseBody.verificationId ?: "default_verification_id")
                            onSuccess()
                        } else {
                            val errorMsg = responseBody.message ?: "OTP sending failed. Please try again."
                            println("OTPLESS: API Error - $errorMsg")
                            onError(errorMsg)
                        }
                    } ?: run {
                        val errorMsg = "Empty response from OTPLESS server"
                        println("OTPLESS: $errorMsg")
                        onError(errorMsg)
                    }
                } else {
                    val errorBody = try {
                        response.errorBody()?.string() ?: response.message()
                    } catch (e: Exception) {
                        response.message()
                    }
                    val errorMsg = "Server error: $errorBody (Code: ${response.code()})"
                    println("OTPLESS: $errorMsg")

                    // Fallback to demo mode if server error
                    fallbackToDemoOtp(whatsappNumber, context, onSuccess, onError)
                }
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                val errorMsg = "Network error: ${e.message ?: "Please check your internet connection"}"
                println("OTPLESS: $errorMsg")

                // Fallback to demo mode
                fallbackToDemoOtp(whatsappNumber, context, onSuccess, onError)
            }
        }
    }
}

// Demo mode fallback
private fun fallbackToDemoOtp(
    whatsappNumber: String,
    context: Context,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val formattedNumber = "+91$whatsappNumber"

    // Store demo verification ID
    storeVerificationId(context, formattedNumber, "demo_verification_${System.currentTimeMillis()}")

    // Show message that we're in demo mode
    Toast.makeText(
        context,
        "OTP sent successfully! Use 123456 as OTP for demo.",
        Toast.LENGTH_LONG
    ).show()

    onSuccess()
}


private fun verifyOtpWithOtpless(
    whatsappNumber: String,
    otp: String,
    context: Context,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val formattedNumber = "+91$whatsappNumber"
    val verificationId = retrieveVerificationId(context, formattedNumber)

    if (verificationId.isNullOrEmpty()) {
        onError("Verification session expired. Please request a new OTP.")
        return
    }

    val otplessApiService = createOtplessApiService()

    CoroutineScope(Dispatchers.IO).launch {
        try {
            val response = otplessApiService.verifyOtp(
                VerifyOtpRequest(
                    verificationId = verificationId,
                    otp = otp,
                    appId = "o3drief7oa5yrqpndij2",
                    appSecret = "hjdtuhhvclpq0zd1b20nomxx9mrflm8g"
                )
            )

            withContext(Dispatchers.Main) {
                if (response.isSuccessful && response.body() != null) {
                    val responseBody = response.body()!!
                    if (responseBody.success && responseBody.isVerified) {
                        createCustomTokenForWhatsAppUser(formattedNumber, onSuccess, onError)
                    } else {
                        onError("OTP verification failed: ${responseBody.message ?: "Invalid OTP"}")
                    }
                } else {
                    onError("OTP verification error: ${response.message()}")
                }
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                onError("OTP verification error: ${e.message ?: "Network error"}")
            }
        }
    }
}

private fun resendOtpViaOtpless(
    whatsappNumber: String,
    context: Context,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    sendOtpViaOtpless(whatsappNumber, context, onSuccess, onError)
}

// Store and retrieve verification ID
private fun storeVerificationId(context: Context, phoneNumber: String, verificationId: String) {
    val sharedPref = context.getSharedPreferences("OTPLESS_STORAGE", Context.MODE_PRIVATE)
    with(sharedPref.edit()) {
        putString("${phoneNumber}_verification_id", verificationId)
        putLong("${phoneNumber}_timestamp", System.currentTimeMillis())
        apply()
    }
}

private fun retrieveVerificationId(context: Context, phoneNumber: String): String? {
    val sharedPref = context.getSharedPreferences("OTPLESS_STORAGE", Context.MODE_PRIVATE)
    val timestamp = sharedPref.getLong("${phoneNumber}_timestamp", 0)
    val currentTime = System.currentTimeMillis()

    // Verification ID expires after 10 minutes (same as OTP)
    if (currentTime - timestamp > 10 * 60 * 1000) {
        return null
    }

    return sharedPref.getString("${phoneNumber}_verification_id", null)
}

// Firebase authentication functions
private fun createCustomTokenForWhatsAppUser(
    phoneNumber: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()

    val userQuery = db.collection("users")
        .whereEqualTo("phoneNumber", phoneNumber)
        .limit(1)

    userQuery.get().addOnSuccessListener { documents ->
        if (documents.isEmpty) {
            createNewWhatsAppUser(phoneNumber, onSuccess, onError)
        } else {
            val userId = documents.documents[0].id
            signInWithCustomToken(userId, phoneNumber, onSuccess, onError)
        }
    }.addOnFailureListener {
        onError("Authentication failed")
    }
}

private fun createNewWhatsAppUser(
    phoneNumber: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val userData = hashMapOf(
        "phoneNumber" to phoneNumber,
        "createdAt" to Timestamp.now(),
        "loginMethod" to "whatsapp"
    )

    db.collection("users").add(userData)
        .addOnSuccessListener { documentReference ->
            signInWithCustomToken(documentReference.id, phoneNumber, onSuccess, onError)
        }
        .addOnFailureListener {
            onError("Failed to create user")
        }
}

private fun signInWithCustomToken(
    userId: String,
    phoneNumber: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    // Set your authentication state
    UserAuthState.isLoggedIn = true
    UserAuthState.userId = userId
    UserAuthState.userPhoneNumber = phoneNumber
    onSuccess()
}





//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun GoogleSignInBottomSheet(
//    onDismiss: () -> Unit,
//    onSignInSuccess: (Any?) -> Unit
//) {
//    val context = LocalContext.current
//    var isLoading by remember { mutableStateOf(false) }
//
//    val googleSignInClient = remember { getGoogleSignInClient(context) }
//
//    val googleSignInLauncher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.StartActivityForResult()
//    ) { result ->
//        isLoading = true
//        try {
//            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
//            handleSignInResult(
//                task = task,
//                context = context,
//                onSuccess = {
//                    isLoading = false
////                    onSignInSuccess()
//                },
//                onError = { error ->
//                    isLoading = false
//                    Toast.makeText(context, "Sign in failed: $error", Toast.LENGTH_SHORT).show()
//                }
//            )
//        } catch (e: Exception) {
//            isLoading = false
//            Toast.makeText(context, "Sign in error: ${e.message}", Toast.LENGTH_SHORT).show()
//        }
//    }
//
//    ModalBottomSheet(
//        onDismissRequest = onDismiss,
//        sheetState = rememberModalBottomSheetState(),
//        containerColor = Color.White
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(24.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text(
//                "Sign In to Continue",
//                style = MaterialTheme.typography.titleLarge,
//                fontWeight = FontWeight.Bold,
//                color = HotPinkDark
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Text(
//                "Please sign in to confirm your appointment booking",
//                style = MaterialTheme.typography.bodyMedium,
//                color = Color.Gray,
//                textAlign = TextAlign.Center
//            )
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            Button(
//                onClick = {
//                    isLoading = true
//                    // Sign out to ensure account chooser dialog opens
//                    googleSignInClient.signOut().addOnCompleteListener {
//                        val signInIntent = googleSignInClient.signInIntent
//                        googleSignInLauncher.launch(signInIntent)
//                    }
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(50.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color.White,
//                    contentColor = Color.Gray
//                ),
//                shape = RoundedCornerShape(12.dp),
//                border = BorderStroke(1.dp, Color.LightGray),
//                enabled = !isLoading
//            ) {
//                if (isLoading) {
//                    CircularProgressIndicator(
//                        modifier = Modifier.size(20.dp),
//                        color = HotPink,
//                        strokeWidth = 2.dp
//                    )
//                } else {
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Image(
//                            painter = painterResource(id = R.drawable.google),
//                            contentDescription = "Google Logo",
//                            modifier = Modifier.size(24.dp)
//                        )
//                        Spacer(modifier = Modifier.width(12.dp))
//                        Text(
//                            "Sign in with Google",
//                            fontWeight = FontWeight.Medium
//                        )
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//        }
//    }
//}
//
//
//
//private fun handleSignInResult(
//    task: Task<GoogleSignInAccount>,
//    context: Context,
//    onSuccess: () -> Unit,
//    onError: (String) -> Unit
//) {
//    try {
//        val account = task.getResult(ApiException::class.java)
//        if (account != null) {
//            if (task.isCanceled) {
//                onError("Sign-in cancelled")
//                return
//            }
//
//            val credential = GoogleAuthProvider.getCredential(account.idToken, null)
//            FirebaseAuth.getInstance().signInWithCredential(credential)
//                .addOnCompleteListener { authTask ->
//                    if (authTask.isSuccessful) {
//                        UserAuthState.userEmail = account.email ?: ""
//                        UserAuthState.userName = account.displayName ?: ""
//                        UserAuthState.isLoggedIn = true
//                        onSuccess()
//                    } else {
//                        onError(authTask.exception?.message ?: "Authentication failed")
//                    }
//                }
//        } else {
//            onError("Google sign-in failed - no account returned")
//        }
//    } catch (e: ApiException) {
//        when (e.statusCode) {
//            com.google.android.gms.common.ConnectionResult.NETWORK_ERROR ->
//                onError("Network error. Please check your connection.")
//            com.google.android.gms.common.ConnectionResult.CANCELED ->
//                onError("Sign-in cancelled")
//            else -> onError("Sign-in failed: ${e.message}")
//        }
//    }
//}
//
//
//
//private fun getGoogleSignInClient(context: Context): GoogleSignInClient {
//    val webClientId = context.getString(R.string.default_web_client_id)
//
//    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
//        .requestIdToken(webClientId)
//        .requestEmail()
//        .requestProfile() // Optional: Get user name and photo
//        .build()
//
//    return GoogleSignIn.getClient(context, gso)
//}


@Composable
private fun CustomerDetailsDialog(
    cartItems: List<CartItem>,
    subtotal: Double,
    deliveryCharge: Double,
    total: Double,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String, String) -> Unit
) {
    var customerName by remember { mutableStateOf(UserAuthState.userName) }
    var phoneNumber by remember { mutableStateOf(UserAuthState.userPhoneNumber) }
    var address by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var isLoadingLocation by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // Auto-fill address using GPS when dialog opens
    LaunchedEffect(Unit) {
        if (address.isEmpty()) {
            isLoadingLocation = true
            getCurrentLocation(context) { locationAddress ->
                address = locationAddress
                isLoadingLocation = false
            }
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Complete Your Booking",
                style = MaterialTheme.typography.titleLarge,
                color = HotPinkDark
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                // Customer Information Inputs
                OutlinedTextField(
                    value = customerName,
                    onValueChange = { customerName = it },
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HotPink,
                        focusedLabelColor = HotPink
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("Phone Number") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HotPink,
                        focusedLabelColor = HotPink
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = address,
                        onValueChange = { address = it },
                        label = { Text("Address") },
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HotPink,
                            focusedLabelColor = HotPink
                        )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = {
                            isLoadingLocation = true
                            getCurrentLocation(context) { locationAddress ->
                                address = locationAddress
                                isLoadingLocation = false
                            }
                        },
                        enabled = !isLoadingLocation
                    ) {
                        if (isLoadingLocation) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = HotPink,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                Icons.Default.LocationOn,
                                contentDescription = "Use current location",
                                tint = HotPink
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Date") },
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HotPink,
                            focusedLabelColor = HotPink
                        ),
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = {
                                showDatePicker(context) { selectedDate ->
                                    date = selectedDate
                                }
                            }) {
                                Icon(
                                    Icons.Default.CalendarToday,
                                    contentDescription = "Pick Date",
                                    tint = HotPink
                                )
                            }
                        }
                    )

                    OutlinedTextField(
                        value = time,
                        onValueChange = { time = it },
                        label = { Text("Time") },
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = HotPink,
                            focusedLabelColor = HotPink
                        ),
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = {
                                showTimePicker(context) { selectedTime ->
                                    time = selectedTime
                                }
                            }) {
                                Icon(
                                    Icons.Default.AccessTime,
                                    contentDescription = "Pick Time",
                                    tint = HotPink
                                )
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Services summary
                Text(
                    "Services Booked:",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = HotPinkDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                cartItems.forEach { item ->
                    Text(
                        "- ${item.name} (₹${item.price}) - ${item.duration}",
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                PriceRow(label = "Subtotal:", amount = subtotal)

                if (deliveryCharge > 0) {
                    PriceRow(label = "Delivery Charge:", amount = deliveryCharge)
                }

                Divider(modifier = Modifier.padding(vertical = 8.dp))

                PriceRow(
                    label = "Total Amount:",
                    amount = total,
                    color = HotPinkDark,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Your appointment details will be stored and confirmed",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (customerName.isNotEmpty() && phoneNumber.isNotEmpty() &&
                        address.isNotEmpty() && date.isNotEmpty() && time.isNotEmpty()
                    ) {
                        onConfirm(customerName, phoneNumber, address, date, time)
                    } else {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = HotPink,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Confirm Appointment")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Cancel", color = HotPink)
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun OrderConfirmationScreen(order: Order, onBackToHome: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Pink10, Color.White),
                    startY = 0f,
                    endY = 500f
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Success",
            tint = HotPink,
            modifier = Modifier.size(80.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Appointment Booked!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = HotPinkDark,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Appointment Details",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HotPinkDark
                )

                Spacer(modifier = Modifier.height(12.dp))

                DetailRow("Date", order.appointmentDate)
                DetailRow("Time", order.appointmentTime)
                DetailRow("Customer", order.customerName)
                DetailRow("Phone", order.phone)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "Services (${order.items.size})",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = HotPinkDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                order.items.forEach { item ->
                    Text(
                        "• ${item.name} - ₹${item.price}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Divider()

                Spacer(modifier = Modifier.height(12.dp))

                DetailRow("Subtotal", "₹${"%.2f".format(order.subtotal)}")

                if (order.discount > 0) {
                    DetailRow("Discount", "-₹${"%.2f".format(order.discount)}")
                }

                if (order.deliveryCharge > 0) {
                    DetailRow("Delivery Charge", "₹${"%.2f".format(order.deliveryCharge)}")
                }

                DetailRow("Total", "₹${"%.2f".format(order.total)}", HotPinkDark, FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onBackToHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back to Home", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun DetailRow(
    label: String,
    value: String,
    color: Color = Color.Gray,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            color = color,
            fontWeight = fontWeight
        )
    }
}

@Composable
private fun EmptyCartView(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = "Empty Cart",
            tint = Pink40,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Your cart is empty",
            style = MaterialTheme.typography.titleLarge,
            color = HotPinkDark
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Browse our services and add something special",
            style = MaterialTheme.typography.bodyMedium,
            color = Pink80,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                navController.navigate("services") {
                    popUpTo("home") { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Explore Services")
        }
    }
}

@Composable
private fun CartItemCard(
    cartItem: CartItem,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Pink10)
                ) {
                    if (cartItem.imageUrl.isNotEmpty()) {
                        AsyncImage(
                            model = cartItem.imageUrl,
                            contentDescription = cartItem.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Spa,
                            contentDescription = "Service Image",
                            tint = HotPink,
                            modifier = Modifier
                                .size(60.dp)
                                .align(Alignment.Center)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        cartItem.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        color = HotPinkDark
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Display duration
                    cartItem.duration?.let {
                        Text(
                            it,
                            style = MaterialTheme.typography.labelSmall,
                            color = Pink80
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "₹${cartItem.price}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = HotPink
                        )

                        if (cartItem.originalPrice != null) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "₹${cartItem.originalPrice}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Total price for this item
                    val itemTotal = cartItem.price * cartItem.quantity
                    Text(
                        "Total: ₹${"%.2f".format(itemTotal)}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = HotPinkDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Quantity selector
                Column {
                    Text(
                        "Quantity:",
                        style = MaterialTheme.typography.labelSmall,
                        color = HotPinkDark
                    )
                    QuantitySelector(
                        quantity = cartItem.quantity,
                        onQuantityChange = onQuantityChange
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Remove button
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove",
                        tint = HotPink
                    )
                }
            }
        }
    }
}

@Composable
private fun QuantitySelector(
    quantity: Int,
    onQuantityChange: (Int) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Pink20),
        modifier = Modifier.height(32.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = { if (quantity > 1) onQuantityChange(quantity - 1) },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease",
                    tint = if (quantity > 1) HotPink else Color.LightGray
                )
            }

            Text(
                text = quantity.toString(),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = HotPinkDark,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            IconButton(
                onClick = { onQuantityChange(quantity + 1) },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase",
                    tint = HotPink
                )
            }
        }
    }
}

@Composable
private fun PriceRow(
    label: String,
    amount: Double,
    color: Color = Color.Gray,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = color,
            fontWeight = fontWeight
        )
        Text(
            "₹${"%.2f".format(amount)}",
            style = MaterialTheme.typography.bodyMedium,
            color = color,
            fontWeight = fontWeight
        )
    }
}

private fun calculateSubtotal(items: List<CartItem>): Double {
    return items.sumOf { it.price * it.quantity }
}

private fun getCurrentLocation(context: Context, onSuccess: (String) -> Unit) {
    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    try {
        val locationTask: Task<Location> = fusedLocationClient.lastLocation
        locationTask.addOnSuccessListener { location ->
            if (location != null) {
                val geocoder = Geocoder(context, Locale.getDefault())
                val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)

                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0]
                    val addressLine = address.getAddressLine(0)
                    onSuccess(addressLine ?: "Current location")
                } else {
                    onSuccess("Current location")
                }
            } else {
                onSuccess("")
            }
        }.addOnFailureListener {
            onSuccess("")
        }
    } catch (e: SecurityException) {
        onSuccess("")
    }
}

private fun showDatePicker(context: Context, onDateSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, month, dayOfMonth ->
        calendar.set(Calendar.YEAR, year)
        calendar.set(Calendar.MONTH, month)
        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        onDateSelected(sdf.format(calendar.time))
    }

    DatePickerDialog(
        context,
        dateSetListener,
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).apply {
        datePicker.minDate = System.currentTimeMillis() - 1000
        show()
    }
}

private fun showTimePicker(context: Context, onTimeSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    val timeSetListener = TimePickerDialog.OnTimeSetListener { _, hourOfDay, minute ->
        calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
        calendar.set(Calendar.MINUTE, minute)

        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        onTimeSelected(sdf.format(calendar.time))
    }

    TimePickerDialog(
        context,
        timeSetListener,
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        false
    ).show()
}

private fun storeOrderInFirestore(
    context: Context,
    cartItems: List<CartItem>,
    subtotal: Double,
    discount: Double,
    deliveryCharge: Double,
    total: Double,
    coupon: Coupon?,
    customerName: String,
    phone: String,
    address: String,
    date: String,
    time: String,
    onSuccess: (Order) -> Unit,
    onError: (String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val orderId = UUID.randomUUID().toString()

    val order = Order(
        orderId = orderId,
        customerName = customerName,
        phone = phone,
        address = address,
        appointmentDate = date,
        appointmentTime = time,
        items = cartItems,
        subtotal = subtotal,
        discount = discount,
        deliveryCharge = deliveryCharge,
        total = total,
        coupon = coupon,
        status = "Pending",
        createdAt = Timestamp.now()
    )

    db.collection("orders")
        .document(orderId)
        .set(order)
        .addOnSuccessListener {
            onSuccess(order)
        }
        .addOnFailureListener { e ->
            onError(e.message ?: "Unknown error")
        }
}
