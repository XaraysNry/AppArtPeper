package id.piusanggoro.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.piusanggoro.counterapp.ui.theme.CounterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CounterAppTheme {
                // 0. pemanggilan fungsi ArtGalleryApp()
                ArtGalleryApp()
            }
        }
    }
}

// 1. Data class untuk menyimpan informasi karya tulis
data class Artwork(
    val imageRes: Int,
    val title: String,
    val writer: String,
)

// 2. Fungsi utama untuk menampilkan galeri karya tulis
@Composable
fun ArtGalleryApp() {
    // a. Daftar karya tulis
    val artworks = listOf(
        // I. memanggil gambar dari drawable yaitu kata1 dan payung
        Artwork(R.drawable.kata1, "Kata Motivasi", "Ibma"),
        Artwork(R.drawable.payung, "Kata Bijak", "Lukman"),
    )

    // b. State untuk melacak indeks karya yang ditampilkan saat ini
    var currentIndex by remember { mutableIntStateOf(0) }
    // c. Mengambil karya seni berdasarkan indeks saat ini
    val currentArtwork = artworks[currentIndex]

    // d. Layout utama dengan padding dan alignment
    Column(
        modifier = Modifier
            .fillMaxSize()
            // I. Tambahkan padding
            .padding(20.dp),
        // II. menambahkan alignment dan arrangement
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // III. Bagian Gambar dengan Bingkai dan Bayangan
        Surface(
            modifier = Modifier
                .shadow(4.dp)
                .padding(4.dp),
            color = Color.White
        ) {
            Image(
                // IV. mengganti painterResource dengan painter dari currentArtwork
                painter = painterResource(id = currentArtwork.imageRes),
                contentDescription = currentArtwork.title,
                modifier = Modifier
                    // V. menambahkan padding dan size untuk gambar
                    .padding(16.dp)
                    .size(200.dp, 300.dp),
                // VI. menambahkan contentScale untuk mengatur skala gambar agar tampil semua
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // VII. Bagian Teks Judul dan Penulis
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE0E0E0))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = currentArtwork.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
            Text(
                text = currentArtwork.writer,
                fontSize = 16.sp,
                color = Color.Black
            )
        }
        // VIII. Spacer untuk memberi jarak antara teks dan tombol
        Spacer(modifier = Modifier.height(40.dp))

        // IX. Bagian Tombol Navigasi
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    if (currentIndex > 0) currentIndex--
                },
                modifier = Modifier.width(150.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F628E))
            ) {
                Text("Previous")
            }
            Button(
                onClick = {
                    if (currentIndex < artworks.size - 1) currentIndex++
                },
                modifier = Modifier.width(150.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F628E))
            ) {
                Text("Next")
            }
        }
    }
}
//3. Fungsi composable untuk menampilkan tampilan aplikasi
@Preview(showBackground = true)
@Composable
fun ArtGalleryAppPreview() {
    CounterAppTheme {
        ArtGalleryApp()
    }
}
