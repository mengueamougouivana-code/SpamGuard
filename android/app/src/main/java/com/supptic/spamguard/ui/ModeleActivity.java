package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;
import java.util.Locale;

public class ModeleActivity extends AppCompatActivity {

    private LinearProgressIndicator progress;
    private TextView tvAlgorithme, tvExactitude, tvPrecision, tvRappel, tvF1, tvDonnees, tvDate, tvErreur;

public class ModeleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(v -> finish());
        }
        progress = findViewById(R.id.progressModele);
        tvAlgorithme = findViewById(R.id.tvAlgorithme);
        tvExactitude = findViewById(R.id.tvExactitude);
        tvPrecision = findViewById(R.id.tvPrecision);
        tvRappel = findViewById(R.id.tvRappel);
        tvF1 = findViewById(R.id.tvF1);
        tvDonnees = findViewById(R.id.tvDonnees);
        tvDate = findViewById(R.id.tvDate);
        tvErreur = findViewById(R.id.tvErreurModele);

        AnalyseViewModel viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);

        viewModel.getInfos().observe(this, res -> {
            if (res == null) return;

            if (res.etat == Resultat.Etat.CHARGEMENT) {
                if (progress != null) progress.setVisibility(View.VISIBLE);
                if (tvErreur != null) tvErreur.setVisibility(View.GONE);
            } else if (res.etat == Resultat.Etat.SUCCES && res.donnees != null) {
                if (progress != null) progress.setVisibility(View.GONE);
                if (tvErreur != null) tvErreur.setVisibility(View.GONE);

                InfosModele m = res.donnees;
                tvAlgorithme.setText(String.format("Algorithme : %s", m.getAlgorithme() != null ? m.getAlgorithme() : "Inconnu"));
                tvExactitude.setText(String.format(Locale.FRENCH, "Exactitude : %.1f %%", m.getExactitude() * 100));
                tvPrecision.setText(String.format(Locale.FRENCH, "Précision Spam : %.1f %%", m.getPrecisionSpam() * 100));
                tvRappel.setText(String.format(Locale.FRENCH, "Rappel Spam : %.1f %%", m.getRappelSpam() * 100));
                tvF1.setText(String.format(Locale.FRENCH, "Score F1 : %.1f %%", m.getF1Spam() * 100));
                tvDonnees.setText(String.format(Locale.FRENCH, "SMS : %d entraînement / %d test", m.getNbEntrainement(), m.getNbTest()));
                tvDate.setText(String.format("Date d'entraînement : %s", m.getDateEntrainement() != null ? m.getDateEntrainement() : "N/A"));
            } else if (res.etat == Resultat.Etat.ERREUR) {
                if (progress != null) progress.setVisibility(View.GONE);
                if (tvErreur != null) {
                    tvErreur.setVisibility(View.VISIBLE);
                    tvErreur.setText(res.message != null ? res.message : "Erreur lors du chargement des informations du modèle.");
                }
            }
        });

        viewModel.chargerInfos();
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
