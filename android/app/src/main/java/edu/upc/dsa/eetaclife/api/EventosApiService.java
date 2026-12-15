package edu.upc.dsa.eetaclife.api;

import java.util.List;

import edu.upc.dsa.eetaclife.models.Evento;
import edu.upc.dsa.eetaclife.models.InscripcionEvento;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Body;

public interface EventosApiService {

    @GET("api/eventos")
    Call<List<Evento>> getEventos();

    @POST("api/eventos/{id}/inscripciones")
    Call<Void> inscribirUsuario(
            @Path("id") int idEvento,
            @Body InscripcionEvento inscripcion);
}