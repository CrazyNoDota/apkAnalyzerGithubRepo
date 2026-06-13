package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.X */
/* JADX INFO: loaded from: classes.dex */
public final class C1123X extends AbstractC1064D {

    /* JADX INFO: renamed from: h */
    public final transient Object[] f3086h;

    /* JADX INFO: renamed from: i */
    public final transient int f3087i;

    /* JADX INFO: renamed from: j */
    public final transient int f3088j;

    public C1123X(Object[] objArr, int i3, int i4) {
        this.f3086h = objArr;
        this.f3087i = i3;
        this.f3088j = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC1154f1.m2480h(i3, this.f3088j);
        Object obj = this.f3086h[i3 + i3 + this.f3087i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: k */
    public final boolean mo2276k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3088j;
    }
}
