package com.supptic.spamguard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.model.EntreeHistorique;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoriqueAdapter extends RecyclerView.Adapter<HistoriqueAdapter.VH> {
    private final List<EntreeHistorique> items;
    private final SimpleDateFormat fmt = new SimpleDateFormat("dd/MM HH:mm", Locale.FRENCH);

    public HistoriqueAdapter(List<EntreeHistorique> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historique, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        EntreeHistorique e = items.get(pos);
        h.texte.setText(e.texte);
        h.verdict.setText(("spam".equals(e.label) ? "⚠ SPAM" : "✓ ham")
                + " — " + String.format(Locale.FRENCH, "%.1f%%", e.probabilite_spam * 100)
                + " — " + fmt.format(new Date(e.timestamp)));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView texte, verdict;

        VH(@NonNull View v) {
            super(v);
            texte = v.findViewById(R.id.itemTexte);
            verdict = v.findViewById(R.id.itemVerdict);
        }
    }
}