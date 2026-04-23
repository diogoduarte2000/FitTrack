package com.fittrack.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.model.TreinoRegisto;
import com.fittrack.app.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class TreinoAdapter extends RecyclerView.Adapter<TreinoAdapter.ViewHolder> {

    private List<TreinoRegisto> treinos = new ArrayList<>();
    private final OnDeleteListener onDeleteListener;

    public interface OnDeleteListener {
        void onDelete(TreinoRegisto registo);
    }

    public TreinoAdapter(OnDeleteListener listener) {
        this.onDeleteListener = listener;
    }

    public void setTreinos(List<TreinoRegisto> treinos) {
        this.treinos = treinos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_treino, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TreinoRegisto registo = treinos.get(position);
        holder.nome.setText(registo.getNome());
        holder.tipo.setText(registo.getTipo().toUpperCase());
        holder.duracao.setText(registo.getDuracao() + " min");
        holder.calorias.setText(registo.getCalorias() + " kcal");
        holder.data.setText(DateUtils.formatarData(registo.getData()));

        holder.itemView.setOnLongClickListener(v -> {
            if (onDeleteListener != null) onDeleteListener.onDelete(registo);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return treinos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nome, tipo, duracao, calorias, data;

        ViewHolder(View view) {
            super(view);
            nome = view.findViewById(R.id.itemTreinoNome);
            tipo = view.findViewById(R.id.itemTreinoTipo);
            duracao = view.findViewById(R.id.itemTreinoDuracao);
            calorias = view.findViewById(R.id.itemTreinoCalorias);
            data = view.findViewById(R.id.itemTreinoData);
        }
    }
}
