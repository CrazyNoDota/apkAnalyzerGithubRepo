package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends AbstractC0241p0 implements Runnable, InterfaceC0229l0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Runnable f2878m;

    public F0(Runnable runnable) {
        runnable.getClass();
        this.f2878m = runnable;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0241p0
    public final String b() {
        return k.d0.b("task=[", this.f2878m.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f2878m.run();
        } catch (Throwable th) {
            d(th);
            throw th;
        }
    }
}
