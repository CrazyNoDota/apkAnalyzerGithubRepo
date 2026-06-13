package androidx.datastore.preferences.protobuf;

import com.google.crypto.tink.shaded.protobuf.C1235B;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p045M.C0510k;
import p090Z0.AbstractC0870d;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0905M implements InterfaceC0913V {

    /* JADX INFO: renamed from: n */
    public static final int[] f2525n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f2526o = AbstractC0935i0.m1992i();

    /* JADX INFO: renamed from: a */
    public final int[] f2527a;

    /* JADX INFO: renamed from: b */
    public final Object[] f2528b;

    /* JADX INFO: renamed from: c */
    public final int f2529c;

    /* JADX INFO: renamed from: d */
    public final int f2530d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0918a f2531e;

    /* JADX INFO: renamed from: f */
    public final boolean f2532f;

    /* JADX INFO: renamed from: g */
    public final int[] f2533g;

    /* JADX INFO: renamed from: h */
    public final int f2534h;

    /* JADX INFO: renamed from: i */
    public final int f2535i;

    /* JADX INFO: renamed from: j */
    public final C0907O f2536j;

    /* JADX INFO: renamed from: k */
    public final C0894B f2537k;

    /* JADX INFO: renamed from: l */
    public final C0925d0 f2538l;

    /* JADX INFO: renamed from: m */
    public final C0901I f2539m;

    public C0905M(int[] iArr, Object[] objArr, int i3, int i4, AbstractC0918a abstractC0918a, int[] iArr2, int i5, int i6, C0907O c0907o, C0894B c0894b, C0925d0 c0925d0, C0946o c0946o, C0901I c0901i) {
        this.f2527a = iArr;
        this.f2528b = objArr;
        this.f2529c = i3;
        this.f2530d = i4;
        this.f2532f = abstractC0918a instanceof AbstractC0957v;
        this.f2533g = iArr2;
        this.f2534h = i5;
        this.f2535i = i6;
        this.f2536j = c0907o;
        this.f2537k = c0894b;
        this.f2538l = c0925d0;
        this.f2531e = abstractC0918a;
        this.f2539m = c0901i;
    }

    /* JADX INFO: renamed from: A */
    public static long m1827A(long j3, Object obj) {
        return ((Long) AbstractC0935i0.f2611c.m1967h(j3, obj)).longValue();
    }

    /* JADX INFO: renamed from: G */
    public static Field m1828G(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: L */
    public static int m1829L(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m1830p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0957v) {
            return ((AbstractC0957v) obj).m2104i();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.C0905M m1831x(androidx.datastore.preferences.protobuf.C0912U r33, androidx.datastore.preferences.protobuf.C0907O r34, androidx.datastore.preferences.protobuf.C0894B r35, androidx.datastore.preferences.protobuf.C0925d0 r36, androidx.datastore.preferences.protobuf.C0946o r37, androidx.datastore.preferences.protobuf.C0901I r38) {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.m1831x(androidx.datastore.preferences.protobuf.U, androidx.datastore.preferences.protobuf.O, androidx.datastore.preferences.protobuf.B, androidx.datastore.preferences.protobuf.d0, androidx.datastore.preferences.protobuf.o, androidx.datastore.preferences.protobuf.I):androidx.datastore.preferences.protobuf.M");
    }

    /* JADX INFO: renamed from: y */
    public static long m1832y(int i3) {
        return i3 & 1048575;
    }

    /* JADX INFO: renamed from: z */
    public static int m1833z(long j3, Object obj) {
        return ((Integer) AbstractC0935i0.f2611c.m1967h(j3, obj)).intValue();
    }

    /* JADX INFO: renamed from: B */
    public final int m1834B(int i3) {
        if (i3 < this.f2529c || i3 > this.f2530d) {
            return -1;
        }
        int[] iArr = this.f2527a;
        int length = (iArr.length / 3) - 1;
        int i4 = 0;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = iArr[i6];
            if (i3 == i7) {
                return i6;
            }
            if (i3 < i7) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    public final void m1835C(Object obj, long j3, C0936j c0936j, InterfaceC0913V interfaceC0913V, C0944n c0944n) throws C0960y {
        int iMo1578C;
        this.f2537k.getClass();
        InterfaceC0958w interfaceC0958wM1798b = C0894B.m1798b(j3, obj);
        int i3 = c0936j.f2617b;
        if ((i3 & 7) != 3) {
            throw C0961z.m2111b();
        }
        do {
            AbstractC0957v abstractC0957vMo1847c = interfaceC0913V.mo1847c();
            c0936j.m2019b(abstractC0957vMo1847c, interfaceC0913V, c0944n);
            interfaceC0913V.mo1848d(abstractC0957vMo1847c);
            ((C0911T) interfaceC0958wM1798b).add(abstractC0957vMo1847c);
            AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
            if (abstractC0870d.mo1586g() || c0936j.f2619d != 0) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == i3);
        c0936j.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: D */
    public final void m1836D(Object obj, int i3, C0936j c0936j, InterfaceC0913V interfaceC0913V, C0944n c0944n) throws C0961z {
        int iMo1578C;
        this.f2537k.getClass();
        InterfaceC0958w interfaceC0958wM1798b = C0894B.m1798b(i3 & 1048575, obj);
        int i4 = c0936j.f2617b;
        if ((i4 & 7) != 2) {
            throw C0961z.m2111b();
        }
        do {
            AbstractC0957v abstractC0957vMo1847c = interfaceC0913V.mo1847c();
            c0936j.m2021d(abstractC0957vMo1847c, interfaceC0913V, c0944n);
            interfaceC0913V.mo1848d(abstractC0957vMo1847c);
            ((C0911T) interfaceC0958wM1798b).add(abstractC0957vMo1847c);
            AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
            if (abstractC0870d.mo1586g() || c0936j.f2619d != 0) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == i4);
        c0936j.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: E */
    public final void m1837E(int i3, C0936j c0936j, Object obj) throws C0960y, C1235B {
        if ((536870912 & i3) != 0) {
            c0936j.m2016P(2);
            AbstractC0935i0.m1998o(i3 & 1048575, obj, ((AbstractC0870d) c0936j.f2620e).mo1577B());
        } else if (!this.f2532f) {
            AbstractC0935i0.m1998o(i3 & 1048575, obj, c0936j.m2025h());
        } else {
            c0936j.m2016P(2);
            AbstractC0935i0.m1998o(i3 & 1048575, obj, ((AbstractC0870d) c0936j.f2620e).mo1576A());
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m1838F(int i3, C0936j c0936j, Object obj) throws C0960y, C1235B {
        boolean z3 = (536870912 & i3) != 0;
        C0894B c0894b = this.f2537k;
        if (z3) {
            c0894b.getClass();
            c0936j.m2009I(C0894B.m1798b(i3 & 1048575, obj), true);
        } else {
            c0894b.getClass();
            c0936j.m2009I(C0894B.m1798b(i3 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m1839H(int i3, Object obj) {
        int i4 = this.f2527a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        AbstractC0935i0.m1996m((1 << (i4 >>> 20)) | AbstractC0935i0.f2611c.m1965f(j3, obj), j3, obj);
    }

    /* JADX INFO: renamed from: I */
    public final void m1840I(Object obj, int i3, int i4) {
        AbstractC0935i0.m1996m(i3, this.f2527a[i4 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: J */
    public final void m1841J(Object obj, int i3, AbstractC0918a abstractC0918a) {
        f2526o.putObject(obj, m1843M(i3) & 1048575, abstractC0918a);
        m1839H(i3, obj);
    }

    /* JADX INFO: renamed from: K */
    public final void m1842K(Object obj, int i3, int i4, AbstractC0918a abstractC0918a) {
        f2526o.putObject(obj, m1843M(i4) & 1048575, abstractC0918a);
        m1840I(obj, i3, i4);
    }

    /* JADX INFO: renamed from: M */
    public final int m1843M(int i3) {
        return this.f2527a[i3 + 1];
    }

    /* JADX INFO: renamed from: N */
    public final void m1844N(Object obj, C0897E c0897e) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr = this.f2527a;
        int length = iArr.length;
        Unsafe unsafe = f2526o;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < length) {
            int iM1843M = m1843M(i10);
            int i11 = iArr[i10];
            int iM1829L = m1829L(iM1843M);
            if (iM1829L <= 17) {
                int i12 = iArr[i10 + 2];
                int i13 = i12 & i7;
                if (i13 != i8) {
                    i9 = i13 == i7 ? 0 : unsafe.getInt(obj, i13);
                    i8 = i13;
                }
                i3 = i8;
                i4 = i9;
                i5 = 1 << (i12 >>> 20);
            } else {
                i3 = i8;
                i4 = i9;
                i5 = 0;
            }
            long j3 = iM1843M & i7;
            switch (iM1829L) {
                case 0:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1803c(i11, AbstractC0935i0.f2611c.mo1946d(j3, obj));
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 1:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1807g(i11, AbstractC0935i0.f2611c.mo1947e(j3, obj));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 2:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1810j(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 3:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1817q(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 4:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1809i(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 5:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1806f(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1805e(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1801a(i11, AbstractC0935i0.f2611c.mo1945c(j3, obj));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ((C0940l) c0897e.f2515a).m2087x1((String) object, i11);
                        } else {
                            c0897e.m1802b(i11, (C0930g) object);
                        }
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 9:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1811k(i11, unsafe.getObject(obj, j3), m1857m(i10));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 10:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1802b(i11, (C0930g) unsafe.getObject(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 11:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1816p(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 12:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1804d(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 13:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1812l(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 14:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1813m(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 15:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1814n(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 16:
                    i6 = i3;
                    if (m1859o(obj, i10, i6, i4, i5)) {
                        c0897e.m1815o(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 17:
                    i6 = i3;
                    if (m1859o(obj, i10, i3, i4, i5)) {
                        c0897e.m1808h(i11, unsafe.getObject(obj, j3), m1857m(i10));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 18:
                    AbstractC0914W.m1878E(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 19:
                    AbstractC0914W.m1882I(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 20:
                    AbstractC0914W.m1885L(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 21:
                    AbstractC0914W.m1893T(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 22:
                    AbstractC0914W.m1884K(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 23:
                    AbstractC0914W.m1881H(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 24:
                    AbstractC0914W.m1880G(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 25:
                    AbstractC0914W.m1876C(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 26:
                    AbstractC0914W.m1891R(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e);
                    break;
                case 27:
                    AbstractC0914W.m1886M(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, m1857m(i10));
                    break;
                case 28:
                    AbstractC0914W.m1877D(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e);
                    break;
                case 29:
                    AbstractC0914W.m1892S(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 30:
                    AbstractC0914W.m1879F(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 31:
                    AbstractC0914W.m1887N(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 32:
                    AbstractC0914W.m1888O(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 33:
                    AbstractC0914W.m1889P(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 34:
                    AbstractC0914W.m1890Q(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, false);
                    break;
                case 35:
                    AbstractC0914W.m1878E(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 36:
                    AbstractC0914W.m1882I(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 37:
                    AbstractC0914W.m1885L(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 38:
                    AbstractC0914W.m1893T(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 39:
                    AbstractC0914W.m1884K(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 40:
                    AbstractC0914W.m1881H(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 41:
                    AbstractC0914W.m1880G(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 42:
                    AbstractC0914W.m1876C(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 43:
                    AbstractC0914W.m1892S(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 44:
                    AbstractC0914W.m1879F(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 45:
                    AbstractC0914W.m1887N(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 46:
                    AbstractC0914W.m1888O(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 47:
                    AbstractC0914W.m1889P(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 48:
                    AbstractC0914W.m1890Q(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, true);
                    break;
                case 49:
                    AbstractC0914W.m1883J(iArr[i10], (List) unsafe.getObject(obj, j3), c0897e, m1857m(i10));
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j3);
                    if (object2 != null) {
                        int i14 = 2;
                        Object obj2 = this.f2528b[(i10 / 3) * 2];
                        this.f2539m.getClass();
                        C0898F c0898f = ((C0899G) obj2).f2519a;
                        C0940l c0940l = (C0940l) c0897e.f2515a;
                        c0940l.getClass();
                        for (Map.Entry entry : ((C0900H) object2).entrySet()) {
                            c0940l.m2089z1(i11, i14);
                            c0940l.m2066B1(C0899G.m1818a(c0898f, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0950q.m2092b(c0940l, c0898f.f2516a, 1, key);
                            C0950q.m2092b(c0940l, c0898f.f2517b, 2, value);
                            i14 = 2;
                        }
                    }
                    break;
                case 51:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1803c(i11, ((Double) AbstractC0935i0.f2611c.m1967h(j3, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1807g(i11, ((Float) AbstractC0935i0.f2611c.m1967h(j3, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1810j(m1827A(j3, obj), i11);
                    }
                    break;
                case 54:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1817q(m1827A(j3, obj), i11);
                    }
                    break;
                case 55:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1809i(i11, m1833z(j3, obj));
                    }
                    break;
                case 56:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1806f(m1827A(j3, obj), i11);
                    }
                    break;
                case 57:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1805e(i11, m1833z(j3, obj));
                    }
                    break;
                case 58:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1801a(i11, ((Boolean) AbstractC0935i0.f2611c.m1967h(j3, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m1860q(obj, i11, i10)) {
                        Object object3 = unsafe.getObject(obj, j3);
                        if (object3 instanceof String) {
                            ((C0940l) c0897e.f2515a).m2087x1((String) object3, i11);
                        } else {
                            c0897e.m1802b(i11, (C0930g) object3);
                        }
                    }
                    break;
                case 60:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1811k(i11, unsafe.getObject(obj, j3), m1857m(i10));
                    }
                    break;
                case 61:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1802b(i11, (C0930g) unsafe.getObject(obj, j3));
                    }
                    break;
                case 62:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1816p(i11, m1833z(j3, obj));
                    }
                    break;
                case 63:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1804d(i11, m1833z(j3, obj));
                    }
                    break;
                case 64:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1812l(i11, m1833z(j3, obj));
                    }
                    break;
                case 65:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1813m(m1827A(j3, obj), i11);
                    }
                    break;
                case 66:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1814n(i11, m1833z(j3, obj));
                    }
                    break;
                case 67:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1815o(m1827A(j3, obj), i11);
                    }
                    break;
                case 68:
                    if (m1860q(obj, i11, i10)) {
                        c0897e.m1808h(i11, unsafe.getObject(obj, j3), m1857m(i10));
                    }
                    break;
            }
            i6 = i3;
            i10 += 3;
            i8 = i6;
            i9 = i4;
            i7 = 1048575;
        }
        this.f2538l.getClass();
        ((AbstractC0957v) obj).unknownFields.m1936d(c0897e);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo1845a(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.mo1845a(java.lang.Object):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: b */
    public final void mo1846b(Object obj, Object obj2) {
        if (!m1830p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f2527a;
            if (i3 >= iArr.length) {
                AbstractC0914W.m1874A(this.f2538l, obj, obj2);
                return;
            }
            int iM1843M = m1843M(i3);
            long j3 = 1048575 & iM1843M;
            int i4 = iArr[i3];
            switch (m1829L(iM1843M)) {
                case 0:
                    if (m1858n(i3, obj2)) {
                        AbstractC0933h0 abstractC0933h0 = AbstractC0935i0.f2611c;
                        abstractC0933h0.mo1950l(obj, j3, abstractC0933h0.mo1946d(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 1:
                    if (m1858n(i3, obj2)) {
                        AbstractC0933h0 abstractC0933h02 = AbstractC0935i0.f2611c;
                        abstractC0933h02.mo1951m(obj, j3, abstractC0933h02.mo1947e(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 2:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1997n(obj, j3, AbstractC0935i0.f2611c.m1966g(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 3:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1997n(obj, j3, AbstractC0935i0.f2611c.m1966g(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 4:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case 5:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1997n(obj, j3, AbstractC0935i0.f2611c.m1966g(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m1858n(i3, obj2)) {
                        AbstractC0933h0 abstractC0933h03 = AbstractC0935i0.f2611c;
                        abstractC0933h03.mo1948j(obj, j3, abstractC0933h03.mo1945c(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1998o(j3, obj, AbstractC0935i0.f2611c.m1967h(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 9:
                    m1863t(obj, i3, obj2);
                    break;
                case 10:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1998o(j3, obj, AbstractC0935i0.f2611c.m1967h(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 11:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case 12:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case 13:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case 14:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1997n(obj, j3, AbstractC0935i0.f2611c.m1966g(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 15:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1996m(AbstractC0935i0.f2611c.m1965f(j3, obj2), j3, obj);
                        m1839H(i3, obj);
                    }
                    break;
                case 16:
                    if (m1858n(i3, obj2)) {
                        AbstractC0935i0.m1997n(obj, j3, AbstractC0935i0.f2611c.m1966g(j3, obj2));
                        m1839H(i3, obj);
                    }
                    break;
                case 17:
                    m1863t(obj, i3, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f2537k.getClass();
                    AbstractC0933h0 abstractC0933h04 = AbstractC0935i0.f2611c;
                    InterfaceC0958w interfaceC0958wM1869i = (InterfaceC0958w) abstractC0933h04.m1967h(j3, obj);
                    InterfaceC0958w interfaceC0958w = (InterfaceC0958w) abstractC0933h04.m1967h(j3, obj2);
                    C0911T c0911t = (C0911T) interfaceC0958wM1869i;
                    int i5 = c0911t.f2550h;
                    int i6 = ((C0911T) interfaceC0958w).f2550h;
                    if (i5 > 0 && i6 > 0) {
                        if (!((AbstractC0920b) interfaceC0958wM1869i).f2572f) {
                            interfaceC0958wM1869i = c0911t.m1869i(i6 + i5);
                        }
                        ((AbstractC0920b) interfaceC0958wM1869i).addAll(interfaceC0958w);
                    }
                    if (i5 > 0) {
                        interfaceC0958w = interfaceC0958wM1869i;
                    }
                    AbstractC0935i0.m1998o(j3, obj, interfaceC0958w);
                    break;
                case 50:
                    Class cls = AbstractC0914W.f2555a;
                    AbstractC0933h0 abstractC0933h05 = AbstractC0935i0.f2611c;
                    Object objM1967h = abstractC0933h05.m1967h(j3, obj);
                    Object objM1967h2 = abstractC0933h05.m1967h(j3, obj2);
                    this.f2539m.getClass();
                    AbstractC0935i0.m1998o(j3, obj, C0901I.m1822b(objM1967h, objM1967h2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m1860q(obj2, i4, i3)) {
                        AbstractC0935i0.m1998o(j3, obj, AbstractC0935i0.f2611c.m1967h(j3, obj2));
                        m1840I(obj, i4, i3);
                    }
                    break;
                case 60:
                    m1864u(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m1860q(obj2, i4, i3)) {
                        AbstractC0935i0.m1998o(j3, obj, AbstractC0935i0.f2611c.m1967h(j3, obj2));
                        m1840I(obj, i4, i3);
                    }
                    break;
                case 68:
                    m1864u(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: c */
    public final AbstractC0957v mo1847c() {
        this.f2536j.getClass();
        return ((AbstractC0957v) this.f2531e).m2106k();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1848d(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.mo1848d(java.lang.Object):void");
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: e */
    public final void mo1849e(Object obj, C0936j c0936j, C0944n c0944n) throws Throwable {
        c0944n.getClass();
        if (m1830p(obj)) {
            m1861r(this.f2538l, obj, c0936j, c0944n);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: f */
    public final void mo1850f(Object obj, C0897E c0897e) throws IOException {
        c0897e.getClass();
        m1844N(obj, c0897e);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo1851g(androidx.datastore.preferences.protobuf.AbstractC0957v r12) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.mo1851g(androidx.datastore.preferences.protobuf.v):int");
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: h */
    public final int mo1852h(AbstractC0957v abstractC0957v) {
        int i3;
        int i4;
        int i5;
        int iM2046R0;
        int iM2045Q0;
        int iM1902i;
        int iM2060f1;
        int iM2062h1;
        Unsafe unsafe = f2526o;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f2527a;
            if (i9 >= iArr.length) {
                this.f2538l.getClass();
                return abstractC0957v.unknownFields.m1934b() + i10;
            }
            int iM1843M = m1843M(i9);
            int iM1829L = m1829L(iM1843M);
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 2];
            int i13 = i12 & i6;
            if (iM1829L <= 17) {
                if (i13 != i7) {
                    i8 = i13 == i6 ? 0 : unsafe.getInt(abstractC0957v, i13);
                    i7 = i13;
                }
                i3 = i7;
                i4 = i8;
                i5 = 1 << (i12 >>> 20);
            } else {
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            long j3 = iM1843M & i6;
            if (iM1829L >= EnumC0952r.f2644g.m2094a()) {
                EnumC0952r.f2645h.m2094a();
            }
            switch (iM1829L) {
                case 0:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2046R0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 1:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2050V0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 2:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2053Y0(unsafe.getLong(abstractC0957v, j3), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 3:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2063i1(unsafe.getLong(abstractC0957v, j3), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 4:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2052X0(i11, unsafe.getInt(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 5:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2049U0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2048T0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2044P0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        Object object = unsafe.getObject(abstractC0957v, j3);
                        iM2045Q0 = object instanceof C0930g ? C0940l.m2045Q0(i11, (C0930g) object) : C0940l.m2058d1((String) object, i11);
                        i10 = iM2045Q0 + i10;
                    }
                    break;
                case 9:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = AbstractC0914W.m1908o(i11, unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                        i10 += iM2046R0;
                    }
                    break;
                case 10:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2045Q0(i11, (C0930g) unsafe.getObject(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 11:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2061g1(i11, unsafe.getInt(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 12:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2047S0(i11, unsafe.getInt(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 13:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2054Z0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 14:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2055a1(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 15:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2056b1(i11, unsafe.getInt(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 16:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2057c1(unsafe.getLong(abstractC0957v, j3), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 17:
                    if (m1859o(abstractC0957v, i9, i3, i4, i5)) {
                        iM2046R0 = C0940l.m2051W0(i11, (AbstractC0918a) unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                        i10 += iM2046R0;
                    }
                    break;
                case 18:
                    iM2046R0 = AbstractC0914W.m1901h(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 19:
                    iM2046R0 = AbstractC0914W.m1899f(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 20:
                    iM2046R0 = AbstractC0914W.m1906m(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 21:
                    iM2046R0 = AbstractC0914W.m1917x(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 22:
                    iM2046R0 = AbstractC0914W.m1904k(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 23:
                    iM2046R0 = AbstractC0914W.m1901h(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 24:
                    iM2046R0 = AbstractC0914W.m1899f(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 25:
                    iM2046R0 = AbstractC0914W.m1894a(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 26:
                    iM2046R0 = AbstractC0914W.m1914u(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 27:
                    iM2046R0 = AbstractC0914W.m1909p(i11, (List) unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                    i10 += iM2046R0;
                    break;
                case 28:
                    iM2046R0 = AbstractC0914W.m1896c(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 29:
                    iM2046R0 = AbstractC0914W.m1915v(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 30:
                    iM2046R0 = AbstractC0914W.m1897d(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 31:
                    iM2046R0 = AbstractC0914W.m1899f(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 32:
                    iM2046R0 = AbstractC0914W.m1901h(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 33:
                    iM2046R0 = AbstractC0914W.m1910q(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 34:
                    iM2046R0 = AbstractC0914W.m1912s(i11, (List) unsafe.getObject(abstractC0957v, j3));
                    i10 += iM2046R0;
                    break;
                case 35:
                    iM1902i = AbstractC0914W.m1902i((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 36:
                    iM1902i = AbstractC0914W.m1900g((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 37:
                    iM1902i = AbstractC0914W.m1907n((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 38:
                    iM1902i = AbstractC0914W.m1918y((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 39:
                    iM1902i = AbstractC0914W.m1905l((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 40:
                    iM1902i = AbstractC0914W.m1902i((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 41:
                    iM1902i = AbstractC0914W.m1900g((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 42:
                    iM1902i = AbstractC0914W.m1895b((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 43:
                    iM1902i = AbstractC0914W.m1916w((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 44:
                    iM1902i = AbstractC0914W.m1898e((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 45:
                    iM1902i = AbstractC0914W.m1900g((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 46:
                    iM1902i = AbstractC0914W.m1902i((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 47:
                    iM1902i = AbstractC0914W.m1911r((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 48:
                    iM1902i = AbstractC0914W.m1913t((List) unsafe.getObject(abstractC0957v, j3));
                    if (iM1902i > 0) {
                        iM2060f1 = C0940l.m2060f1(i11);
                        iM2062h1 = C0940l.m2062h1(iM1902i);
                        i10 += iM2062h1 + iM2060f1 + iM1902i;
                    }
                    break;
                case 49:
                    iM2046R0 = AbstractC0914W.m1903j(i11, (List) unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                    i10 += iM2046R0;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC0957v, j3);
                    Object obj = this.f2528b[(i9 / 3) * 2];
                    this.f2539m.getClass();
                    iM2046R0 = C0901I.m1821a(object2, i11, obj);
                    i10 += iM2046R0;
                    break;
                case 51:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2046R0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 52:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2050V0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 53:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2053Y0(m1827A(j3, abstractC0957v), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 54:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2063i1(m1827A(j3, abstractC0957v), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 55:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2052X0(i11, m1833z(j3, abstractC0957v));
                        i10 += iM2046R0;
                    }
                    break;
                case 56:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2049U0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 57:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2048T0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 58:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2044P0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 59:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        Object object3 = unsafe.getObject(abstractC0957v, j3);
                        iM2045Q0 = object3 instanceof C0930g ? C0940l.m2045Q0(i11, (C0930g) object3) : C0940l.m2058d1((String) object3, i11);
                        i10 = iM2045Q0 + i10;
                    }
                    break;
                case 60:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = AbstractC0914W.m1908o(i11, unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                        i10 += iM2046R0;
                    }
                    break;
                case 61:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2045Q0(i11, (C0930g) unsafe.getObject(abstractC0957v, j3));
                        i10 += iM2046R0;
                    }
                    break;
                case 62:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2061g1(i11, m1833z(j3, abstractC0957v));
                        i10 += iM2046R0;
                    }
                    break;
                case 63:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2047S0(i11, m1833z(j3, abstractC0957v));
                        i10 += iM2046R0;
                    }
                    break;
                case 64:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2054Z0(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 65:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2055a1(i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 66:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2056b1(i11, m1833z(j3, abstractC0957v));
                        i10 += iM2046R0;
                    }
                    break;
                case 67:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2057c1(m1827A(j3, abstractC0957v), i11);
                        i10 += iM2046R0;
                    }
                    break;
                case 68:
                    if (m1860q(abstractC0957v, i11, i9)) {
                        iM2046R0 = C0940l.m2051W0(i11, (AbstractC0918a) unsafe.getObject(abstractC0957v, j3), m1857m(i9));
                        i10 += iM2046R0;
                    }
                    break;
            }
            i9 += 3;
            i7 = i3;
            i8 = i4;
            i6 = 1048575;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0913V
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo1853i(androidx.datastore.preferences.protobuf.AbstractC0957v r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.mo1853i(androidx.datastore.preferences.protobuf.v, java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1854j(AbstractC0957v abstractC0957v, Object obj, int i3) {
        return m1858n(i3, abstractC0957v) == m1858n(i3, obj);
    }

    /* JADX INFO: renamed from: k */
    public final void m1855k(Object obj, int i3, Object obj2) {
        int i4 = this.f2527a[i3];
        if (AbstractC0935i0.f2611c.m1967h(m1843M(i3) & 1048575, obj) == null) {
            return;
        }
        m1856l(i3);
    }

    /* JADX INFO: renamed from: l */
    public final void m1856l(int i3) {
        if (this.f2528b[((i3 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC0913V m1857m(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f2528b;
        InterfaceC0913V interfaceC0913V = (InterfaceC0913V) objArr[i4];
        if (interfaceC0913V != null) {
            return interfaceC0913V;
        }
        InterfaceC0913V interfaceC0913VM1867a = C0910S.f2545c.m1867a((Class) objArr[i4 + 1]);
        objArr[i4] = interfaceC0913VM1867a;
        return interfaceC0913VM1867a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1858n(int i3, Object obj) {
        int i4 = this.f2527a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & AbstractC0935i0.f2611c.m1965f(j3, obj)) != 0;
        }
        int iM1843M = m1843M(i3);
        long j4 = iM1843M & 1048575;
        switch (m1829L(iM1843M)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC0935i0.f2611c.mo1946d(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC0935i0.f2611c.mo1947e(j4, obj)) != 0;
            case 2:
                return AbstractC0935i0.f2611c.m1966g(j4, obj) != 0;
            case 3:
                return AbstractC0935i0.f2611c.m1966g(j4, obj) != 0;
            case 4:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case 5:
                return AbstractC0935i0.f2611c.m1966g(j4, obj) != 0;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return AbstractC0935i0.f2611c.mo1945c(j4, obj);
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                Object objM1967h = AbstractC0935i0.f2611c.m1967h(j4, obj);
                if (objM1967h instanceof String) {
                    return !((String) objM1967h).isEmpty();
                }
                if (objM1967h instanceof C0930g) {
                    return !C0930g.f2589h.equals(objM1967h);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC0935i0.f2611c.m1967h(j4, obj) != null;
            case 10:
                return !C0930g.f2589h.equals(AbstractC0935i0.f2611c.m1967h(j4, obj));
            case 11:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case 12:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case 13:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case 14:
                return AbstractC0935i0.f2611c.m1966g(j4, obj) != 0;
            case 15:
                return AbstractC0935i0.f2611c.m1965f(j4, obj) != 0;
            case 16:
                return AbstractC0935i0.f2611c.m1966g(j4, obj) != 0;
            case 17:
                return AbstractC0935i0.f2611c.m1967h(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1859o(Object obj, int i3, int i4, int i5, int i6) {
        return i4 == 1048575 ? m1858n(i3, obj) : (i5 & i6) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m1860q(Object obj, int i3, int i4) {
        return AbstractC0935i0.f2611c.m1965f((long) (this.f2527a[i4 + 2] & 1048575), obj) == i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x064b A[Catch: all -> 0x025f, TryCatch #5 {all -> 0x025f, blocks: (B:122:0x0646, B:124:0x064b, B:125:0x0650, B:69:0x025a, B:72:0x0262, B:73:0x0275, B:74:0x0288, B:75:0x029b, B:76:0x02ae, B:77:0x02c7, B:78:0x02da, B:79:0x02ed, B:80:0x0300, B:81:0x0313, B:82:0x0326, B:83:0x0339, B:84:0x034c, B:85:0x035f, B:86:0x0372, B:87:0x0385, B:88:0x0398, B:89:0x03ab, B:90:0x03be, B:91:0x03d7, B:92:0x03ea, B:93:0x03fd, B:94:0x0411, B:95:0x0419, B:96:0x042c, B:97:0x043f, B:98:0x0452, B:99:0x0465, B:100:0x0478, B:101:0x048b, B:102:0x049e, B:103:0x04b1, B:104:0x04ca, B:105:0x04e0, B:106:0x04f6, B:107:0x050d, B:108:0x0524, B:109:0x053d, B:110:0x0553, B:111:0x0566, B:112:0x057f, B:113:0x058a, B:114:0x05a2, B:115:0x05b9, B:116:0x05d0, B:117:0x05e6, B:118:0x05fc, B:119:0x0611, B:120:0x0629), top: B:152:0x0646 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0656 A[SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1861r(androidx.datastore.preferences.protobuf.C0925d0 r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C0936j r22, androidx.datastore.preferences.protobuf.C0944n r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.m1861r(androidx.datastore.preferences.protobuf.d0, java.lang.Object, androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.n):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        r0.mo1587j(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1862s(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C0944n r12, androidx.datastore.preferences.protobuf.C0936j r13) throws androidx.datastore.preferences.protobuf.C0960y, com.google.crypto.tink.shaded.protobuf.C1235B {
        /*
            r8 = this;
            int r10 = r8.m1843M(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.h0 r10 = androidx.datastore.preferences.protobuf.AbstractC0935i0.f2611c
            java.lang.Object r10 = r10.m1967h(r0, r9)
            androidx.datastore.preferences.protobuf.I r2 = r8.f2539m
            if (r10 != 0) goto L20
            r2.getClass()
            androidx.datastore.preferences.protobuf.H r10 = androidx.datastore.preferences.protobuf.C0900H.f2520g
            androidx.datastore.preferences.protobuf.H r10 = r10.m1820b()
            androidx.datastore.preferences.protobuf.AbstractC0935i0.m1998o(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.H r3 = (androidx.datastore.preferences.protobuf.C0900H) r3
            boolean r3 = r3.f2521f
            if (r3 != 0) goto L37
            androidx.datastore.preferences.protobuf.H r3 = androidx.datastore.preferences.protobuf.C0900H.f2520g
            androidx.datastore.preferences.protobuf.H r3 = r3.m1820b()
            androidx.datastore.preferences.protobuf.C0901I.m1822b(r3, r10)
            androidx.datastore.preferences.protobuf.AbstractC0935i0.m1998o(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            androidx.datastore.preferences.protobuf.H r10 = (androidx.datastore.preferences.protobuf.C0900H) r10
            androidx.datastore.preferences.protobuf.G r11 = (androidx.datastore.preferences.protobuf.C0899G) r11
            androidx.datastore.preferences.protobuf.F r9 = r11.f2519a
            r11 = 2
            r13.m2016P(r11)
            java.lang.Object r0 = r13.f2620e
            Z0.d r0 = (p090Z0.AbstractC0870d) r0
            int r1 = r0.mo1579D()
            int r1 = r0.mo1589l(r1)
            java.lang.String r2 = ""
            M.k r3 = r9.f2518c
            r4 = r3
        L55:
            int r5 = r13.m2018a()     // Catch: java.lang.Throwable -> L79
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9b
            boolean r6 = r0.mo1586g()     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L65
            goto L9b
        L65:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L7b
            boolean r5 = r13.m2017Q()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            if (r5 == 0) goto L73
            goto L55
        L73:
            androidx.datastore.preferences.protobuf.z r5 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            throw r5     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
        L79:
            r9 = move-exception
            goto La2
        L7b:
            androidx.datastore.preferences.protobuf.o0 r5 = r9.f2517b     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            java.lang.Object r4 = r13.m2033p(r5, r6, r12)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            goto L55
        L86:
            androidx.datastore.preferences.protobuf.m0 r5 = r9.f2516a     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            r6 = 0
            java.lang.Object r2 = r13.m2033p(r5, r6, r6)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0960y -> L8e
            goto L55
        L8e:
            boolean r5 = r13.m2017Q()     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L95
            goto L55
        L95:
            androidx.datastore.preferences.protobuf.z r9 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L79
            throw r9     // Catch: java.lang.Throwable -> L79
        L9b:
            r10.put(r2, r4)     // Catch: java.lang.Throwable -> L79
            r0.mo1587j(r1)
            return
        La2:
            r0.mo1587j(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0905M.m1862s(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.n, androidx.datastore.preferences.protobuf.j):void");
    }

    /* JADX INFO: renamed from: t */
    public final void m1863t(Object obj, int i3, Object obj2) {
        if (m1858n(i3, obj2)) {
            long jM1843M = m1843M(i3) & 1048575;
            Unsafe unsafe = f2526o;
            Object object = unsafe.getObject(obj2, jM1843M);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f2527a[i3] + " is present but null: " + obj2);
            }
            InterfaceC0913V interfaceC0913VM1857m = m1857m(i3);
            if (!m1858n(i3, obj)) {
                if (m1830p(object)) {
                    AbstractC0957v abstractC0957vMo1847c = interfaceC0913VM1857m.mo1847c();
                    interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c, object);
                    unsafe.putObject(obj, jM1843M, abstractC0957vMo1847c);
                } else {
                    unsafe.putObject(obj, jM1843M, object);
                }
                m1839H(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM1843M);
            if (!m1830p(object2)) {
                AbstractC0957v abstractC0957vMo1847c2 = interfaceC0913VM1857m.mo1847c();
                interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c2, object2);
                unsafe.putObject(obj, jM1843M, abstractC0957vMo1847c2);
                object2 = abstractC0957vMo1847c2;
            }
            interfaceC0913VM1857m.mo1846b(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m1864u(Object obj, int i3, Object obj2) {
        int[] iArr = this.f2527a;
        int i4 = iArr[i3];
        if (m1860q(obj2, i4, i3)) {
            long jM1843M = m1843M(i3) & 1048575;
            Unsafe unsafe = f2526o;
            Object object = unsafe.getObject(obj2, jM1843M);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
            }
            InterfaceC0913V interfaceC0913VM1857m = m1857m(i3);
            if (!m1860q(obj, i4, i3)) {
                if (m1830p(object)) {
                    AbstractC0957v abstractC0957vMo1847c = interfaceC0913VM1857m.mo1847c();
                    interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c, object);
                    unsafe.putObject(obj, jM1843M, abstractC0957vMo1847c);
                } else {
                    unsafe.putObject(obj, jM1843M, object);
                }
                m1840I(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM1843M);
            if (!m1830p(object2)) {
                AbstractC0957v abstractC0957vMo1847c2 = interfaceC0913VM1857m.mo1847c();
                interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c2, object2);
                unsafe.putObject(obj, jM1843M, abstractC0957vMo1847c2);
                object2 = abstractC0957vMo1847c2;
            }
            interfaceC0913VM1857m.mo1846b(object2, object);
        }
    }

    /* JADX INFO: renamed from: v */
    public final Object m1865v(int i3, Object obj) {
        InterfaceC0913V interfaceC0913VM1857m = m1857m(i3);
        long jM1843M = m1843M(i3) & 1048575;
        if (!m1858n(i3, obj)) {
            return interfaceC0913VM1857m.mo1847c();
        }
        Object object = f2526o.getObject(obj, jM1843M);
        if (m1830p(object)) {
            return object;
        }
        AbstractC0957v abstractC0957vMo1847c = interfaceC0913VM1857m.mo1847c();
        if (object != null) {
            interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c, object);
        }
        return abstractC0957vMo1847c;
    }

    /* JADX INFO: renamed from: w */
    public final Object m1866w(Object obj, int i3, int i4) {
        InterfaceC0913V interfaceC0913VM1857m = m1857m(i4);
        if (!m1860q(obj, i3, i4)) {
            return interfaceC0913VM1857m.mo1847c();
        }
        Object object = f2526o.getObject(obj, m1843M(i4) & 1048575);
        if (m1830p(object)) {
            return object;
        }
        AbstractC0957v abstractC0957vMo1847c = interfaceC0913VM1857m.mo1847c();
        if (object != null) {
            interfaceC0913VM1857m.mo1846b(abstractC0957vMo1847c, object);
        }
        return abstractC0957vMo1847c;
    }
}
