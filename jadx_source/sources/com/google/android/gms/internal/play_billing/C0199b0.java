package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0199b0 extends I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object f2982h;

    public C0199b0(Object obj) {
        this.f2982h = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f2982h.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        objArr[0] = this.f2982h;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.I, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f2982h.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new L(this.f2982h);
    }

    @Override // com.google.android.gms.internal.play_billing.I, com.google.android.gms.internal.play_billing.AbstractC0266y
    public final D j() {
        Object[] objArr = {this.f2982h};
        for (int i3 = 0; i3 < 1; i3++) {
            A a3 = D.f2862g;
            if (objArr[i3] == null) {
                throw new NullPointerException(A2.h.j("at index ", i3));
            }
        }
        return D.o(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return k.d0.b("[", this.f2982h.toString(), "]");
    }
}
