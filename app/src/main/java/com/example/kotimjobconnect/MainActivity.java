
package com.example.kotimjobconnect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

// Menggunakan struktur paket yang kamu berikan (Adapter dan Models dengan huruf besar)
import com.example.kotimjobconnect.Adapter.JobAdapter;
import com.example.kotimjobconnect.Models.Job;
import com.example.kotimjobconnect.AddJobActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewJobs;
    private JobAdapter jobAdapter;
    private List<Job> jobList;
    private FloatingActionButton fabAddJob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi Views
        recyclerViewJobs = findViewById(R.id.recyclerViewJobs);
        fabAddJob = findViewById(R.id.fabAddJob);

        // Setup RecyclerView
        recyclerViewJobs.setLayoutManager(new LinearLayoutManager(this));
        jobList = new ArrayList<>();

        // Panggil method untuk mengisi data dummy
        loadDummyJobs();

        // Setup Adapter
        jobAdapter = new JobAdapter(this, jobList, job -> {
            // Aksi ketika item di-klik. Nanti akan membuka DetailActivity.
            Toast.makeText(this, "Membuka detail untuk: " + job.getTitle(), Toast.LENGTH_SHORT).show();
            // Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            // intent.putExtra("JOB_ID", job.getJobId());
            // startActivity(intent);
        });
        recyclerViewJobs.setAdapter(jobAdapter);

        // =================================================================
        // BAGIAN INI YANG DIPERBAIKI
        // =================================================================
        // Listener untuk FAB (Tombol Plus)
        fabAddJob.setOnClickListener(v -> {
            // Menghapus Toast dan langsung menjalankan Intent
            // untuk membuka AddJobActivity
            Intent intent = new Intent(MainActivity.this, AddJobActivity.class);
            startActivity(intent);
        });
    }

    private void loadDummyJobs() {
        // Ini adalah data bohongan untuk testing tampilan.
        // Nanti, data ini akan diambil dari API atau database.
        jobList.add(new Job("job1", "user1", "Ahmad", "Perbaikan Atap Bocor", "Memperbaiki genteng yang bocor di area dapur.", "Tukang Bangunan", "Jl. Pangeran Antasari", 250000, "borongan"));
        jobList.add(new Job("job2", "user2", "Siti", "Jasa Setrika Pakaian", "Jasa setrika 10kg pakaian, diantar jemput.", "Asisten Rumah Tangga", "Perumahan Wengga", 50000, "paket"));
        jobList.add(new Job("job3", "user3", "Joko", "Antar Jemput Anak Sekolah", "Rute dari Baamang ke SMAN 2 Sampit.", "Ojek", "Area Baamang", 20000, "hari"));
        jobList.add(new Job("job4", "user4", "Eka", "Bersihkan Kebun Belakang Rumah", "Membersihkan rumput liar dan sampah di kebun.", "Buruh Harian", "Mentawa Baru Ketapang", 150000, "hari"));
    }
}
