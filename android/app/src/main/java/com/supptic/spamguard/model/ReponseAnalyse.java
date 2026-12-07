package com.supptic.spamguard.model;

import com.google.gson.annotations.SerializedName;

public class ReponseAnalyse {
    private boolean spam;
    private String label;
    @SerializedName("probabilite_spam")
    private double probabiliteSpam;

    public boolean isSpam() {
        return spam || "spam".equalsIgnoreCase(label) || "arnaque".equalsIgnoreCase(label);
    }

    public String getLabel() {
        return label;
    }

    public double getProbabiliteSpam() {
        return probabiliteSpam;
    }

    public int getConfiance() {
        double p = isSpam() ? probabiliteSpam : (1.0 - probabiliteSpam);
        return (int) Math.round(p * 100);
    }
}
