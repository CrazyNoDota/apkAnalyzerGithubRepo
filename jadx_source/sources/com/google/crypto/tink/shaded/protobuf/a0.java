package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends AbstractC0273b implements RandomAccess {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0 f3177i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f3178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3179h;

    static {
        a0 a0Var = new a0(0, new Object[0]);
        f3177i = a0Var;
        a0Var.f3180f = false;
    }

    public a0(int i3, Object[] objArr) {
        this.f3178g = objArr;
        this.f3179h = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i3 = this.f3179h;
        Object[] objArr = this.f3178g;
        if (i3 == objArr.length) {
            this.f3178g = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f3178g;
        int i4 = this.f3179h;
        this.f3179h = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC0296z
    public final InterfaceC0296z d(int i3) {
        if (i3 < this.f3179h) {
            throw new IllegalArgumentException();
        }
        return new a0(this.f3179h, Arrays.copyOf(this.f3178g, i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        i(i3);
        return this.f3178g[i3];
    }

    public final void i(int i3) {
        if (i3 < 0 || i3 >= this.f3179h) {
            StringBuilder sbD = k.d0.d(i3, "Index:", ", Size:");
            sbD.append(this.f3179h);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        g();
        i(i3);
        Object[] objArr = this.f3178g;
        Object obj = objArr[i3];
        if (i3 < this.f3179h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f3179h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        g();
        i(i3);
        Object[] objArr = this.f3178g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3179h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        g();
        if (i3 >= 0 && i3 <= (i4 = this.f3179h)) {
            Object[] objArr = this.f3178g;
            if (i4 < objArr.length) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
            } else {
                Object[] objArr2 = new Object[((i4 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(this.f3178g, i3, objArr2, i3 + 1, this.f3179h - i3);
                this.f3178g = objArr2;
            }
            this.f3178g[i3] = obj;
            this.f3179h++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbD = k.d0.d(i3, "Index:", ", Size:");
        sbD.append(this.f3179h);
        throw new IndexOutOfBoundsException(sbD.toString());
    }
}
