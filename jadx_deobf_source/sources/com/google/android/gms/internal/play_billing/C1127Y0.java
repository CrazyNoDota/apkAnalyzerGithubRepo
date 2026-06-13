package com.google.android.gms.internal.play_billing;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1127Y0 {

    /* JADX INFO: renamed from: b */
    public static final C1127Y0 f3100b;

    /* JADX INFO: renamed from: c */
    public static final C1127Y0 f3101c;

    /* JADX INFO: renamed from: a */
    public final CancellationException f3102a;

    static {
        if (C1211t2.f3222i) {
            f3101c = null;
            f3100b = null;
        } else {
            f3101c = new C1127Y0(null);
            f3100b = new C1127Y0(null);
        }
    }

    public C1127Y0(CancellationException cancellationException) {
        this.f3102a = cancellationException;
    }
}
