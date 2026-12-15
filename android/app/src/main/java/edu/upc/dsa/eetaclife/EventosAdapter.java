package edu.upc.dsa.eetaclife;

import java.util.ArrayList;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;

import com.bumptech.glide.Glide;

import edu.upc.dsa.eetaclife.api.EventosAPI;
import edu.upc.dsa.eetaclife.models.Evento;

public class EventosAdapter
        extends RecyclerView.Adapter<EventosAdapter.ViewHolder> {

    private List<Evento> values;
    private OnInscripcionListener listener;

    public interface OnInscripcionListener {
        void onInscribir(Evento evento);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public TextView txtHeader;
        public TextView txtFooter;
        public TextView txtFechaInicio;
        public TextView txtFechaFin;
        public ImageView icon;
        public Button btnInscribir;

        public ViewHolder(View v) {

            super(v);

            txtHeader = v.findViewById(R.id.firstLine);
            txtFooter = v.findViewById(R.id.secondLine);
            txtFechaInicio = v.findViewById(R.id.txtFechaInicio);
            txtFechaFin = v.findViewById(R.id.txtFechaFin);
            icon = v.findViewById(R.id.icon);
            btnInscribir = v.findViewById(R.id.btnInscribir);
        }
    }

    public EventosAdapter(OnInscripcionListener listener) {

        this.values = new ArrayList<>();
        this.listener = listener;
    }

    public void setData(List<Evento> myDataset) {

        values = myDataset;
        notifyDataSetChanged();
    }

    @Override
    public EventosAdapter.ViewHolder onCreateViewHolder(
            ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(
                parent.getContext());

        View v = inflater.inflate(
                R.layout.row_evento, parent, false);

        ViewHolder vh = new ViewHolder(v);

        return vh;
    }

    @Override
    public void onBindViewHolder(
            final ViewHolder holder, final int position) {

        Evento evento = values.get(position);

        holder.txtHeader.setText(evento.getNombre());

        holder.txtFooter.setText(evento.getDescripcion());

        holder.txtFechaInicio.setText(
                "Data d'inici: " + evento.getFechaInicio());

        holder.txtFechaFin.setText(
                "Data de finalització: " + evento.getFechaFin());

        Glide.with(holder.icon.getContext())
                .load(EventosAPI.IMAGE_URL + evento.getImagenUrl())
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .into(holder.icon);

        holder.btnInscribir.setOnClickListener(
                new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {

                        listener.onInscribir(evento);
                    }
                });
    }

    @Override
    public int getItemCount() {

        return values.size();
    }
}