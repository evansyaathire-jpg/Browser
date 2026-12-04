# Simple Browser (Android native)

Browser sederhana: Kotlin + Jetpack Compose + WebView.

Fitur: address bar (URL atau pencarian DuckDuckGo), back/forward/reload/stop/home, progress bar, tombol back sistem mundur di riwayat.

## Build lewat GitHub
1. Buat repo baru di GitHub, lalu upload semua isi folder ini (termasuk folder `.github`).
2. Buka tab **Actions** -> workflow **Build Debug APK** (jalan otomatis saat push, atau klik *Run workflow*).
3. Setelah selesai, unduh APK dari bagian **Artifacts** (`SimpleBrowser-debug-apk`).

## Build lokal
Buka di Android Studio, atau jalankan `gradle assembleDebug` (Gradle 8.9, JDK 17).
