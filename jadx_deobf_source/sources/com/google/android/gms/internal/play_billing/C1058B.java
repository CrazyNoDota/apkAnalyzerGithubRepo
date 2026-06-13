package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.B */
/* JADX INFO: loaded from: classes.dex */
public final class C1058B extends AbstractC1064D {

    /* JADX INFO: renamed from: h */
    public final transient AbstractC1064D f2993h;

    public C1058B(AbstractC1064D abstractC1064D) {
        this.f2993h = abstractC1064D;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2993h.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC1064D abstractC1064D = this.f2993h;
        AbstractC1154f1.m2480h(i3, abstractC1064D.size());
        return abstractC1064D.get((abstractC1064D.size() - 1) - i3);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f2993h.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (r0.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: k */
    public final boolean mo2276k() {
        return this.f2993h.mo2276k();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f2993h.indexOf(obj);
        if (iIndexOf >= 0) {
            return (r0.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D
    /* JADX INFO: renamed from: m */
    public final AbstractC1064D mo2277m() {
        return this.f2993h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final AbstractC1064D subList(int i3, int i4) {
        AbstractC1064D abstractC1064D = this.f2993h;
        AbstractC1154f1.m2463E(i3, i4, abstractC1064D.size());
        return abstractC1064D.subList(abstractC1064D.size() - i4, abstractC1064D.size() - i3).mo2277m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2993h.size();
    }
}
