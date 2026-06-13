package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object[] f2962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Z f2963n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f2964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f2965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient Object[] f2966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient int f2967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient int f2968l;

    static {
        Object[] objArr = new Object[0];
        f2962m = objArr;
        f2963n = new Z(0, 0, 0, objArr, objArr);
    }

    public Z(int i3, int i4, int i5, Object[] objArr, Object[] objArr2) {
        this.f2964h = objArr;
        this.f2965i = i3;
        this.f2966j = objArr2;
        this.f2967k = i4;
        this.f2968l = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f2966j;
            if (objArr.length != 0) {
                int iB = AbstractC0212f1.b(obj.hashCode());
                while (true) {
                    int i3 = iB & this.f2967k;
                    Object obj2 = objArr[i3];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iB = i3 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f2964h;
        int i3 = this.f2968l;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int h() {
        return this.f2968l;
    }

    @Override // com.google.android.gms.internal.play_billing.I, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f2965i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int i() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final Object[] l() {
        return this.f2964h;
    }

    @Override // com.google.android.gms.internal.play_billing.I
    public final D n() {
        return D.o(this.f2968l, this.f2964h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2968l;
    }
}
