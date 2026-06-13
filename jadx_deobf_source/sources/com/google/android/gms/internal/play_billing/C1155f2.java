package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1155f2 extends AbstractC1154f1 {

    /* JADX INFO: renamed from: g */
    public final AtomicReferenceFieldUpdater f3147g;

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceFieldUpdater f3148h;

    /* JADX INFO: renamed from: i */
    public final AtomicReferenceFieldUpdater f3149i;

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f3150j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f3151k;

    public C1155f2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(9);
        this.f3147g = atomicReferenceFieldUpdater;
        this.f3148h = atomicReferenceFieldUpdater2;
        this.f3149i = atomicReferenceFieldUpdater3;
        this.f3150j = atomicReferenceFieldUpdater4;
        this.f3151k = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: C */
    public final boolean mo2495C(C1211t2 c1211t2, Object obj, Object obj2) {
        return AbstractC1154f1.m2484m(this.f3151k, c1211t2, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: H */
    public final boolean mo2497H(C1211t2 c1211t2, C1207s2 c1207s2, C1207s2 c1207s22) {
        return AbstractC1154f1.m2484m(this.f3149i, c1211t2, c1207s2, c1207s22);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: i */
    public final void mo2501i(C1207s2 c1207s2, C1207s2 c1207s22) {
        this.f3148h.lazySet(c1207s2, c1207s22);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: u */
    public final void mo2503u(C1207s2 c1207s2, Thread thread) {
        this.f3147g.lazySet(c1207s2, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: z */
    public final boolean mo2505z(C1211t2 c1211t2, C1078H1 c1078h1, C1078H1 c1078h12) {
        return AbstractC1154f1.m2484m(this.f3150j, c1211t2, c1078h1, c1078h12);
    }
}
