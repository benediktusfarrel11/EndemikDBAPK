package com.benediktus.endemikdb.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benediktus.endemikdb.R;
import com.benediktus.endemikdb.database.FavoriteEntity;
import com.benediktus.endemikdb.utils.DatabaseClient;
import com.bumptech.glide.Glide;

import java.util.List;

public class FavoriteAdapter
        extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {

    private final List<FavoriteEntity> dataList;

    public FavoriteAdapter(List<FavoriteEntity> dataList) {
        this.dataList = dataList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgFavorite;
        ImageView btnUnfavorite;
        TextView txtNamaFav, txtLatinFav;

        public ViewHolder(View itemView) {
            super(itemView);

            imgFavorite =
                    itemView.findViewById(R.id.imgFavorite);

            btnUnfavorite =
                    itemView.findViewById(R.id.btnUnfavorite);

            txtNamaFav =
                    itemView.findViewById(R.id.txtNamaFav);

            txtLatinFav =
                    itemView.findViewById(R.id.txtLatinFav);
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
                R.layout.item_favorite,
                parent,
                false
        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        FavoriteEntity item = dataList.get(position);

        holder.txtNamaFav.setText(item.nama);
        holder.txtLatinFav.setText(item.namaLatin);

        Glide.with(holder.itemView.getContext())
                .load(item.foto)
                .into(holder.imgFavorite);

        holder.btnUnfavorite.setOnClickListener(v -> {

            DatabaseClient
                    .getInstance(
                            holder.itemView.getContext()
                    )
                    .favoriteDao()
                    .deleteFavorite(item.id);

            dataList.remove(position);

            notifyItemRemoved(position);

            Toast.makeText(
                    holder.itemView.getContext(),
                    "Dihapus dari favorit",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }
}