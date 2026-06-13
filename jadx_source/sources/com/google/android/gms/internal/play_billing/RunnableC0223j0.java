package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0223j0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0241p0 f3029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A0 f3030g;

    public RunnableC0223j0(AbstractC0241p0 abstractC0241p0, A0 a02) {
        this.f3029f = abstractC0241p0;
        this.f3030g = a02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3029f.f3054f != this) {
            return;
        }
        A0 a02 = this.f3030g;
        if (AbstractC0241p0.f3052k.K(this.f3029f, this, AbstractC0241p0.e(a02))) {
            AbstractC0241p0.h(this.f3029f);
        }
    }
}
