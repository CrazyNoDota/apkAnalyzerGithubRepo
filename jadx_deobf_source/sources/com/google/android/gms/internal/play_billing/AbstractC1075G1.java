package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0938k;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.G1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1075G1 {

    /* JADX INFO: renamed from: a */
    public static final C1158g1 f3021a;

    static {
        C1063C1 c1063c1 = C1063C1.f2997c;
        f3021a = new C1158g1(1);
    }

    /* JADX INFO: renamed from: A */
    public static void m2306A(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2448h0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2431U = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2431U += C1138b1.m2431U(((Long) list.get(i5)).longValue());
        }
        c1138b1.m2447g0(iM2431U);
        while (i4 < list.size()) {
            c1138b1.m2449i0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m2307B(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c1138b1.m2438X(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).getClass();
                i5 += 4;
            }
            c1138b1.m2447g0(i5);
            while (i4 < list.size()) {
                c1138b1.m2439Y(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                c1138b1.m2438X(i3, c1170j1.m2526j(i4));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < c1170j1.f3175h; i8++) {
            c1170j1.m2526j(i8);
            i7 += 4;
        }
        c1138b1.m2447g0(i7);
        while (i4 < c1170j1.f3175h) {
            c1138b1.m2439Y(c1170j1.m2526j(i4));
            i4++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m2308C(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2440Z(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            i5 += 8;
        }
        c1138b1.m2447g0(i5);
        while (i4 < list.size()) {
            c1138b1.m2441a0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2309a(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    int iIntValue = ((Integer) list.get(i4)).intValue();
                    c1138b1.m2446f0(i3, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int iM2435m0 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                int iIntValue2 = ((Integer) list.get(i5)).intValue();
                iM2435m0 += C1138b1.m2435m0((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c1138b1.m2447g0(iM2435m0);
            while (i4 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i4)).intValue();
                c1138b1.m2447g0((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                int iM2526j = c1170j1.m2526j(i4);
                c1138b1.m2446f0(i3, (iM2526j >> 31) ^ (iM2526j + iM2526j));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2435m02 = 0;
        for (int i6 = 0; i6 < c1170j1.f3175h; i6++) {
            int iM2526j2 = c1170j1.m2526j(i6);
            iM2435m02 += C1138b1.m2435m0((iM2526j2 >> 31) ^ (iM2526j2 + iM2526j2));
        }
        c1138b1.m2447g0(iM2435m02);
        while (i4 < c1170j1.f3175h) {
            int iM2526j3 = c1170j1.m2526j(i4);
            c1138b1.m2447g0((iM2526j3 >> 31) ^ (iM2526j3 + iM2526j3));
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2310b(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c1138b1.m2448h0((jLongValue >> 63) ^ (jLongValue + jLongValue), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2431U = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iM2431U += C1138b1.m2431U((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        c1138b1.m2447g0(iM2431U);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c1138b1.m2449i0((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i4++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2311c(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c1138b1.m2446f0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int iM2435m0 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iM2435m0 += C1138b1.m2435m0(((Integer) list.get(i5)).intValue());
            }
            c1138b1.m2447g0(iM2435m0);
            while (i4 < list.size()) {
                c1138b1.m2447g0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                c1138b1.m2446f0(i3, c1170j1.m2526j(i4));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2435m02 = 0;
        for (int i6 = 0; i6 < c1170j1.f3175h; i6++) {
            iM2435m02 += C1138b1.m2435m0(c1170j1.m2526j(i6));
        }
        c1138b1.m2447g0(iM2435m02);
        while (i4 < c1170j1.f3175h) {
            c1138b1.m2447g0(c1170j1.m2526j(i4));
            i4++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2312d(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2448h0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2431U = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2431U += C1138b1.m2431U(((Long) list.get(i5)).longValue());
        }
        c1138b1.m2447g0(iM2431U);
        while (i4 < list.size()) {
            c1138b1.m2449i0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2313e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static int m2314f(List list) {
        int iM2431U;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1170j1) {
            C1170j1 c1170j1 = (C1170j1) list;
            iM2431U = 0;
            while (i3 < size) {
                iM2431U += C1138b1.m2431U(c1170j1.m2526j(i3));
                i3++;
            }
        } else {
            iM2431U = 0;
            while (i3 < size) {
                iM2431U += C1138b1.m2431U(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM2431U;
    }

    /* JADX INFO: renamed from: g */
    public static int m2315g(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1138b1.m2435m0(i3 << 3) + 4) * size;
    }

    /* JADX INFO: renamed from: h */
    public static int m2316h(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: i */
    public static int m2317i(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1138b1.m2435m0(i3 << 3) + 8) * size;
    }

    /* JADX INFO: renamed from: j */
    public static int m2318j(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: k */
    public static int m2319k(List list) {
        int iM2431U;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1170j1) {
            C1170j1 c1170j1 = (C1170j1) list;
            iM2431U = 0;
            while (i3 < size) {
                iM2431U += C1138b1.m2431U(c1170j1.m2526j(i3));
                i3++;
            }
        } else {
            iM2431U = 0;
            while (i3 < size) {
                iM2431U += C1138b1.m2431U(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM2431U;
    }

    /* JADX INFO: renamed from: l */
    public static int m2320l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2431U = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2431U += C1138b1.m2431U(((Long) list.get(i3)).longValue());
        }
        return iM2431U;
    }

    /* JADX INFO: renamed from: m */
    public static int m2321m(int i3, Object obj, InterfaceC1072F1 interfaceC1072F1) {
        return C1138b1.m2433k0((AbstractC1115U0) obj, interfaceC1072F1) + C1138b1.m2435m0(i3 << 3);
    }

    /* JADX INFO: renamed from: n */
    public static int m2322n(List list) {
        int iM2435m0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1170j1) {
            C1170j1 c1170j1 = (C1170j1) list;
            iM2435m0 = 0;
            while (i3 < size) {
                int iM2526j = c1170j1.m2526j(i3);
                iM2435m0 += C1138b1.m2435m0((iM2526j >> 31) ^ (iM2526j + iM2526j));
                i3++;
            }
        } else {
            iM2435m0 = 0;
            while (i3 < size) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                iM2435m0 += C1138b1.m2435m0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
        }
        return iM2435m0;
    }

    /* JADX INFO: renamed from: o */
    public static int m2323o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2431U = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iM2431U += C1138b1.m2431U((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iM2431U;
    }

    /* JADX INFO: renamed from: p */
    public static int m2324p(List list) {
        int iM2435m0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1170j1) {
            C1170j1 c1170j1 = (C1170j1) list;
            iM2435m0 = 0;
            while (i3 < size) {
                iM2435m0 += C1138b1.m2435m0(c1170j1.m2526j(i3));
                i3++;
            }
        } else {
            iM2435m0 = 0;
            while (i3 < size) {
                iM2435m0 += C1138b1.m2435m0(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM2435m0;
    }

    /* JADX INFO: renamed from: q */
    public static int m2325q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2431U = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2431U += C1138b1.m2431U(((Long) list.get(i3)).longValue());
        }
        return iM2431U;
    }

    /* JADX INFO: renamed from: r */
    public static Object m2326r(Object obj, int i3, int i4, Object obj2) {
        Object obj3 = obj2;
        if (obj2 == null) {
            AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) obj;
            C1084J1 c1084j1 = abstractC1166i1.zzc;
            obj3 = c1084j1;
            if (c1084j1 == C1084J1.f3032f) {
                C1084J1 c1084j1M2339b = C1084J1.m2339b();
                abstractC1166i1.zzc = c1084j1M2339b;
                obj3 = c1084j1M2339b;
            }
        }
        ((C1084J1) obj3).m2341c(i3 << 3, Long.valueOf(i4));
        return obj3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: s */
    public static void m2327s(Object obj, Object obj2) {
        AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) obj;
        C1084J1 c1084j1 = abstractC1166i1.zzc;
        C1084J1 c1084j12 = ((AbstractC1166i1) obj2).zzc;
        C1084J1 c1084j13 = C1084J1.f3032f;
        if (!c1084j13.equals(c1084j12)) {
            if (c1084j13.equals(c1084j1)) {
                int i3 = c1084j1.f3033a + c1084j12.f3033a;
                int[] iArrCopyOf = Arrays.copyOf(c1084j1.f3034b, i3);
                System.arraycopy(c1084j12.f3034b, 0, iArrCopyOf, c1084j1.f3033a, c1084j12.f3033a);
                Object[] objArrCopyOf = Arrays.copyOf(c1084j1.f3035c, i3);
                System.arraycopy(c1084j12.f3035c, 0, objArrCopyOf, c1084j1.f3033a, c1084j12.f3033a);
                c1084j1 = new C1084J1(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                c1084j1.getClass();
                if (!c1084j12.equals(c1084j13)) {
                    if (!c1084j1.f3037e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = c1084j1.f3033a + c1084j12.f3033a;
                    c1084j1.m2343e(i4);
                    System.arraycopy(c1084j12.f3034b, 0, c1084j1.f3034b, c1084j1.f3033a, c1084j12.f3033a);
                    System.arraycopy(c1084j12.f3035c, 0, c1084j1.f3035c, c1084j1.f3033a, c1084j12.f3033a);
                    c1084j1.f3033a = i4;
                }
            }
        }
        abstractC1166i1.zzc = c1084j1;
    }

    /* JADX INFO: renamed from: t */
    public static void m2328t(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        IndexOutOfBoundsException indexOutOfBoundsException;
        IndexOutOfBoundsException indexOutOfBoundsException2;
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i4)).booleanValue();
                c1138b1.m2447g0(i3 << 3);
                int i5 = c1138b1.f3129j;
                try {
                    int i6 = i5 + 1;
                    try {
                        c1138b1.f3127h[i5] = bBooleanValue;
                        c1138b1.f3129j = i6;
                        i4++;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i5 = i6;
                        throw new C0938k(i5, c1138b1.f3128i, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e3) {
                    indexOutOfBoundsException = e3;
                }
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        c1138b1.m2447g0(i7);
        while (i4 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i4)).booleanValue();
            int i9 = c1138b1.f3129j;
            try {
                int i10 = i9 + 1;
                try {
                    c1138b1.f3127h[i9] = bBooleanValue2;
                    c1138b1.f3129j = i10;
                    i4++;
                } catch (IndexOutOfBoundsException e4) {
                    indexOutOfBoundsException2 = e4;
                    i9 = i10;
                    throw new C0938k(i9, c1138b1.f3128i, 1, indexOutOfBoundsException2);
                }
            } catch (IndexOutOfBoundsException e5) {
                indexOutOfBoundsException2 = e5;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m2329u(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2440Z(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            i5 += 8;
        }
        c1138b1.m2447g0(i5);
        while (i4 < list.size()) {
            c1138b1.m2441a0(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m2330v(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c1138b1.m2442b0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int iM2431U = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iM2431U += C1138b1.m2431U(((Integer) list.get(i5)).intValue());
            }
            c1138b1.m2447g0(iM2431U);
            while (i4 < list.size()) {
                c1138b1.m2443c0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                c1138b1.m2442b0(i3, c1170j1.m2526j(i4));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2431U2 = 0;
        for (int i6 = 0; i6 < c1170j1.f3175h; i6++) {
            iM2431U2 += C1138b1.m2431U(c1170j1.m2526j(i6));
        }
        c1138b1.m2447g0(iM2431U2);
        while (i4 < c1170j1.f3175h) {
            c1138b1.m2443c0(c1170j1.m2526j(i4));
            i4++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m2331w(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c1138b1.m2438X(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).getClass();
                i5 += 4;
            }
            c1138b1.m2447g0(i5);
            while (i4 < list.size()) {
                c1138b1.m2439Y(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                c1138b1.m2438X(i3, c1170j1.m2526j(i4));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < c1170j1.f3175h; i8++) {
            c1170j1.m2526j(i8);
            i7 += 4;
        }
        c1138b1.m2447g0(i7);
        while (i4 < c1170j1.f3175h) {
            c1138b1.m2439Y(c1170j1.m2526j(i4));
            i4++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m2332x(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2440Z(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            i5 += 8;
        }
        c1138b1.m2447g0(i5);
        while (i4 < list.size()) {
            c1138b1.m2441a0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m2333y(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1138b1.m2438X(i3, Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            i5 += 4;
        }
        c1138b1.m2447g0(i5);
        while (i4 < list.size()) {
            c1138b1.m2439Y(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m2334z(int i3, List list, C1210t1 c1210t1, boolean z3) throws C0938k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1210t1.getClass();
        boolean z4 = list instanceof C1170j1;
        int i4 = 0;
        C1138b1 c1138b1 = (C1138b1) c1210t1.f3221a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c1138b1.m2442b0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c1138b1.m2445e0(i3, 2);
            int iM2431U = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iM2431U += C1138b1.m2431U(((Integer) list.get(i5)).intValue());
            }
            c1138b1.m2447g0(iM2431U);
            while (i4 < list.size()) {
                c1138b1.m2443c0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C1170j1 c1170j1 = (C1170j1) list;
        if (!z3) {
            while (i4 < c1170j1.f3175h) {
                c1138b1.m2442b0(i3, c1170j1.m2526j(i4));
                i4++;
            }
            return;
        }
        c1138b1.m2445e0(i3, 2);
        int iM2431U2 = 0;
        for (int i6 = 0; i6 < c1170j1.f3175h; i6++) {
            iM2431U2 += C1138b1.m2431U(c1170j1.m2526j(i6));
        }
        c1138b1.m2447g0(iM2431U2);
        while (i4 < c1170j1.f3175h) {
            c1138b1.m2443c0(c1170j1.m2526j(i4));
            i4++;
        }
    }
}
