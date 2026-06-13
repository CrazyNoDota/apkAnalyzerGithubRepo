package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.T */
/* JADX INFO: loaded from: classes.dex */
public final class C1111T extends AbstractC1064D {

    /* JADX INFO: renamed from: j */
    public static final C1111T f3066j = new C1111T(0, new Object[0]);

    /* JADX INFO: renamed from: h */
    public final transient Object[] f3067h;

    /* JADX INFO: renamed from: i */
    public final transient int f3068i;

    public C1111T(int i3, Object[] objArr) {
        this.f3067h = objArr;
        this.f3068i = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        Object[] objArr2 = this.f3067h;
        int i3 = this.f3068i;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC1154f1.m2480h(i3, this.f3068i);
        Object obj = this.f3067h[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: h */
    public final int mo2279h() {
        return this.f3068i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: i */
    public final int mo2280i() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: k */
    public final boolean mo2276k() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: l */
    public final Object[] mo2281l() {
        return this.f3067h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3068i;
    }
}
