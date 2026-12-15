package edu.upc.dsa.eetaclife.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class EventosAPI {

    public static final String URL =
            "http://10.0.2.2:8080/dsaApp/";

    public static final String IMAGE_URL =
            "http://10.0.2.2:8080";

    private static Retrofit retrofit;
    private static EventosApiService eventos;

    public static Retrofit getRetrofit() {

        if (retrofit == null) {

            retrofit = new Retrofit.Builder()
                    .baseUrl(URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        return retrofit;
    }

    public static EventosApiService getEventos() {

        if (eventos == null) {

            eventos = getRetrofit()
                    .create(EventosApiService.class);
        }

        return eventos;
    }
}