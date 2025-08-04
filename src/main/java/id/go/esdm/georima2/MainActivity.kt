package id.go.esdm.georima2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Panggil installSplashScreen() SEBELUM super.onCreate()
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Setelah splash screen selesai, langsung pindah ke FetchActivity.
        // Tidak perlu ada setContent atau UI apapun di sini.
        val intent = Intent(this, FetchActivity::class.java)
        startActivity(intent)

        // Tutup MainActivity agar pengguna tidak bisa kembali ke sini dengan tombol back.
        finish()
    }
}