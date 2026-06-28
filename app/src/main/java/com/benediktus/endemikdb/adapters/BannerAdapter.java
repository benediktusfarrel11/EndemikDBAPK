package com.benediktus.endemikdb.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benediktus.endemikdb.R;

public class BannerAdapter
        extends RecyclerView.Adapter<BannerAdapter.ViewHolder> {

    private final int[] bannerImages = {
            R.drawable.banner_fauna,
            R.drawable.banner_flora
    };

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgBanner;

        public ViewHolder(View itemView) {
            super(itemView);

            imgBanner =
                    itemView.findViewById(R.id.imgBanner);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(
                        parent.getContext()
                ).inflate(
                        R.layout.item_banner,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        holder.imgBanner.setImageResource(
                bannerImages[position]
        );
    }

    @Override
    public int getItemCount() {
        return bannerImages.length;
    }
}