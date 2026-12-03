package com.supptic.spamguard.network;

import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface SpamGuardApi {
    @GET("api/sante")
    Call<SanteReponse> sante();

    @GET("api/modele")
    Call<MetriquesModele> modele();

    @POST("api/analyser")
    Call<ReponseAnalyse> analyser(@Body RequeteAnalyse requete);
}