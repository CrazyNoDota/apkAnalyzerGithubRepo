package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0147k;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g0 f3193d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f3190a = cls;
        f3191b = A(false);
        f3192c = A(true);
        f3193d = new g0();
    }

    public static g0 A(boolean z3) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (g0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
        } catch (Throwable unused2) {
            return null;
        }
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
    public static void B(g0 g0Var, Object obj, Object obj2) {
        g0Var.getClass();
        AbstractC0293w abstractC0293w = (AbstractC0293w) obj;
        f0 f0Var = abstractC0293w.unknownFields;
        f0 f0Var2 = ((AbstractC0293w) obj2).unknownFields;
        f0 f0Var3 = f0.f3195f;
        if (!f0Var3.equals(f0Var2)) {
            if (f0Var3.equals(f0Var)) {
                int i3 = f0Var.f3196a + f0Var2.f3196a;
                int[] iArrCopyOf = Arrays.copyOf(f0Var.f3197b, i3);
                System.arraycopy(f0Var2.f3197b, 0, iArrCopyOf, f0Var.f3196a, f0Var2.f3196a);
                Object[] objArrCopyOf = Arrays.copyOf(f0Var.f3198c, i3);
                System.arraycopy(f0Var2.f3198c, 0, objArrCopyOf, f0Var.f3196a, f0Var2.f3196a);
                f0Var = new f0(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                f0Var.getClass();
                if (!f0Var2.equals(f0Var3)) {
                    if (!f0Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = f0Var.f3196a + f0Var2.f3196a;
                    f0Var.a(i4);
                    System.arraycopy(f0Var2.f3197b, 0, f0Var.f3197b, f0Var.f3196a, f0Var2.f3196a);
                    System.arraycopy(f0Var2.f3198c, 0, f0Var.f3198c, f0Var.f3196a, f0Var2.f3196a);
                    f0Var.f3196a = i4;
                }
            }
        }
        abstractC0293w.unknownFields = f0Var;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                boolean zBooleanValue = ((Boolean) list.get(i4)).booleanValue();
                c0283l.r0(i3, 0);
                c0283l.k0(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Boolean) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5++;
        }
        c0283l.s0(i5);
        for (int i7 = 0; i7 < list.size(); i7++) {
            c0283l.k0(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void E(int i3, List list, L l3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            AbstractC0280i abstractC0280i = (AbstractC0280i) list.get(i4);
            C0283l c0283l = (C0283l) l3.f3148a;
            c0283l.r0(i3, 2);
            c0283l.s0(abstractC0280i.size());
            C0279h c0279h = (C0279h) abstractC0280i;
            c0283l.l0(c0279h.f3202i, c0279h.l(), c0279h.size());
        }
    }

    public static void F(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                double dDoubleValue = ((Double) list.get(i4)).doubleValue();
                c0283l.getClass();
                c0283l.o0(Double.doubleToRawLongBits(dDoubleValue), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 8;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.p0(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    public static void G(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0283l.r0(i3, 0);
                c0283l.q0(iIntValue);
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iX = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iX += C0283l.X(((Integer) list.get(i5)).intValue());
        }
        c0283l.s0(iX);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c0283l.q0(((Integer) list.get(i6)).intValue());
        }
    }

    public static void H(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.m0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 4;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.n0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void I(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.o0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 8;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.p0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void J(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                float fFloatValue = ((Float) list.get(i4)).floatValue();
                c0283l.getClass();
                c0283l.m0(i3, Float.floatToRawIntBits(fFloatValue));
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 4;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.n0(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    public static void K(int i3, List list, L l3, c0 c0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            l3.h(i3, list.get(i4), c0Var);
        }
    }

    public static void L(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0283l.r0(i3, 0);
                c0283l.q0(iIntValue);
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iX = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iX += C0283l.X(((Integer) list.get(i5)).intValue());
        }
        c0283l.s0(iX);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c0283l.q0(((Integer) list.get(i6)).intValue());
        }
    }

    public static void M(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.t0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iJ0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ0 += C0283l.j0(((Long) list.get(i5)).longValue());
        }
        c0283l.s0(iJ0);
        while (i4 < list.size()) {
            c0283l.u0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void N(int i3, List list, L l3, c0 c0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l3.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            l3.k(i3, list.get(i4), c0Var);
        }
    }

    public static void O(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.m0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 4;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.n0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    public static void P(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.o0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0283l.f3222j;
            i5 += 8;
        }
        c0283l.s0(i5);
        while (i4 < list.size()) {
            c0283l.p0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static void Q(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0283l.r0(i3, 0);
                c0283l.s0((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iH0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            iH0 += C0283l.h0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0283l.s0(iH0);
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue3 = ((Integer) list.get(i6)).intValue();
            c0283l.s0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void R(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c0283l.t0((jLongValue >> 63) ^ (jLongValue << 1), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iJ0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iJ0 += C0283l.j0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0283l.s0(iJ0);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c0283l.u0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i4++;
        }
    }

    public static void S(int i3, List list, L l3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l3.getClass();
        boolean z3 = list instanceof F;
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                String str = (String) list.get(i4);
                c0283l.r0(i3, 2);
                int i5 = c0283l.f3227i;
                try {
                    int iH0 = C0283l.h0(str.length() * 3);
                    int iH02 = C0283l.h0(str.length());
                    byte[] bArr = c0283l.f3225g;
                    int i6 = c0283l.f3226h;
                    if (iH02 == iH0) {
                        int i7 = i5 + iH02;
                        c0283l.f3227i = i7;
                        int iM = r0.f3247a.m(str, bArr, i7, i6 - i7);
                        c0283l.f3227i = i5;
                        c0283l.s0((iM - i5) - iH02);
                        c0283l.f3227i = iM;
                    } else {
                        c0283l.s0(r0.b(str));
                        int i8 = c0283l.f3227i;
                        c0283l.f3227i = r0.f3247a.m(str, bArr, i8, i6 - i8);
                    }
                } catch (q0 e) {
                    c0283l.f3227i = i5;
                    C0283l.f3222j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(A.f3128a);
                    try {
                        c0283l.s0(bytes.length);
                        c0283l.l0(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e3) {
                        throw new C0147k(e3);
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0147k(e4);
                }
            }
            return;
        }
        F f2 = (F) list;
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object objC = f2.c(i9);
            if (objC instanceof String) {
                String str2 = (String) objC;
                c0283l.r0(i3, 2);
                int i10 = c0283l.f3227i;
                try {
                    int iH03 = C0283l.h0(str2.length() * 3);
                    int iH04 = C0283l.h0(str2.length());
                    byte[] bArr2 = c0283l.f3225g;
                    int i11 = c0283l.f3226h;
                    if (iH04 == iH03) {
                        int i12 = i10 + iH04;
                        c0283l.f3227i = i12;
                        int iM2 = r0.f3247a.m(str2, bArr2, i12, i11 - i12);
                        c0283l.f3227i = i10;
                        c0283l.s0((iM2 - i10) - iH04);
                        c0283l.f3227i = iM2;
                    } else {
                        c0283l.s0(r0.b(str2));
                        int i13 = c0283l.f3227i;
                        c0283l.f3227i = r0.f3247a.m(str2, bArr2, i13, i11 - i13);
                    }
                } catch (q0 e5) {
                    c0283l.f3227i = i10;
                    C0283l.f3222j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(A.f3128a);
                    try {
                        c0283l.s0(bytes2.length);
                        c0283l.l0(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new C0147k(e6);
                    }
                } catch (IndexOutOfBoundsException e7) {
                    throw new C0147k(e7);
                }
            } else {
                AbstractC0280i abstractC0280i = (AbstractC0280i) objC;
                c0283l.r0(i3, 2);
                c0283l.s0(abstractC0280i.size());
                C0279h c0279h = (C0279h) abstractC0280i;
                c0283l.l0(c0279h.f3202i, c0279h.l(), c0279h.size());
            }
        }
    }

    public static void T(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0283l.r0(i3, 0);
                c0283l.s0(iIntValue);
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iH0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iH0 += C0283l.h0(((Integer) list.get(i5)).intValue());
        }
        c0283l.s0(iH0);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c0283l.s0(((Integer) list.get(i6)).intValue());
        }
    }

    public static void U(int i3, List list, L l3, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0283l c0283l = (C0283l) l3.f3148a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0283l.t0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0283l.r0(i3, 2);
        int iJ0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iJ0 += C0283l.j0(((Long) list.get(i5)).longValue());
        }
        c0283l.s0(iJ0);
        while (i4 < list.size()) {
            c0283l.u0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    public static int a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0283l.N(i3) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF0 = C0283l.f0(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iF0 += C0283l.P((AbstractC0280i) list.get(i4));
        }
        return iF0;
    }

    public static int d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0294x) {
            AbstractC0294x abstractC0294x = (AbstractC0294x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0294x.j(0);
            throw null;
        }
        int iX = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iX += C0283l.X(((Integer) list.get(i3)).intValue());
        }
        return iX;
    }

    public static int f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0283l.S(i3) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0283l.T(i3) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i3, List list, c0 c0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iV += C0283l.V(i3, (AbstractC0272a) list.get(i4), c0Var);
        }
        return iV;
    }

    public static int k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0294x) {
            AbstractC0294x abstractC0294x = (AbstractC0294x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0294x.j(0);
            throw null;
        }
        int iX = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iX += C0283l.X(((Integer) list.get(i3)).intValue());
        }
        return iX;
    }

    public static int m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof J) {
            J j3 = (J) list;
            if (size <= 0) {
                return 0;
            }
            j3.j(0);
            throw null;
        }
        int iJ0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ0 += C0283l.j0(((Long) list.get(i3)).longValue());
        }
        return iJ0;
    }

    public static int o(int i3, Object obj, c0 c0Var) {
        int iF0 = C0283l.f0(i3);
        int iB = ((AbstractC0272a) obj).b(c0Var);
        return C0283l.h0(iB) + iB + iF0;
    }

    public static int p(int i3, List list, c0 c0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF0 = C0283l.f0(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int iB = ((AbstractC0272a) list.get(i4)).b(c0Var);
            iF0 += C0283l.h0(iB) + iB;
        }
        return iF0;
    }

    public static int q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0294x) {
            AbstractC0294x abstractC0294x = (AbstractC0294x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0294x.j(0);
            throw null;
        }
        int iH0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iH0 += C0283l.h0((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iH0;
    }

    public static int s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof J) {
            J j3 = (J) list;
            if (size <= 0) {
                return 0;
            }
            j3.j(0);
            throw null;
        }
        int iJ0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iJ0 += C0283l.j0((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ0;
    }

    public static int u(int i3, List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iF0 = C0283l.f0(i3) * size;
        if (list instanceof F) {
            F f2 = (F) list;
            while (i4 < size) {
                Object objC = f2.c(i4);
                iF0 = (objC instanceof AbstractC0280i ? C0283l.P((AbstractC0280i) objC) : C0283l.e0((String) objC)) + iF0;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iF0 = (obj instanceof AbstractC0280i ? C0283l.P((AbstractC0280i) obj) : C0283l.e0((String) obj)) + iF0;
                i4++;
            }
        }
        return iF0;
    }

    public static int v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0294x) {
            AbstractC0294x abstractC0294x = (AbstractC0294x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0294x.j(0);
            throw null;
        }
        int iH0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iH0 += C0283l.h0(((Integer) list.get(i3)).intValue());
        }
        return iH0;
    }

    public static int x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0283l.f0(i3) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof J) {
            J j3 = (J) list;
            if (size <= 0) {
                return 0;
            }
            j3.j(0);
            throw null;
        }
        int iJ0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iJ0 += C0283l.j0(((Long) list.get(i3)).longValue());
        }
        return iJ0;
    }

    public static Object z(Object obj, int i3, List list, Object obj2, g0 g0Var) {
        return obj2;
    }
}
