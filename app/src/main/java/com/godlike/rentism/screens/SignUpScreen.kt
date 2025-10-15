package com.godlike.rentism.screens

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.godlike.rentism.R
import com.godlike.rentism.models.User
import com.godlike.rentism.ui.theme.inter
import com.godlike.rentism.viewmodels.UserViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import java.io.File

@Composable
fun SignUpScreen(navController: NavController, viewModel: UserViewModel = viewModel()) {

    val context = LocalContext.current

    // Camera or Gallery Dialog Box
    var showDialog by remember { mutableStateOf(false) }

    // Text Fields
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Image Capture Fields
    var uri by remember { mutableStateOf(getCameraImageUri(context)) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val galleryLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) {
            imageUri = it
        }
    val cameraLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                imageUri = uri
            }
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                uri = getCameraImageUri(context)
                cameraLauncher.launch(uri)
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF282828)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.3f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Welcome \nto Rentism",
                fontSize = 32.sp,
                fontFamily = inter,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
        Box(
            modifier = Modifier
                .background(
                    color = Color.Black,
                    shape = RoundedCornerShape(topEnd = 32.dp, topStart = 32.dp)
                )
                .fillMaxWidth()
                .padding(16.dp)
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Create your Account",
                    fontSize = 24.sp,
                    fontFamily = inter,
                    color = Color.White,
                )
                Image(
                    painter = rememberAsyncImagePainter(
                        model = imageUri ?: R.drawable.profile
                    ),
                    contentDescription = "Profile Image",
                    modifier = Modifier
                        .clip(CircleShape)
                        .fillMaxWidth(0.4f)
                        .aspectRatio(1f)
                        .background(Color(0xFF282828))
                        .clickable(
                            onClick = {
                                showDialog = true
                            }
                        )
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        maxLines = 1,
                        value = firstName,
                        onValueChange = { firstName = it },
                        placeholder = { Text("First Name") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color(0xFFF07900)
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        maxLines = 1,
                        value = lastName,
                        onValueChange = { lastName = it },
                        placeholder = { Text("Last Name") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color(0xFFF07900)
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    maxLines = 1,
                    value = email,
                    onValueChange = { value -> email = value.lowercase() },
                    placeholder = { Text("Email") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFF07900)
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    maxLines = 1,
                    value = password,
                    onValueChange = { password = it },
                    placeholder = { Text("Password") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFF07900)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF07900)),
                    onClick = {
                        if (firstName.isNotEmpty() && lastName.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                            imageUri?.let {
                                Firebase.auth.createUserWithEmailAndPassword(email, password)
                                    .addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            viewModel.createUser(
                                                User(
                                                    firstName,
                                                    lastName,
                                                    email,
                                                ),
                                                imageUri = it
                                            )
                                            navController.navigate("navigation/$email")
                                        } else {
                                            Toast.makeText(
                                                context,
                                                task.exception.toString(),
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                            } ?: Toast.makeText(
                                context,
                                "Please select a profile picture.",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {
                            Toast.makeText(
                                context,
                                "Please enter all fields.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }) {
                    Text(text = "Signup")
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            containerColor = Color(0xFF282828),
            onDismissRequest = { showDialog = false },
            title = {
                Text(
                    text = "Choose picture",
                    fontFamily = inter,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                )
            },
            text = {
                Text(
                    text = "Select profile picture from camera or gallery!",
                    fontFamily = inter,
                    color = Color.White
                )
            },
            confirmButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Column {
                        IconButton(onClick = {
                            galleryLauncher.launch("image/*")
                            showDialog = false
                        }) {
                            Icon(
                                Icons.Default.Image,
                                contentDescription = "Images",
                                tint = Color(0xFFF07900)
                            )
                        }
                        Text(
                            text = "Gallery",
                            fontFamily = inter,
                            color = Color.White
                        )
                    }
                    Column {
                        IconButton(onClick = {
                            showDialog = false
                            permissionLauncher.launch(android.Manifest.permission.CAMERA)
                        }) {
                            Icon(
                                Icons.Default.CameraAlt,
                                contentDescription = "Camera",
                                tint = Color(0xFFF07900)
                            )
                        }
                        Text(
                            text = "Camera",
                            fontFamily = inter,
                            color = Color.White
                        )
                    }
                    Column {
                        IconButton(onClick = { showDialog = false }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back Arrow",
                                tint = Color(0xFFF07900)
                            )
                        }
                        Text(
                            text = "Go Back",
                            fontFamily = inter,
                            color = Color.White
                        )
                    }
                }
            },
            dismissButton = {},
        )
    }
}

fun getCameraImageUri(context: Context): Uri {
    val file = File(
        context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),
        "pp_${System.currentTimeMillis()}.jpg"
    )
    return FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
}