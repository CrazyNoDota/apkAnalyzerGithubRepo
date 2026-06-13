package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0147k;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0215g1 f2883a;

    static {
        C1 c12 = C1.f2859c;
        f2883a = new C0215g1(1);
    }

    public static void A(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.h0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iU = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iU += C0200b1.U(((Long) list.get(i5)).longValue());
        }
        c0200b1.g0(iU);
        while (i4 < list.size()) {
            c0200b1.i0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void B(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c0200b1.X(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).getClass();
                i5 += 4;
            }
            c0200b1.g0(i5);
            while (i4 < list.size()) {
                c0200b1.Y(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                c0200b1.X(i3, c0224j1.j(i4));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < c0224j1.f3034h; i8++) {
            c0224j1.j(i8);
            i7 += 4;
        }
        c0200b1.g0(i7);
        while (i4 < c0224j1.f3034h) {
            c0200b1.Y(c0224j1.j(i4));
            i4++;
        }
    }

    public static void C(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.Z(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            i5 += 8;
        }
        c0200b1.g0(i5);
        while (i4 < list.size()) {
            c0200b1.a0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void a(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    int iIntValue = ((Integer) list.get(i4)).intValue();
                    c0200b1.f0(i3, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int iM0 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                int iIntValue2 = ((Integer) list.get(i5)).intValue();
                iM0 += C0200b1.m0((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            c0200b1.g0(iM0);
            while (i4 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i4)).intValue();
                c0200b1.g0((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                int iJ = c0224j1.j(i4);
                c0200b1.f0(i3, (iJ >> 31) ^ (iJ + iJ));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iM02 = 0;
        for (int i6 = 0; i6 < c0224j1.f3034h; i6++) {
            int iJ2 = c0224j1.j(i6);
            iM02 += C0200b1.m0((iJ2 >> 31) ^ (iJ2 + iJ2));
        }
        c0200b1.g0(iM02);
        while (i4 < c0224j1.f3034h) {
            int iJ3 = c0224j1.j(i4);
            c0200b1.g0((iJ3 >> 31) ^ (iJ3 + iJ3));
            i4++;
        }
    }

    public static void b(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c0200b1.h0((jLongValue >> 63) ^ (jLongValue + jLongValue), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iU = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iU += C0200b1.U((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        c0200b1.g0(iU);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c0200b1.i0((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i4++;
        }
    }

    public static void c(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c0200b1.f0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int iM0 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iM0 += C0200b1.m0(((Integer) list.get(i5)).intValue());
            }
            c0200b1.g0(iM0);
            while (i4 < list.size()) {
                c0200b1.g0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                c0200b1.f0(i3, c0224j1.j(i4));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iM02 = 0;
        for (int i6 = 0; i6 < c0224j1.f3034h; i6++) {
            iM02 += C0200b1.m0(c0224j1.j(i6));
        }
        c0200b1.g0(iM02);
        while (i4 < c0224j1.f3034h) {
            c0200b1.g0(c0224j1.j(i4));
            i4++;
        }
    }

    public static void d(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.h0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iU = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iU += C0200b1.U(((Long) list.get(i5)).longValue());
        }
        c0200b1.g0(iU);
        while (i4 < list.size()) {
            c0200b1.i0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int iU;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0224j1) {
            C0224j1 c0224j1 = (C0224j1) list;
            iU = 0;
            while (i3 < size) {
                iU += C0200b1.U(c0224j1.j(i3));
                i3++;
            }
        } else {
            iU = 0;
            while (i3 < size) {
                iU += C0200b1.U(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iU;
    }

    public static int g(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0200b1.m0(i3 << 3) + 4) * size;
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0200b1.m0(i3 << 3) + 8) * size;
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int iU;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0224j1) {
            C0224j1 c0224j1 = (C0224j1) list;
            iU = 0;
            while (i3 < size) {
                iU += C0200b1.U(c0224j1.j(i3));
                i3++;
            }
        } else {
            iU = 0;
            while (i3 < size) {
                iU += C0200b1.U(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iU;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iU += C0200b1.U(((Long) list.get(i3)).longValue());
        }
        return iU;
    }

    public static int m(int i3, Object obj, F1 f12) {
        return C0200b1.k0((U0) obj, f12) + C0200b1.m0(i3 << 3);
    }

    public static int n(List list) {
        int iM0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0224j1) {
            C0224j1 c0224j1 = (C0224j1) list;
            iM0 = 0;
            while (i3 < size) {
                int iJ = c0224j1.j(i3);
                iM0 += C0200b1.m0((iJ >> 31) ^ (iJ + iJ));
                i3++;
            }
        } else {
            iM0 = 0;
            while (i3 < size) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                iM0 += C0200b1.m0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i3++;
            }
        }
        return iM0;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iU += C0200b1.U((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iU;
    }

    public static int p(List list) {
        int iM0;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0224j1) {
            C0224j1 c0224j1 = (C0224j1) list;
            iM0 = 0;
            while (i3 < size) {
                iM0 += C0200b1.m0(c0224j1.j(i3));
                i3++;
            }
        } else {
            iM0 = 0;
            while (i3 < size) {
                iM0 += C0200b1.m0(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return iM0;
    }

    public static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iU += C0200b1.U(((Long) list.get(i3)).longValue());
        }
        return iU;
    }

    public static Object r(Object obj, int i3, int i4, Object obj2) {
        Object obj3 = obj2;
        if (obj2 == null) {
            AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) obj;
            J1 j12 = abstractC0221i1.zzc;
            obj3 = j12;
            if (j12 == J1.f2894f) {
                J1 j1B = J1.b();
                abstractC0221i1.zzc = j1B;
                obj3 = j1B;
            }
        }
        ((J1) obj3).c(i3 << 3, Long.valueOf(i4));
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
    public static void s(Object obj, Object obj2) {
        AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) obj;
        J1 j12 = abstractC0221i1.zzc;
        J1 j13 = ((AbstractC0221i1) obj2).zzc;
        J1 j14 = J1.f2894f;
        if (!j14.equals(j13)) {
            if (j14.equals(j12)) {
                int i3 = j12.f2895a + j13.f2895a;
                int[] iArrCopyOf = Arrays.copyOf(j12.f2896b, i3);
                System.arraycopy(j13.f2896b, 0, iArrCopyOf, j12.f2895a, j13.f2895a);
                Object[] objArrCopyOf = Arrays.copyOf(j12.f2897c, i3);
                System.arraycopy(j13.f2897c, 0, objArrCopyOf, j12.f2895a, j13.f2895a);
                j12 = new J1(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                j12.getClass();
                if (!j13.equals(j14)) {
                    if (!j12.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = j12.f2895a + j13.f2895a;
                    j12.e(i4);
                    System.arraycopy(j13.f2896b, 0, j12.f2896b, j12.f2895a, j13.f2895a);
                    System.arraycopy(j13.f2897c, 0, j12.f2897c, j12.f2895a, j13.f2895a);
                    j12.f2895a = i4;
                }
            }
        }
        abstractC0221i1.zzc = j12;
    }

    public static void t(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        IndexOutOfBoundsException indexOutOfBoundsException;
        IndexOutOfBoundsException indexOutOfBoundsException2;
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i4)).booleanValue();
                c0200b1.g0(i3 << 3);
                int i5 = c0200b1.f2988j;
                try {
                    int i6 = i5 + 1;
                    try {
                        c0200b1.f2986h[i5] = bBooleanValue;
                        c0200b1.f2988j = i6;
                        i4++;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i5 = i6;
                        throw new C0147k(i5, c0200b1.f2987i, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e3) {
                    indexOutOfBoundsException = e3;
                }
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        c0200b1.g0(i7);
        while (i4 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i4)).booleanValue();
            int i9 = c0200b1.f2988j;
            try {
                int i10 = i9 + 1;
                try {
                    c0200b1.f2986h[i9] = bBooleanValue2;
                    c0200b1.f2988j = i10;
                    i4++;
                } catch (IndexOutOfBoundsException e4) {
                    indexOutOfBoundsException2 = e4;
                    i9 = i10;
                    throw new C0147k(i9, c0200b1.f2987i, 1, indexOutOfBoundsException2);
                }
            } catch (IndexOutOfBoundsException e5) {
                indexOutOfBoundsException2 = e5;
            }
        }
    }

    public static void u(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.Z(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            i5 += 8;
        }
        c0200b1.g0(i5);
        while (i4 < list.size()) {
            c0200b1.a0(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    public static void v(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c0200b1.b0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int iU = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iU += C0200b1.U(((Integer) list.get(i5)).intValue());
            }
            c0200b1.g0(iU);
            while (i4 < list.size()) {
                c0200b1.c0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                c0200b1.b0(i3, c0224j1.j(i4));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iU2 = 0;
        for (int i6 = 0; i6 < c0224j1.f3034h; i6++) {
            iU2 += C0200b1.U(c0224j1.j(i6));
        }
        c0200b1.g0(iU2);
        while (i4 < c0224j1.f3034h) {
            c0200b1.c0(c0224j1.j(i4));
            i4++;
        }
    }

    public static void w(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c0200b1.X(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).getClass();
                i5 += 4;
            }
            c0200b1.g0(i5);
            while (i4 < list.size()) {
                c0200b1.Y(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                c0200b1.X(i3, c0224j1.j(i4));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < c0224j1.f3034h; i8++) {
            c0224j1.j(i8);
            i7 += 4;
        }
        c0200b1.g0(i7);
        while (i4 < c0224j1.f3034h) {
            c0200b1.Y(c0224j1.j(i4));
            i4++;
        }
    }

    public static void x(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.Z(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            i5 += 8;
        }
        c0200b1.g0(i5);
        while (i4 < list.size()) {
            c0200b1.a0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void y(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0200b1.X(i3, Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            i5 += 4;
        }
        c0200b1.g0(i5);
        while (i4 < list.size()) {
            c0200b1.Y(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    public static void z(int i3, List list, C0253t1 c0253t1, boolean z3) throws C0147k {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0253t1.getClass();
        boolean z4 = list instanceof C0224j1;
        int i4 = 0;
        C0200b1 c0200b1 = (C0200b1) c0253t1.f3080a;
        if (!z4) {
            if (!z3) {
                while (i4 < list.size()) {
                    c0200b1.b0(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            c0200b1.e0(i3, 2);
            int iU = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iU += C0200b1.U(((Integer) list.get(i5)).intValue());
            }
            c0200b1.g0(iU);
            while (i4 < list.size()) {
                c0200b1.c0(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        C0224j1 c0224j1 = (C0224j1) list;
        if (!z3) {
            while (i4 < c0224j1.f3034h) {
                c0200b1.b0(i3, c0224j1.j(i4));
                i4++;
            }
            return;
        }
        c0200b1.e0(i3, 2);
        int iU2 = 0;
        for (int i6 = 0; i6 < c0224j1.f3034h; i6++) {
            iU2 += C0200b1.U(c0224j1.j(i6));
        }
        c0200b1.g0(iU2);
        while (i4 < c0224j1.f3034h) {
            c0200b1.c0(c0224j1.j(i4));
            i4++;
        }
    }
}
