package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class PurchaseHistoryRecord {

    /* JADX INFO: renamed from: a */
    public final String f2952a;

    /* JADX INFO: renamed from: b */
    public final String f2953b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f2954c;

    public PurchaseHistoryRecord(String str, String str2) {
        this.f2952a = str;
        this.f2953b = str2;
        this.f2954c = new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryRecord)) {
            return false;
        }
        PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) obj;
        return TextUtils.equals(this.f2952a, purchaseHistoryRecord.f2952a) && TextUtils.equals(this.f2953b, purchaseHistoryRecord.f2953b);
    }

    public final int hashCode() {
        return this.f2952a.hashCode();
    }

    public final String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.f2952a));
    }
}
