package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class I extends AbstractC0266y implements Set {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient D f2889g;

    public static int m(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static I o(int i3, Object... objArr) {
        if (i3 == 0) {
            return Z.f2963n;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C0199b0(obj);
        }
        int iM = m(i3);
        Object[] objArr2 = new Object[iM];
        int i4 = iM - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj2 = objArr[i7];
            if (obj2 == null) {
                throw new NullPointerException(A2.h.j("at index ", i7));
            }
            int iHashCode = obj2.hashCode();
            int iB = AbstractC0212f1.b(iHashCode);
            while (true) {
                int i8 = iB & i4;
                Object obj3 = objArr2[i8];
                if (obj3 == null) {
                    objArr[i6] = obj2;
                    objArr2[i8] = obj2;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    iB++;
                }
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C0199b0(obj4);
        }
        if (m(i6) < iM / 2) {
            return o(i6, objArr);
        }
        int length = objArr.length;
        if (i6 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new Z(i5, i4, i6, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof I) && (this instanceof Z)) {
            I i3 = (I) obj;
            i3.getClass();
            if ((i3 instanceof Z) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public D j() {
        D d3 = this.f2889g;
        if (d3 != null) {
            return d3;
        }
        D dN = n();
        this.f2889g = dN;
        return dN;
    }

    public D n() {
        Object[] array = toArray(AbstractC0266y.f3112f);
        A a3 = D.f2862g;
        return D.o(array.length, array);
    }
}
