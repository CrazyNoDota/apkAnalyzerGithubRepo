package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C1129Z extends AbstractC1079I {

    /* JADX INFO: renamed from: m */
    public static final Object[] f3103m;

    /* JADX INFO: renamed from: n */
    public static final C1129Z f3104n;

    /* JADX INFO: renamed from: h */
    public final transient Object[] f3105h;

    /* JADX INFO: renamed from: i */
    public final transient int f3106i;

    /* JADX INFO: renamed from: j */
    public final transient Object[] f3107j;

    /* JADX INFO: renamed from: k */
    public final transient int f3108k;

    /* JADX INFO: renamed from: l */
    public final transient int f3109l;

    static {
        Object[] objArr = new Object[0];
        f3103m = objArr;
        f3104n = new C1129Z(0, 0, 0, objArr, objArr);
    }

    public C1129Z(int i3, int i4, int i5, Object[] objArr, Object[] objArr2) {
        this.f3105h = objArr;
        this.f3106i = i3;
        this.f3107j = objArr2;
        this.f3108k = i4;
        this.f3109l = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f3107j;
            if (objArr.length != 0) {
                int iM2475b = AbstractC1154f1.m2475b(obj.hashCode());
                while (true) {
                    int i3 = iM2475b & this.f3108k;
                    Object obj2 = objArr[i3];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM2475b = i3 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        Object[] objArr2 = this.f3105h;
        int i3 = this.f3109l;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: h */
    public final int mo2279h() {
        return this.f3109l;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f3106i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: i */
    public final int mo2280i() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo2286j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: l */
    public final Object[] mo2281l() {
        return this.f3105h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I
    /* JADX INFO: renamed from: n */
    public final AbstractC1064D mo2337n() {
        return AbstractC1064D.m2283o(this.f3109l, this.f3105h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3109l;
    }
}
