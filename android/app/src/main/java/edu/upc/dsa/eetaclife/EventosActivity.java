package edu.upc.dsa.eetaclife;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import edu.upc.dsa.eetaclife.api.EventosAPI;
import edu.upc.dsa.eetaclife.api.EventosApiService;
import edu.upc.dsa.eetaclife.api.StudentProfileSource;
import edu.upc.dsa.eetaclife.models.Evento;
import edu.upc.dsa.eetaclife.models.InscripcionEvento;
import edu.upc.dsa.eetaclife.models.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EventosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EventosAdapter adapter;
    private RecyclerView.LayoutManager layoutManager;

    private int idUser;
    private Call<User> profileCall;

    private final String TAG =
            EventosActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_eventos);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        recyclerView = findViewById(R.id.my_recycler_view);

        recyclerView.setHasFixedSize(true);

        layoutManager = new LinearLayoutManager(this);

        recyclerView.setLayoutManager(layoutManager);

        adapter = new EventosAdapter(
                new EventosAdapter.OnInscripcionListener() {

                    @Override
                    public void onInscribir(Evento evento) {

                        inscribirUsuario(evento);
                    }
                });

        recyclerView.setAdapter(adapter);

        cargarPerfil();

        doApiCall();
    }

    private void cargarPerfil() {

        profileCall = StudentProfileSource.load(
                this, new StudentProfileSource.Listener() {

                    @Override
                    public void onLoaded(User user) {

                        try {

                            idUser = Integer.parseInt(
                                    user.getIdUser());

                        } catch (NumberFormatException e) {

                            mostrarMensaje(
                                    "Identificador d'usuari no valid");
                        }
                    }

                    @Override
                    public void onError(String message) {

                        mostrarMensaje(message);
                    }
                });
    }

    private void doApiCall() {

        EventosApiService service = EventosAPI.getEventos();

        Call<List<Evento>> call = service.getEventos();

        call.enqueue(new Callback<List<Evento>>() {

            @Override
            public void onResponse(
                    Call<List<Evento>> call,
                    Response<List<Evento>> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    adapter.setData(response.body());

                } else {

                    mostrarMensaje(
                            "Error HTTP: " + response.code());
                }
            }

            @Override
            public void onFailure(
                    Call<List<Evento>> call, Throwable t) {

                Log.d(TAG, t.toString());

                mostrarMensaje("Error de connexió");
            }
        });
    }

    private void inscribirUsuario(Evento evento) {

        if (idUser <= 0) {

            mostrarMensaje(
                    "No s'ha pogut obtenir l'usuari");

            return;
        }

        InscripcionEvento inscripcion =
                new InscripcionEvento(idUser);

        Call<Void> call = EventosAPI.getEventos()
                .inscribirUsuario(
                        evento.getIdEvento(), inscripcion);

        call.enqueue(new Callback<Void>() {

            @Override
            public void onResponse(
                    Call<Void> call,
                    Response<Void> response) {

                if (response.code() == 201) {

                    mostrarMensaje(
                            "Inscripció realitzada correctament");

                    Log.d(TAG, "Inscripció correcta: "
                            + evento.getNombre());

                } else if (response.code() == 409) {

                    mostrarMensaje(
                            "Ja estàs inscrit a l'esdeveniment");

                } else {

                    mostrarMensaje(
                            "Error HTTP: " + response.code());
                }
            }

            @Override
            public void onFailure(
                    Call<Void> call, Throwable t) {

                Log.d(TAG, t.toString());

                mostrarMensaje("Error de connexió");
            }
        });
    }

    private void mostrarMensaje(String mensaje) {

        Toast.makeText(this, mensaje,
                Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {

        if (profileCall != null) {
            profileCall.cancel();
        }

        super.onDestroy();
    }
}