package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0938k;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import p003A2.AbstractC0010h;
import p045M.C0510k;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1230y1 implements InterfaceC1072F1 {

    /* JADX INFO: renamed from: j */
    public static final int[] f3254j = new int[0];

    /* JADX INFO: renamed from: k */
    public static final Unsafe f3255k = AbstractC1099O1.m2364j();

    /* JADX INFO: renamed from: a */
    public final int[] f3256a;

    /* JADX INFO: renamed from: b */
    public final Object[] f3257b;

    /* JADX INFO: renamed from: c */
    public final int f3258c;

    /* JADX INFO: renamed from: d */
    public final int f3259d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1115U0 f3260e;

    /* JADX INFO: renamed from: f */
    public final int[] f3261f;

    /* JADX INFO: renamed from: g */
    public final int f3262g;

    /* JADX INFO: renamed from: h */
    public final int f3263h;

    /* JADX INFO: renamed from: i */
    public final C1158g1 f3264i;

    public C1230y1(int[] iArr, Object[] objArr, int i3, int i4, AbstractC1115U0 abstractC1115U0, int[] iArr2, int i5, int i6, C1158g1 c1158g1, C1158g1 c1158g12) {
        this.f3256a = iArr;
        this.f3257b = objArr;
        this.f3258c = i3;
        this.f3259d = i4;
        this.f3261f = iArr2;
        this.f3262g = i5;
        this.f3263h = i6;
        this.f3264i = c1158g1;
        this.f3260e = abstractC1115U0;
    }

    /* JADX INFO: renamed from: E */
    public static Field m2607E(Class cls, String str) {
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

    /* JADX INFO: renamed from: r */
    public static boolean m2608r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1166i1) {
            return ((AbstractC1166i1) obj).m2520c();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0283  */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.play_billing.C1230y1 m2609u(com.google.android.gms.internal.play_billing.C1069E1 r33, com.google.android.gms.internal.play_billing.C1158g1 r34, com.google.android.gms.internal.play_billing.C1158g1 r35) {
        /*
            Method dump skipped, instruction units count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.m2609u(com.google.android.gms.internal.play_billing.E1, com.google.android.gms.internal.play_billing.g1, com.google.android.gms.internal.play_billing.g1):com.google.android.gms.internal.play_billing.y1");
    }

    /* JADX INFO: renamed from: v */
    public static int m2610v(long j3, Object obj) {
        return ((Integer) AbstractC1099O1.m2363i(j3, obj)).intValue();
    }

    /* JADX INFO: renamed from: x */
    public static int m2611x(int i3) {
        return (i3 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: z */
    public static long m2612z(long j3, Object obj) {
        return ((Long) AbstractC1099O1.m2363i(j3, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC1174k1 m2613A(int i3) {
        int i4 = i3 / 3;
        return (InterfaceC1174k1) this.f3257b[i4 + i4 + 1];
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC1072F1 m2614B(int i3) {
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        Object[] objArr = this.f3257b;
        InterfaceC1072F1 interfaceC1072F1 = (InterfaceC1072F1) objArr[i5];
        if (interfaceC1072F1 != null) {
            return interfaceC1072F1;
        }
        InterfaceC1072F1 interfaceC1072F1M2282a = C1063C1.f2997c.m2282a((Class) objArr[i5 + 1]);
        objArr[i5] = interfaceC1072F1M2282a;
        return interfaceC1072F1M2282a;
    }

    /* JADX INFO: renamed from: C */
    public final Object m2615C(int i3, Object obj) {
        InterfaceC1072F1 interfaceC1072F1M2614B = m2614B(i3);
        int iM2628y = m2628y(i3) & 1048575;
        if (!m2623p(i3, obj)) {
            return interfaceC1072F1M2614B.mo2304i();
        }
        Object object = f3255k.getObject(obj, iM2628y);
        if (m2608r(object)) {
            return object;
        }
        AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1M2614B.mo2304i();
        if (object != null) {
            interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i, object);
        }
        return abstractC1166i1Mo2304i;
    }

    /* JADX INFO: renamed from: D */
    public final Object m2616D(Object obj, int i3, int i4) {
        InterfaceC1072F1 interfaceC1072F1M2614B = m2614B(i4);
        if (!m2625s(obj, i3, i4)) {
            return interfaceC1072F1M2614B.mo2304i();
        }
        Object object = f3255k.getObject(obj, m2628y(i4) & 1048575);
        if (m2608r(object)) {
            return object;
        }
        AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1M2614B.mo2304i();
        if (object != null) {
            interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i, object);
        }
        return abstractC1166i1Mo2304i;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: a */
    public final boolean mo2296a(AbstractC1166i1 abstractC1166i1, Object obj) {
        boolean zM2313e;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3256a;
            if (i3 >= iArr.length) {
                return abstractC1166i1.zzc.equals(((AbstractC1166i1) obj).zzc);
            }
            int iM2628y = m2628y(i3);
            long j3 = iM2628y & 1048575;
            switch (m2611x(iM2628y)) {
                case 0:
                    if (m2622o(abstractC1166i1, obj, i3)) {
                        AbstractC1096N1 abstractC1096N1 = AbstractC1099O1.f3056c;
                        if (Double.doubleToLongBits(abstractC1096N1.mo2345a(j3, abstractC1166i1)) == Double.doubleToLongBits(abstractC1096N1.mo2345a(j3, obj))) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case 1:
                    if (m2622o(abstractC1166i1, obj, i3)) {
                        AbstractC1096N1 abstractC1096N12 = AbstractC1099O1.f3056c;
                        if (Float.floatToIntBits(abstractC1096N12.mo2346b(j3, abstractC1166i1)) == Float.floatToIntBits(abstractC1096N12.mo2346b(j3, obj))) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case 2:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2361g(j3, abstractC1166i1) == AbstractC1099O1.m2361g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 3:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2361g(j3, abstractC1166i1) == AbstractC1099O1.m2361g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 4:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 5:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2361g(j3, abstractC1166i1) == AbstractC1099O1.m2361g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m2622o(abstractC1166i1, obj, i3)) {
                        AbstractC1096N1 abstractC1096N13 = AbstractC1099O1.f3056c;
                        if (abstractC1096N13.mo2351g(j3, abstractC1166i1) == abstractC1096N13.mo2351g(j3, obj)) {
                            continue;
                            i3 += 3;
                        }
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 9:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 10:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 11:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 12:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 13:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 14:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2361g(j3, abstractC1166i1) == AbstractC1099O1.m2361g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 15:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2360f(j3, abstractC1166i1) == AbstractC1099O1.m2360f(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 16:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1099O1.m2361g(j3, abstractC1166i1) == AbstractC1099O1.m2361g(j3, obj)) {
                        continue;
                        i3 += 3;
                    }
                    break;
                case 17:
                    if (m2622o(abstractC1166i1, obj, i3) && AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj))) {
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
                    zM2313e = AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj));
                    break;
                case 50:
                    zM2313e = AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj));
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
                    if (AbstractC1099O1.m2360f(j4, abstractC1166i1) == AbstractC1099O1.m2360f(j4, obj) && AbstractC1075G1.m2313e(AbstractC1099O1.m2363i(j3, abstractC1166i1), AbstractC1099O1.m2363i(j3, obj))) {
                        continue;
                        i3 += 3;
                    }
                    break;
                default:
                    i3 += 3;
                    break;
            }
            if (zM2313e) {
                i3 += 3;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2297b(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.mo2297b(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: c */
    public final void mo2298c(Object obj, byte[] bArr, int i3, int i4, C1124X0 c1124x0) {
        m2626t(obj, bArr, i3, i4, 0, c1124x0);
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
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: d */
    public final void mo2299d(Object obj, C1210t1 c1210t1) throws C0938k {
        int i3;
        ?? r16;
        ?? r5;
        Unsafe unsafe = f3255k;
        int i4 = 1048575;
        boolean z3 = false;
        int i5 = 1048575;
        ?? r1 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f3256a;
            if (i6 >= iArr.length) {
                ((AbstractC1166i1) obj).zzc.m2342d(c1210t1);
                return;
            }
            int iM2628y = m2628y(i6);
            int iM2611x = m2611x(iM2628y);
            int i7 = iArr[i6];
            if (iM2611x <= 17) {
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
            long j3 = iM2628y & i4;
            switch (iM2611x) {
                case 0:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2573k(i7, AbstractC1099O1.m2358d(j3, obj));
                    }
                    break;
                case 1:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2577o(i7, AbstractC1099O1.m2359e(j3, obj));
                    }
                    break;
                case 2:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2580r(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 3:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2569g(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 4:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2579q(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 5:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2576n(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2575m(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2570h(i7, AbstractC1099O1.m2374t(j3, obj));
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ((C1138b1) c1210t1.f3221a).m2444d0((String) object, i7);
                        } else {
                            c1210t1.m2571i(i7, (C1134a1) object);
                        }
                    }
                    break;
                case 9:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2581s(i7, unsafe.getObject(obj, j3), m2614B(i6));
                    }
                    break;
                case 10:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2571i(i7, (C1134a1) unsafe.getObject(obj, j3));
                    }
                    break;
                case 11:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2568f(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 12:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2574l(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 13:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2582t(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 14:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2583u(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 15:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2565c(i7, unsafe.getInt(obj, j3));
                    }
                    break;
                case 16:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2566d(unsafe.getLong(obj, j3), i7);
                    }
                    break;
                case 17:
                    if (m2624q(obj, i6, i3, r16 == true ? 1 : 0, r5)) {
                        c1210t1.m2578p(i7, unsafe.getObject(obj, j3), m2614B(i6));
                    }
                    break;
                case 18:
                    AbstractC1075G1.m2329u(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 19:
                    AbstractC1075G1.m2333y(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 20:
                    AbstractC1075G1.m2306A(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 21:
                    AbstractC1075G1.m2312d(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 22:
                    AbstractC1075G1.m2334z(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 23:
                    AbstractC1075G1.m2332x(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 24:
                    AbstractC1075G1.m2331w(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 25:
                    AbstractC1075G1.m2328t(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 26:
                    int i10 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j3);
                    C1158g1 c1158g1 = AbstractC1075G1.f3021a;
                    if (list != null && !list.isEmpty()) {
                        c1210t1.m2567e(i10, list);
                    }
                    break;
                case 27:
                    int i11 = iArr[i6];
                    ?? r02 = (List) unsafe.getObject(obj, j3);
                    InterfaceC1072F1 interfaceC1072F1M2614B = m2614B(i6);
                    C1158g1 c1158g12 = AbstractC1075G1.f3021a;
                    if (r02 != 0 && !r02.isEmpty()) {
                        for (?? r3 = z3; r3 < r02.size(); r3++) {
                            c1210t1.m2581s(i11, r02.get(r3), interfaceC1072F1M2614B);
                        }
                    }
                    break;
                case 28:
                    int i12 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j3);
                    C1158g1 c1158g13 = AbstractC1075G1.f3021a;
                    if (list2 != null && !list2.isEmpty()) {
                        c1210t1.m2572j(i12, list2);
                    }
                    break;
                case 29:
                    AbstractC1075G1.m2311c(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 30:
                    AbstractC1075G1.m2330v(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 31:
                    AbstractC1075G1.m2307B(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 32:
                    AbstractC1075G1.m2308C(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 33:
                    AbstractC1075G1.m2309a(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 34:
                    AbstractC1075G1.m2310b(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, z3);
                    break;
                case 35:
                    AbstractC1075G1.m2329u(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 36:
                    AbstractC1075G1.m2333y(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 37:
                    AbstractC1075G1.m2306A(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 38:
                    AbstractC1075G1.m2312d(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 39:
                    AbstractC1075G1.m2334z(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 40:
                    AbstractC1075G1.m2332x(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 41:
                    AbstractC1075G1.m2331w(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 42:
                    AbstractC1075G1.m2328t(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 43:
                    AbstractC1075G1.m2311c(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 44:
                    AbstractC1075G1.m2330v(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 45:
                    AbstractC1075G1.m2307B(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 46:
                    AbstractC1075G1.m2308C(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 47:
                    AbstractC1075G1.m2309a(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 48:
                    AbstractC1075G1.m2310b(iArr[i6], (List) unsafe.getObject(obj, j3), c1210t1, true);
                    break;
                case 49:
                    int i13 = iArr[i6];
                    ?? r03 = (List) unsafe.getObject(obj, j3);
                    InterfaceC1072F1 interfaceC1072F1M2614B2 = m2614B(i6);
                    C1158g1 c1158g14 = AbstractC1075G1.f3021a;
                    if (r03 != 0 && !r03.isEmpty()) {
                        for (?? r32 = z3; r32 < r03.size(); r32++) {
                            c1210t1.m2578p(i13, r03.get(r32), interfaceC1072F1M2614B2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        int i14 = i6 / 3;
                        AbstractC0010h.m20o(this.f3257b[i14 + i14]);
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2573k(i7, ((Double) AbstractC1099O1.m2363i(j3, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2577o(i7, ((Float) AbstractC1099O1.m2363i(j3, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2580r(m2612z(j3, obj), i7);
                    }
                    break;
                case 54:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2569g(m2612z(j3, obj), i7);
                    }
                    break;
                case 55:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2579q(i7, m2610v(j3, obj));
                    }
                    break;
                case 56:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2576n(m2612z(j3, obj), i7);
                    }
                    break;
                case 57:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2575m(i7, m2610v(j3, obj));
                    }
                    break;
                case 58:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2570h(i7, ((Boolean) AbstractC1099O1.m2363i(j3, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m2625s(obj, i7, i6)) {
                        Object object2 = unsafe.getObject(obj, j3);
                        if (object2 instanceof String) {
                            ((C1138b1) c1210t1.f3221a).m2444d0((String) object2, i7);
                        } else {
                            c1210t1.m2571i(i7, (C1134a1) object2);
                        }
                    }
                    break;
                case 60:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2581s(i7, unsafe.getObject(obj, j3), m2614B(i6));
                    }
                    break;
                case 61:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2571i(i7, (C1134a1) unsafe.getObject(obj, j3));
                    }
                    break;
                case 62:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2568f(i7, m2610v(j3, obj));
                    }
                    break;
                case 63:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2574l(i7, m2610v(j3, obj));
                    }
                    break;
                case 64:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2582t(i7, m2610v(j3, obj));
                    }
                    break;
                case 65:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2583u(m2612z(j3, obj), i7);
                    }
                    break;
                case 66:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2565c(i7, m2610v(j3, obj));
                    }
                    break;
                case 67:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2566d(m2612z(j3, obj), i7);
                    }
                    break;
                case 68:
                    if (m2625s(obj, i7, i6)) {
                        c1210t1.m2578p(i7, unsafe.getObject(obj, j3), m2614B(i6));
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
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo2300e(com.google.android.gms.internal.play_billing.AbstractC1166i1 r19) {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.mo2300e(com.google.android.gms.internal.play_billing.i1):int");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: f */
    public final void mo2301f(Object obj, Object obj2) {
        if (!m2608r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3256a;
            if (i3 >= iArr.length) {
                AbstractC1075G1.m2327s(obj, obj2);
                return;
            }
            int iM2628y = m2628y(i3);
            int i4 = iM2628y & 1048575;
            int iM2611x = m2611x(iM2628y);
            int i5 = iArr[i3];
            long j3 = i4;
            switch (iM2611x) {
                case 0:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2366l(obj, j3, AbstractC1099O1.f3056c.mo2345a(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 1:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2367m(obj, j3, AbstractC1099O1.f3056c.mo2346b(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 2:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2369o(obj, j3, AbstractC1099O1.m2361g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 3:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2369o(obj, j3, AbstractC1099O1.m2361g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 4:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case 5:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2369o(obj, j3, AbstractC1099O1.m2361g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2365k(obj, j3, AbstractC1099O1.f3056c.mo2351g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2370p(j3, obj, AbstractC1099O1.m2363i(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 9:
                    m2617j(obj, i3, obj2);
                    break;
                case 10:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2370p(j3, obj, AbstractC1099O1.m2363i(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 11:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case 12:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case 13:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case 14:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2369o(obj, j3, AbstractC1099O1.m2361g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 15:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2368n(AbstractC1099O1.m2360f(j3, obj2), j3, obj);
                        m2619l(i3, obj);
                    }
                    break;
                case 16:
                    if (m2623p(i3, obj2)) {
                        AbstractC1099O1.m2369o(obj, j3, AbstractC1099O1.m2361g(j3, obj2));
                        m2619l(i3, obj);
                    }
                    break;
                case 17:
                    m2617j(obj, i3, obj2);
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
                    InterfaceC1182m1 interfaceC1182m1Mo2288b = (InterfaceC1182m1) AbstractC1099O1.m2363i(j3, obj);
                    InterfaceC1182m1 interfaceC1182m1 = (InterfaceC1182m1) AbstractC1099O1.m2363i(j3, obj2);
                    int size = interfaceC1182m1Mo2288b.size();
                    int size2 = interfaceC1182m1.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC1118V0) interfaceC1182m1Mo2288b).f3082f) {
                            interfaceC1182m1Mo2288b = interfaceC1182m1Mo2288b.mo2288b(size2 + size);
                        }
                        interfaceC1182m1Mo2288b.addAll(interfaceC1182m1);
                    }
                    if (size > 0) {
                        interfaceC1182m1 = interfaceC1182m1Mo2288b;
                    }
                    AbstractC1099O1.m2370p(j3, obj, interfaceC1182m1);
                    break;
                case 50:
                    C1158g1 c1158g1 = AbstractC1075G1.f3021a;
                    AbstractC1099O1.m2370p(j3, obj, C1158g1.m2506c(AbstractC1099O1.m2363i(j3, obj), AbstractC1099O1.m2363i(j3, obj2)));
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
                    if (m2625s(obj2, i5, i3)) {
                        AbstractC1099O1.m2370p(j3, obj, AbstractC1099O1.m2363i(j3, obj2));
                        AbstractC1099O1.m2368n(i5, iArr[i3 + 2] & 1048575, obj);
                    }
                    break;
                case 60:
                    m2618k(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m2625s(obj2, i5, i3)) {
                        AbstractC1099O1.m2370p(j3, obj, AbstractC1099O1.m2363i(j3, obj2));
                        AbstractC1099O1.m2368n(i5, iArr[i3 + 2] & 1048575, obj);
                    }
                    break;
                case 68:
                    m2618k(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo2302g(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.mo2302g(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo2303h(com.google.android.gms.internal.play_billing.AbstractC1166i1 r11) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.mo2303h(com.google.android.gms.internal.play_billing.i1):int");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: i */
    public final AbstractC1166i1 mo2304i() {
        return (AbstractC1166i1) ((AbstractC1166i1) this.f3260e).mo2354d(4);
    }

    /* JADX INFO: renamed from: j */
    public final void m2617j(Object obj, int i3, Object obj2) {
        if (m2623p(i3, obj2)) {
            int iM2628y = m2628y(i3) & 1048575;
            Unsafe unsafe = f3255k;
            long j3 = iM2628y;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f3256a[i3] + " is present but null: " + obj2.toString());
            }
            InterfaceC1072F1 interfaceC1072F1M2614B = m2614B(i3);
            if (!m2623p(i3, obj)) {
                if (m2608r(object)) {
                    AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1M2614B.mo2304i();
                    interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i, object);
                    unsafe.putObject(obj, j3, abstractC1166i1Mo2304i);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                m2619l(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!m2608r(object2)) {
                AbstractC1166i1 abstractC1166i1Mo2304i2 = interfaceC1072F1M2614B.mo2304i();
                interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i2, object2);
                unsafe.putObject(obj, j3, abstractC1166i1Mo2304i2);
                object2 = abstractC1166i1Mo2304i2;
            }
            interfaceC1072F1M2614B.mo2301f(object2, object);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2618k(Object obj, int i3, Object obj2) {
        int[] iArr = this.f3256a;
        int i4 = iArr[i3];
        if (m2625s(obj2, i4, i3)) {
            int iM2628y = m2628y(i3) & 1048575;
            Unsafe unsafe = f3255k;
            long j3 = iM2628y;
            Object object = unsafe.getObject(obj2, j3);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2.toString());
            }
            InterfaceC1072F1 interfaceC1072F1M2614B = m2614B(i3);
            if (!m2625s(obj, i4, i3)) {
                if (m2608r(object)) {
                    AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1M2614B.mo2304i();
                    interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i, object);
                    unsafe.putObject(obj, j3, abstractC1166i1Mo2304i);
                } else {
                    unsafe.putObject(obj, j3, object);
                }
                AbstractC1099O1.m2368n(i4, iArr[i3 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j3);
            if (!m2608r(object2)) {
                AbstractC1166i1 abstractC1166i1Mo2304i2 = interfaceC1072F1M2614B.mo2304i();
                interfaceC1072F1M2614B.mo2301f(abstractC1166i1Mo2304i2, object2);
                unsafe.putObject(obj, j3, abstractC1166i1Mo2304i2);
                object2 = abstractC1166i1Mo2304i2;
            }
            interfaceC1072F1M2614B.mo2301f(object2, object);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2619l(int i3, Object obj) {
        int i4 = this.f3256a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        AbstractC1099O1.m2368n((1 << (i4 >>> 20)) | AbstractC1099O1.m2360f(j3, obj), j3, obj);
    }

    /* JADX INFO: renamed from: m */
    public final void m2620m(Object obj, int i3, Object obj2) {
        f3255k.putObject(obj, m2628y(i3) & 1048575, obj2);
        m2619l(i3, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m2621n(Object obj, int i3, int i4, Object obj2) {
        f3255k.putObject(obj, m2628y(i4) & 1048575, obj2);
        AbstractC1099O1.m2368n(i3, this.f3256a[i4 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2622o(AbstractC1166i1 abstractC1166i1, Object obj, int i3) {
        return m2623p(i3, abstractC1166i1) == m2623p(i3, obj);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2623p(int i3, Object obj) {
        int i4 = this.f3256a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & AbstractC1099O1.m2360f(j3, obj)) != 0;
        }
        int iM2628y = m2628y(i3);
        long j4 = iM2628y & 1048575;
        switch (m2611x(iM2628y)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC1099O1.f3056c.mo2345a(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC1099O1.f3056c.mo2346b(j4, obj)) != 0;
            case 2:
                return AbstractC1099O1.m2361g(j4, obj) != 0;
            case 3:
                return AbstractC1099O1.m2361g(j4, obj) != 0;
            case 4:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case 5:
                return AbstractC1099O1.m2361g(j4, obj) != 0;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return AbstractC1099O1.f3056c.mo2351g(j4, obj);
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                Object objM2363i = AbstractC1099O1.m2363i(j4, obj);
                if (objM2363i instanceof String) {
                    return !((String) objM2363i).isEmpty();
                }
                if (objM2363i instanceof C1134a1) {
                    return !C1134a1.f3120h.equals(objM2363i);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC1099O1.m2363i(j4, obj) != null;
            case 10:
                return !C1134a1.f3120h.equals(AbstractC1099O1.m2363i(j4, obj));
            case 11:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case 12:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case 13:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case 14:
                return AbstractC1099O1.m2361g(j4, obj) != 0;
            case 15:
                return AbstractC1099O1.m2360f(j4, obj) != 0;
            case 16:
                return AbstractC1099O1.m2361g(j4, obj) != 0;
            case 17:
                return AbstractC1099O1.m2363i(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m2624q(Object obj, int i3, int i4, int i5, int i6) {
        return i4 == 1048575 ? m2623p(i3, obj) : (i5 & i6) != 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m2625s(Object obj, int i3, int i4) {
        return AbstractC1099O1.m2360f((long) (this.f3256a[i4 + 2] & 1048575), obj) == i3;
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
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m2626t(java.lang.Object r50, byte[] r51, int r52, int r53, int r54, com.google.android.gms.internal.play_billing.C1124X0 r55) {
        /*
            Method dump skipped, instruction units count: 4098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1230y1.m2626t(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.X0):int");
    }

    /* JADX INFO: renamed from: w */
    public final int m2627w(int i3, int i4) {
        int[] iArr = this.f3256a;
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

    /* JADX INFO: renamed from: y */
    public final int m2628y(int i3) {
        return this.f3256a[i3 + 1];
    }
}
