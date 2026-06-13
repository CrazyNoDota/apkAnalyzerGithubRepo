package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class PurchaseHistoryRecord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f2818c;

    public PurchaseHistoryRecord(String str, String str2) {
        this.f2816a = str;
        this.f2817b = str2;
        this.f2818c = new JSONObject(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryRecord)) {
            return false;
        }
        PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) obj;
        return TextUtils.equals(this.f2816a, purchaseHistoryRecord.f2816a) && TextUtils.equals(this.f2817b, purchaseHistoryRecord.f2817b);
    }

    public final int hashCode() {
        return this.f2816a.hashCode();
    }

    public final String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.f2816a));
    }
}
