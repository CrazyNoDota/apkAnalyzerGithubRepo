package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0217h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0217h0 f3016d = new C0217h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f3018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0217h0 f3019c;

    public C0217h0() {
        this.f3017a = null;
        this.f3018b = null;
    }

    public C0217h0(Runnable runnable, Executor executor) {
        this.f3017a = runnable;
        this.f3018b = executor;
    }
}
