ABSENSI GUNTORO ADI - PROJECT ANDROID

Proyek Android berisi aplikasi absensi WebView.
Profil: Guntoro Adi | Waiters | Masuk 08.00 | Pulang 18.00
Data absensi tersimpan lokal di perangkat.

BUILD APK DENGAN ANDROID STUDIO:
1. Install Android Studio di komputer.
2. Buka folder proyek ini.
3. Tunggu Gradle Sync selesai.
4. Pilih Build > Build Bundle(s) / APK(s) > Build APK(s).
5. APK debug: app/build/outputs/apk/debug/app-debug.apk

BUILD APK VIA GITHUB (tanpa Android Studio, menggunakan browser):
1. Buat akun GitHub dan repository baru.
2. Upload semua isi folder proyek ini ke repository (termasuk .github/workflows/build-apk.yml).
3. Buka tab Actions pada repository. Workflow 'Build Absensi APK' akan berjalan setelah push,
   atau pilih workflow lalu Run workflow.
4. Setelah selesai (status hijau), buka hasil workflow dan download artifact 'AbsensiGuntoro-APK'.
5. Extract ZIP artifact, lalu install app-debug.apk di Android. Android mungkin meminta izin
   instalasi aplikasi dari sumber yang tidak dikenal.

Catatan: APK debug bukan aplikasi Play Store. Data absensi tersimpan di browser WebView lokal,
sehingga menghapus data aplikasi dapat menghilangkan riwayat.
