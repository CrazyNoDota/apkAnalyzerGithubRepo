package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class U extends D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V f2937h;

    public U(V v3) {
        this.f2937h = v3;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i3) {
        V v3 = this.f2937h;
        AbstractC0212f1.h(i3, v3.f2940j);
        int i4 = i3 + i3;
        Object[] objArr = v3.f2939i;
        Object obj = objArr[i4];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i4 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2937h.f2940j;
    }
}
