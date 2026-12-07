package com.supptic.spamguard.ui;

import android.os.Bundle;
<<<<<<< HEAD
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

import java.util.Locale;
=======
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.appbar.MaterialToolbar;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;
>>>>>>> cd7d7704991009a218ab2c413a88fdbe8fe3e3cf

public class ModeleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
<<<<<<< HEAD
        toolbar.setNavigationOnClickListener(v -> finish());

        View contenu = findViewById(R.id.contenu);
        View progress = findViewById(R.id.progress);
        View layoutErreur = findViewById(R.id.layoutErreur);

        AnalyseViewModel viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);

        viewModel.getInfos().observe(this, resultat -> {
            progress.setVisibility(resultat.etat == com.supptic.spamguard.data.Resultat.Etat.CHARGEMENT ? View.VISIBLE : View.GONE);
            switch (resultat.etat) {
                case CHARGEMENT:
                    layoutErreur.setVisibility(View.GONE);
                    break;
                case SUCCES:
                    contenu.setVisibility(View.VISIBLE);
                    afficher(resultat.donnees);
                    break;
                case ERREUR:
                    ((TextView) findViewById(R.id.tvErreur)).setText(resultat.message);
                    layoutErreur.setVisibility(View.VISIBLE);
                    break;
            }
        });

        findViewById(R.id.btnReessayer).setOnClickListener(v -> viewModel.chargerInfos());
        if (viewModel.getInfos().getValue() == null) viewModel.chargerInfos();
    }

    private void afficher(InfosModele m) {
        ((TextView) findViewById(R.id.tvAlgorithm)).setText(m.getAlgorithme());
        ((TextView) findViewById(R.id.tvDate)).setText(getString(R.string.date_format, m.getDateEntrainement()));

        remplirTuile(R.id.tuileExactitude, R.string.metrique_exactitude, R.string.aide_exactitude, m.getExactitude());
        remplirTuile(R.id.tuilePrecision, R.string.metrique_precision, R.string.aide_precision, m.getPrecisionSpam());
        remplirTuile(R.id.tuileRappel, R.string.metrique_rappel, R.string.aide_rappel, m.getRappelSpam());
        remplirTuile(R.id.tuileF1, R.string.metrique_f1, R.string.aide_f1, m.getF1Spam());

        ((TextView) findViewById(R.id.tvNbEntrainement)).setText(getString(R.string.nb_entrainement_format, m.getNbEntrainement()));
        ((TextView) findViewById(R.id.tvNbTest)).setText(getString(R.string.nb_test_format, m.getNbTest()));
    }

    private void remplirTuile(int idTuile, int libelle, int aide, double valeur) {
        View tuile = findViewById(idTuile);
        ((TextView) tuile.findViewById(R.id.tvValeur)).setText(String.format(Locale.FRANCE, "%.1f %%", valeur * 100));
        ((TextView) tuile.findViewById(R.id.tvLibelle)).setText(libelle);
        ((TextView) tuile.findViewById(R.id.tvAide)).setText(aide);
        ((LinearProgressIndicator) tuile.findViewById(R.id.barre)).setProgressCompat((int) Math.round(valeur * 100), true);
=======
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
>>>>>>> cd7d7704991009a218ab2c413a88fdbe8fe3e3cf
    }
}
