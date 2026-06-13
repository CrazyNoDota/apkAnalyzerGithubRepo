package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class T extends D {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final T f2926j = new T(0, new Object[0]);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f2927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f2928i;

    public T(int i3, Object[] objArr) {
        this.f2927h = objArr;
        this.f2928i = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.D, com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f2927h;
        int i3 = this.f2928i;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0212f1.h(i3, this.f2928i);
        Object obj = this.f2927h[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int h() {
        return this.f2928i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int i() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final boolean k() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final Object[] l() {
        return this.f2927h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2928i;
    }
}
