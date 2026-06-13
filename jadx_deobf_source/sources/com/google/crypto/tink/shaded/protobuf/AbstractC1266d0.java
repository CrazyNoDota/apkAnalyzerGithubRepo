package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0938k;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1266d0 {

    /* JADX INFO: renamed from: a */
    public static final Class f3333a;

    /* JADX INFO: renamed from: b */
    public static final C1272g0 f3334b;

    /* JADX INFO: renamed from: c */
    public static final C1272g0 f3335c;

    /* JADX INFO: renamed from: d */
    public static final C1272g0 f3336d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f3333a = cls;
        f3334b = m2748A(false);
        f3335c = m2748A(true);
        f3336d = new C1272g0();
    }

    /* JADX INFO: renamed from: A */
    public static C1272g0 m2748A(boolean z3) {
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
            return (C1272g0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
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
    /* JADX INFO: renamed from: B */
    public static void m2749B(C1272g0 c1272g0, Object obj, Object obj2) {
        c1272g0.getClass();
        AbstractC1299w abstractC1299w = (AbstractC1299w) obj;
        C1270f0 c1270f0 = abstractC1299w.unknownFields;
        C1270f0 c1270f02 = ((AbstractC1299w) obj2).unknownFields;
        C1270f0 c1270f03 = C1270f0.f3338f;
        if (!c1270f03.equals(c1270f02)) {
            if (c1270f03.equals(c1270f0)) {
                int i3 = c1270f0.f3339a + c1270f02.f3339a;
                int[] iArrCopyOf = Arrays.copyOf(c1270f0.f3340b, i3);
                System.arraycopy(c1270f02.f3340b, 0, iArrCopyOf, c1270f0.f3339a, c1270f02.f3339a);
                Object[] objArrCopyOf = Arrays.copyOf(c1270f0.f3341c, i3);
                System.arraycopy(c1270f02.f3341c, 0, objArrCopyOf, c1270f0.f3339a, c1270f02.f3339a);
                c1270f0 = new C1270f0(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                c1270f0.getClass();
                if (!c1270f02.equals(c1270f03)) {
                    if (!c1270f0.f3343e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = c1270f0.f3339a + c1270f02.f3339a;
                    c1270f0.m2797a(i4);
                    System.arraycopy(c1270f02.f3340b, 0, c1270f0.f3340b, c1270f0.f3339a, c1270f02.f3339a);
                    System.arraycopy(c1270f02.f3341c, 0, c1270f0.f3341c, c1270f0.f3339a, c1270f02.f3339a);
                    c1270f0.f3339a = i4;
                }
            }
        }
        abstractC1299w.unknownFields = c1270f0;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m2750C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: D */
    public static void m2751D(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                boolean zBooleanValue = ((Boolean) list.get(i4)).booleanValue();
                c1281l.m2860r0(i3, 0);
                c1281l.m2853k0(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Boolean) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5++;
        }
        c1281l.m2861s0(i5);
        for (int i7 = 0; i7 < list.size(); i7++) {
            c1281l.m2853k0(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m2752E(int i3, List list, C1245L c1245l) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1245l.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            AbstractC1275i abstractC1275i = (AbstractC1275i) list.get(i4);
            C1281l c1281l = (C1281l) c1245l.f3290a;
            c1281l.m2860r0(i3, 2);
            c1281l.m2861s0(abstractC1275i.size());
            C1273h c1273h = (C1273h) abstractC1275i;
            c1281l.m2854l0(c1273h.f3346i, c1273h.mo2803l(), c1273h.size());
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m2753F(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                double dDoubleValue = ((Double) list.get(i4)).doubleValue();
                c1281l.getClass();
                c1281l.m2857o0(Double.doubleToRawLongBits(dDoubleValue), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 8;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2858p0(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m2754G(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c1281l.m2860r0(i3, 0);
                c1281l.m2859q0(iIntValue);
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2840X = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2840X += C1281l.m2840X(((Integer) list.get(i5)).intValue());
        }
        c1281l.m2861s0(iM2840X);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1281l.m2859q0(((Integer) list.get(i6)).intValue());
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m2755H(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2855m0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 4;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2856n0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m2756I(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2857o0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 8;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2858p0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m2757J(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                float fFloatValue = ((Float) list.get(i4)).floatValue();
                c1281l.getClass();
                c1281l.m2855m0(i3, Float.floatToRawIntBits(fFloatValue));
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 4;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2856n0(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m2758K(int i3, List list, C1245L c1245l, InterfaceC1264c0 interfaceC1264c0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1245l.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            c1245l.m2659h(i3, list.get(i4), interfaceC1264c0);
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m2759L(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c1281l.m2860r0(i3, 0);
                c1281l.m2859q0(iIntValue);
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2840X = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2840X += C1281l.m2840X(((Integer) list.get(i5)).intValue());
        }
        c1281l.m2861s0(iM2840X);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1281l.m2859q0(((Integer) list.get(i6)).intValue());
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m2760M(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2862t0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2852j0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2852j0 += C1281l.m2852j0(((Long) list.get(i5)).longValue());
        }
        c1281l.m2861s0(iM2852j0);
        while (i4 < list.size()) {
            c1281l.m2863u0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m2761N(int i3, List list, C1245L c1245l, InterfaceC1264c0 interfaceC1264c0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1245l.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            c1245l.m2662k(i3, list.get(i4), interfaceC1264c0);
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m2762O(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2855m0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 4;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2856n0(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m2763P(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2857o0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C1281l.f3368j;
            i5 += 8;
        }
        c1281l.m2861s0(i5);
        while (i4 < list.size()) {
            c1281l.m2858p0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m2764Q(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c1281l.m2860r0(i3, 0);
                c1281l.m2861s0((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2850h0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            iM2850h0 += C1281l.m2850h0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c1281l.m2861s0(iM2850h0);
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue3 = ((Integer) list.get(i6)).intValue();
            c1281l.m2861s0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m2765R(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c1281l.m2862t0((jLongValue >> 63) ^ (jLongValue << 1), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2852j0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iM2852j0 += C1281l.m2852j0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c1281l.m2861s0(iM2852j0);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c1281l.m2863u0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i4++;
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m2766S(int i3, List list, C1245L c1245l) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1245l.getClass();
        boolean z3 = list instanceof InterfaceC1239F;
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                String str = (String) list.get(i4);
                c1281l.m2860r0(i3, 2);
                int i5 = c1281l.f3373i;
                try {
                    int iM2850h0 = C1281l.m2850h0(str.length() * 3);
                    int iM2850h02 = C1281l.m2850h0(str.length());
                    byte[] bArr = c1281l.f3371g;
                    int i6 = c1281l.f3372h;
                    if (iM2850h02 == iM2850h0) {
                        int i7 = i5 + iM2850h02;
                        c1281l.f3373i = i7;
                        int iMo1046m = AbstractC1294r0.f3394a.mo1046m(str, bArr, i7, i6 - i7);
                        c1281l.f3373i = i5;
                        c1281l.m2861s0((iMo1046m - i5) - iM2850h02);
                        c1281l.f3373i = iMo1046m;
                    } else {
                        c1281l.m2861s0(AbstractC1294r0.m2910b(str));
                        int i8 = c1281l.f3373i;
                        c1281l.f3373i = AbstractC1294r0.f3394a.mo1046m(str, bArr, i8, i6 - i8);
                    }
                } catch (C1292q0 e) {
                    c1281l.f3373i = i5;
                    C1281l.f3368j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(AbstractC1234A.f3270a);
                    try {
                        c1281l.m2861s0(bytes.length);
                        c1281l.m2854l0(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e3) {
                        throw new C0938k(e3);
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0938k(e4);
                }
            }
            return;
        }
        InterfaceC1239F interfaceC1239F = (InterfaceC1239F) list;
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object objMo2640c = interfaceC1239F.mo2640c(i9);
            if (objMo2640c instanceof String) {
                String str2 = (String) objMo2640c;
                c1281l.m2860r0(i3, 2);
                int i10 = c1281l.f3373i;
                try {
                    int iM2850h03 = C1281l.m2850h0(str2.length() * 3);
                    int iM2850h04 = C1281l.m2850h0(str2.length());
                    byte[] bArr2 = c1281l.f3371g;
                    int i11 = c1281l.f3372h;
                    if (iM2850h04 == iM2850h03) {
                        int i12 = i10 + iM2850h04;
                        c1281l.f3373i = i12;
                        int iMo1046m2 = AbstractC1294r0.f3394a.mo1046m(str2, bArr2, i12, i11 - i12);
                        c1281l.f3373i = i10;
                        c1281l.m2861s0((iMo1046m2 - i10) - iM2850h04);
                        c1281l.f3373i = iMo1046m2;
                    } else {
                        c1281l.m2861s0(AbstractC1294r0.m2910b(str2));
                        int i13 = c1281l.f3373i;
                        c1281l.f3373i = AbstractC1294r0.f3394a.mo1046m(str2, bArr2, i13, i11 - i13);
                    }
                } catch (C1292q0 e5) {
                    c1281l.f3373i = i10;
                    C1281l.f3368j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(AbstractC1234A.f3270a);
                    try {
                        c1281l.m2861s0(bytes2.length);
                        c1281l.m2854l0(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new C0938k(e6);
                    }
                } catch (IndexOutOfBoundsException e7) {
                    throw new C0938k(e7);
                }
            } else {
                AbstractC1275i abstractC1275i = (AbstractC1275i) objMo2640c;
                c1281l.m2860r0(i3, 2);
                c1281l.m2861s0(abstractC1275i.size());
                C1273h c1273h = (C1273h) abstractC1275i;
                c1281l.m2854l0(c1273h.f3346i, c1273h.mo2803l(), c1273h.size());
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m2767T(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        if (!z3) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c1281l.m2860r0(i3, 0);
                c1281l.m2861s0(iIntValue);
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2850h0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2850h0 += C1281l.m2850h0(((Integer) list.get(i5)).intValue());
        }
        c1281l.m2861s0(iM2850h0);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1281l.m2861s0(((Integer) list.get(i6)).intValue());
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m2768U(int i3, List list, C1245L c1245l, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1281l c1281l = (C1281l) c1245l.f3290a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c1281l.m2862t0(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c1281l.m2860r0(i3, 2);
        int iM2852j0 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2852j0 += C1281l.m2852j0(((Long) list.get(i5)).longValue());
        }
        c1281l.m2861s0(iM2852j0);
        while (i4 < list.size()) {
            c1281l.m2863u0(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m2769a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1281l.m2830N(i3) * size;
    }

    /* JADX INFO: renamed from: b */
    public static int m2770b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: c */
    public static int m2771c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2848f0 = C1281l.m2848f0(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iM2848f0 += C1281l.m2832P((AbstractC1275i) list.get(i4));
        }
        return iM2848f0;
    }

    /* JADX INFO: renamed from: d */
    public static int m2772d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2773e(list);
    }

    /* JADX INFO: renamed from: e */
    public static int m2773e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1300x) {
            AbstractC1300x abstractC1300x = (AbstractC1300x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1300x.m2939j(0);
            throw null;
        }
        int iM2840X = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2840X += C1281l.m2840X(((Integer) list.get(i3)).intValue());
        }
        return iM2840X;
    }

    /* JADX INFO: renamed from: f */
    public static int m2774f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1281l.m2835S(i3) * size;
    }

    /* JADX INFO: renamed from: g */
    public static int m2775g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m2776h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1281l.m2836T(i3) * size;
    }

    /* JADX INFO: renamed from: i */
    public static int m2777i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m2778j(int i3, List list, InterfaceC1264c0 interfaceC1264c0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2838V = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM2838V += C1281l.m2838V(i3, (AbstractC1259a) list.get(i4), interfaceC1264c0);
        }
        return iM2838V;
    }

    /* JADX INFO: renamed from: k */
    public static int m2779k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2780l(list);
    }

    /* JADX INFO: renamed from: l */
    public static int m2780l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1300x) {
            AbstractC1300x abstractC1300x = (AbstractC1300x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1300x.m2939j(0);
            throw null;
        }
        int iM2840X = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2840X += C1281l.m2840X(((Integer) list.get(i3)).intValue());
        }
        return iM2840X;
    }

    /* JADX INFO: renamed from: m */
    public static int m2781m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * list.size()) + m2782n(list);
    }

    /* JADX INFO: renamed from: n */
    public static int m2782n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1243J) {
            AbstractC1243J abstractC1243J = (AbstractC1243J) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1243J.m2649j(0);
            throw null;
        }
        int iM2852j0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2852j0 += C1281l.m2852j0(((Long) list.get(i3)).longValue());
        }
        return iM2852j0;
    }

    /* JADX INFO: renamed from: o */
    public static int m2783o(int i3, Object obj, InterfaceC1264c0 interfaceC1264c0) {
        int iM2848f0 = C1281l.m2848f0(i3);
        int iMo2735b = ((AbstractC1259a) obj).mo2735b(interfaceC1264c0);
        return C1281l.m2850h0(iMo2735b) + iMo2735b + iM2848f0;
    }

    /* JADX INFO: renamed from: p */
    public static int m2784p(int i3, List list, InterfaceC1264c0 interfaceC1264c0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2848f0 = C1281l.m2848f0(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int iMo2735b = ((AbstractC1259a) list.get(i4)).mo2735b(interfaceC1264c0);
            iM2848f0 += C1281l.m2850h0(iMo2735b) + iMo2735b;
        }
        return iM2848f0;
    }

    /* JADX INFO: renamed from: q */
    public static int m2785q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2786r(list);
    }

    /* JADX INFO: renamed from: r */
    public static int m2786r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1300x) {
            AbstractC1300x abstractC1300x = (AbstractC1300x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1300x.m2939j(0);
            throw null;
        }
        int iM2850h0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iM2850h0 += C1281l.m2850h0((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM2850h0;
    }

    /* JADX INFO: renamed from: s */
    public static int m2787s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2788t(list);
    }

    /* JADX INFO: renamed from: t */
    public static int m2788t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1243J) {
            AbstractC1243J abstractC1243J = (AbstractC1243J) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1243J.m2649j(0);
            throw null;
        }
        int iM2852j0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iM2852j0 += C1281l.m2852j0((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM2852j0;
    }

    /* JADX INFO: renamed from: u */
    public static int m2789u(int i3, List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int iM2848f0 = C1281l.m2848f0(i3) * size;
        if (list instanceof InterfaceC1239F) {
            InterfaceC1239F interfaceC1239F = (InterfaceC1239F) list;
            while (i4 < size) {
                Object objMo2640c = interfaceC1239F.mo2640c(i4);
                iM2848f0 = (objMo2640c instanceof AbstractC1275i ? C1281l.m2832P((AbstractC1275i) objMo2640c) : C1281l.m2847e0((String) objMo2640c)) + iM2848f0;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                iM2848f0 = (obj instanceof AbstractC1275i ? C1281l.m2832P((AbstractC1275i) obj) : C1281l.m2847e0((String) obj)) + iM2848f0;
                i4++;
            }
        }
        return iM2848f0;
    }

    /* JADX INFO: renamed from: v */
    public static int m2790v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2791w(list);
    }

    /* JADX INFO: renamed from: w */
    public static int m2791w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1300x) {
            AbstractC1300x abstractC1300x = (AbstractC1300x) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1300x.m2939j(0);
            throw null;
        }
        int iM2850h0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2850h0 += C1281l.m2850h0(((Integer) list.get(i3)).intValue());
        }
        return iM2850h0;
    }

    /* JADX INFO: renamed from: x */
    public static int m2792x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1281l.m2848f0(i3) * size) + m2793y(list);
    }

    /* JADX INFO: renamed from: y */
    public static int m2793y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1243J) {
            AbstractC1243J abstractC1243J = (AbstractC1243J) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1243J.m2649j(0);
            throw null;
        }
        int iM2852j0 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2852j0 += C1281l.m2852j0(((Long) list.get(i3)).longValue());
        }
        return iM2852j0;
    }

    /* JADX INFO: renamed from: z */
    public static Object m2794z(Object obj, int i3, List list, Object obj2, C1272g0 c1272g0) {
        return obj2;
    }
}
