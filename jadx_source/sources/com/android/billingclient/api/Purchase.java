package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Purchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f2815c;

    public Purchase(String str, String str2) {
        this.f2813a = str;
        this.f2814b = str2;
        this.f2815c = new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f2813a, purchase.f2813a) && TextUtils.equals(this.f2814b, purchase.f2814b);
    }

    public final int hashCode() {
        return this.f2813a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f2813a));
    }
}
