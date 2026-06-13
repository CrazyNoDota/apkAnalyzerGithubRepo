package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.U */
/* JADX INFO: loaded from: classes.dex */
public final class C1114U extends AbstractC1064D {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1117V f3078h;

    public C1114U(C1117V c1117v) {
        this.f3078h = c1117v;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i3) {
        C1117V c1117v = this.f3078h;
        AbstractC1154f1.m2480h(i3, c1117v.f3081j);
        int i4 = i3 + i3;
        Object[] objArr = c1117v.f3080i;
        Object obj = objArr[i4];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i4 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: k */
    public final boolean mo2276k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3078h.f3081j;
    }
}
