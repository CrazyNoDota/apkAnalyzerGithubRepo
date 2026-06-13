package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0220i0 extends AbstractC0212f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3026k;

    public C0220i0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(7);
        this.f3022g = atomicReferenceFieldUpdater;
        this.f3023h = atomicReferenceFieldUpdater2;
        this.f3024i = atomicReferenceFieldUpdater3;
        this.f3025j = atomicReferenceFieldUpdater4;
        this.f3026k = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void A(C0238o0 c0238o0, Thread thread) {
        this.f3022g.lazySet(c0238o0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean G(AbstractC0241p0 abstractC0241p0, C0217h0 c0217h0, C0217h0 c0217h02) {
        return AbstractC0212f1.l(this.f3025j, abstractC0241p0, c0217h0, c0217h02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean K(AbstractC0241p0 abstractC0241p0, Object obj, Object obj2) {
        return AbstractC0212f1.l(this.f3026k, abstractC0241p0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean M(AbstractC0241p0 abstractC0241p0, C0238o0 c0238o0, C0238o0 c0238o02) {
        return AbstractC0212f1.l(this.f3024i, abstractC0241p0, c0238o0, c0238o02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0217h0 d(AbstractC0241p0 abstractC0241p0) {
        return (C0217h0) this.f3025j.getAndSet(abstractC0241p0, C0217h0.f3016d);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0238o0 q(AbstractC0241p0 abstractC0241p0) {
        return (C0238o0) this.f3024i.getAndSet(abstractC0241p0, C0238o0.f3046c);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void y(C0238o0 c0238o0, C0238o0 c0238o02) {
        this.f3023h.lazySet(c0238o0, c0238o02);
    }
}
