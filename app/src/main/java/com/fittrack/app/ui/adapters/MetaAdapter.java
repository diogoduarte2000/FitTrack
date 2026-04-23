package com.fittrack.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.model.Meta;

import java.util.ArrayList;
import java.util.List;

public class MetaAdapter extends RecyclerView.Adapter<MetaAdapter.ViewHolder> {

    private List<Meta> metas = new ArrayList<>();
    private final OnDeleteListener onDeleteListener;

    public interface OnDeleteListener {
        void onDelete(Meta meta);
    }

    public MetaAdapter(OnDeleteListener listener) {
        this.onDeleteListener = listener;
    }

    public void setMetas(List<Meta> metas) {
        this.metas = metas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_meta, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Meta meta = metas.get(position);
        holder.tipo.setText(meta.getTipo().toUpperCase());
        holder.progresso.setText(String.format("%.0f%%", meta.getProgresso()));
        holder.progressBar.setProgress((int) meta.getProgresso());
        holder.atual.setText(String.format("%.0f", meta.getValorAtual()));
        holder.objetivo.setText(String.format("%.0f", meta.getValorObjetivo()));

        holder.itemView.setOnLongClickListener(v -> {
            if (onDeleteListener != null) onDeleteListener.onDelete(meta);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return metas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tipo, progresso, atual, objetivo;
        ProgressBar progressBar;

        ViewHolder(View view) {
            super(view);
            tipo = view.findViewById(R.id.itemMetaTipo);
            progresso = view.findViewById(R.id.itemMetaProgresso);
            progressBar = view.findViewById(R.id.itemMetaProgressBar);
            atual = view.findViewById(R.id.itemMetaAtual);
            objetivo = view.findViewById(R.id.itemMetaObjetivo);
        }
    }
}
