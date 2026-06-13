package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0147k;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0268y1 implements F1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f3113j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Unsafe f3114k = O1.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3118d;
    public final U0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0215g1 f3122i;

    public C0268y1(int[] iArr, Object[] objArr, int i3, int i4, U0 u02, int[] iArr2, int i5, int i6, C0215g1 c0215g1, C0215g1 c0215g12) {
        this.f3115a = iArr;
        this.f3116b = objArr;
        this.f3117c = i3;
        this.f3118d = i4;
        this.f3119f = iArr2;
        this.f3120g = i5;
        this.f3121h = i6;
        this.f3122i = c0215g1;
        this.e = u02;
    }

    public static Field E(Class cls, String str) {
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

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0221i1) {
            return ((AbstractC0221i1) obj).c();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.play_billing.C0268y1 u(com.google.android.gms.internal.play_billing.E1 r33, com.google.android.gms.internal.play_billing.C0215g1 r34, com.google.android.gms.internal.play_billing.C0215g1 r35) {
        /*
            Method dump skipped, instruction units count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.u(com.google.android.gms.internal.play_billing.E1, com.google.android.gms.internal.play_billing.g1, com.google.android.gms.internal.play_billing.g1):com.google.android.gms.internal.play_billing.y1");
    }

    public static int v(long j3, Object obj) {
        return ((Integer) O1.i(j3, obj)).intValue();
    }

    public static int x(int i3) {
        return (i3 >>> 20) & 255;
    }

    public static long z(long j3, Object obj) {
        return ((Long) O1.i(j3, obj)).longValue();
    }

    public final InterfaceC0227k1 A(int i3) {
        int i4 = i3 / 3;
        return (InterfaceC0227k1) this.f3116b[i4 + i4 + 1];
    }

    public final F1 B(int i3) {
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        Object[] objArr = this.f3116b;
        F1 f12 = (F1) objArr[i5];
        if (f12 != null) {
            return f12;
        }
        F1 f1A = C1.f2859c.a((Class) objArr[i5 + 1]);
        objArr[i5] = f1A;
        return f1A;
    }

    public final Object C(int i3, Object obj) {
        F1 f1B = B(i3);
        int iY = y(i3) & 1048575;
        if (!p(i3, obj)) {
            return f1B.i();
        }
        Object object = f3114k.getObject(obj, iY);
        if (r(object)) {
            return object;
        }
        AbstractC0221i1 abstractC0221i1I = f1B.i();
        if (object != null) {
            f1B.f(abstractC0221i1I, object);
        }
        return abstractC0221i1I;
    }

    public final Object D(Object obj, int i3, int i4) {
        F1 f1B = B(i4);
        if (!s(obj, i3, i4)) {
            return f1B.i();
        }
        Object object = f3114k.getObject(obj, y(i4) & 1048575);
        if (r(object)) {
            return object;
        }
        AbstractC0221i1 abstractC0221i1I = f1B.i();
        if (object != null) {
            f1B.f(abstractC0221i1I, object);
        }
        return abstractC0221i1I;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final boolean a(AbstractC0221i1 abstractC0221i1, Object obj) {
        boolean zE;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3115a;
            if (i3 >= iArr.length) {
                return abstractC0221i1.zzc.equals(((AbstractC0221i1) obj).zzc);
            }
            int iY = y(i3);
            long j3 = iY & 1048575;
            switch (x(iY)) {
                case 0:
                    if (o(abstractC0221i1, obj, i3)) {
                        N1 n12 = O1.f2917c;
                        if (Double.doubleToLongBits(n12.a(j3, abstractC0221i1)) == Double.doubleToLongBits(n12.a(j3, obj))) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case 1:
                    if (o(abstractC0221i1, obj, i3)) {
                        N1 n13 = O1.f2917c;
                        if (Float.floatToIntBits(n13.b(j3, abstractC0221i1)) == Float.floatToIntBits(n13.b(j3, obj))) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case 2:
                    if (o(abstractC0221i1, obj, i3) && O1.g(j3, abstractC0221i1) == O1.g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 3:
                    if (o(abstractC0221i1, obj, i3) && O1.g(j3, abstractC0221i1) == O1.g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 4:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 5:
                    if (o(abstractC0221i1, obj, i3) && O1.g(j3, abstractC0221i1) == O1.g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (o(abstractC0221i1, obj, i3)) {
                        N1 n14 = O1.f2917c;
                        if (n14.g(j3, abstractC0221i1) == n14.g(j3, obj)) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (o(abstractC0221i1, obj, i3) && G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 9:
                    if (o(abstractC0221i1, obj, i3) && G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 10:
                    if (o(abstractC0221i1, obj, i3) && G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 11:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 12:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 13:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 14:
                    if (o(abstractC0221i1, obj, i3) && O1.g(j3, abstractC0221i1) == O1.g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 15:
                    if (o(abstractC0221i1, obj, i3) && O1.f(j3, abstractC0221i1) == O1.f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 16:
                    if (o(abstractC0221i1, obj, i3) && O1.g(j3, abstractC0221i1) == O1.g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 17:
                    if (o(abstractC0221i1, obj, i3) && G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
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
                    zE = G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj));
                    break;
                case 50:
                    zE = G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j4 = iArr[i3 + 2] & 1048575;
                    if (O1.f(j4, abstractC0221i1) == O1.f(j4, obj) && G1.e(O1.i(j3, abstractC0221i1), O1.i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                default:
                    i3 += 3;
                    break;
            }
            if (zE) {
                i3 += 3;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.google.android.gms.internal.play_billing.F1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.b(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void c(Object obj, byte[] bArr, int i3, int i4, X0 x02) {
        t(obj, bArr, i3, i4, 0, x02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v127, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.google.android.gms.internal.play_billing.y1] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.google.android.gms.internal.play_billing.F1
    public final void d(Object obj, C0253t1 c0253t1) throws C0147k {
        int i3;
        ?? r16;
        ?? r5;
        Unsafe unsafe = f3114k;
        int i4 = 1048575;
        boolean z3 = false;
        int i5 = 1048575;
        ?? r1 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f3115a;
            if (i6 >= iArr.length) {
                ((AbstractC0221i1) obj).zzc.d(c0253t1);
                return;
            }
            int iY = y(i6);
            int iX = x(iY);
            int i7 = iArr[i6];
            if (iX <= 17) {
                int i8 = iArr[i6 + 2];
                int i9 = i8 & i4;
                ?? r12 = r1;
                if (i9 != i5) {
                    i5 = i9;
                    r12 = i9 == i4 ? z3 : unsafe.getInt(obj, i9);
                }
                i3 = i5;
                r16 = r12;
                r5 = 1 << (i8 >>> 20);
            } else {
                i3 = i5;
                r16 = r1;
                r5 = z3;
            }
            long j3 = iY & i4;
            switch (iX) {
                case 0:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.k(i7, O1.d(j3, obj));
                    }
                    break;
                case 1:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.o(i7, O1.e(j3, obj));
                    }
                    break;
                case 2:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.r(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 3:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.g(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 4:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.q(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 5:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.n(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.m(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.h(i7, O1.t(j3, obj));
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ((C0200b1) c0253t1.f3080a).d0((String) object, i7);
                        } else {
                            c0253t1.i(i7, (C0197a1) object);
                        }
                    }
                    break;
                case 9:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.s(i7, unsafe.getObject(obj, j3), B(i6));
                    }
                    break;
                case 10:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.i(i7, (C0197a1) unsafe.getObject(obj, j3));
                    }
                    break;
                case 11:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.f(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 12:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.l(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 13:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.t(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 14:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.u(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 15:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.c(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 16:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.d(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 17:
                    if (q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c0253t1.p(i7, unsafe.getObject(obj, j3), B(i6));
                    }
                    break;
                case 18:
                    G1.u(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 19:
                    G1.y(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 20:
                    G1.A(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 21:
                    G1.d(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 22:
                    G1.z(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 23:
                    G1.x(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 24:
                    G1.w(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 25:
                    G1.t(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 26:
                    int i10 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j3);
                    C0215g1 c0215g1 = G1.f2883a;
                    if (list != null && !list.isEmpty()) {
                        c0253t1.e(i10, list);
                    }
                    break;
                case 27:
                    int i11 = iArr[i6];
                    ?? r02 = (List) unsafe.getObject(obj, j3);
                    F1 f1B = B(i6);
                    C0215g1 c0215g12 = G1.f2883a;
                    if (r02 != 0 && !r02.isEmpty()) {
                        for (?? r3 = z3; r3 < r02.size(); r3++) {
                            c0253t1.s(i11, r02.get(r3), f1B);
                        }
                    }
                    break;
                case 28:
                    int i12 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j3);
                    C0215g1 c0215g13 = G1.f2883a;
                    if (list2 != null && !list2.isEmpty()) {
                        c0253t1.j(i12, list2);
                    }
                    break;
                case 29:
                    G1.c(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 30:
                    G1.v(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 31:
                    G1.B(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 32:
                    G1.C(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 33:
                    G1.a(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 34:
                    G1.b(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, z3);
                    break;
                case 35:
                    G1.u(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 36:
                    G1.y(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 37:
                    G1.A(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 38:
                    G1.d(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 39:
                    G1.z(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 40:
                    G1.x(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 41:
                    G1.w(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 42:
                    G1.t(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 43:
                    G1.c(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 44:
                    G1.v(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 45:
                    G1.B(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 46:
                    G1.C(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 47:
                    G1.a(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 48:
                    G1.b(iArr[i6], (List) unsafe.getObject(obj, j3), c0253t1, true);
                    break;
                case 49:
                    int i13 = iArr[i6];
                    ?? r03 = (List) unsafe.getObject(obj, j3);
                    F1 f1B2 = B(i6);
                    C0215g1 c0215g14 = G1.f2883a;
                    if (r03 != 0 && !r03.isEmpty()) {
                        for (?? r32 = z3; r32 < r03.size(); r32++) {
                            c0253t1.p(i13, r03.get(r32), f1B2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        int i14 = i6 / 3;
                        A2.h.o(this.f3116b[i14 + i14]);
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (s(obj, i7, i6)) {
                        c0253t1.k(i7, ((Double) O1.i(j3, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (s(obj, i7, i6)) {
                        c0253t1.o(i7, ((Float) O1.i(j3, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (s(obj, i7, i6)) {
                        c0253t1.r(z(j3, obj), i7);
                    }
                    break;
                case 54:
                    if (s(obj, i7, i6)) {
                        c0253t1.g(z(j3, obj), i7);
                    }
                    break;
                case 55:
                    if (s(obj, i7, i6)) {
                        c0253t1.q(i7, v(j3, obj));
                    }
                    break;
                case 56:
                    if (s(obj, i7, i6)) {
                        c0253t1.n(z(j3, obj), i7);
                    }
                    break;
                case 57:
                    if (s(obj, i7, i6)) {
                        c0253t1.m(i7, v(j3, obj));
                    }
                    break;
                case 58:
                    if (s(obj, i7, i6)) {
                        c0253t1.h(i7, ((Boolean) O1.i(j3, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(obj, i7, i6)) {
                        Object object2 = unsafe.getObject(obj, j3);
                        if (object2 instanceof String) {
                            ((C0200b1) c0253t1.f3080a).d0((String) object2, i7);
                        } else {
                            c0253t1.i(i7, (C0197a1) object2);
                        }
                    }
                    break;
                case 60:
                    if (s(obj, i7, i6)) {
                        c0253t1.s(i7, unsafe.getObject(obj, j3), B(i6));
                    }
                    break;
                case 61:
                    if (s(obj, i7, i6)) {
                        c0253t1.i(i7, (C0197a1) unsafe.getObject(obj, j3));
                    }
                    break;
                case 62:
                    if (s(obj, i7, i6)) {
                        c0253t1.f(i7, v(j3, obj));
                    }
                    break;
                case 63:
                    if (s(obj, i7, i6)) {
                        c0253t1.l(i7, v(j3, obj));
                    }
                    break;
                case 64:
                    if (s(obj, i7, i6)) {
                        c0253t1.t(i7, v(j3, obj));
                    }
                    break;
                case 65:
                    if (s(obj, i7, i6)) {
                        c0253t1.u(z(j3, obj), i7);
                    }
                    break;
                case 66:
                    if (s(obj, i7, i6)) {
                        c0253t1.c(i7, v(j3, obj));
                    }
                    break;
                case 67:
                    if (s(obj, i7, i6)) {
                        c0253t1.d(z(j3, obj), i7);
                    }
                    break;
                case 68:
                    if (s(obj, i7, i6)) {
                        c0253t1.p(i7, unsafe.getObject(obj, j3), B(i6));
                    }
                    break;
            }
            i6 += 3;
            i5 = i3;
            r1 = r16;
            i4 = 1048575;
            z3 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04ad  */
    @Override // com.google.android.gms.internal.play_billing.F1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(com.google.android.gms.internal.play_billing.AbstractC0221i1 r19) {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.e(com.google.android.gms.internal.play_billing.i1):int");
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void f(Object obj, Object obj2) {
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3115a;
            if (i3 >= iArr.length) {
                G1.s(obj, obj2);
                return;
            }
            int iY = y(i3);
            int i4 = iY & 1048575;
            int iX = x(iY);
            int i5 = iArr[i3];
            long j3 = i4;
            switch (iX) {
                case 0:
                    if (p(i3, obj2)) {
                        O1.l(obj, j3, O1.f2917c.a(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 1:
                    if (p(i3, obj2)) {
                        O1.m(obj, j3, O1.f2917c.b(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 2:
                    if (p(i3, obj2)) {
                        O1.o(obj, j3, O1.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 3:
                    if (p(i3, obj2)) {
                        O1.o(obj, j3, O1.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 4:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case 5:
                    if (p(i3, obj2)) {
                        O1.o(obj, j3, O1.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (p(i3, obj2)) {
                        O1.k(obj, j3, O1.f2917c.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (p(i3, obj2)) {
                        O1.p(j3, obj, O1.i(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 9:
                    j(obj, i3, obj2);
                    break;
                case 10:
                    if (p(i3, obj2)) {
                        O1.p(j3, obj, O1.i(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 11:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case 12:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case 13:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case 14:
                    if (p(i3, obj2)) {
                        O1.o(obj, j3, O1.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 15:
                    if (p(i3, obj2)) {
                        O1.n(O1.f(j3, obj2), j3, obj);
                        l(i3, obj);
                    }
                    break;
                case 16:
                    if (p(i3, obj2)) {
                        O1.o(obj, j3, O1.g(j3, obj2));
                        l(i3, obj);
                    }
                    break;
                case 17:
                    j(obj, i3, obj2);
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
                    InterfaceC0233m1 interfaceC0233m1B = (InterfaceC0233m1) O1.i(j3, obj);
                    InterfaceC0233m1 interfaceC0233m1 = (InterfaceC0233m1) O1.i(j3, obj2);
                    int size = interfaceC0233m1B.size();
                    int size2 = interfaceC0233m1.size();
                    if (size > 0 && size2 > 0) {
                        if (!((V0) interfaceC0233m1B).f2941f) {
                            interfaceC0233m1B = interfaceC0233m1B.b(size2 + size);
                        }
                        interfaceC0233m1B.addAll(interfaceC0233m1);
                    }
                    if (size > 0) {
                        interfaceC0233m1 = interfaceC0233m1B;
                    }
                    O1.p(j3, obj, interfaceC0233m1);
                    break;
                case 50:
                    C0215g1 c0215g1 = G1.f2883a;
                    O1.p(j3, obj, C0215g1.c(O1.i(j3, obj), O1.i(j3, obj2)));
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
                    if (s(obj2, i5, i3)) {
                        O1.p(j3, obj, O1.i(j3, obj2));
                        O1.n(i5, iArr[i3 + 2] & 1048575, obj);
                    }
                    break;
                case 60:
                    k(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(obj2, i5, i3)) {
                        O1.p(j3, obj, O1.i(j3, obj2));
                        O1.n(i5, iArr[i3 + 2] & 1048575, obj);
                    }
                    break;
                case 68:
                    k(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    @Override // com.google.android.gms.internal.play_billing.F1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.g(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.F1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(com.google.android.gms.internal.play_billing.AbstractC0221i1 r11) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.h(com.google.android.gms.internal.play_billing.i1):int");
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final AbstractC0221i1 i() {
        return (AbstractC0221i1) ((AbstractC0221i1) this.e).d(4);
    }

    public final void j(Object obj, int i3, Object obj2) {
        if (p(i3, obj2)) {
            int iY = y(i3) & 1048575;
            Unsafe unsafe = f3114k;
            long j3 = iY;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f3115a[i3] + " is present but null: " + obj2.toString());
            }
            F1 f1B = B(i3);
            if (!p(i3, obj)) {
                if (r(object)) {
                    AbstractC0221i1 abstractC0221i1I = f1B.i();
                    f1B.f(abstractC0221i1I, object);
                    unsafe.putObject(obj, j3, abstractC0221i1I);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                l(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!r(object2)) {
                AbstractC0221i1 abstractC0221i1I2 = f1B.i();
                f1B.f(abstractC0221i1I2, object2);
                unsafe.putObject(obj, j3, abstractC0221i1I2);
                object2 = abstractC0221i1I2;
            }
            f1B.f(object2, object);
        }
    }

    public final void k(Object obj, int i3, Object obj2) {
        int[] iArr = this.f3115a;
        int i4 = iArr[i3];
        if (s(obj2, i4, i3)) {
            int iY = y(i3) & 1048575;
            Unsafe unsafe = f3114k;
            long j3 = iY;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2.toString());
            }
            F1 f1B = B(i3);
            if (!s(obj, i4, i3)) {
                if (r(object)) {
                    AbstractC0221i1 abstractC0221i1I = f1B.i();
                    f1B.f(abstractC0221i1I, object);
                    unsafe.putObject(obj, j3, abstractC0221i1I);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                O1.n(i4, iArr[i3 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!r(object2)) {
                AbstractC0221i1 abstractC0221i1I2 = f1B.i();
                f1B.f(abstractC0221i1I2, object2);
                unsafe.putObject(obj, j3, abstractC0221i1I2);
                object2 = abstractC0221i1I2;
            }
            f1B.f(object2, object);
        }
    }

    public final void l(int i3, Object obj) {
        int i4 = this.f3115a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        O1.n((1 << (i4 >>> 20)) | O1.f(j3, obj), j3, obj);
    }

    public final void m(Object obj, int i3, Object obj2) {
        f3114k.putObject(obj, y(i3) & 1048575, obj2);
        l(i3, obj);
    }

    public final void n(Object obj, int i3, int i4, Object obj2) {
        f3114k.putObject(obj, y(i4) & 1048575, obj2);
        O1.n(i3, this.f3115a[i4 + 2] & 1048575, obj);
    }

    public final boolean o(AbstractC0221i1 abstractC0221i1, Object obj, int i3) {
        return p(i3, abstractC0221i1) == p(i3, obj);
    }

    public final boolean p(int i3, Object obj) {
        int i4 = this.f3115a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & O1.f(j3, obj)) != 0;
        }
        int iY = y(i3);
        long j4 = iY & 1048575;
        switch (x(iY)) {
            case 0:
                return Double.doubleToRawLongBits(O1.f2917c.a(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(O1.f2917c.b(j4, obj)) != 0;
            case 2:
                return O1.g(j4, obj) != 0;
            case 3:
                return O1.g(j4, obj) != 0;
            case 4:
                return O1.f(j4, obj) != 0;
            case 5:
                return O1.g(j4, obj) != 0;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return O1.f(j4, obj) != 0;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return O1.f2917c.g(j4, obj);
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                Object objI = O1.i(j4, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof C0197a1) {
                    return !C0197a1.f2979h.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return O1.i(j4, obj) != null;
            case 10:
                return !C0197a1.f2979h.equals(O1.i(j4, obj));
            case 11:
                return O1.f(j4, obj) != 0;
            case 12:
                return O1.f(j4, obj) != 0;
            case 13:
                return O1.f(j4, obj) != 0;
            case 14:
                return O1.g(j4, obj) != 0;
            case 15:
                return O1.f(j4, obj) != 0;
            case 16:
                return O1.g(j4, obj) != 0;
            case 17:
                return O1.i(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean q(Object obj, int i3, int i4, int i5, int i6) {
        return i4 == 1048575 ? p(i3, obj) : (i5 & i6) != 0;
    }

    public final boolean s(Object obj, int i3, int i4) {
        return O1.f((long) (this.f3115a[i4 + 2] & 1048575), obj) == i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:308:0x08e4, code lost:
    
        r41 = r52;
        r2 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0eac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0b42 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0b54 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0ebd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int t(java.lang.Object r50, byte[] r51, int r52, int r53, int r54, com.google.android.gms.internal.play_billing.X0 r55) {
        /*
            Method dump skipped, instruction units count: 4098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C0268y1.t(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.X0):int");
    }

    public final int w(int i3, int i4) {
        int[] iArr = this.f3115a;
        int length = (iArr.length / 3) - 1;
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

    public final int y(int i3) {
        return this.f3115a[i3 + 1];
    }
}
