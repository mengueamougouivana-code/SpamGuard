package com.supptic.spamguard.ui;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

public class MainActivity extends AppCompatActivity {
    private AnalyseViewModel viewModel;
    private TextInputEditText etMessage;
    private LinearProgressIndicator progress;
    private MaterialCardView cardResultat;
    private TextView txtVerdict, txtConfiance, txtConseil;

    // Vues pour la pastille
    private View pastilleServeur;
    private View pointEtat;
    private TextView tvEtatServeur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.action_historique) {
                startActivity(new Intent(this, HistoriqueActivity.class));
                return true;
            } else if (id == R.id.action_modele) {
                startActivity(new Intent(this, ModeleActivity.class));
                return true;
            }
            return false;
        });

        etMessage = findViewById(R.id.etMessage);
        progress = findViewById(R.id.progress);
        cardResultat = findViewById(R.id.cardResultat);
        txtVerdict = findViewById(R.id.txtVerdict);
        txtConfiance = findViewById(R.id.txtConfiance);
        txtConseil = findViewById(R.id.txtConseil);

        // Initialisation de la pastille
        pastilleServeur = findViewById(R.id.pastilleServeur);
        pointEtat = findViewById(R.id.pointEtat);
        tvEtatServeur = findViewById(R.id.tvEtatServeur);

        viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);

        // Observation de l'état du serveur
        viewModel.getEtatServeur().observe(this, resultat -> {
            if (resultat.etat == Resultat.Etat.CHARGEMENT) {
                tvEtatServeur.setText("Vérification...");
                pointEtat.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
            } else if (resultat.etat == Resultat.Etat.SUCCES && resultat.donnees != null) {
                tvEtatServeur.setText("Serveur en ligne");
                pointEtat.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
            } else {
                tvEtatServeur.setText("Serveur hors ligne");
                pointEtat.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
            }
        });

        // Clic sur la pastille pour revérifier
        pastilleServeur.setOnClickListener(v -> viewModel.verifierServeur());

        findViewById(R.id.btnAnalyser).setOnClickListener(v -> {
            String texte = etMessage.getText() != null ? etMessage.getText().toString().trim() : "";
            if (texte.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir un message à analyser", Toast.LENGTH_SHORT).show();
                return;
            }
            viewModel.analyser(texte);
        });

        findViewById(R.id.btnColler).setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null && clipboard.hasPrimaryClip() && clipboard.getPrimaryClip().getItemCount() > 0) {
                etMessage.setText(clipboard.getPrimaryClip().getItemAt(0).getText());
            } else {
                Toast.makeText(this, "Presse-papiers vide", Toast.LENGTH_SHORT).show();
            }
        });

        ((Chip) findViewById(R.id.chipArnaque)).setOnClickListener(v -> etMessage.setText(R.string.texte_exemple_arnaque));
        ((Chip) findViewById(R.id.chipNormal)).setOnClickListener(v -> etMessage.setText(R.string.texte_exemple_normal));

        viewModel.getAnalyse().observe(this, this::afficherResultat);

        // Vérification initiale
        viewModel.verifierServeur();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Vérification à chaque retour sur l'écran
        viewModel.verifierServeur();
    }

    private void afficherResultat(Resultat<ReponseAnalyse> resultat) {
        if (resultat == null) return;

        if (resultat.etat == Resultat.Etat.CHARGEMENT) {
            progress.setVisibility(View.VISIBLE);
            cardResultat.setVisibility(View.GONE);
        } else if (resultat.etat == Resultat.Etat.SUCCES && resultat.donnees != null) {
            progress.setVisibility(View.GONE);
            cardResultat.setVisibility(View.VISIBLE);
            ReponseAnalyse r = resultat.donnees;

            txtVerdict.setText(r.isSpam() ? R.string.verdict_spam : R.string.verdict_fiable);
            txtConfiance.setText(getString(R.string.confiance_format, r.getConfiance()));
            txtConseil.setText(r.isSpam() ? R.string.conseil_spam : R.string.conseil_fiable);

            int bgColor = r.isSpam() ? R.color.danger_container : R.color.safe_container;
            int textColor = r.isSpam() ? R.color.danger : R.color.safe;
            cardResultat.setCardBackgroundColor(getColor(bgColor));
            txtVerdict.setTextColor(getColor(textColor));
            txtConseil.setTextColor(getColor(textColor));
            txtConfiance.setTextColor(getColor(textColor));
        } else if (resultat.etat == Resultat.Etat.ERREUR) {
            progress.setVisibility(View.GONE);
            cardResultat.setVisibility(View.VISIBLE);
            cardResultat.setCardBackgroundColor(Color.parseColor("#FEE2E2"));
            txtVerdict.setText("Erreur");
            txtConfiance.setText("");
            txtConseil.setText(resultat.message != null ? resultat.message : "Une erreur est survenue");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_historique) {
            startActivity(new Intent(this, HistoriqueActivity.class));
            return true;
        } else if (id == R.id.action_modele) {
            startActivity(new Intent(this, ModeleActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}