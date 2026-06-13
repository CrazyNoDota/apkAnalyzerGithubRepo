package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1260a0 extends AbstractC1261b implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public static final C1260a0 f3320i;

    /* JADX INFO: renamed from: g */
    public Object[] f3321g;

    /* JADX INFO: renamed from: h */
    public int f3322h;

    static {
        C1260a0 c1260a0 = new C1260a0(0, new Object[0]);
        f3320i = c1260a0;
        c1260a0.f3323f = false;
    }

    public C1260a0(int i3, Object[] objArr) {
        this.f3321g = objArr;
        this.f3322h = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m2741g();
        int i3 = this.f3322h;
        Object[] objArr = this.f3321g;
        if (i3 == objArr.length) {
            this.f3321g = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f3321g;
        int i4 = this.f3322h;
        this.f3322h = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1302z
    /* JADX INFO: renamed from: d */
    public final InterfaceC1302z mo2641d(int i3) {
        if (i3 < this.f3322h) {
            throw new IllegalArgumentException();
        }
        return new C1260a0(this.f3322h, Arrays.copyOf(this.f3321g, i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        m2740i(i3);
        return this.f3321g[i3];
    }

    /* JADX INFO: renamed from: i */
    public final void m2740i(int i3) {
        if (i3 < 0 || i3 >= this.f3322h) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "Index:", ", Size:");
            sbM3554d.append(this.f3322h);
            throw new IndexOutOfBoundsException(sbM3554d.toString());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        m2741g();
        m2740i(i3);
        Object[] objArr = this.f3321g;
        Object obj = objArr[i3];
        if (i3 < this.f3322h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f3322h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        m2741g();
        m2740i(i3);
        Object[] objArr = this.f3321g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3322h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        m2741g();
        if (i3 >= 0 && i3 <= (i4 = this.f3322h)) {
            Object[] objArr = this.f3321g;
            if (i4 < objArr.length) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
            } else {
                Object[] objArr2 = new Object[((i4 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(this.f3321g, i3, objArr2, i3 + 1, this.f3322h - i3);
                this.f3321g = objArr2;
            }
            this.f3321g[i3] = obj;
            this.f3322h++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "Index:", ", Size:");
        sbM3554d.append(this.f3322h);
        throw new IndexOutOfBoundsException(sbM3554d.toString());
    }
}
