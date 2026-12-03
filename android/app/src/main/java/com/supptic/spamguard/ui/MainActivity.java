package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.supptic.spamguard.R;
import com.supptic.spamguard.network.RetrofitClient;
import com.supptic.spamguard.network.SanteReponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "SpamGuard";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Test de la couche réseau : appel GET /api/sante
        RetrofitClient.getApi().sante().enqueue(new Callback<SanteReponse>() {
            @Override
            public void onResponse(Call<SanteReponse> call, Response<SanteReponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.i(TAG, "API OK, statut = " + response.body().statut);
                } else {
                    Log.e(TAG, "Erreur API : " + response.code());
                }
            }

            @Override
            public void onFailure(Call<SanteReponse> call, Throwable t) {
                Log.e(TAG, "Erreur réseau : " + t.getMessage(), t);
            }
        });
    }
}