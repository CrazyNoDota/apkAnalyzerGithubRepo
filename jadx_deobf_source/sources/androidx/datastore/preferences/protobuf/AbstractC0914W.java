package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.W */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0914W {

    /* JADX INFO: renamed from: a */
    public static final Class f2555a;

    /* JADX INFO: renamed from: b */
    public static final C0925d0 f2556b;

    /* JADX INFO: renamed from: c */
    public static final C0925d0 f2557c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C0910S c0910s = C0910S.f2545c;
        C0925d0 c0925d0 = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f2555a = cls;
        try {
            C0910S c0910s2 = C0910S.f2545c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                c0925d0 = (C0925d0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f2556b = c0925d0;
        f2557c = new C0925d0();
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
    /* JADX INFO: renamed from: A */
    public static void m1874A(C0925d0 c0925d0, Object obj, Object obj2) {
        c0925d0.getClass();
        AbstractC0957v abstractC0957v = (AbstractC0957v) obj;
        C0923c0 c0923c0 = abstractC0957v.unknownFields;
        C0923c0 c0923c02 = ((AbstractC0957v) obj2).unknownFields;
        C0923c0 c0923c03 = C0923c0.f2575f;
        if (!c0923c03.equals(c0923c02)) {
            if (c0923c03.equals(c0923c0)) {
                int i3 = c0923c0.f2576a + c0923c02.f2576a;
                int[] iArrCopyOf = Arrays.copyOf(c0923c0.f2577b, i3);
                System.arraycopy(c0923c02.f2577b, 0, iArrCopyOf, c0923c0.f2576a, c0923c02.f2576a);
                Object[] objArrCopyOf = Arrays.copyOf(c0923c0.f2578c, i3);
                System.arraycopy(c0923c02.f2578c, 0, objArrCopyOf, c0923c0.f2576a, c0923c02.f2576a);
                c0923c0 = new C0923c0(i3, iArrCopyOf, objArrCopyOf, true);
            } else {
                c0923c0.getClass();
                if (!c0923c02.equals(c0923c03)) {
                    if (!c0923c0.f2580e) {
                        throw new UnsupportedOperationException();
                    }
                    int i4 = c0923c0.f2576a + c0923c02.f2576a;
                    c0923c0.m1933a(i4);
                    System.arraycopy(c0923c02.f2577b, 0, c0923c0.f2577b, c0923c0.f2576a, c0923c02.f2576a);
                    System.arraycopy(c0923c02.f2578c, 0, c0923c0.f2578c, c0923c0.f2576a, c0923c02.f2576a);
                    c0923c0.f2576a = i4;
                }
            }
        }
        abstractC0957v.unknownFields = c0923c0;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m1875B(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: C */
    public static void m1876C(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2078o1(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Boolean) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5++;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2076m1(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
            i4++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m1877D(int i3, List list, C0897E c0897e) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0897e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0940l) c0897e.f2515a).m2079p1(i3, (C0930g) list.get(i4));
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m1878E(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                double dDoubleValue = ((Double) list.get(i4)).doubleValue();
                c0940l.getClass();
                c0940l.m2083t1(Double.doubleToRawLongBits(dDoubleValue), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Double) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 8;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2084u1(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m1879F(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2085v1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2064j1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2064j1 += C0940l.m2064j1(((Integer) list.get(i5)).intValue());
        }
        c0940l.m2066B1(iM2064j1);
        while (i4 < list.size()) {
            c0940l.m2086w1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m1880G(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2081r1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 4;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2082s1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m1881H(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2083t1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 8;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2084u1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m1882I(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                float fFloatValue = ((Float) list.get(i4)).floatValue();
                c0940l.getClass();
                c0940l.m2081r1(i3, Float.floatToRawIntBits(fFloatValue));
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Float) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 4;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2082s1(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
            i4++;
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m1883J(int i3, List list, C0897E c0897e, InterfaceC0913V interfaceC0913V) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0897e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            c0897e.m1808h(i3, list.get(i4), interfaceC0913V);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m1884K(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2085v1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2064j1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2064j1 += C0940l.m2064j1(((Integer) list.get(i5)).intValue());
        }
        c0940l.m2066B1(iM2064j1);
        while (i4 < list.size()) {
            c0940l.m2086w1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m1885L(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2067C1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2064j1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2064j1 += C0940l.m2064j1(((Long) list.get(i5)).longValue());
        }
        c0940l.m2066B1(iM2064j1);
        while (i4 < list.size()) {
            c0940l.m2068D1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m1886M(int i3, List list, C0897E c0897e, InterfaceC0913V interfaceC0913V) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0897e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            c0897e.m1811k(i3, list.get(i4), interfaceC0913V);
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m1887N(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2081r1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Integer) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 4;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2082s1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m1888O(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2083t1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            ((Long) list.get(i6)).getClass();
            Logger logger = C0940l.f2622f;
            i5 += 8;
        }
        c0940l.m2066B1(i5);
        while (i4 < list.size()) {
            c0940l.m2084u1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m1889P(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                c0940l.m2065A1(i3, (iIntValue >> 31) ^ (iIntValue << 1));
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2062h1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            iM2062h1 += C0940l.m2062h1((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0940l.m2066B1(iM2062h1);
        while (i4 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i4)).intValue();
            c0940l.m2066B1((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i4++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m1890Q(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                c0940l.m2067C1((jLongValue >> 63) ^ (jLongValue << 1), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2064j1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long jLongValue2 = ((Long) list.get(i5)).longValue();
            iM2064j1 += C0940l.m2064j1((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0940l.m2066B1(iM2064j1);
        while (i4 < list.size()) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            c0940l.m2068D1((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i4++;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m1891R(int i3, List list, C0897E c0897e) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c0897e.getClass();
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0940l) c0897e.f2515a).m2087x1((String) list.get(i4), i3);
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m1892S(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2065A1(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2062h1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2062h1 += C0940l.m2062h1(((Integer) list.get(i5)).intValue());
        }
        c0940l.m2066B1(iM2062h1);
        while (i4 < list.size()) {
            c0940l.m2066B1(((Integer) list.get(i4)).intValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m1893T(int i3, List list, C0897E c0897e, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0940l c0940l = (C0940l) c0897e.f2515a;
        int i4 = 0;
        if (!z3) {
            while (i4 < list.size()) {
                c0940l.m2067C1(((Long) list.get(i4)).longValue(), i3);
                i4++;
            }
            return;
        }
        c0940l.m2089z1(i3, 2);
        int iM2064j1 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iM2064j1 += C0940l.m2064j1(((Long) list.get(i5)).longValue());
        }
        c0940l.m2066B1(iM2064j1);
        while (i4 < list.size()) {
            c0940l.m2068D1(((Long) list.get(i4)).longValue());
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m1894a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0940l.m2044P0(i3) * size;
    }

    /* JADX INFO: renamed from: b */
    public static int m1895b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: c */
    public static int m1896c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2060f1 = C0940l.m2060f1(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int size2 = ((C0930g) list.get(i4)).size();
            iM2060f1 += C0940l.m2062h1(size2) + size2;
        }
        return iM2060f1;
    }

    /* JADX INFO: renamed from: d */
    public static int m1897d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1898e(list);
    }

    /* JADX INFO: renamed from: e */
    public static int m1898e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2064j1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2064j1 += C0940l.m2064j1(((Integer) list.get(i3)).intValue());
        }
        return iM2064j1;
    }

    /* JADX INFO: renamed from: f */
    public static int m1899f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0940l.m2048T0(i3) * size;
    }

    /* JADX INFO: renamed from: g */
    public static int m1900g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m1901h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0940l.m2049U0(i3) * size;
    }

    /* JADX INFO: renamed from: i */
    public static int m1902i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m1903j(int i3, List list, InterfaceC0913V interfaceC0913V) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2051W0 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iM2051W0 += C0940l.m2051W0(i3, (AbstractC0918a) list.get(i4), interfaceC0913V);
        }
        return iM2051W0;
    }

    /* JADX INFO: renamed from: k */
    public static int m1904k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1905l(list);
    }

    /* JADX INFO: renamed from: l */
    public static int m1905l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2064j1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2064j1 += C0940l.m2064j1(((Integer) list.get(i3)).intValue());
        }
        return iM2064j1;
    }

    /* JADX INFO: renamed from: m */
    public static int m1906m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * list.size()) + m1907n(list);
    }

    /* JADX INFO: renamed from: n */
    public static int m1907n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2064j1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2064j1 += C0940l.m2064j1(((Long) list.get(i3)).longValue());
        }
        return iM2064j1;
    }

    /* JADX INFO: renamed from: o */
    public static int m1908o(int i3, Object obj, InterfaceC0913V interfaceC0913V) {
        int iM2060f1 = C0940l.m2060f1(i3);
        int iMo1929a = ((AbstractC0918a) obj).mo1929a(interfaceC0913V);
        return C0940l.m2062h1(iMo1929a) + iMo1929a + iM2060f1;
    }

    /* JADX INFO: renamed from: p */
    public static int m1909p(int i3, List list, InterfaceC0913V interfaceC0913V) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2060f1 = C0940l.m2060f1(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int iMo1929a = ((AbstractC0918a) list.get(i4)).mo1929a(interfaceC0913V);
            iM2060f1 += C0940l.m2062h1(iMo1929a) + iMo1929a;
        }
        return iM2060f1;
    }

    /* JADX INFO: renamed from: q */
    public static int m1910q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1911r(list);
    }

    /* JADX INFO: renamed from: r */
    public static int m1911r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2062h1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iM2062h1 += C0940l.m2062h1((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM2062h1;
    }

    /* JADX INFO: renamed from: s */
    public static int m1912s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1913t(list);
    }

    /* JADX INFO: renamed from: t */
    public static int m1913t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2064j1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = ((Long) list.get(i3)).longValue();
            iM2064j1 += C0940l.m2064j1((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iM2064j1;
    }

    /* JADX INFO: renamed from: u */
    public static int m1914u(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2060f1 = C0940l.m2060f1(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            if (obj instanceof C0930g) {
                int size2 = ((C0930g) obj).size();
                iM2060f1 = C0940l.m2062h1(size2) + size2 + iM2060f1;
            } else {
                iM2060f1 = C0940l.m2059e1((String) obj) + iM2060f1;
            }
        }
        return iM2060f1;
    }

    /* JADX INFO: renamed from: v */
    public static int m1915v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1916w(list);
    }

    /* JADX INFO: renamed from: w */
    public static int m1916w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2062h1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2062h1 += C0940l.m2062h1(((Integer) list.get(i3)).intValue());
        }
        return iM2062h1;
    }

    /* JADX INFO: renamed from: x */
    public static int m1917x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0940l.m2060f1(i3) * size) + m1918y(list);
    }

    /* JADX INFO: renamed from: y */
    public static int m1918y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2064j1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iM2064j1 += C0940l.m2064j1(((Long) list.get(i3)).longValue());
        }
        return iM2064j1;
    }

    /* JADX INFO: renamed from: z */
    public static Object m1919z(Object obj, int i3, InterfaceC0958w interfaceC0958w, Object obj2, C0925d0 c0925d0) {
        return obj2;
    }
}
