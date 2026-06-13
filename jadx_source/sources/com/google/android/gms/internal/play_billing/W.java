package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class W extends I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Y f2942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient X f2943i;

    public W(Y y2, X x2) {
        this.f2942h = y2;
        this.f2943i = x2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f2942h.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        return this.f2943i.g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f2943i.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.I, com.google.android.gms.internal.play_billing.AbstractC0266y
    public final D j() {
        return this.f2943i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2942h.f2958k;
    }
}
