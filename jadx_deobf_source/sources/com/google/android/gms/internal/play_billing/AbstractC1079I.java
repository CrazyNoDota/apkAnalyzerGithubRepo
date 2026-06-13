package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1079I extends AbstractC1228y implements Set {

    /* JADX INFO: renamed from: g */
    public transient AbstractC1064D f3027g;

    /* JADX INFO: renamed from: m */
    public static int m2335m(int i3) {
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

    /* JADX INFO: renamed from: o */
    public static AbstractC1079I m2336o(int i3, Object... objArr) {
        if (i3 == 0) {
            return C1129Z.f3104n;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C1137b0(obj);
        }
        int iM2335m = m2335m(i3);
        Object[] objArr2 = new Object[iM2335m];
        int i4 = iM2335m - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj2 = objArr[i7];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC0010h.m15j("at index ", i7));
            }
            int iHashCode = obj2.hashCode();
            int iM2475b = AbstractC1154f1.m2475b(iHashCode);
            while (true) {
                int i8 = iM2475b & i4;
                Object obj3 = objArr2[i8];
                if (obj3 == null) {
                    objArr[i6] = obj2;
                    objArr2[i8] = obj2;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    iM2475b++;
                }
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C1137b0(obj4);
        }
        if (m2335m(i6) < iM2335m / 2) {
            return m2336o(i6, objArr);
        }
        int length = objArr.length;
        if (i6 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new C1129Z(i5, i4, i6, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1079I) && (this instanceof C1129Z)) {
            AbstractC1079I abstractC1079I = (AbstractC1079I) obj;
            abstractC1079I.getClass();
            if ((abstractC1079I instanceof C1129Z) && hashCode() != obj.hashCode()) {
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: j */
    public AbstractC1064D mo2286j() {
        AbstractC1064D abstractC1064D = this.f3027g;
        if (abstractC1064D != null) {
            return abstractC1064D;
        }
        AbstractC1064D abstractC1064DMo2337n = mo2337n();
        this.f3027g = abstractC1064DMo2337n;
        return abstractC1064DMo2337n;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC1064D mo2337n() {
        Object[] array = toArray(AbstractC1228y.f3253f);
        C1055A c1055a = AbstractC1064D.f3000g;
        return AbstractC1064D.m2283o(array.length, array);
    }
}
