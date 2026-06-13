package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.T */
/* JADX INFO: loaded from: classes.dex */
public final class C0911T extends AbstractC0920b implements RandomAccess {

    /* JADX INFO: renamed from: i */
    public static final C0911T f2548i = new C0911T(new Object[0], 0, false);

    /* JADX INFO: renamed from: g */
    public Object[] f2549g;

    /* JADX INFO: renamed from: h */
    public int f2550h;

    public C0911T(Object[] objArr, int i3, boolean z3) {
        this.f2572f = z3;
        this.f2549g = objArr;
        this.f2550h = i3;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m1931g();
        int i3 = this.f2550h;
        Object[] objArr = this.f2549g;
        if (i3 == objArr.length) {
            this.f2549g = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f2549g;
        int i4 = this.f2550h;
        this.f2550h = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        m1868h(i3);
        return this.f2549g[i3];
    }

    /* JADX INFO: renamed from: h */
    public final void m1868h(int i3) {
        if (i3 < 0 || i3 >= this.f2550h) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "Index:", ", Size:");
            sbM3554d.append(this.f2550h);
            throw new IndexOutOfBoundsException(sbM3554d.toString());
        }
    }

    /* JADX INFO: renamed from: i */
    public final C0911T m1869i(int i3) {
        if (i3 >= this.f2550h) {
            return new C0911T(Arrays.copyOf(this.f2549g, i3), this.f2550h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0920b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        m1931g();
        m1868h(i3);
        Object[] objArr = this.f2549g;
        Object obj = objArr[i3];
        if (i3 < this.f2550h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f2550h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        m1931g();
        m1868h(i3);
        Object[] objArr = this.f2549g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2550h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        m1931g();
        if (i3 >= 0 && i3 <= (i4 = this.f2550h)) {
            Object[] objArr = this.f2549g;
            if (i4 < objArr.length) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
            } else {
                Object[] objArr2 = new Object[((i4 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(this.f2549g, i3, objArr2, i3 + 1, this.f2550h - i3);
                this.f2549g = objArr2;
            }
            this.f2549g[i3] = obj;
            this.f2550h++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "Index:", ", Size:");
        sbM3554d.append(this.f2550h);
        throw new IndexOutOfBoundsException(sbM3554d.toString());
    }
}
