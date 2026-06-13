package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f2436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f2438c;

    static {
        Class<?> cls;
        Class<?> cls2;
        S s3 = S.f2426c;
        d0 d0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f2436a = cls;
        try {
            S s4 = S.f2426c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                d0Var = (d0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f2437b = d0Var;
        f2438c = new d0();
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
    public static void A(d0 d0Var, Object obj, Object obj2) {
        d0Var.getClass();
        AbstractC0157v abstractC0157v = (AbstractC0157v) obj;
        c0 c0Var = abstractC0157v.unknownFields;
        c0 c0Var2 = ((AbstractC0157v) obj2).unknownFields;
        c0 c0Var3 = c0.f2456f;
        if (!c0Var3.equals(c0Var2)) {
            if (c0Var3.equals(c0Var)) {
                int i3 = c0Var.f2457a + c0Var2.f2457a;
                int[] iArrCopyOf = Arrays.copyOf(c0Var.f2458b, i3);
                System.arraycopy(c0Var2.f2458b, 0, iArrCopyOf, c0Var.f2457a, c0Var2.f2457a);
                Object[] objArrCopyOf = Arrays.copyOf(c0Var.f2459c, i3);
                System.arraycopy(c0Var2.f2459c, 0, objArrCopyOf, c0Var.f2457a, c0Var2.f2457a);
                c0Var = new c0(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                c0Var.getClass();
                if (!c0Var2.equals(c0Var3)) {
                    if (!c0Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = c0Var.f2457a + c0Var2.f2457a;
                    c0Var.a(i4);
                    System.arraycopy(c0Var2.f2458b, 0, c0Var.f2458b, c0Var.f2457a, c0Var2.f2457a);
                    System.arraycopy(c0Var2.f2459c, 0, c0Var.f2459c, c0Var.f2457a, c0Var2.f2457a);
                    c0Var.f2457a = i4;
                }
            }
        }
        abstractC0157v.unknownFields = c0Var;
    }

    public static boolean B(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void C(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.o1(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Boolean) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5++;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.m1(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
            i4++;
        }
    }

    public static void D(int i3, List list, E e) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0148l) e.f2397a).p1(i3, (C0143g) list.get(i4));
        }
    }

    public static void E(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                double dDoubleValue = ((Double) list.get(i4)).doubleValue();
                c0148l.getClass();
                c0148l.t1(Double.doubleToRawLongBits(dDoubleValue), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 8;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.u1(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    public static void F(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.v1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iJ1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ1 += C0148l.j1(((Integer) list.get(i5)).intValue());
        }
        c0148l.B1(iJ1);
        while (i4 < list.size()) {
            c0148l.w1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void G(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.r1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 4;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.s1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void H(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.t1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 8;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.u1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void I(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                float fFloatValue = ((Float) list.get(i4)).floatValue();
                c0148l.getClass();
                c0148l.r1(i3, Float.floatToRawIntBits(fFloatValue));
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 4;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.s1(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    public static void J(int i3, List list, E e, V v3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            e.h(i3, list.get(i4), v3);
        }
    }

    public static void K(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.v1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iJ1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ1 += C0148l.j1(((Integer) list.get(i5)).intValue());
        }
        c0148l.B1(iJ1);
        while (i4 < list.size()) {
            c0148l.w1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void L(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.C1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iJ1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ1 += C0148l.j1(((Long) list.get(i5)).longValue());
        }
        c0148l.B1(iJ1);
        while (i4 < list.size()) {
            c0148l.D1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void M(int i3, List list, E e, V v3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            e.k(i3, list.get(i4), v3);
        }
    }

    public static void N(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.r1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 4;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.s1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void O(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.t1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0148l.f2498f;
            i5 += 8;
        }
        c0148l.B1(i5);
        while (i4 < list.size()) {
            c0148l.u1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void P(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0148l.A1(i3, (iIntValue >> 31) ^ (iIntValue << 1));
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iH1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            iH1 += C0148l.h1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0148l.B1(iH1);
        while (i4 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i4)).intValue();
            c0148l.B1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i4++;
        }
    }

    public static void Q(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c0148l.C1((jLongValue >> 63) ^ (jLongValue << 1), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iJ1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iJ1 += C0148l.j1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0148l.B1(iJ1);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c0148l.D1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i4++;
        }
    }

    public static void R(int i3, List list, E e) {
        if (list == null || list.isEmpty()) {
            return;
        }
        e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0148l) e.f2397a).x1((String) list.get(i4), i3);
        }
    }

    public static void S(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.A1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iH1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iH1 += C0148l.h1(((Integer) list.get(i5)).intValue());
        }
        c0148l.B1(iH1);
        while (i4 < list.size()) {
            c0148l.B1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void T(int i3, List list, E e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0148l c0148l = (C0148l) e.f2397a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0148l.C1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0148l.z1(i3, 2);
        int iJ1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ1 += C0148l.j1(((Long) list.get(i5)).longValue());
        }
        c0148l.B1(iJ1);
        while (i4 < list.size()) {
            c0148l.D1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static int a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0148l.P0(i3) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF1 = C0148l.f1(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int size2 = ((C0143g) list.get(i4)).size();
            iF1 += C0148l.h1(size2) + size2;
        }
        return iF1;
    }

    public static int d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ1 += C0148l.j1(((Integer) list.get(i3)).intValue());
        }
        return iJ1;
    }

    public static int f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0148l.T0(i3) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0148l.U0(i3) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i3, List list, V v3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iW0 += C0148l.W0(i3, (AbstractC0137a) list.get(i4), v3);
        }
        return iW0;
    }

    public static int k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ1 += C0148l.j1(((Integer) list.get(i3)).intValue());
        }
        return iJ1;
    }

    public static int m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ1 += C0148l.j1(((Long) list.get(i3)).longValue());
        }
        return iJ1;
    }

    public static int o(int i3, Object obj, V v3) {
        int iF1 = C0148l.f1(i3);
        int iA = ((AbstractC0137a) obj).a(v3);
        return C0148l.h1(iA) + iA + iF1;
    }

    public static int p(int i3, List list, V v3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF1 = C0148l.f1(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int iA = ((AbstractC0137a) list.get(i4)).a(v3);
            iF1 += C0148l.h1(iA) + iA;
        }
        return iF1;
    }

    public static int q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iH1 += C0148l.h1((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iH1;
    }

    public static int s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iJ1 += C0148l.j1((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ1;
    }

    public static int u(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF1 = C0148l.f1(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            if (obj instanceof C0143g) {
                int size2 = ((C0143g) obj).size();
                iF1 = C0148l.h1(size2) + size2 + iF1;
            } else {
                iF1 = C0148l.e1((String) obj) + iF1;
            }
        }
        return iF1;
    }

    public static int v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iH1 += C0148l.h1(((Integer) list.get(i3)).intValue());
        }
        return iH1;
    }

    public static int x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0148l.f1(i3) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ1 += C0148l.j1(((Long) list.get(i3)).longValue());
        }
        return iJ1;
    }

    public static Object z(Object obj, int i3, InterfaceC0158w interfaceC0158w, Object obj2, d0 d0Var) {
        return obj2;
    }
}
