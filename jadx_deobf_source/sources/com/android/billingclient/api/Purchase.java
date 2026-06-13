package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Purchase {

    /* JADX INFO: renamed from: a */
    public final String f2949a;

    /* JADX INFO: renamed from: b */
    public final String f2950b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f2951c;

    public Purchase(String str, String str2) {
        this.f2949a = str;
        this.f2950b = str2;
        this.f2951c = new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f2949a, purchase.f2949a) && TextUtils.equals(this.f2950b, purchase.f2950b);
    }

    public final int hashCode() {
        return this.f2949a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f2949a));
    }
}
