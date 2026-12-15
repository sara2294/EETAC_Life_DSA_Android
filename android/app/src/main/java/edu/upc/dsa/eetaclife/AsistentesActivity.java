package edu.upc.dsa.eetaclife;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import edu.upc.dsa.eetaclife.api.AsistentesAPI;
import edu.upc.dsa.eetaclife.models.Asistente;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AsistentesActivity extends AppCompatActivity {

    private static final int ID_EVENTO_PREFIJADO = 1;
    private AsistentesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asistentes);

        RecyclerView recyclerView = findViewById(R.id.recyclerViewAsistentes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AsistentesAdapter(this::confirmarYEliminarAsistente);
        recyclerView.setAdapter(adapter);

        cargarAsistentes();
    }

    private void cargarAsistentes() {
        AsistentesAPI.getService().getAsistentes(ID_EVENTO_PREFIJADO).enqueue(new Callback<List<Asistente>>() {
            @Override
            public void onResponse(Call<List<Asistente>> call, Response<List<Asistente>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setAsistentes(response.body());
                } else {
                    Toast.makeText(AsistentesActivity.this, "Error carregant assistents: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Asistente>> call, Throwable t) {
                Toast.makeText(AsistentesActivity.this, "Error de connexió amb el servidor local", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmarYEliminarAsistente(Asistente asistente, int position) {
        AsistentesAPI.getService().eliminarAsistente(ID_EVENTO_PREFIJADO, asistente.getIdUser()).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    adapter.eliminarPosicion(position);
                    Toast.makeText(AsistentesActivity.this, "Usuari donat de baixa correctament", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(AsistentesActivity.this, "No s'ha pogut eliminar: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(AsistentesActivity.this, "Error de connexió en eliminar", Toast.LENGTH_SHORT).show();
            }
        });
    }

}