package com.supptic.spamguard.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.supptic.spamguard.model.EntreeHistorique;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HistoriqueStore {
    private static final String PREFS = "spamguard_history";
    private static final String CLE = "entrees";
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public HistoriqueStore(Context ctx) {
        prefs = ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void ajouter(EntreeHistorique e) {
        List<EntreeHistorique> liste = lister();
        liste.add(0, e);
        if (liste.size() > 50) liste = liste.subList(0, 50);
        prefs.edit().putString(CLE, gson.toJson(liste)).apply();
    }

    public List<EntreeHistorique> lister() {
        String json = prefs.getString(CLE, "[]");
        Type t = new TypeToken<List<EntreeHistorique>>() {}.getType();
        List<EntreeHistorique> l = gson.fromJson(json, t);
        return l != null ? l : new ArrayList<>();
    }

    public void vider() {
        prefs.edit().remove(CLE).apply();
    }
}