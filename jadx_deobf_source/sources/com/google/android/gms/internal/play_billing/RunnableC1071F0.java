package com.google.android.gms.internal.play_billing;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.F0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1071F0 extends AbstractC1193p0 implements Runnable, InterfaceC1177l0 {

    /* JADX INFO: renamed from: m */
    public final Runnable f3016m;

    public RunnableC1071F0(Runnable runnable) {
        runnable.getClass();
        this.f3016m = runnable;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1193p0
    /* JADX INFO: renamed from: b */
    public final String mo2295b() {
        return AbstractC1664d0.m3552b("task=[", this.f3016m.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3016m.run();
        } catch (Throwable th) {
            m2546d(th);
            throw th;
        }
    }
}
