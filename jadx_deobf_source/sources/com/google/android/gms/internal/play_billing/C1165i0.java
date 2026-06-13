package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1165i0 extends AbstractC1154f1 {

    /* JADX INFO: renamed from: g */
    public final AtomicReferenceFieldUpdater f3163g;

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceFieldUpdater f3164h;

    /* JADX INFO: renamed from: i */
    public final AtomicReferenceFieldUpdater f3165i;

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f3166j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f3167k;

    public C1165i0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(7);
        this.f3163g = atomicReferenceFieldUpdater;
        this.f3164h = atomicReferenceFieldUpdater2;
        this.f3165i = atomicReferenceFieldUpdater3;
        this.f3166j = atomicReferenceFieldUpdater4;
        this.f3167k = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: A */
    public final void mo2494A(C1189o0 c1189o0, Thread thread) {
        this.f3163g.lazySet(c1189o0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: G */
    public final boolean mo2496G(AbstractC1193p0 abstractC1193p0, C1161h0 c1161h0, C1161h0 c1161h02) {
        return AbstractC1154f1.m2483l(this.f3166j, abstractC1193p0, c1161h0, c1161h02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: K */
    public final boolean mo2498K(AbstractC1193p0 abstractC1193p0, Object obj, Object obj2) {
        return AbstractC1154f1.m2483l(this.f3167k, abstractC1193p0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: M */
    public final boolean mo2499M(AbstractC1193p0 abstractC1193p0, C1189o0 c1189o0, C1189o0 c1189o02) {
        return AbstractC1154f1.m2483l(this.f3165i, abstractC1193p0, c1189o0, c1189o02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: d */
    public final C1161h0 mo2500d(AbstractC1193p0 abstractC1193p0) {
        return (C1161h0) this.f3166j.getAndSet(abstractC1193p0, C1161h0.f3157d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: q */
    public final C1189o0 mo2502q(AbstractC1193p0 abstractC1193p0) {
        return (C1189o0) this.f3165i.getAndSet(abstractC1193p0, C1189o0.f3187c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: y */
    public final void mo2504y(C1189o0 c1189o0, C1189o0 c1189o02) {
        this.f3164h.lazySet(c1189o0, c1189o02);
    }
}
