package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends AbstractC0212f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3010k;

    public f2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(9);
        this.f3006g = atomicReferenceFieldUpdater;
        this.f3007h = atomicReferenceFieldUpdater2;
        this.f3008i = atomicReferenceFieldUpdater3;
        this.f3009j = atomicReferenceFieldUpdater4;
        this.f3010k = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean C(t2 t2Var, Object obj, Object obj2) {
        return AbstractC0212f1.m(this.f3010k, t2Var, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean H(t2 t2Var, s2 s2Var, s2 s2Var2) {
        return AbstractC0212f1.m(this.f3008i, t2Var, s2Var, s2Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void i(s2 s2Var, s2 s2Var2) {
        this.f3007h.lazySet(s2Var, s2Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void u(s2 s2Var, Thread thread) {
        this.f3006g.lazySet(s2Var, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean z(t2 t2Var, H1 h12, H1 h13) {
        return AbstractC0212f1.m(this.f3009j, t2Var, h12, h13);
    }
}
