package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1067E {

    /* JADX INFO: renamed from: a */
    public final Object f3006a;

    /* JADX INFO: renamed from: b */
    public final Object f3007b;

    /* JADX INFO: renamed from: c */
    public final Object f3008c;

    public C1067E(Object obj, Object obj2, Object obj3) {
        this.f3006a = obj;
        this.f3007b = obj2;
        this.f3008c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m2290a() {
        Object obj = this.f3006a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj) + "=" + String.valueOf(this.f3007b) + " and " + String.valueOf(obj) + "=" + String.valueOf(this.f3008c));
    }
}
