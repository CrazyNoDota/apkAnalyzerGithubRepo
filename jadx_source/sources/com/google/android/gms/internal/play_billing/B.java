package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class B extends D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient D f2855h;

    public B(D d3) {
        this.f2855h = d3;
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2855h.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        D d3 = this.f2855h;
        AbstractC0212f1.h(i3, d3.size());
        return d3.get((d3.size() - 1) - i3);
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f2855h.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (r0.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final boolean k() {
        return this.f2855h.k();
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f2855h.indexOf(obj);
        if (iIndexOf >= 0) {
            return (r0.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.D
    public final D m() {
        return this.f2855h;
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final D subList(int i3, int i4) {
        D d3 = this.f2855h;
        AbstractC0212f1.E(i3, i4, d3.size());
        return d3.subList(d3.size() - i4, d3.size() - i3).m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2855h.size();
    }
}
