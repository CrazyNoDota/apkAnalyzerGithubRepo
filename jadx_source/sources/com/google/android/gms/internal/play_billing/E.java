package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2870c;

    public E(Object obj, Object obj2, Object obj3) {
        this.f2868a = obj;
        this.f2869b = obj2;
        this.f2870c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f2868a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj) + "=" + String.valueOf(this.f2869b) + " and " + String.valueOf(obj) + "=" + String.valueOf(this.f2870c));
    }
}
