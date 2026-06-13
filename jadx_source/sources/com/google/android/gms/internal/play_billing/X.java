package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class X extends D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f2945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f2946i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f2947j;

    public X(Object[] objArr, int i3, int i4) {
        this.f2945h = objArr;
        this.f2946i = i3;
        this.f2947j = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0212f1.h(i3, this.f2947j);
        Object obj = this.f2945h[i3 + i3 + this.f2946i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2947j;
    }
}
