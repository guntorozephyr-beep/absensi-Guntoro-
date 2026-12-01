package com.guntoro.absensi;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    SharedPreferences pref;
    TextView status;

    String waktu() {
        return new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
    }

    String tanggal() {
        return new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        pref = getSharedPreferences("absensi", MODE_PRIVATE);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 60, 40, 40);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(240,245,240));

        TextView judul = new TextView(this);
        judul.setText("ABSENSI KARYAWAN");
        judul.setTextSize(24);
        judul.setTextColor(Color.rgb(20,100,50));
        judul.setGravity(Gravity.CENTER);
        layout.addView(judul);

        TextView nama = new TextView(this);
        nama.setText("Guntoro Adi\\nWaiters");
        nama.setTextSize(22);
        nama.setGravity(Gravity.CENTER);
        nama.setPadding(0,40,0,20);
        layout.addView(nama);

        TextView jam = new TextView(this);
        jam.setText("Jam kerja\\n08.00 - 18.00");
        jam.setTextSize(18);
        jam.setGravity(Gravity.CENTER);
        layout.addView(jam);

        status = new TextView(this);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0,30,0,30);
        layout.addView(status);

        Button masuk = new Button(this);
        masuk.setText("ABSEN MASUK");
        layout.addView(masuk);

        Button pulang = new Button(this);
        pulang.setText("ABSEN PULANG");
        layout.addView(pulang);

        Button riwayat = new Button(this);
        riwayat.setText("RIWAYAT ABSENSI");
        layout.addView(riwayat);

        masuk.setOnClickListener(v -> {
            if (!pref.getString("tanggal", "").equals(tanggal())) {
                pref.edit().clear().apply();
            }
            pref.edit().putString("tanggal", tanggal())
                .putString("masuk", waktu()).apply();
            tampil();
        });

        pulang.setOnClickListener(v -> {
            if (pref.getString("masuk", "").isEmpty()) {
                Toast.makeText(this, "Absen masuk dahulu", Toast.LENGTH_SHORT).show();
            } else {
                pref.edit().putString("pulang", waktu()).apply();
                tampil();
            }
        });

        riwayat.setOnClickListener(v -> {
            String data = "Tanggal: " + pref.getString("tanggal", "-")
                + "\\nMasuk: " + pref.getString("masuk", "-")
                + "\\nPulang: " + pref.getString("pulang", "-");
            new AlertDialog.Builder(this)
                .setTitle("Riwayat Absensi")
                .setMessage(data)
                .setPositiveButton("Tutup", null)
                .show();
        });

        setContentView(layout);
        tampil();
    }

    void tampil() {
        status.setText("Tanggal: " + pref.getString("tanggal", tanggal())
            + "\\nMasuk: " + pref.getString("masuk", "Belum absen")
            + "\\nPulang: " + pref.getString("pulang", "Belum absen"));
    }
  }
  
