package com.example.kotimjobconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.example.kotimjobconnect.R;
import com.google.android.material.textfield.TextInputEditText;

public class AddJobActivity extends AppCompatActivity {

    private TextInputEditText etJobTitle, etJobDescription, etJobCategory, etJobSalary;
    private Button btnSaveJob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_job);

        // Inisialisasi semua view dari layout
        etJobTitle = findViewById(R.id.etJobTitle);
        etJobDescription = findViewById(R.id.etJobDescription);
        etJobCategory = findViewById(R.id.etJobCategory);
        etJobSalary = findViewById(R.id.etJobSalary);
        btnSaveJob = findViewById(R.id.btnSaveJob);

        // Listener untuk tombol simpan
        btnSaveJob.setOnClickListener(v -> {
            // Ambil semua data dari form
            String title = etJobTitle.getText().toString().trim();
            String description = etJobDescription.getText().toString().trim();
            String category = etJobCategory.getText().toString().trim();
            String salaryStr = etJobSalary.getText().toString().trim();

            // Validasi sederhana
            if (title.isEmpty() || description.isEmpty() || category.isEmpty() || salaryStr.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Nanti di sini kita akan menyimpan data ke Firebase

            // Tampilkan pesan sukses dan tutup halaman
            Toast.makeText(this, "Pekerjaan berhasil disimpan!", Toast.LENGTH_LONG).show();
            finish(); // Menutup halaman AddJobActivity dan kembali ke MainActivity
        });
    }
}

