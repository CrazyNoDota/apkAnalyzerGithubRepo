package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1117V extends AbstractC1079I {

    /* JADX INFO: renamed from: h */
    public final transient C1126Y f3079h;

    /* JADX INFO: renamed from: i */
    public final transient Object[] f3080i;

    /* JADX INFO: renamed from: j */
    public final transient int f3081j;

    public C1117V(C1126Y c1126y, Object[] objArr, int i3) {
        this.f3079h = c1126y;
        this.f3080i = objArr;
        this.f3081j = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f3079h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        return mo2286j().mo2285g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo2286j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I
    /* JADX INFO: renamed from: n */
    public final AbstractC1064D mo2337n() {
        return new C1114U(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3081j;
    }
}
