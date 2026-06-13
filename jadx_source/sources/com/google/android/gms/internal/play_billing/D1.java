package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class D1 extends V0 implements RandomAccess {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f2864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final D1 f2865j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f2866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2867h;

    static {
        Object[] objArr = new Object[0];
        f2864i = objArr;
        f2865j = new D1(objArr, 0, false);
    }

    public D1(Object[] objArr, int i3, boolean z3) {
        super(z3);
        this.f2866g = objArr;
        this.f2867h = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        g();
        if (i3 < 0 || i3 > (i4 = this.f2867h)) {
            throw new IndexOutOfBoundsException(A2.h.k("Index:", i3, ", Size:", this.f2867h));
        }
        int i5 = i3 + 1;
        Object[] objArr = this.f2866g;
        int length = objArr.length;
        if (i4 < length) {
            System.arraycopy(objArr, i3, objArr, i5, i4 - i3);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f2866g, 0, objArr2, 0, i3);
            System.arraycopy(this.f2866g, i3, objArr2, i5, this.f2867h - i3);
            this.f2866g = objArr2;
        }
        this.f2866g[i3] = obj;
        this.f2867h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0233m1
    public final /* bridge */ /* synthetic */ InterfaceC0233m1 b(int i3) {
        if (i3 >= this.f2867h) {
            return new D1(i3 == 0 ? f2864i : Arrays.copyOf(this.f2866g, i3), this.f2867h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        j(i3);
        return this.f2866g[i3];
    }

    public final void j(int i3) {
        if (i3 < 0 || i3 >= this.f2867h) {
            throw new IndexOutOfBoundsException(A2.h.k("Index:", i3, ", Size:", this.f2867h));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.V0, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        g();
        j(i3);
        Object[] objArr = this.f2866g;
        Object obj = objArr[i3];
        if (i3 < this.f2867h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f2867h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        g();
        j(i3);
        Object[] objArr = this.f2866g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2867h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i3 = this.f2867h;
        int length = this.f2866g.length;
        if (i3 == length) {
            this.f2866g = Arrays.copyOf(this.f2866g, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f2866g;
        int i4 = this.f2867h;
        this.f2867h = i4 + 1;
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
