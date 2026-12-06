package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.appbar.MaterialToolbar;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

public class ModeleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        AnalyseViewModel vm = new ViewModelProvider(this).get(AnalyseViewModel.class);
        TextView tv = findViewById(R.id.tvInfos);

        vm.getInfos().observe(this, res -> {
            if (res.etat == Resultat.Etat.SUCCES && res.donnees != null) {
                InfosModele m = res.donnees;
                tv.setText("Algorithme : " + m.getAlgorithme() +
                        "\nExactitude : " + m.getExactitude() +
                        "\nPrécision : " + m.getPrecisionSpam() +
                        "\nRappel : " + m.getRappelSpam() +
                        "\nF1 : " + m.getF1Spam() +
                        "\nEntraînement : " + m.getNbEntrainement() + " SMS" +
                        "\nTest : " + m.getNbTest() + " SMS" +
                        "\nDate : " + m.getDateEntrainement());
            } else if (res.etat == Resultat.Etat.ERREUR) {
                tv.setText("Erreur : " + res.message);
            }
        });

        vm.chargerInfos();
    }
}
