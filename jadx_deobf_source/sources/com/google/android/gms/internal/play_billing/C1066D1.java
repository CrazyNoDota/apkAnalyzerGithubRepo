package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.D1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1066D1 extends AbstractC1118V0 implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public static final Object[] f3002i;

    /* JADX INFO: renamed from: j */
    public static final C1066D1 f3003j;

    /* JADX INFO: renamed from: g */
    public Object[] f3004g;

    /* JADX INFO: renamed from: h */
    public int f3005h;

    static {
        Object[] objArr = new Object[0];
        f3002i = objArr;
        f3003j = new C1066D1(objArr, 0, false);
    }

    public C1066D1(Object[] objArr, int i3, boolean z3) {
        super(z3);
        this.f3004g = objArr;
        this.f3005h = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        m2398g();
        if (i3 < 0 || i3 > (i4 = this.f3005h)) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Index:", i3, ", Size:", this.f3005h));
        }
        int i5 = i3 + 1;
        Object[] objArr = this.f3004g;
        int length = objArr.length;
        if (i4 < length) {
            System.arraycopy(objArr, i3, objArr, i5, i4 - i3);
        } else {
            Object[] objArr2 = new Object[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.f3004g, 0, objArr2, 0, i3);
            System.arraycopy(this.f3004g, i3, objArr2, i5, this.f3005h - i3);
            this.f3004g = objArr2;
        }
        this.f3004g[i3] = obj;
        this.f3005h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1182m1
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC1182m1 mo2288b(int i3) {
        if (i3 >= this.f3005h) {
            return new C1066D1(i3 == 0 ? f3002i : Arrays.copyOf(this.f3004g, i3), this.f3005h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        m2289j(i3);
        return this.f3004g[i3];
    }

    /* JADX INFO: renamed from: j */
    public final void m2289j(int i3) {
        if (i3 < 0 || i3 >= this.f3005h) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Index:", i3, ", Size:", this.f3005h));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1118V0, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        m2398g();
        m2289j(i3);
        Object[] objArr = this.f3004g;
        Object obj = objArr[i3];
        if (i3 < this.f3005h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f3005h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        m2398g();
        m2289j(i3);
        Object[] objArr = this.f3004g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3005h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2398g();
        int i3 = this.f3005h;
        int length = this.f3004g.length;
        if (i3 == length) {
            this.f3004g = Arrays.copyOf(this.f3004g, Math.max(((length * 3) / 2) + 1, 10));
        }
        Object[] objArr = this.f3004g;
        int i4 = this.f3005h;
        this.f3005h = i4 + 1;
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
