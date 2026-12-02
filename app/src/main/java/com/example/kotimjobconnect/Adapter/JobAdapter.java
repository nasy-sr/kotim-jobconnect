package com.example.kotimjobconnect.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kotimjobconnect.Models.Job;
import com.example.kotimjobconnect.R;
import com.google.android.material.chip.Chip;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {

    private Context context;
    private List<Job> jobList;
    private OnItemClickListener listener;

    // Interface untuk menangani klik pada item
    public interface OnItemClickListener {
        void onItemClick(Job job);
    }

    public JobAdapter(Context context, List<Job> jobList, OnItemClickListener listener) {
        this.context = context;
        this.jobList = jobList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Membuat view baru dari layout item_job.xml
        View view = LayoutInflater.from(context).inflate(R.layout.item_job, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        // Mengambil data job pada posisi tertentu
        Job currentJob = jobList.get(position);

        // Mengisi data ke dalam view holder
        holder.tvJobTitle.setText(currentJob.getTitle());
        holder.tvPosterName.setText("oleh " + currentJob.getPosterName());
        holder.chipCategory.setText(currentJob.getCategory());

        // Format mata uang Rupiah
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        String formattedSalary = formatRupiah.format(currentJob.getSalary());
        holder.tvSalary.setText(String.format("%s /%s", formattedSalary, currentJob.getSalaryType()));

        // TODO: Load gambar profil dengan library seperti Glide atau Picasso
        // holder.ivJobPoster.setImageResource(...);

        // Menambahkan listener klik
        holder.itemView.setOnClickListener(v -> listener.onItemClick(currentJob));
    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    // ViewHolder untuk menyimpan referensi ke view di setiap item
    public static class JobViewHolder extends RecyclerView.ViewHolder {
        ImageView ivJobPoster;
        TextView tvJobTitle, tvPosterName, tvSalary;
        Chip chipCategory;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);
            ivJobPoster = itemView.findViewById(R.id.ivJobPoster);
            tvJobTitle = itemView.findViewById(R.id.tvJobTitle);
            tvPosterName = itemView.findViewById(R.id.tvPosterName);
            tvSalary = itemView.findViewById(R.id.tvSalary);
            chipCategory = itemView.findViewById(R.id.chipCategory);
        }
    }
}
