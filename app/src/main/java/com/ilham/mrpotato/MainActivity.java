package com.ilham.mrpotato;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Deklarasi ImageView bagian tubuh yang dapat disembunyikan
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

    // Deklarasi CheckBox untuk setiap bagian tubuh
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

    private Toast toastAktif;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inisialisasiView();
        pasangListenerCheckBox();
    }

    // Mengambil referensi seluruh ImageView dan CheckBox setelah setContentView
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
    }

    // Memasang listener pada seluruh CheckBox menggunakan satu method pembantu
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

    // Menghubungkan satu CheckBox dengan ImageView pasangannya
    private void aturBagianTubuh(CheckBox checkBox, ImageView imageView, String namaBagian) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                imageView.setVisibility(View.VISIBLE);
                tampilkanToast(namaBagian + " " + getString(R.string.status_ditampilkan));
            } else {
                imageView.setVisibility(View.INVISIBLE);
                tampilkanToast(namaBagian + " " + getString(R.string.status_disembunyikan));
            }
        });
    }

    // Menampilkan Toast singkat dan membatalkan Toast sebelumnya agar tidak menumpuk
    private void tampilkanToast(String pesan) {
        if (toastAktif != null) {
            toastAktif.cancel();
        }
        toastAktif = Toast.makeText(MainActivity.this, pesan, Toast.LENGTH_SHORT);
        toastAktif.show();
    }
}