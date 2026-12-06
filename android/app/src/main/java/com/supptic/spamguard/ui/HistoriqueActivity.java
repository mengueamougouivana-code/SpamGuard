package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.supptic.spamguard.R;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;
import com.supptic.spamguard.model.EntreeHistorique;

import java.util.List;

public class HistoriqueActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        AnalyseViewModel vm = new ViewModelProvider(this).get(AnalyseViewModel.class);
        RecyclerView recycler = findViewById(R.id.recyclerHistorique);
        View layoutVide = findViewById(R.id.layoutVide);
        MaterialButton btnVider = findViewById(R.id.btnVider);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        AnalyseAdapter adapter = new AnalyseAdapter();
        recycler.setAdapter(adapter);

        vm.getHistorique().observe(this, items -> {
            adapter.setItems(items);
            if (items == null || items.isEmpty()) {
                layoutVide.setVisibility(View.VISIBLE);
                recycler.setVisibility(View.GONE);
                btnVider.setVisibility(View.GONE);
            } else {
                layoutVide.setVisibility(View.GONE);
                recycler.setVisibility(View.VISIBLE);
                btnVider.setVisibility(View.VISIBLE);
            }
        });

        btnVider.setOnClickListener(v -> vm.viderHistorique());
    }
}
