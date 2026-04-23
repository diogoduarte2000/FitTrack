package com.fittrack.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.model.CaloriasRegisto;
import com.fittrack.app.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class RefeicaoAdapter extends RecyclerView.Adapter<RefeicaoAdapter.ViewHolder> {

    private List<CaloriasRegisto> refeicoes = new ArrayList<>();
    private final OnDeleteListener onDeleteListener;

    public interface OnDeleteListener {
        void onDelete(CaloriasRegisto registo);
    }

    public RefeicaoAdapter(OnDeleteListener listener) {
        this.onDeleteListener = listener;
    }

    public void setRefeicoes(List<CaloriasRegisto> refeicoes) {
        this.refeicoes = refeicoes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_refeicao, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CaloriasRegisto registo = refeicoes.get(position);
        holder.nome.setText(registo.getNome());
        holder.hora.setText(DateUtils.formatarHora(registo.getData()));
        holder.calorias.setText(registo.getCalorias() + " kcal");

        holder.itemView.setOnLongClickListener(v -> {
            if (onDeleteListener != null) onDeleteListener.onDelete(registo);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return refeicoes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nome, hora, calorias;

        ViewHolder(View view) {
            super(view);
            nome = view.findViewById(R.id.itemRefeicaoNome);
            hora = view.findViewById(R.id.itemRefeicaoHora);
            calorias = view.findViewById(R.id.itemRefeicaoCalorias);
        }
    }
}
