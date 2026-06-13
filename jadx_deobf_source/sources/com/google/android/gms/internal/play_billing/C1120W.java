package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.W */
/* JADX INFO: loaded from: classes.dex */
public final class C1120W extends AbstractC1079I {

    /* JADX INFO: renamed from: h */
    public final transient C1126Y f3083h;

    /* JADX INFO: renamed from: i */
    public final transient C1123X f3084i;

    public C1120W(C1126Y c1126y, C1123X c1123x) {
        this.f3083h = c1126y;
        this.f3084i = c1123x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3083h.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        return this.f3084i.mo2285g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f3084i.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: j */
    public final AbstractC1064D mo2286j() {
        return this.f3084i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3083h.f3099k;
    }
}
