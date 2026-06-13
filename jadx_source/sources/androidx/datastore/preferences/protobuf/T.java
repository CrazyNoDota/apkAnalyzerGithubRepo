package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class T extends AbstractC0138b implements RandomAccess {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final T f2429i = new T(new Object[0], 0, false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f2430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2431h;

    public T(Object[] objArr, int i3, boolean z3) {
        this.f2453f = z3;
        this.f2430g = objArr;
        this.f2431h = i3;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i3 = this.f2431h;
        Object[] objArr = this.f2430g;
        if (i3 == objArr.length) {
            this.f2430g = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f2430g;
        int i4 = this.f2431h;
        this.f2431h = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        h(i3);
        return this.f2430g[i3];
    }

    public final void h(int i3) {
        if (i3 < 0 || i3 >= this.f2431h) {
            StringBuilder sbD = k.d0.d(i3, "Index:", ", Size:");
            sbD.append(this.f2431h);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    public final T i(int i3) {
        if (i3 >= this.f2431h) {
            return new T(Arrays.copyOf(this.f2430g, i3), this.f2431h, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0138b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        g();
        h(i3);
        Object[] objArr = this.f2430g;
        Object obj = objArr[i3];
        if (i3 < this.f2431h - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (r2 - i3) - 1);
        }
        this.f2431h--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        g();
        h(i3);
        Object[] objArr = this.f2430g;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2431h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        g();
        if (i3 >= 0 && i3 <= (i4 = this.f2431h)) {
            Object[] objArr = this.f2430g;
            if (i4 < objArr.length) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
            } else {
                Object[] objArr2 = new Object[((i4 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(this.f2430g, i3, objArr2, i3 + 1, this.f2431h - i3);
                this.f2430g = objArr2;
            }
            this.f2430g[i3] = obj;
            this.f2431h++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbD = k.d0.d(i3, "Index:", ", Size:");
        sbD.append(this.f2431h);
        throw new IndexOutOfBoundsException(sbD.toString());
    }
}
