package com.ilham.mrpotato;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MrPotato";

    private ImageView imgArms;
    private ImageView imgEars;
    private ImageView imgEyes;
    private ImageView imgEyebrows;
    private ImageView imgGlasses;
    private ImageView imgHat;
    private ImageView imgMouth;
    private ImageView imgMustache;
    private ImageView imgNose;
    private ImageView imgShoes;

    private CheckBox cbArms;
    private CheckBox cbEars;
    private CheckBox cbEyes;
    private CheckBox cbEyebrows;
    private CheckBox cbGlasses;
    private CheckBox cbHat;
    private CheckBox cbMouth;
    private CheckBox cbMustache;
    private CheckBox cbNose;
    private CheckBox cbShoes;

    private Button btnTampilkanSemua;
    private Button btnSembunyikanSemua;

    private Toast toastAktif;
    private boolean sedangUbahSemua = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "Lifecycle: onCreate dipanggil");

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inisialisasiView();
        pasangListenerCheckBox();
        pasangListenerTombolBonus();
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "Lifecycle: onStart dipanggil");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "Lifecycle: onResume dipanggil");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "Lifecycle: onPause dipanggil");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "Lifecycle: onStop dipanggil");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Lifecycle: onDestroy dipanggil");
    }

    private void inisialisasiView() {
        imgArms = findViewById(R.id.imgArms);
        imgEars = findViewById(R.id.imgEars);
        imgEyes = findViewById(R.id.imgEyes);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgHat = findViewById(R.id.imgHat);
        imgMouth = findViewById(R.id.imgMouth);
        imgMustache = findViewById(R.id.imgMustache);
        imgNose = findViewById(R.id.imgNose);
        imgShoes = findViewById(R.id.imgShoes);

        cbArms = findViewById(R.id.cbArms);
        cbEars = findViewById(R.id.cbEars);
        cbEyes = findViewById(R.id.cbEyes);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbHat = findViewById(R.id.cbHat);
        cbMouth = findViewById(R.id.cbMouth);
        cbMustache = findViewById(R.id.cbMustache);
        cbNose = findViewById(R.id.cbNose);
        cbShoes = findViewById(R.id.cbShoes);

        btnTampilkanSemua = findViewById(R.id.btnTampilkanSemua);
        btnSembunyikanSemua = findViewById(R.id.btnSembunyikanSemua);
    }

    private void pasangListenerCheckBox() {
        aturBagianTubuh(cbArms, imgArms, getString(R.string.part_arms));
        aturBagianTubuh(cbEars, imgEars, getString(R.string.part_ears));
        aturBagianTubuh(cbEyes, imgEyes, getString(R.string.part_eyes));
        aturBagianTubuh(cbEyebrows, imgEyebrows, getString(R.string.part_eyebrows));
        aturBagianTubuh(cbGlasses, imgGlasses, getString(R.string.part_glasses));
        aturBagianTubuh(cbHat, imgHat, getString(R.string.part_hat));
        aturBagianTubuh(cbMouth, imgMouth, getString(R.string.part_mouth));
        aturBagianTubuh(cbMustache, imgMustache, getString(R.string.part_mustache));
        aturBagianTubuh(cbNose, imgNose, getString(R.string.part_nose));
        aturBagianTubuh(cbShoes, imgShoes, getString(R.string.part_shoes));
    }

    private void aturBagianTubuh(CheckBox checkBox, ImageView imageView, String namaBagian) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imageView.setVisibility(View.VISIBLE);
            } else {
                imageView.setVisibility(View.INVISIBLE);
            }

            if (!sedangUbahSemua) {
                String status = isChecked
                        ? getString(R.string.status_ditampilkan)
                        : getString(R.string.status_disembunyikan);
                String pesan = namaBagian + " " + status;
                tampilkanToast(pesan);
                Log.d(TAG, "CheckBox berubah: " + pesan);
            }
        });
    }

    private void pasangListenerTombolBonus() {
        btnTampilkanSemua.setOnClickListener(v -> aturSemuaBagian(true));
        btnSembunyikanSemua.setOnClickListener(v -> aturSemuaBagian(false));
    }

    private void aturSemuaBagian(boolean tampil) {
        sedangUbahSemua = true;

        cbArms.setChecked(tampil);
        cbEars.setChecked(tampil);
        cbEyes.setChecked(tampil);
        cbEyebrows.setChecked(tampil);
        cbGlasses.setChecked(tampil);
        cbHat.setChecked(tampil);
        cbMouth.setChecked(tampil);
        cbMustache.setChecked(tampil);
        cbNose.setChecked(tampil);
        cbShoes.setChecked(tampil);

        sedangUbahSemua = false;

        String pesan = tampil
                ? getString(R.string.toast_semua_tampil)
                : getString(R.string.toast_semua_sembunyi);
        tampilkanToast(pesan);
        Log.d(TAG, "Aksi tombol bonus: " + pesan);
    }

    private void tampilkanToast(String pesan) {
        if (toastAktif != null) {
            toastAktif.cancel();
        }
        toastAktif = Toast.makeText(MainActivity.this, pesan, Toast.LENGTH_SHORT);
        toastAktif.show();
    }
}