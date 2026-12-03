package com.supptic.spamguard.ui;
import com.supptic.spamguard.data.HistoriqueStore;
import com.supptic.spamguard.model.EntreeHistorique;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;
import com.supptic.spamguard.viewmodel.UiState;

public class MainActivity extends AppCompatActivity {

    private AnalyseViewModel viewModel;
    private TextInputEditText champTexte;
    private MaterialButton boutonAnalyser;
    private CircularProgressIndicator progress;
    private MaterialCardView carteResultat;
    private TextView texteVerdict, texteProbabilite, texteErreur;
    private HistoriqueStore historique;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        champTexte = findViewById(R.id.champTexte);
        boutonAnalyser = findViewById(R.id.boutonAnalyser);
        progress = findViewById(R.id.progress);
        carteResultat = findViewById(R.id.carteResultat);
        texteVerdict = findViewById(R.id.texteVerdict);
        texteProbabilite = findViewById(R.id.texteProbabilite);
        texteErreur = findViewById(R.id.texteErreur);
        // Configuration de la Toolbar pour afficher le menu
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);
        historique = new HistoriqueStore(this);

        boutonAnalyser.setOnClickListener(v -> {
            String texte = champTexte.getText() != null ? champTexte.getText().toString() : "";
            viewModel.analyser(texte);
        });

        viewModel.getEtat().observe(this, this::rendre);
    }

    private void rendre(UiState<ReponseAnalyse> etat) {
        progress.setVisibility(etat.status == UiState.Status.LOADING ? View.VISIBLE : View.GONE);
        carteResultat.setVisibility(View.GONE);
        texteErreur.setVisibility(View.GONE);

        if (etat.status == UiState.Status.SUCCESS && etat.data != null) {
            ReponseAnalyse r = etat.data;
            carteResultat.setVisibility(View.VISIBLE);
            texteVerdict.setText(r.spam ? "⚠ SPAM détecté" : "✓ Message normal");
            texteProbabilite.setText(String.format("Probabilité de spam : %.1f%%", r.probabilite_spam * 100));
            int couleur = r.spam ? Color.parseColor("#FFCDD2") : Color.parseColor("#C8E6C9");
            carteResultat.setCardBackgroundColor(couleur);
            historique.ajouter(new EntreeHistorique(
                    champTexte.getText() != null ? champTexte.getText().toString() : "",
                    r.label,
                    r.probabilite_spam));
        } else if (etat.status == UiState.Status.ERROR) {
            texteErreur.setVisibility(View.VISIBLE);
            texteErreur.setText(etat.message);
        }
    }
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_historique) {
            startActivity(new android.content.Intent(this, HistoriqueActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}