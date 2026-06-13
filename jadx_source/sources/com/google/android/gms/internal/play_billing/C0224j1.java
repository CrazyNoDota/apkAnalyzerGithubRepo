package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0224j1 extends V0 implements RandomAccess, InterfaceC0230l1, B1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0224j1 f3032j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f3033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3034h;

    static {
        int[] iArr = new int[0];
        f3031i = iArr;
        f3032j = new C0224j1(iArr, 0, false);
    }

    public C0224j1(int[] iArr, int i3, boolean z3) {
        super(z3);
        this.f3033g = iArr;
        this.f3034h = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        int iIntValue = ((Integer) obj).intValue();
        g();
        if (i3 < 0 || i3 > (i4 = this.f3034h)) {
            throw new IndexOutOfBoundsException(A2.h.k("Index:", i3, ", Size:", this.f3034h));
        }
        int i5 = i3 + 1;
        int[] iArr = this.f3033g;
        int length = iArr.length;
        if (i4 < length) {
            System.arraycopy(iArr, i3, iArr, i5, i4 - i3);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f3033g, 0, iArr2, 0, i3);
            System.arraycopy(this.f3033g, i3, iArr2, i5, this.f3034h - i3);
            this.f3033g = iArr2;
        }
        this.f3033g[i3] = iIntValue;
        this.f3034h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.V0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        g();
        Charset charset = AbstractC0236n1.f3043a;
        collection.getClass();
        if (!(collection instanceof C0224j1)) {
            return super.addAll(collection);
        }
        C0224j1 c0224j1 = (C0224j1) collection;
        int i3 = c0224j1.f3034h;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f3034h;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        int[] iArr = this.f3033g;
        if (i5 > iArr.length) {
            this.f3033g = Arrays.copyOf(iArr, i5);
        }
        System.arraycopy(c0224j1.f3033g, 0, this.f3033g, this.f3034h, c0224j1.f3034h);
        this.f3034h = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0233m1
    public final /* bridge */ /* synthetic */ InterfaceC0233m1 b(int i3) {
        if (i3 >= this.f3034h) {
            return new C0224j1(i3 == 0 ? f3031i : Arrays.copyOf(this.f3033g, i3), this.f3034h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.V0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0224j1)) {
            return super.equals(obj);
        }
        C0224j1 c0224j1 = (C0224j1) obj;
        if (this.f3034h != c0224j1.f3034h) {
            return false;
        }
        int[] iArr = c0224j1.f3033g;
        for (int i3 = 0; i3 < this.f3034h; i3++) {
            if (this.f3033g[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        m(i3);
        return Integer.valueOf(this.f3033g[i3]);
    }

    @Override // com.google.android.gms.internal.play_billing.V0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.f3034h; i4++) {
            i3 = (i3 * 31) + this.f3033g[i4];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i3 = this.f3034h;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.f3033g[i4] == iIntValue) {
                return i4;
            }
        }
        return -1;
    }

    public final int j(int i3) {
        m(i3);
        return this.f3033g[i3];
    }

    public final void k(int i3) {
        g();
        int i4 = this.f3034h;
        int length = this.f3033g.length;
        if (i4 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f3033g, 0, iArr, 0, this.f3034h);
            this.f3033g = iArr;
        }
        int[] iArr2 = this.f3033g;
        int i5 = this.f3034h;
        this.f3034h = i5 + 1;
        iArr2[i5] = i3;
    }

    public final void l(int i3) {
        int length = this.f3033g.length;
        if (i3 <= length) {
            return;
        }
        if (length == 0) {
            this.f3033g = new int[Math.max(i3, 10)];
            return;
        }
        while (length < i3) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f3033g = Arrays.copyOf(this.f3033g, length);
    }

    public final void m(int i3) {
        if (i3 < 0 || i3 >= this.f3034h) {
            throw new IndexOutOfBoundsException(A2.h.k("Index:", i3, ", Size:", this.f3034h));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.V0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        g();
        m(i3);
        int[] iArr = this.f3033g;
        int i4 = iArr[i3];
        if (i3 < this.f3034h - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (r2 - i3) - 1);
        }
        this.f3034h--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        g();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f3033g;
        System.arraycopy(iArr, i4, iArr, i3, this.f3034h - i4);
        this.f3034h -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        g();
        m(i3);
        int[] iArr = this.f3033g;
        int i4 = iArr[i3];
        iArr[i3] = iIntValue;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3034h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        k(((Integer) obj).intValue());
        return true;
    }
}
