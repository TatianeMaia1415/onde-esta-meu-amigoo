package com.example.pc06

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp


@Composable
fun MainScreen(viewModel: AppViewModel, modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        if (bitmap != null) {
            viewModel.setPhoto(bitmap)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Onde está meu amigo?",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Foto do amigo
        if (viewModel.photo != null) {
            Image(
                bitmap = viewModel.photo!!.asImageBitmap(),
                contentDescription = "Foto do amigo",
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape)
            )
        } else {
            Text(text = "Nenhuma foto tirada ainda")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { cameraLauncher.launch(null) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tirar Foto do Amigo")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Localização
        Button(
            onClick = {
                viewModel.setLoadingState(true)
                LocationService.getCurrentLocation(
                    context = context,
                    onSuccess = { lat, lon ->
                        viewModel.setLocation(lat, lon)
                    },
                    onError = { error ->
                        viewModel.setError(error)
                    }
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Obter Localização Atual")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (viewModel.isLoading) {
            CircularProgressIndicator()
        }

        viewModel.errorMessage?.let {
            Text(text = "Erro: $it", color = MaterialTheme.colorScheme.error)
        }

        viewModel.latitude?.let { lat ->
            viewModel.longitude?.let { lon ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Lat: $lat")
                Text(text = "Lon: $lon")
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { openGoogleMaps(context, lat, lon) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Abrir no Google Maps")
                }
            }
        }
    }
}

fun openGoogleMaps(context: Context, lat: Double, lon: Double) {
    val uri = "geo:$lat,$lon?q=$lat,$lon(Localização)".toUri()
    val intent = Intent(Intent.ACTION_VIEW, uri)
    intent.setPackage("com.google.android.apps.maps")
    context.startActivity(intent)
}

fun String.toUri(): Uri = Uri.parse(this)