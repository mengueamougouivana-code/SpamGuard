package com.supptic.spamguard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.Analyse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public  class HistoriqueAdapter extends RecyclerView.Adapter<HistoriqueAdapter.VH> {
    private List<Analyse> items = new ArrayList<>();
    private final SimpleDateFormat fmt = new SimpleDateFormat("dd/MM HH:mm", Locale.FRENCH);

    public void setItems(List<Analyse> items) {
        this.items = items != null ? items : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_analyse, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        Analyse a = items.get(pos);
        h.txtTexte.setText(a.getTexte());
        h.txtVerdict.setText((a.getReponse().isSpam() ? "⚠ Arnaque" : "✓ Fiable")
                + " — " + a.getReponse().getConfiance() + "% — " + fmt.format(new Date(a.getHorodatage())));
        h.txtVerdict.setTextColor(h.itemView.getContext().getColor(
                a.getReponse().isSpam() ? R.color.danger : R.color.safe));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtTexte, txtVerdict;
        VH(@NonNull View v) {
            super(v);
            txtTexte = v.findViewById(R.id.tvTexte);
            txtVerdict = v.findViewById(R.id.tvVerdict);
        }
    }
}
