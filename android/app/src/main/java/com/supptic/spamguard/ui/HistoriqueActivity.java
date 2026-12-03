package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.supptic.spamguard.R;
import com.supptic.spamguard.data.HistoriqueStore;
import com.supptic.spamguard.model.EntreeHistorique;

import java.util.List;

public class HistoriqueActivity extends AppCompatActivity {

    private RecyclerView liste;
    private TextView vide;
    private HistoriqueStore store;
    private HistoriqueAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        liste = findViewById(R.id.listeHistorique);
        vide = findViewById(R.id.texteVide);
        MaterialButton boutonVider = findViewById(R.id.boutonVider);

        store = new HistoriqueStore(this);
        liste.setLayoutManager(new LinearLayoutManager(this));

        boutonVider.setOnClickListener(v -> {
            store.vider();
            chargerHistorique(); // On recharge la liste pour voir le vide
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // On charge l'historique à chaque fois que l'écran devient visible
        chargerHistorique();
    }

    private void chargerHistorique() {
        List<EntreeHistorique> items = store.lister();
        if (adapter == null) {
            adapter = new HistoriqueAdapter(items);
            liste.setAdapter(adapter);
        } else {
            adapter.notifyDataSetChanged();
        }
        vide.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
    }
}