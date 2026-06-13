package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class V extends I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Y f2938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient Object[] f2939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f2940j;

    public V(Y y2, Object[] objArr, int i3) {
        this.f2938h = y2;
        this.f2939i = objArr;
        this.f2940j = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f2938h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        return j().g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.I
    public final D n() {
        return new U(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2940j;
    }
}
