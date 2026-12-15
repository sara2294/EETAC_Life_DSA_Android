package edu.upc.dsa.eetaclife;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import edu.upc.dsa.eetaclife.api.AsistentesAPI;
import edu.upc.dsa.eetaclife.models.Asistente;
import java.util.ArrayList;
import java.util.List;

public class AsistentesAdapter extends RecyclerView.Adapter<AsistentesAdapter.ViewHolder> {

    public interface OnEliminarListener {
        void onEliminarClick(Asistente asistente, int position);
    }

    private List<Asistente> asistentes = new ArrayList<>();
    private final OnEliminarListener listener;

    public AsistentesAdapter(OnEliminarListener listener) {
        this.listener = listener;
    }

    public void setAsistentes(List<Asistente> nuevosAsistentes) {
        this.asistentes = nuevosAsistentes;
        notifyDataSetChanged();
    }

    public void eliminarPosicion(int position) {
        if (position >= 0 && position < asistentes.size()) {
            asistentes.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, asistentes.size());
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_asistente, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Asistente asistente = asistentes.get(position);
        holder.tvNombre.setText(asistente.getNombre());
        holder.tvApellidos.setText(asistente.getApellidos());

        if (asistente.getAvatarUrl() != null && !asistente.getAvatarUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(AsistentesAPI.IMAGE_URL + asistente.getAvatarUrl())
                    .placeholder(R.mipmap.ic_launcher_round)
                    .error(R.mipmap.ic_launcher_round)
                    .into(holder.ivAvatar);
        }

        holder.btnEliminar.setOnClickListener(v -> {
            int posActual = holder.getAdapterPosition();
            if (posActual != RecyclerView.NO_POSITION && listener != null) {
                listener.onEliminarClick(asistentes.get(posActual), posActual);
            }
        });
    }

    @Override
    public int getItemCount() {
        return asistentes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvNombre, tvApellidos;
        Button btnEliminar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.ivAvatarAsistente);
            tvNombre = itemView.findViewById(R.id.tvNombreAsistente);
            tvApellidos = itemView.findViewById(R.id.tvApellidosAsistente);
            btnEliminar = itemView.findViewById(R.id.btnEliminarAsistente);
        }
    }
}