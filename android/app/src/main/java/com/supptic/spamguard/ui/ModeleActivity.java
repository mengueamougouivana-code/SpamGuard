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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        View contenu = findViewById(R.id.contenu);
        View progress = findViewById(R.id.progress);
        View layoutErreur = findViewById(R.id.layoutErreur);

        AnalyseViewModel viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);

        viewModel.getInfos().observe(this, resultat -> {
            if (resultat == null) return;
            if (progress != null) {
                progress.setVisibility(resultat.etat == Resultat.Etat.CHARGEMENT ? View.VISIBLE : View.GONE);
            }
            switch (resultat.etat) {
                case CHARGEMENT:
                    if (layoutErreur != null) layoutErreur.setVisibility(View.GONE);
                    break;
                case SUCCES:
                    if (contenu != null) contenu.setVisibility(View.VISIBLE);
                    if (resultat.donnees != null) {
                        afficher(resultat.donnees);
                    }
                    break;
                case ERREUR:
                    TextView tvErr = findViewById(R.id.tvErreur);
                    if (tvErr != null) {
                        tvErr.setText(resultat.message != null ? resultat.message : "Erreur de chargement");
                    }
                    if (layoutErreur != null) layoutErreur.setVisibility(View.VISIBLE);
                    break;
            }
        });

        View btnReessayer = findViewById(R.id.btnReessayer);
        if (btnReessayer != null) {
            btnReessayer.setOnClickListener(v -> viewModel.chargerInfos());
        }
        if (viewModel.getInfos().getValue() == null) {
            viewModel.chargerInfos();
        }
    }

    private void afficher(InfosModele m) {
        TextView tvAlg = findViewById(R.id.tvAlgorithm);
        if (tvAlg != null) tvAlg.setText(m.getAlgorithme());
        TextView tvDate = findViewById(R.id.tvDate);
        if (tvDate != null) tvDate.setText(getString(R.string.date_format, m.getDateEntrainement()));

        remplirTuile(R.id.tuileExactitude, R.string.metrique_exactitude, R.string.aide_exactitude, m.getExactitude());
        remplirTuile(R.id.tuilePrecision, R.string.metrique_precision, R.string.aide_precision, m.getPrecisionSpam());
        remplirTuile(R.id.tuileRappel, R.string.metrique_rappel, R.string.aide_rappel, m.getRappelSpam());
        remplirTuile(R.id.tuileF1, R.string.metrique_f1, R.string.aide_f1, m.getF1Spam());

        TextView tvNbEntr = findViewById(R.id.tvNbEntrainement);
        if (tvNbEntr != null) tvNbEntr.setText(getString(R.string.nb_entrainement_format, m.getNbEntrainement()));
        TextView tvNbTest = findViewById(R.id.tvNbTest);
        if (tvNbTest != null) tvNbTest.setText(getString(R.string.nb_test_format, m.getNbTest()));
    }

    private void remplirTuile(int idTuile, int libelle, int aide, double valeur) {
        View tuile = findViewById(idTuile);
        if (tuile != null) {
            TextView tvVal = tuile.findViewById(R.id.tvValeur);
            if (tvVal != null) tvVal.setText(String.format(Locale.FRANCE, "%.1f %%", valeur * 100));
            TextView tvLib = tuile.findViewById(R.id.tvLibelle);
            if (tvLib != null) tvLib.setText(libelle);
            TextView tvAide = tuile.findViewById(R.id.tvAide);
            if (tvAide != null) tvAide.setText(aide);
            LinearProgressIndicator bar = tuile.findViewById(R.id.barre);
            if (bar != null) bar.setProgressCompat((int) Math.round(valeur * 100), true);
        }
    }
}
