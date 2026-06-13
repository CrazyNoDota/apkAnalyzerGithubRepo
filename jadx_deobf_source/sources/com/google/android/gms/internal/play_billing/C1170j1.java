package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1170j1 extends AbstractC1118V0 implements RandomAccess, InterfaceC1178l1, InterfaceC1060B1 {

    /* JADX INFO: renamed from: i */
    public static final int[] f3172i;

    /* JADX INFO: renamed from: j */
    public static final C1170j1 f3173j;

    /* JADX INFO: renamed from: g */
    public int[] f3174g;

    /* JADX INFO: renamed from: h */
    public int f3175h;

    static {
        int[] iArr = new int[0];
        f3172i = iArr;
        f3173j = new C1170j1(iArr, 0, false);
    }

    public C1170j1(int[] iArr, int i3, boolean z3) {
        super(z3);
        this.f3174g = iArr;
        this.f3175h = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        int iIntValue = ((Integer) obj).intValue();
        m2398g();
        if (i3 < 0 || i3 > (i4 = this.f3175h)) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Index:", i3, ", Size:", this.f3175h));
        }
        int i5 = i3 + 1;
        int[] iArr = this.f3174g;
        int length = iArr.length;
        if (i4 < length) {
            System.arraycopy(iArr, i3, iArr, i5, i4 - i3);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f3174g, 0, iArr2, 0, i3);
            System.arraycopy(this.f3174g, i3, iArr2, i5, this.f3175h - i3);
            this.f3174g = iArr2;
        }
        this.f3174g[i3] = iIntValue;
        this.f3175h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1118V0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m2398g();
        Charset charset = AbstractC1186n1.f3184a;
        collection.getClass();
        if (!(collection instanceof C1170j1)) {
            return super.addAll(collection);
        }
        C1170j1 c1170j1 = (C1170j1) collection;
        int i3 = c1170j1.f3175h;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f3175h;
        if (Integer.MAX_VALUE - i4 < i3) {
            throw new OutOfMemoryError();
        }
        int i5 = i4 + i3;
        int[] iArr = this.f3174g;
        if (i5 > iArr.length) {
            this.f3174g = Arrays.copyOf(iArr, i5);
        }
        System.arraycopy(c1170j1.f3174g, 0, this.f3174g, this.f3175h, c1170j1.f3175h);
        this.f3175h = i5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1182m1
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC1182m1 mo2288b(int i3) {
        if (i3 >= this.f3175h) {
            return new C1170j1(i3 == 0 ? f3172i : Arrays.copyOf(this.f3174g, i3), this.f3175h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1118V0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1170j1)) {
            return super.equals(obj);
        }
        C1170j1 c1170j1 = (C1170j1) obj;
        if (this.f3175h != c1170j1.f3175h) {
            return false;
        }
        int[] iArr = c1170j1.f3174g;
        for (int i3 = 0; i3 < this.f3175h; i3++) {
            if (this.f3174g[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        m2529m(i3);
        return Integer.valueOf(this.f3174g[i3]);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1118V0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.f3175h; i4++) {
            i3 = (i3 * 31) + this.f3174g[i4];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i3 = this.f3175h;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.f3174g[i4] == iIntValue) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m2526j(int i3) {
        m2529m(i3);
        return this.f3174g[i3];
    }

    /* JADX INFO: renamed from: k */
    public final void m2527k(int i3) {
        m2398g();
        int i4 = this.f3175h;
        int length = this.f3174g.length;
        if (i4 == length) {
            int[] iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f3174g, 0, iArr, 0, this.f3175h);
            this.f3174g = iArr;
        }
        int[] iArr2 = this.f3174g;
        int i5 = this.f3175h;
        this.f3175h = i5 + 1;
        iArr2[i5] = i3;
    }

    /* JADX INFO: renamed from: l */
    public final void m2528l(int i3) {
        int length = this.f3174g.length;
        if (i3 <= length) {
            return;
        }
        if (length == 0) {
            this.f3174g = new int[Math.max(i3, 10)];
            return;
        }
        while (length < i3) {
            length = Math.max(((length * 3) / 2) + 1, 10);
        }
        this.f3174g = Arrays.copyOf(this.f3174g, length);
    }

    /* JADX INFO: renamed from: m */
    public final void m2529m(int i3) {
        if (i3 < 0 || i3 >= this.f3175h) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Index:", i3, ", Size:", this.f3175h));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1118V0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        m2398g();
        m2529m(i3);
        int[] iArr = this.f3174g;
        int i4 = iArr[i3];
        if (i3 < this.f3175h - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (r2 - i3) - 1);
        }
        this.f3175h--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        m2398g();
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f3174g;
        System.arraycopy(iArr, i4, iArr, i3, this.f3175h - i4);
        this.f3175h -= i4 - i3;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m2398g();
        m2529m(i3);
        int[] iArr = this.f3174g;
        int i4 = iArr[i3];
        iArr[i3] = iIntValue;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3175h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m2527k(((Integer) obj).intValue());
        return true;
    }
}
