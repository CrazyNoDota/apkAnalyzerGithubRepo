package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class M implements V {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2407n = new int[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Unsafe f2408o = i0.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2412d;
    public final AbstractC0137a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f2414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O f2417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f2418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f2419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final I f2420m;

    public M(int[] iArr, Object[] objArr, int i3, int i4, AbstractC0137a abstractC0137a, int[] iArr2, int i5, int i6, O o3, B b3, d0 d0Var, C0151o c0151o, I i7) {
        this.f2409a = iArr;
        this.f2410b = objArr;
        this.f2411c = i3;
        this.f2412d = i4;
        this.f2413f = abstractC0137a instanceof AbstractC0157v;
        this.f2414g = iArr2;
        this.f2415h = i5;
        this.f2416i = i6;
        this.f2417j = o3;
        this.f2418k = b3;
        this.f2419l = d0Var;
        this.e = abstractC0137a;
        this.f2420m = i7;
    }

    public static long A(long j3, Object obj) {
        return ((Long) i0.f2489c.h(j3, obj)).longValue();
    }

    public static Field G(Class cls, String str) {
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

    public static int L(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0157v) {
            return ((AbstractC0157v) obj).i();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.M x(androidx.datastore.preferences.protobuf.U r33, androidx.datastore.preferences.protobuf.O r34, androidx.datastore.preferences.protobuf.B r35, androidx.datastore.preferences.protobuf.d0 r36, androidx.datastore.preferences.protobuf.C0151o r37, androidx.datastore.preferences.protobuf.I r38) {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.x(androidx.datastore.preferences.protobuf.U, androidx.datastore.preferences.protobuf.O, androidx.datastore.preferences.protobuf.B, androidx.datastore.preferences.protobuf.d0, androidx.datastore.preferences.protobuf.o, androidx.datastore.preferences.protobuf.I):androidx.datastore.preferences.protobuf.M");
    }

    public static long y(int i3) {
        return i3 & 1048575;
    }

    public static int z(long j3, Object obj) {
        return ((Integer) i0.f2489c.h(j3, obj)).intValue();
    }

    public final int B(int i3) {
        if (i3 < this.f2411c || i3 > this.f2412d) {
            return -1;
        }
        int[] iArr = this.f2409a;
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

    public final void C(Object obj, long j3, C0146j c0146j, V v3, C0150n c0150n) throws C0160y {
        int iC;
        this.f2418k.getClass();
        InterfaceC0158w interfaceC0158wB = B.b(j3, obj);
        int i3 = c0146j.f2494b;
        if ((i3 & 7) != 3) {
            throw C0161z.b();
        }
        do {
            AbstractC0157v abstractC0157vC = v3.c();
            c0146j.b(abstractC0157vC, v3, c0150n);
            v3.d(abstractC0157vC);
            ((T) interfaceC0158wB).add(abstractC0157vC);
            Z0.d dVar = (Z0.d) c0146j.e;
            if (dVar.g() || c0146j.f2496d != 0) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == i3);
        c0146j.f2496d = iC;
    }

    public final void D(Object obj, int i3, C0146j c0146j, V v3, C0150n c0150n) throws C0161z {
        int iC;
        this.f2418k.getClass();
        InterfaceC0158w interfaceC0158wB = B.b(i3 & 1048575, obj);
        int i4 = c0146j.f2494b;
        if ((i4 & 7) != 2) {
            throw C0161z.b();
        }
        do {
            AbstractC0157v abstractC0157vC = v3.c();
            c0146j.d(abstractC0157vC, v3, c0150n);
            v3.d(abstractC0157vC);
            ((T) interfaceC0158wB).add(abstractC0157vC);
            Z0.d dVar = (Z0.d) c0146j.e;
            if (dVar.g() || c0146j.f2496d != 0) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == i4);
        c0146j.f2496d = iC;
    }

    public final void E(int i3, C0146j c0146j, Object obj) throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        if ((536870912 & i3) != 0) {
            c0146j.P(2);
            i0.o(i3 & 1048575, obj, ((Z0.d) c0146j.e).B());
        } else if (!this.f2413f) {
            i0.o(i3 & 1048575, obj, c0146j.h());
        } else {
            c0146j.P(2);
            i0.o(i3 & 1048575, obj, ((Z0.d) c0146j.e).A());
        }
    }

    public final void F(int i3, C0146j c0146j, Object obj) throws C0160y, com.google.crypto.tink.shaded.protobuf.B {
        boolean z3 = (536870912 & i3) != 0;
        B b3 = this.f2418k;
        if (z3) {
            b3.getClass();
            c0146j.I(B.b(i3 & 1048575, obj), true);
        } else {
            b3.getClass();
            c0146j.I(B.b(i3 & 1048575, obj), false);
        }
    }

    public final void H(int i3, Object obj) {
        int i4 = this.f2409a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        i0.m((1 << (i4 >>> 20)) | i0.f2489c.f(j3, obj), j3, obj);
    }

    public final void I(Object obj, int i3, int i4) {
        i0.m(i3, this.f2409a[i4 + 2] & 1048575, obj);
    }

    public final void J(Object obj, int i3, AbstractC0137a abstractC0137a) {
        f2408o.putObject(obj, M(i3) & 1048575, abstractC0137a);
        H(i3, obj);
    }

    public final void K(Object obj, int i3, int i4, AbstractC0137a abstractC0137a) {
        f2408o.putObject(obj, M(i4) & 1048575, abstractC0137a);
        I(obj, i3, i4);
    }

    public final int M(int i3) {
        return this.f2409a[i3 + 1];
    }

    public final void N(Object obj, E e) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr = this.f2409a;
        int length = iArr.length;
        Unsafe unsafe = f2408o;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < length) {
            int iM = M(i10);
            int i11 = iArr[i10];
            int iL = L(iM);
            if (iL <= 17) {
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
            long j3 = iM & i7;
            switch (iL) {
                case 0:
                    i6 = i3;
                    if (o(obj, i10, i6, i4, i5)) {
                        e.c(i11, i0.f2489c.d(j3, obj));
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 1:
                    i6 = i3;
                    if (o(obj, i10, i6, i4, i5)) {
                        e.g(i11, i0.f2489c.e(j3, obj));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.j(unsafe.getLong(obj, j3), i11);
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.q(unsafe.getLong(obj, j3), i11);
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.i(i11, unsafe.getInt(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.f(unsafe.getLong(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    i6 = i3;
                    if (o(obj, i10, i6, i4, i5)) {
                        e.e(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    i6 = i3;
                    if (o(obj, i10, i6, i4, i5)) {
                        e.a(i11, i0.f2489c.c(j3, obj));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    i6 = i3;
                    if (o(obj, i10, i6, i4, i5)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ((C0148l) e.f2397a).x1((String) object, i11);
                        } else {
                            e.b(i11, (C0143g) object);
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.k(i11, unsafe.getObject(obj, j3), m(i10));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.b(i11, (C0143g) unsafe.getObject(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.p(i11, unsafe.getInt(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.d(i11, unsafe.getInt(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.l(i11, unsafe.getInt(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.m(unsafe.getLong(obj, j3), i11);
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.n(i11, unsafe.getInt(obj, j3));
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
                    if (o(obj, i10, i6, i4, i5)) {
                        e.o(unsafe.getLong(obj, j3), i11);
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
                    if (o(obj, i10, i3, i4, i5)) {
                        e.h(i11, unsafe.getObject(obj, j3), m(i10));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                    break;
                case 18:
                    W.E(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 19:
                    W.I(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 20:
                    W.L(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 21:
                    W.T(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 22:
                    W.K(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 23:
                    W.H(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 24:
                    W.G(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 25:
                    W.C(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 26:
                    W.R(iArr[i10], (List) unsafe.getObject(obj, j3), e);
                    break;
                case 27:
                    W.M(iArr[i10], (List) unsafe.getObject(obj, j3), e, m(i10));
                    break;
                case 28:
                    W.D(iArr[i10], (List) unsafe.getObject(obj, j3), e);
                    break;
                case 29:
                    W.S(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 30:
                    W.F(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 31:
                    W.N(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 32:
                    W.O(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 33:
                    W.P(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 34:
                    W.Q(iArr[i10], (List) unsafe.getObject(obj, j3), e, false);
                    break;
                case 35:
                    W.E(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 36:
                    W.I(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 37:
                    W.L(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 38:
                    W.T(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 39:
                    W.K(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 40:
                    W.H(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 41:
                    W.G(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 42:
                    W.C(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 43:
                    W.S(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 44:
                    W.F(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 45:
                    W.N(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 46:
                    W.O(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 47:
                    W.P(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 48:
                    W.Q(iArr[i10], (List) unsafe.getObject(obj, j3), e, true);
                    break;
                case 49:
                    W.J(iArr[i10], (List) unsafe.getObject(obj, j3), e, m(i10));
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j3);
                    if (object2 != null) {
                        int i14 = 2;
                        Object obj2 = this.f2410b[(i10 / 3) * 2];
                        this.f2420m.getClass();
                        F f2 = ((G) obj2).f2401a;
                        C0148l c0148l = (C0148l) e.f2397a;
                        c0148l.getClass();
                        for (Map.Entry entry : ((H) object2).entrySet()) {
                            c0148l.z1(i11, i14);
                            c0148l.B1(G.a(f2, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C0153q.b(c0148l, f2.f2398a, 1, key);
                            C0153q.b(c0148l, f2.f2399b, 2, value);
                            i14 = 2;
                        }
                    }
                    break;
                case 51:
                    if (q(obj, i11, i10)) {
                        e.c(i11, ((Double) i0.f2489c.h(j3, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (q(obj, i11, i10)) {
                        e.g(i11, ((Float) i0.f2489c.h(j3, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (q(obj, i11, i10)) {
                        e.j(A(j3, obj), i11);
                    }
                    break;
                case 54:
                    if (q(obj, i11, i10)) {
                        e.q(A(j3, obj), i11);
                    }
                    break;
                case 55:
                    if (q(obj, i11, i10)) {
                        e.i(i11, z(j3, obj));
                    }
                    break;
                case 56:
                    if (q(obj, i11, i10)) {
                        e.f(A(j3, obj), i11);
                    }
                    break;
                case 57:
                    if (q(obj, i11, i10)) {
                        e.e(i11, z(j3, obj));
                    }
                    break;
                case 58:
                    if (q(obj, i11, i10)) {
                        e.a(i11, ((Boolean) i0.f2489c.h(j3, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (q(obj, i11, i10)) {
                        Object object3 = unsafe.getObject(obj, j3);
                        if (object3 instanceof String) {
                            ((C0148l) e.f2397a).x1((String) object3, i11);
                        } else {
                            e.b(i11, (C0143g) object3);
                        }
                    }
                    break;
                case 60:
                    if (q(obj, i11, i10)) {
                        e.k(i11, unsafe.getObject(obj, j3), m(i10));
                    }
                    break;
                case 61:
                    if (q(obj, i11, i10)) {
                        e.b(i11, (C0143g) unsafe.getObject(obj, j3));
                    }
                    break;
                case 62:
                    if (q(obj, i11, i10)) {
                        e.p(i11, z(j3, obj));
                    }
                    break;
                case 63:
                    if (q(obj, i11, i10)) {
                        e.d(i11, z(j3, obj));
                    }
                    break;
                case 64:
                    if (q(obj, i11, i10)) {
                        e.l(i11, z(j3, obj));
                    }
                    break;
                case 65:
                    if (q(obj, i11, i10)) {
                        e.m(A(j3, obj), i11);
                    }
                    break;
                case 66:
                    if (q(obj, i11, i10)) {
                        e.n(i11, z(j3, obj));
                    }
                    break;
                case 67:
                    if (q(obj, i11, i10)) {
                        e.o(A(j3, obj), i11);
                    }
                    break;
                case 68:
                    if (q(obj, i11, i10)) {
                        e.h(i11, unsafe.getObject(obj, j3), m(i10));
                    }
                    break;
            }
            i6 = i3;
            i10 += 3;
            i8 = i6;
            i9 = i4;
            i7 = 1048575;
        }
        this.f2419l.getClass();
        ((AbstractC0157v) obj).unknownFields.d(e);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    @Override // androidx.datastore.preferences.protobuf.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.a(java.lang.Object):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void b(Object obj, Object obj2) {
        if (!p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f2409a;
            if (i3 >= iArr.length) {
                W.A(this.f2419l, obj, obj2);
                return;
            }
            int iM = M(i3);
            long j3 = 1048575 & iM;
            int i4 = iArr[i3];
            switch (L(iM)) {
                case 0:
                    if (n(i3, obj2)) {
                        h0 h0Var = i0.f2489c;
                        h0Var.l(obj, j3, h0Var.d(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 1:
                    if (n(i3, obj2)) {
                        h0 h0Var2 = i0.f2489c;
                        h0Var2.m(obj, j3, h0Var2.e(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 2:
                    if (n(i3, obj2)) {
                        i0.n(obj, j3, i0.f2489c.g(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 3:
                    if (n(i3, obj2)) {
                        i0.n(obj, j3, i0.f2489c.g(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 4:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case 5:
                    if (n(i3, obj2)) {
                        i0.n(obj, j3, i0.f2489c.g(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (n(i3, obj2)) {
                        h0 h0Var3 = i0.f2489c;
                        h0Var3.j(obj, j3, h0Var3.c(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (n(i3, obj2)) {
                        i0.o(j3, obj, i0.f2489c.h(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 9:
                    t(obj, i3, obj2);
                    break;
                case 10:
                    if (n(i3, obj2)) {
                        i0.o(j3, obj, i0.f2489c.h(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 11:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case 12:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case 13:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case 14:
                    if (n(i3, obj2)) {
                        i0.n(obj, j3, i0.f2489c.g(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 15:
                    if (n(i3, obj2)) {
                        i0.m(i0.f2489c.f(j3, obj2), j3, obj);
                        H(i3, obj);
                    }
                    break;
                case 16:
                    if (n(i3, obj2)) {
                        i0.n(obj, j3, i0.f2489c.g(j3, obj2));
                        H(i3, obj);
                    }
                    break;
                case 17:
                    t(obj, i3, obj2);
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
                    this.f2418k.getClass();
                    h0 h0Var4 = i0.f2489c;
                    InterfaceC0158w interfaceC0158wI = (InterfaceC0158w) h0Var4.h(j3, obj);
                    InterfaceC0158w interfaceC0158w = (InterfaceC0158w) h0Var4.h(j3, obj2);
                    T t3 = (T) interfaceC0158wI;
                    int i5 = t3.f2431h;
                    int i6 = ((T) interfaceC0158w).f2431h;
                    if (i5 > 0 && i6 > 0) {
                        if (!((AbstractC0138b) interfaceC0158wI).f2453f) {
                            interfaceC0158wI = t3.i(i6 + i5);
                        }
                        ((AbstractC0138b) interfaceC0158wI).addAll(interfaceC0158w);
                    }
                    if (i5 > 0) {
                        interfaceC0158w = interfaceC0158wI;
                    }
                    i0.o(j3, obj, interfaceC0158w);
                    break;
                case 50:
                    Class cls = W.f2436a;
                    h0 h0Var5 = i0.f2489c;
                    Object objH = h0Var5.h(j3, obj);
                    Object objH2 = h0Var5.h(j3, obj2);
                    this.f2420m.getClass();
                    i0.o(j3, obj, I.b(objH, objH2));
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
                    if (q(obj2, i4, i3)) {
                        i0.o(j3, obj, i0.f2489c.h(j3, obj2));
                        I(obj, i4, i3);
                    }
                    break;
                case 60:
                    u(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(obj2, i4, i3)) {
                        i0.o(j3, obj, i0.f2489c.h(j3, obj2));
                        I(obj, i4, i3);
                    }
                    break;
                case 68:
                    u(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final AbstractC0157v c() {
        this.f2417j.getClass();
        return ((AbstractC0157v) this.e).k();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // androidx.datastore.preferences.protobuf.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.d(java.lang.Object):void");
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void e(Object obj, C0146j c0146j, C0150n c0150n) throws Throwable {
        c0150n.getClass();
        if (p(obj)) {
            r(this.f2419l, obj, c0146j, c0150n);
        } else {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final void f(Object obj, E e) throws IOException {
        e.getClass();
        N(obj, e);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(androidx.datastore.preferences.protobuf.AbstractC0157v r12) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.g(androidx.datastore.preferences.protobuf.v):int");
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public final int h(AbstractC0157v abstractC0157v) {
        int i3;
        int i4;
        int i5;
        int iR0;
        int iQ0;
        int i6;
        int iF1;
        int iH1;
        Unsafe unsafe = f2408o;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f2409a;
            if (i10 >= iArr.length) {
                this.f2419l.getClass();
                return abstractC0157v.unknownFields.b() + i11;
            }
            int iM = M(i10);
            int iL = L(iM);
            int i12 = iArr[i10];
            int i13 = iArr[i10 + 2];
            int i14 = i13 & i7;
            if (iL <= 17) {
                if (i14 != i8) {
                    i9 = i14 == i7 ? 0 : unsafe.getInt(abstractC0157v, i14);
                    i8 = i14;
                }
                i3 = i8;
                i4 = i9;
                i5 = 1 << (i13 >>> 20);
            } else {
                i3 = i8;
                i4 = i9;
                i5 = 0;
            }
            long j3 = iM & i7;
            if (iL >= r.f2519g.a()) {
                r.f2520h.a();
            }
            switch (iL) {
                case 0:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.R0(i12);
                        i11 += iR0;
                    }
                    break;
                case 1:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.V0(i12);
                        i11 += iR0;
                    }
                    break;
                case 2:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.Y0(unsafe.getLong(abstractC0157v, j3), i12);
                        i11 += iR0;
                    }
                    break;
                case 3:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.i1(unsafe.getLong(abstractC0157v, j3), i12);
                        i11 += iR0;
                    }
                    break;
                case 4:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.X0(i12, unsafe.getInt(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 5:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.U0(i12);
                        i11 += iR0;
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.T0(i12);
                        i11 += iR0;
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.P0(i12);
                        i11 += iR0;
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        Object object = unsafe.getObject(abstractC0157v, j3);
                        iQ0 = object instanceof C0143g ? C0148l.Q0(i12, (C0143g) object) : C0148l.d1((String) object, i12);
                        i11 = iQ0 + i11;
                    }
                    break;
                case 9:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = W.o(i12, unsafe.getObject(abstractC0157v, j3), m(i10));
                        i11 += iR0;
                    }
                    break;
                case 10:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.Q0(i12, (C0143g) unsafe.getObject(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 11:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.g1(i12, unsafe.getInt(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 12:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.S0(i12, unsafe.getInt(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 13:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.Z0(i12);
                        i11 += iR0;
                    }
                    break;
                case 14:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.a1(i12);
                        i11 += iR0;
                    }
                    break;
                case 15:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.b1(i12, unsafe.getInt(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 16:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.c1(unsafe.getLong(abstractC0157v, j3), i12);
                        i11 += iR0;
                    }
                    break;
                case 17:
                    if (o(abstractC0157v, i10, i3, i4, i5)) {
                        iR0 = C0148l.W0(i12, (AbstractC0137a) unsafe.getObject(abstractC0157v, j3), m(i10));
                        i11 += iR0;
                    }
                    break;
                case 18:
                    iR0 = W.h(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 19:
                    iR0 = W.f(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 20:
                    iR0 = W.m(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 21:
                    iR0 = W.x(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 22:
                    iR0 = W.k(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 23:
                    iR0 = W.h(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 24:
                    iR0 = W.f(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 25:
                    iR0 = W.a(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 26:
                    iR0 = W.u(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 27:
                    iR0 = W.p(i12, (List) unsafe.getObject(abstractC0157v, j3), m(i10));
                    i11 += iR0;
                    break;
                case 28:
                    iR0 = W.c(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 29:
                    iR0 = W.v(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 30:
                    iR0 = W.d(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 31:
                    iR0 = W.f(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 32:
                    iR0 = W.h(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 33:
                    iR0 = W.q(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 34:
                    iR0 = W.s(i12, (List) unsafe.getObject(abstractC0157v, j3));
                    i11 += iR0;
                    break;
                case 35:
                    i6 = W.i((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 36:
                    i6 = W.g((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 37:
                    i6 = W.n((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 38:
                    i6 = W.y((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 39:
                    i6 = W.l((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 40:
                    i6 = W.i((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 41:
                    i6 = W.g((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 42:
                    i6 = W.b((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 43:
                    i6 = W.w((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 44:
                    i6 = W.e((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 45:
                    i6 = W.g((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 46:
                    i6 = W.i((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 47:
                    i6 = W.r((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 48:
                    i6 = W.t((List) unsafe.getObject(abstractC0157v, j3));
                    if (i6 > 0) {
                        iF1 = C0148l.f1(i12);
                        iH1 = C0148l.h1(i6);
                        i11 += iH1 + iF1 + i6;
                    }
                    break;
                case 49:
                    iR0 = W.j(i12, (List) unsafe.getObject(abstractC0157v, j3), m(i10));
                    i11 += iR0;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC0157v, j3);
                    Object obj = this.f2410b[(i10 / 3) * 2];
                    this.f2420m.getClass();
                    iR0 = I.a(object2, i12, obj);
                    i11 += iR0;
                    break;
                case 51:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.R0(i12);
                        i11 += iR0;
                    }
                    break;
                case 52:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.V0(i12);
                        i11 += iR0;
                    }
                    break;
                case 53:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.Y0(A(j3, abstractC0157v), i12);
                        i11 += iR0;
                    }
                    break;
                case 54:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.i1(A(j3, abstractC0157v), i12);
                        i11 += iR0;
                    }
                    break;
                case 55:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.X0(i12, z(j3, abstractC0157v));
                        i11 += iR0;
                    }
                    break;
                case 56:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.U0(i12);
                        i11 += iR0;
                    }
                    break;
                case 57:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.T0(i12);
                        i11 += iR0;
                    }
                    break;
                case 58:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.P0(i12);
                        i11 += iR0;
                    }
                    break;
                case 59:
                    if (q(abstractC0157v, i12, i10)) {
                        Object object3 = unsafe.getObject(abstractC0157v, j3);
                        iQ0 = object3 instanceof C0143g ? C0148l.Q0(i12, (C0143g) object3) : C0148l.d1((String) object3, i12);
                        i11 = iQ0 + i11;
                    }
                    break;
                case 60:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = W.o(i12, unsafe.getObject(abstractC0157v, j3), m(i10));
                        i11 += iR0;
                    }
                    break;
                case 61:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.Q0(i12, (C0143g) unsafe.getObject(abstractC0157v, j3));
                        i11 += iR0;
                    }
                    break;
                case 62:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.g1(i12, z(j3, abstractC0157v));
                        i11 += iR0;
                    }
                    break;
                case 63:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.S0(i12, z(j3, abstractC0157v));
                        i11 += iR0;
                    }
                    break;
                case 64:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.Z0(i12);
                        i11 += iR0;
                    }
                    break;
                case 65:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.a1(i12);
                        i11 += iR0;
                    }
                    break;
                case 66:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.b1(i12, z(j3, abstractC0157v));
                        i11 += iR0;
                    }
                    break;
                case 67:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.c1(A(j3, abstractC0157v), i12);
                        i11 += iR0;
                    }
                    break;
                case 68:
                    if (q(abstractC0157v, i12, i10)) {
                        iR0 = C0148l.W0(i12, (AbstractC0137a) unsafe.getObject(abstractC0157v, j3), m(i10));
                        i11 += iR0;
                    }
                    break;
            }
            i10 += 3;
            i8 = i3;
            i9 = i4;
            i7 = 1048575;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(androidx.datastore.preferences.protobuf.AbstractC0157v r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.i(androidx.datastore.preferences.protobuf.v, java.lang.Object):boolean");
    }

    public final boolean j(AbstractC0157v abstractC0157v, Object obj, int i3) {
        return n(i3, abstractC0157v) == n(i3, obj);
    }

    public final void k(Object obj, int i3, Object obj2) {
        int i4 = this.f2409a[i3];
        if (i0.f2489c.h(M(i3) & 1048575, obj) == null) {
            return;
        }
        l(i3);
    }

    public final void l(int i3) {
        if (this.f2410b[((i3 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final V m(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f2410b;
        V v3 = (V) objArr[i4];
        if (v3 != null) {
            return v3;
        }
        V vA = S.f2426c.a((Class) objArr[i4 + 1]);
        objArr[i4] = vA;
        return vA;
    }

    public final boolean n(int i3, Object obj) {
        int i4 = this.f2409a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & i0.f2489c.f(j3, obj)) != 0;
        }
        int iM = M(i3);
        long j4 = iM & 1048575;
        switch (L(iM)) {
            case 0:
                return Double.doubleToRawLongBits(i0.f2489c.d(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(i0.f2489c.e(j4, obj)) != 0;
            case 2:
                return i0.f2489c.g(j4, obj) != 0;
            case 3:
                return i0.f2489c.g(j4, obj) != 0;
            case 4:
                return i0.f2489c.f(j4, obj) != 0;
            case 5:
                return i0.f2489c.g(j4, obj) != 0;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return i0.f2489c.f(j4, obj) != 0;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return i0.f2489c.c(j4, obj);
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                Object objH = i0.f2489c.h(j4, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof C0143g) {
                    return !C0143g.f2469h.equals(objH);
                }
                throw new IllegalArgumentException();
            case 9:
                return i0.f2489c.h(j4, obj) != null;
            case 10:
                return !C0143g.f2469h.equals(i0.f2489c.h(j4, obj));
            case 11:
                return i0.f2489c.f(j4, obj) != 0;
            case 12:
                return i0.f2489c.f(j4, obj) != 0;
            case 13:
                return i0.f2489c.f(j4, obj) != 0;
            case 14:
                return i0.f2489c.g(j4, obj) != 0;
            case 15:
                return i0.f2489c.f(j4, obj) != 0;
            case 16:
                return i0.f2489c.g(j4, obj) != 0;
            case 17:
                return i0.f2489c.h(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean o(Object obj, int i3, int i4, int i5, int i6) {
        return i4 == 1048575 ? n(i3, obj) : (i5 & i6) != 0;
    }

    public final boolean q(Object obj, int i3, int i4) {
        return i0.f2489c.f((long) (this.f2409a[i4 + 2] & 1048575), obj) == i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x064b A[Catch: all -> 0x025f, TryCatch #5 {all -> 0x025f, blocks: (B:122:0x0646, B:124:0x064b, B:125:0x0650, B:69:0x025a, B:72:0x0262, B:73:0x0275, B:74:0x0288, B:75:0x029b, B:76:0x02ae, B:77:0x02c7, B:78:0x02da, B:79:0x02ed, B:80:0x0300, B:81:0x0313, B:82:0x0326, B:83:0x0339, B:84:0x034c, B:85:0x035f, B:86:0x0372, B:87:0x0385, B:88:0x0398, B:89:0x03ab, B:90:0x03be, B:91:0x03d7, B:92:0x03ea, B:93:0x03fd, B:94:0x0411, B:95:0x0419, B:96:0x042c, B:97:0x043f, B:98:0x0452, B:99:0x0465, B:100:0x0478, B:101:0x048b, B:102:0x049e, B:103:0x04b1, B:104:0x04ca, B:105:0x04e0, B:106:0x04f6, B:107:0x050d, B:108:0x0524, B:109:0x053d, B:110:0x0553, B:111:0x0566, B:112:0x057f, B:113:0x058a, B:114:0x05a2, B:115:0x05b9, B:116:0x05d0, B:117:0x05e6, B:118:0x05fc, B:119:0x0611, B:120:0x0629), top: B:152:0x0646 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0656 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(androidx.datastore.preferences.protobuf.d0 r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C0146j r22, androidx.datastore.preferences.protobuf.C0150n r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.r(androidx.datastore.preferences.protobuf.d0, java.lang.Object, androidx.datastore.preferences.protobuf.j, androidx.datastore.preferences.protobuf.n):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        r0.j(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C0150n r12, androidx.datastore.preferences.protobuf.C0146j r13) throws androidx.datastore.preferences.protobuf.C0160y, com.google.crypto.tink.shaded.protobuf.B {
        /*
            r8 = this;
            int r10 = r8.M(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.h0 r10 = androidx.datastore.preferences.protobuf.i0.f2489c
            java.lang.Object r10 = r10.h(r0, r9)
            androidx.datastore.preferences.protobuf.I r2 = r8.f2420m
            if (r10 != 0) goto L20
            r2.getClass()
            androidx.datastore.preferences.protobuf.H r10 = androidx.datastore.preferences.protobuf.H.f2402g
            androidx.datastore.preferences.protobuf.H r10 = r10.b()
            androidx.datastore.preferences.protobuf.i0.o(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.H r3 = (androidx.datastore.preferences.protobuf.H) r3
            boolean r3 = r3.f2403f
            if (r3 != 0) goto L37
            androidx.datastore.preferences.protobuf.H r3 = androidx.datastore.preferences.protobuf.H.f2402g
            androidx.datastore.preferences.protobuf.H r3 = r3.b()
            androidx.datastore.preferences.protobuf.I.b(r3, r10)
            androidx.datastore.preferences.protobuf.i0.o(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            androidx.datastore.preferences.protobuf.H r10 = (androidx.datastore.preferences.protobuf.H) r10
            androidx.datastore.preferences.protobuf.G r11 = (androidx.datastore.preferences.protobuf.G) r11
            androidx.datastore.preferences.protobuf.F r9 = r11.f2401a
            r11 = 2
            r13.P(r11)
            java.lang.Object r0 = r13.e
            Z0.d r0 = (Z0.d) r0
            int r1 = r0.D()
            int r1 = r0.l(r1)
            java.lang.String r2 = ""
            M.k r3 = r9.f2400c
            r4 = r3
        L55:
            int r5 = r13.a()     // Catch: java.lang.Throwable -> L79
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9b
            boolean r6 = r0.g()     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L65
            goto L9b
        L65:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L7b
            boolean r5 = r13.Q()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            if (r5 == 0) goto L73
            goto L55
        L73:
            androidx.datastore.preferences.protobuf.z r5 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            throw r5     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
        L79:
            r9 = move-exception
            goto La2
        L7b:
            androidx.datastore.preferences.protobuf.o0 r5 = r9.f2399b     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            java.lang.Object r4 = r13.p(r5, r6, r12)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            goto L55
        L86:
            androidx.datastore.preferences.protobuf.m0 r5 = r9.f2398a     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            r6 = 0
            java.lang.Object r2 = r13.p(r5, r6, r6)     // Catch: java.lang.Throwable -> L79 androidx.datastore.preferences.protobuf.C0160y -> L8e
            goto L55
        L8e:
            boolean r5 = r13.Q()     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L95
            goto L55
        L95:
            androidx.datastore.preferences.protobuf.z r9 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L79
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L79
            throw r9     // Catch: java.lang.Throwable -> L79
        L9b:
            r10.put(r2, r4)     // Catch: java.lang.Throwable -> L79
            r0.j(r1)
            return
        La2:
            r0.j(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.s(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.n, androidx.datastore.preferences.protobuf.j):void");
    }

    public final void t(Object obj, int i3, Object obj2) {
        if (n(i3, obj2)) {
            long jM = M(i3) & 1048575;
            Unsafe unsafe = f2408o;
            Object object = unsafe.getObject(obj2, jM);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f2409a[i3] + " is present but null: " + obj2);
            }
            V vM = m(i3);
            if (!n(i3, obj)) {
                if (p(object)) {
                    AbstractC0157v abstractC0157vC = vM.c();
                    vM.b(abstractC0157vC, object);
                    unsafe.putObject(obj, jM, abstractC0157vC);
                } else {
                    unsafe.putObject(obj, jM, object);
                }
                H(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM);
            if (!p(object2)) {
                AbstractC0157v abstractC0157vC2 = vM.c();
                vM.b(abstractC0157vC2, object2);
                unsafe.putObject(obj, jM, abstractC0157vC2);
                object2 = abstractC0157vC2;
            }
            vM.b(object2, object);
        }
    }

    public final void u(Object obj, int i3, Object obj2) {
        int[] iArr = this.f2409a;
        int i4 = iArr[i3];
        if (q(obj2, i4, i3)) {
            long jM = M(i3) & 1048575;
            Unsafe unsafe = f2408o;
            Object object = unsafe.getObject(obj2, jM);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
            }
            V vM = m(i3);
            if (!q(obj, i4, i3)) {
                if (p(object)) {
                    AbstractC0157v abstractC0157vC = vM.c();
                    vM.b(abstractC0157vC, object);
                    unsafe.putObject(obj, jM, abstractC0157vC);
                } else {
                    unsafe.putObject(obj, jM, object);
                }
                I(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM);
            if (!p(object2)) {
                AbstractC0157v abstractC0157vC2 = vM.c();
                vM.b(abstractC0157vC2, object2);
                unsafe.putObject(obj, jM, abstractC0157vC2);
                object2 = abstractC0157vC2;
            }
            vM.b(object2, object);
        }
    }

    public final Object v(int i3, Object obj) {
        V vM = m(i3);
        long jM = M(i3) & 1048575;
        if (!n(i3, obj)) {
            return vM.c();
        }
        Object object = f2408o.getObject(obj, jM);
        if (p(object)) {
            return object;
        }
        AbstractC0157v abstractC0157vC = vM.c();
        if (object != null) {
            vM.b(abstractC0157vC, object);
        }
        return abstractC0157vC;
    }

    public final Object w(Object obj, int i3, int i4) {
        V vM = m(i4);
        if (!q(obj, i3, i4)) {
            return vM.c();
        }
        Object object = f2408o.getObject(obj, M(i4) & 1048575);
        if (p(object)) {
            return object;
        }
        AbstractC0157v abstractC0157vC = vM.c();
        if (object != null) {
            vM.b(abstractC0157vC, object);
        }
        return abstractC0157vC;
    }
}
