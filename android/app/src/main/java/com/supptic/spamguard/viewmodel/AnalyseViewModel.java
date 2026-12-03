package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.SpamGuardRepository;
import com.supptic.spamguard.model.ReponseAnalyse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnalyseViewModel extends ViewModel {
    private final SpamGuardRepository repo = new SpamGuardRepository();
    private final MutableLiveData<UiState<ReponseAnalyse>> etat = new MutableLiveData<>();

    public LiveData<UiState<ReponseAnalyse>> getEtat() {
        return etat;
    }

    public void analyser(String texte) {
        etat.setValue(UiState.loading());
        repo.analyser(texte, new Callback<ReponseAnalyse>() {
            @Override
            public void onResponse(Call<ReponseAnalyse> call, Response<ReponseAnalyse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    etat.setValue(UiState.success(response.body()));
                } else {
                    etat.setValue(UiState.error("Erreur API : " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<ReponseAnalyse> call, Throwable t) {
                etat.setValue(UiState.error("Réseau : " + t.getMessage()));
            }
        });
    }
}