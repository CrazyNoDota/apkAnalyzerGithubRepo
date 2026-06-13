package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1161h0 {

    /* JADX INFO: renamed from: d */
    public static final C1161h0 f3157d = new C1161h0();

    /* JADX INFO: renamed from: a */
    public final Runnable f3158a;

    /* JADX INFO: renamed from: b */
    public final Executor f3159b;

    /* JADX INFO: renamed from: c */
    public C1161h0 f3160c;

    public C1161h0() {
        this.f3158a = null;
        this.f3159b = null;
    }

    public C1161h0(Runnable runnable, Executor executor) {
        this.f3158a = runnable;
        this.f3159b = executor;
    }
}
