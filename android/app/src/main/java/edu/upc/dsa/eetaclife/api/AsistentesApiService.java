package edu.upc.dsa.eetaclife.api;

import edu.upc.dsa.eetaclife.models.Asistente;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface AsistentesApiService {
    @GET("api/eventos/{id}/asistentes")
    Call<List<Asistente>> getAsistentes(@Path("id") int idEvento);

    @DELETE("api/eventos/{id}/asistentes/{idUser}")
    Call<Void> eliminarAsistente(@Path("id") int idEvento, @Path("idUser") int idUser);
}