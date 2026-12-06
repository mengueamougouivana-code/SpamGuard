package com.supptic.spamguard.data;

import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.network.RetrofitClient;
import com.supptic.spamguard.network.SanteReponse;
import com.supptic.spamguard.network.SpamGuardApi;

import retrofit2.Callback;

public class SpamGuardRepository {
    private final SpamGuardApi api = RetrofitClient.getSpamGuardApi();

    public void analyser(String texte, Callback<ReponseAnalyse> callback) {
        api.analyser(new RequeteAnalyse(texte)).enqueue(callback);
    }

    public void modele(Callback<MetriquesModele> callback) {
        api.modele().enqueue(callback);
    }

    public void sante(Callback<SanteReponse> callback) {
        api.sante().enqueue(callback);
    }
}