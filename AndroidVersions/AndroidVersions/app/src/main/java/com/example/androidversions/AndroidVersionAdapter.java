package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private  List<AndroidVersion> versionList;
    private  OnItemClickListener listener;
    public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {//لاستقبال القائمة والمستمع وتخزينهما
        this.versionList = versionList;
        this.listener = listener;
    }
    public interface OnItemClickListener { //ميثود نداء الى المين لاضهار توست (النص)
        void onItemClick(AndroidVersion item);
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {//لتُستدعى عندما يحتاج RecyclerView إلى إنشاء بطاقة جديدة
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
              return new VersionViewHolder(view);
    }

    @Override       //ميثود لربط البيانات وتنسيق الصف
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);
        holder.imgLogo.setImageResource(current.getImageResId());
        holder.tvCodeName.setText(current.getCodeName());
        holder.tvVersion.setText(current.getVersion());
        int bgColorRes = (position % 2 == 0) ? R.color.row_even : R.color.row_odd;
        int color = ContextCompat.getColor(holder.itemView.getContext(), bgColorRes);
        holder.cardVersion.setCardBackgroundColor(color);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(current);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }
    static class VersionViewHolder extends RecyclerView.ViewHolder {//ميثود لتخزين مراجع عناصر البطاقة
        CardView cardVersion;
        ImageView imgLogo;
        TextView tvCodeName;
        TextView tvVersion;
        VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardVersion = itemView.findViewById(R.id.cardVersion);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}
