package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1169j0 implements Runnable {

    /* JADX INFO: renamed from: f */
    public final AbstractC1193p0 f3170f;

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC1056A0 f3171g;

    public RunnableC1169j0(AbstractC1193p0 abstractC1193p0, InterfaceFutureC1056A0 interfaceFutureC1056A0) {
        this.f3170f = abstractC1193p0;
        this.f3171g = interfaceFutureC1056A0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3170f.f3195f != this) {
            return;
        }
        InterfaceFutureC1056A0 interfaceFutureC1056A0 = this.f3171g;
        if (AbstractC1193p0.f3193k.mo2498K(this.f3170f, this, AbstractC1193p0.m2541e(interfaceFutureC1056A0))) {
            AbstractC1193p0.m2543h(this.f3170f);
        }
    }
}
