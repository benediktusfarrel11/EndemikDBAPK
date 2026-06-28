package com.benediktus.endemikdb.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benediktus.endemikdb.R;
import com.benediktus.endemikdb.activities.DetailActivity;
import com.benediktus.endemikdb.database.EndemikEntity;
import com.benediktus.endemikdb.database.FavoriteEntity;
import com.benediktus.endemikdb.utils.DatabaseClient;
import com.bumptech.glide.Glide;

import java.util.List;

public class EndemikAdapter
        extends RecyclerView.Adapter<EndemikAdapter.ViewHolder> {

    private final List<EndemikEntity> dataList;

    public EndemikAdapter(List<EndemikEntity> dataList) {
        this.dataList = dataList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgSpecies;
        ImageView btnFavorite;
        TextView txtNama, txtLatin;

        public ViewHolder(View itemView) {
            super(itemView);

            imgSpecies = itemView.findViewById(R.id.imgSpecies);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            txtNama = itemView.findViewById(R.id.txtNama);
            txtLatin = itemView.findViewById(R.id.txtLatin);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_endemik,
                parent,
                false
        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        EndemikEntity item = dataList.get(position);

        holder.txtNama.setText(item.nama);
        holder.txtLatin.setText(item.namaLatin);

        Glide.with(holder.itemView.getContext())
                .load(item.foto)
                .into(holder.imgSpecies);

        // CHECK STATUS FAVORITE
        int isFavorite =
                DatabaseClient
                        .getInstance(holder.itemView.getContext())
                        .favoriteDao()
                        .checkFavorite(item.id);

        if (isFavorite > 0) {
            holder.btnFavorite.setImageResource(
                    R.drawable.ic_favorite_filled
            );
        } else {
            holder.btnFavorite.setImageResource(
                    R.drawable.ic_favorite_outline
            );
        }

        // TOGGLE FAVORITE
        holder.btnFavorite.setOnClickListener(v -> {

            int favoriteStatus =
                    DatabaseClient
                            .getInstance(holder.itemView.getContext())
                            .favoriteDao()
                            .checkFavorite(item.id);

            if (favoriteStatus > 0) {

                DatabaseClient
                        .getInstance(holder.itemView.getContext())
                        .favoriteDao()
                        .deleteFavorite(item.id);

                holder.btnFavorite.setImageResource(
                        R.drawable.ic_favorite_outline
                );

                Toast.makeText(
                        holder.itemView.getContext(),
                        "Dihapus dari favorit",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                FavoriteEntity favorite =
                        new FavoriteEntity();

                favorite.id = item.id;
                favorite.tipe = item.tipe;
                favorite.nama = item.nama;
                favorite.namaLatin = item.namaLatin;
                favorite.foto = item.foto;

                DatabaseClient
                        .getInstance(holder.itemView.getContext())
                        .favoriteDao()
                        .insertFavorite(favorite);

                holder.btnFavorite.setImageResource(
                        R.drawable.ic_favorite_filled
                );

                Toast.makeText(
                        holder.itemView.getContext(),
                        "Ditambahkan ke favorit",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // OPEN DETAIL
        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            holder.itemView.getContext(),
                            DetailActivity.class
                    );

            intent.putExtra("nama", item.nama);
            intent.putExtra("latin", item.namaLatin);
            intent.putExtra("asal", item.asal);
            intent.putExtra("sebaran", item.sebaran);
            intent.putExtra("status", item.status);
            intent.putExtra("deskripsi", item.deskripsi);
            intent.putExtra("foto", item.foto);

            holder.itemView
                    .getContext()
                    .startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }
}