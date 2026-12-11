package sa.edu.iau.cshj.lab05

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun HomeRoute() {
    val context = LocalContext.current

    fun open(action: String, address: String) {
        try {
            context.startActivity(Intent(action, Uri.parse(address)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "No app can open this", Toast.LENGTH_SHORT).show()
        }
    }

    HomeScreen(
        onWebsiteClick = { open(Intent.ACTION_VIEW, "https://www.iau.edu.sa") },
        onCallClick = { open(Intent.ACTION_DIAL, "tel:0138000000") }
    )
}

@Composable
fun HomeScreen(onWebsiteClick: () -> Unit, onCallClick: () -> Unit) {
    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("CSC 402 Courses", style = MaterialTheme.typography.headlineMedium)
            Button(onClick = onWebsiteClick) { Text("University website") }
            Button(onClick = onCallClick) { Text("Call the department") }
        }
    }
}
