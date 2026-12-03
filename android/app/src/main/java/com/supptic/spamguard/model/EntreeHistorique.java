package com.supptic.spamguard.model;

public class EntreeHistorique {
    public String texte;
    public String label;
    public double probabilite_spam;
    public long timestamp;

    public EntreeHistorique(String texte, String label, double probabilite_spam) {
        this.texte = texte;
        this.label = label;
        this.probabilite_spam = probabilite_spam;
        this.timestamp = System.currentTimeMillis();
    }
}