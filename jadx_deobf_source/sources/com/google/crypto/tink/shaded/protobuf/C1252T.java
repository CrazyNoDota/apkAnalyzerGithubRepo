package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0936j;
import androidx.datastore.preferences.protobuf.C0938k;
import androidx.datastore.preferences.protobuf.C0960y;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import p003A2.AbstractC0010h;
import p045M.C0510k;
import p090Z0.AbstractC0870d;
import p091a.AbstractC0872a;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.T */
/* JADX INFO: loaded from: classes.dex */
public final class C1252T implements InterfaceC1264c0 {

    /* JADX INFO: renamed from: o */
    public static final int[] f3296o = new int[0];

    /* JADX INFO: renamed from: p */
    public static final Unsafe f3297p = AbstractC1288o0.m2897m();

    /* JADX INFO: renamed from: a */
    public final int[] f3298a;

    /* JADX INFO: renamed from: b */
    public final Object[] f3299b;

    /* JADX INFO: renamed from: c */
    public final int f3300c;

    /* JADX INFO: renamed from: d */
    public final int f3301d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1259a f3302e;

    /* JADX INFO: renamed from: f */
    public final boolean f3303f;

    /* JADX INFO: renamed from: g */
    public final boolean f3304g;

    /* JADX INFO: renamed from: h */
    public final int[] f3305h;

    /* JADX INFO: renamed from: i */
    public final int f3306i;

    /* JADX INFO: renamed from: j */
    public final int f3307j;

    /* JADX INFO: renamed from: k */
    public final C1254V f3308k;

    /* JADX INFO: renamed from: l */
    public final AbstractC1242I f3309l;

    /* JADX INFO: renamed from: m */
    public final C1272g0 f3310m;

    /* JADX INFO: renamed from: n */
    public final C1247N f3311n;

    public C1252T(int[] iArr, Object[] objArr, int i3, int i4, AbstractC1259a abstractC1259a, boolean z3, int[] iArr2, int i5, int i6, C1254V c1254v, AbstractC1242I abstractC1242I, C1272g0 c1272g0, C1289p c1289p, C1247N c1247n) {
        this.f3298a = iArr;
        this.f3299b = objArr;
        this.f3300c = i3;
        this.f3301d = i4;
        this.f3303f = abstractC1259a instanceof AbstractC1299w;
        this.f3304g = z3;
        this.f3305h = iArr2;
        this.f3306i = i5;
        this.f3307j = i6;
        this.f3308k = c1254v;
        this.f3309l = abstractC1242I;
        this.f3310m = c1272g0;
        this.f3302e = abstractC1259a;
        this.f3311n = c1247n;
    }

    /* JADX INFO: renamed from: C */
    public static C1252T m2682C(C1262b0 c1262b0, C1254V c1254v, AbstractC1242I abstractC1242I, C1272g0 c1272g0, C1289p c1289p, C1247N c1247n) {
        if (c1262b0 instanceof C1262b0) {
            return m2683D(c1262b0, c1254v, abstractC1242I, c1272g0, c1289p, c1247n);
        }
        c1262b0.getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: D */
    public static C1252T m2683D(C1262b0 c1262b0, C1254V c1254v, AbstractC1242I abstractC1242I, C1272g0 c1272g0, C1289p c1289p, C1247N c1247n) {
        int i3;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        int i23;
        Field fieldM2687Q;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Field fieldM2687Q2;
        Field fieldM2687Q3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        int i31 = 0;
        boolean z3 = c1262b0.m2746d() == 2;
        String strM2745c = c1262b0.m2745c();
        int length = strM2745c.length();
        if (strM2745c.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i3 = i32 + 1;
                if (strM2745c.charAt(i32) < 55296) {
                    break;
                }
                i32 = i3;
            }
        } else {
            i3 = 1;
        }
        int i33 = i3 + 1;
        int iCharAt4 = strM2745c.charAt(i3);
        if (iCharAt4 >= 55296) {
            int i34 = iCharAt4 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt13 = strM2745c.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt4 = i34 | (cCharAt13 << i35);
            i33 = i30;
        }
        if (iCharAt4 == 0) {
            i6 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            iArr = f3296o;
            i5 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt5 = strM2745c.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i14 = i36 + 1;
                    cCharAt8 = strM2745c.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i14;
                }
                iCharAt5 = i37 | (cCharAt8 << i38);
                i36 = i14;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strM2745c.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i13 = i39 + 1;
                    cCharAt7 = strM2745c.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i13;
                }
                iCharAt6 = i40 | (cCharAt7 << i41);
                i39 = i13;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strM2745c.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i12 = i42 + 1;
                    cCharAt6 = strM2745c.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i12;
                }
                iCharAt7 = i43 | (cCharAt6 << i44);
                i42 = i12;
            }
            int i45 = i42 + 1;
            iCharAt = strM2745c.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i11 = i45 + 1;
                    cCharAt5 = strM2745c.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i11;
                }
                iCharAt = i46 | (cCharAt5 << i47);
                i45 = i11;
            }
            int i48 = i45 + 1;
            int iCharAt8 = strM2745c.charAt(i45);
            if (iCharAt8 >= 55296) {
                int i49 = iCharAt8 & 8191;
                int i50 = 13;
                while (true) {
                    i10 = i48 + 1;
                    cCharAt4 = strM2745c.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i10;
                }
                iCharAt8 = i49 | (cCharAt4 << i50);
                i48 = i10;
            }
            int i51 = i48 + 1;
            iCharAt2 = strM2745c.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i9 = i51 + 1;
                    cCharAt3 = strM2745c.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i9;
                }
                iCharAt2 = i52 | (cCharAt3 << i53);
                i51 = i9;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strM2745c.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i8 = i54 + 1;
                    cCharAt2 = strM2745c.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i8;
                }
                iCharAt9 = i55 | (cCharAt2 << i56);
                i54 = i8;
            }
            int i57 = i54 + 1;
            iCharAt3 = strM2745c.charAt(i54);
            if (iCharAt3 >= 55296) {
                int i58 = iCharAt3 & 8191;
                int i59 = i57;
                int i60 = 13;
                while (true) {
                    i7 = i59 + 1;
                    cCharAt = strM2745c.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i59 = i7;
                }
                iCharAt3 = i58 | (cCharAt << i60);
                i57 = i7;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i4 = (iCharAt5 * 2) + iCharAt6;
            i5 = iCharAt7;
            i6 = iCharAt8;
            iArr = iArr2;
            i31 = iCharAt5;
            i33 = i57;
        }
        Unsafe unsafe = f3297p;
        Object[] objArrM2744b = c1262b0.m2744b();
        Class<?> cls = c1262b0.m2743a().getClass();
        int[] iArr3 = new int[i6 * 3];
        Object[] objArr = new Object[i6 * 2];
        int i61 = iCharAt2 + iCharAt3;
        int i62 = i61;
        int i63 = iCharAt3;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int iCharAt10 = strM2745c.charAt(i33);
            if (iCharAt10 >= 55296) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt12 = strM2745c.charAt(i68);
                    i15 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                    length = i15;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i16 = i29;
            } else {
                i15 = length;
                i16 = i66;
            }
            int i70 = i16 + 1;
            int iCharAt11 = strM2745c.charAt(i16);
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i28 = i72 + 1;
                    cCharAt11 = strM2745c.charAt(i72);
                    i17 = i61;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i72 = i28;
                    i61 = i17;
                }
                iCharAt11 = i71 | (cCharAt11 << i73);
                i18 = i28;
            } else {
                i17 = i61;
                i18 = i70;
            }
            int i74 = iCharAt11 & 255;
            int i75 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            if (i74 >= 51) {
                int i76 = i18 + 1;
                int iCharAt12 = strM2745c.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        cCharAt10 = strM2745c.charAt(i78);
                        i19 = iCharAt;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i78 = i27;
                        iCharAt = i19;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i79);
                    i25 = i27;
                } else {
                    i19 = iCharAt;
                    i25 = i76;
                }
                int i80 = i74 - 51;
                int i81 = i25;
                if (i80 == 9 || i80 == 17) {
                    i26 = 2;
                    objArr[((i65 / 3) * 2) + 1] = objArrM2744b[i4];
                    i4++;
                } else {
                    if (i80 == 12 && !z3) {
                        objArr[((i65 / 3) * 2) + 1] = objArrM2744b[i4];
                        i4++;
                    }
                    i26 = 2;
                }
                int i82 = iCharAt12 * i26;
                Object obj = objArrM2744b[i82];
                if (obj instanceof Field) {
                    fieldM2687Q2 = (Field) obj;
                } else {
                    fieldM2687Q2 = m2687Q(cls, (String) obj);
                    objArrM2744b[i82] = fieldM2687Q2;
                }
                int i83 = i4;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM2687Q2);
                int i84 = i82 + 1;
                Object obj2 = objArrM2744b[i84];
                if (obj2 instanceof Field) {
                    fieldM2687Q3 = (Field) obj2;
                } else {
                    fieldM2687Q3 = m2687Q(cls, (String) obj2);
                    objArrM2744b[i84] = fieldM2687Q3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM2687Q3);
                i22 = 0;
                i20 = i5;
                i23 = i83;
                i21 = i81;
            } else {
                i19 = iCharAt;
                int i85 = i4 + 1;
                Field fieldM2687Q4 = m2687Q(cls, (String) objArrM2744b[i4]);
                i20 = i5;
                if (i74 == 9 || i74 == 17) {
                    objArr[((i65 / 3) * 2) + 1] = fieldM2687Q4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i24 = i4 + 2;
                        objArr[((i65 / 3) * 2) + 1] = objArrM2744b[i85];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        if (!z3) {
                            i24 = i4 + 2;
                            objArr[((i65 / 3) * 2) + 1] = objArrM2744b[i85];
                        }
                    } else if (i74 == 50) {
                        int i86 = i63 + 1;
                        iArr[i63] = i65;
                        int i87 = (i65 / 3) * 2;
                        int i88 = i4 + 2;
                        objArr[i87] = objArrM2744b[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            i85 = i4 + 3;
                            objArr[i87 + 1] = objArrM2744b[i88];
                            i63 = i86;
                        } else {
                            i63 = i86;
                            i85 = i88;
                        }
                    }
                    i85 = i24;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM2687Q4);
                if ((iCharAt11 & 4096) != 4096 || i74 > 17) {
                    iObjectFieldOffset = 1048575;
                    i21 = i18;
                    i22 = 0;
                } else {
                    int i89 = i18 + 1;
                    int iCharAt13 = strM2745c.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i90 = iCharAt13 & 8191;
                        int i91 = 13;
                        while (true) {
                            i21 = i89 + 1;
                            cCharAt9 = strM2745c.charAt(i89);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i90 |= (cCharAt9 & 8191) << i91;
                            i91 += 13;
                            i89 = i21;
                        }
                        iCharAt13 = i90 | (cCharAt9 << i91);
                    } else {
                        i21 = i89;
                    }
                    int i92 = (iCharAt13 / 32) + (i31 * 2);
                    Object obj3 = objArrM2744b[i92];
                    if (obj3 instanceof Field) {
                        fieldM2687Q = (Field) obj3;
                    } else {
                        fieldM2687Q = m2687Q(cls, (String) obj3);
                        objArrM2744b[i92] = fieldM2687Q;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM2687Q);
                    i22 = iCharAt13 % 32;
                }
                if (i74 >= 18 && i74 <= 49) {
                    iArr[i62] = iObjectFieldOffset3;
                    i62++;
                }
                int i93 = i85;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i23 = i93;
            }
            int i94 = i65 + 1;
            iArr3[i65] = iCharAt10;
            int i95 = i65 + 2;
            String str = strM2745c;
            iArr3[i94] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i74 << 20) | iObjectFieldOffset2;
            i65 += 3;
            iArr3[i95] = (i22 << 20) | iObjectFieldOffset;
            i4 = i23;
            iCharAt3 = i75;
            strM2745c = str;
            i5 = i20;
            length = i15;
            i61 = i17;
            i33 = i21;
            iCharAt = i19;
        }
        return new C1252T(iArr3, objArr, i5, iCharAt, c1262b0.m2743a(), z3, iArr, iCharAt3, i61, c1254v, abstractC1242I, c1272g0, c1289p, c1247n);
    }

    /* JADX INFO: renamed from: E */
    public static long m2684E(int i3) {
        return i3 & 1048575;
    }

    /* JADX INFO: renamed from: F */
    public static int m2685F(long j3, Object obj) {
        return ((Integer) AbstractC1288o0.f3381c.m2879i(j3, obj)).intValue();
    }

    /* JADX INFO: renamed from: G */
    public static long m2686G(long j3, Object obj) {
        return ((Long) AbstractC1288o0.f3381c.m2879i(j3, obj)).longValue();
    }

    /* JADX INFO: renamed from: Q */
    public static Field m2687Q(Class cls, String str) {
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

    /* JADX INFO: renamed from: W */
    public static int m2688W(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: Z */
    public static void m2689Z(int i3, Object obj, C1245L c1245l) throws C0938k {
        if (!(obj instanceof String)) {
            c1245l.m2653b(i3, (AbstractC1275i) obj);
            return;
        }
        String str = (String) obj;
        C1281l c1281l = (C1281l) c1245l.f3290a;
        c1281l.m2860r0(i3, 2);
        int i4 = c1281l.f3373i;
        try {
            int iM2850h0 = C1281l.m2850h0(str.length() * 3);
            int iM2850h02 = C1281l.m2850h0(str.length());
            byte[] bArr = c1281l.f3371g;
            int i5 = c1281l.f3372h;
            if (iM2850h02 == iM2850h0) {
                int i6 = i4 + iM2850h02;
                c1281l.f3373i = i6;
                int iMo1046m = AbstractC1294r0.f3394a.mo1046m(str, bArr, i6, i5 - i6);
                c1281l.f3373i = i4;
                c1281l.m2861s0((iMo1046m - i4) - iM2850h02);
                c1281l.f3373i = iMo1046m;
            } else {
                c1281l.m2861s0(AbstractC1294r0.m2910b(str));
                int i7 = c1281l.f3373i;
                c1281l.f3373i = AbstractC1294r0.f3394a.mo1046m(str, bArr, i7, i5 - i7);
            }
        } catch (C1292q0 e) {
            c1281l.f3373i = i4;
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

    /* JADX INFO: renamed from: l */
    public static void m2690l(Object obj) {
        if (m2691t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m2691t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1299w) {
            return ((AbstractC1299w) obj).m2932p();
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public static List m2692v(AbstractC1299w abstractC1299w, long j3) {
        return (List) AbstractC1288o0.f3381c.m2879i(j3, abstractC1299w);
    }

    /* JADX INFO: renamed from: A */
    public final Object m2693A(int i3, Object obj) {
        InterfaceC1264c0 interfaceC1264c0M2725p = m2725p(i3);
        long jM2709X = m2709X(i3) & 1048575;
        if (!m2728s(i3, obj)) {
            return interfaceC1264c0M2725p.mo2713c();
        }
        Object object = f3297p.getObject(obj, jM2709X);
        if (m2691t(object)) {
            return object;
        }
        Object objMo2713c = interfaceC1264c0M2725p.mo2713c();
        if (object != null) {
            interfaceC1264c0M2725p.mo2712b(objMo2713c, object);
        }
        return objMo2713c;
    }

    /* JADX INFO: renamed from: B */
    public final Object m2694B(Object obj, int i3, int i4) {
        InterfaceC1264c0 interfaceC1264c0M2725p = m2725p(i4);
        if (!m2729u(obj, i3, i4)) {
            return interfaceC1264c0M2725p.mo2713c();
        }
        Object object = f3297p.getObject(obj, m2709X(i4) & 1048575);
        if (m2691t(object)) {
            return object;
        }
        Object objMo2713c = interfaceC1264c0M2725p.mo2713c();
        if (object != null) {
            interfaceC1264c0M2725p.mo2712b(objMo2713c, object);
        }
        return objMo2713c;
    }

    /* JADX INFO: renamed from: H */
    public final void m2695H(int i3, long j3, Object obj) {
        Unsafe unsafe = f3297p;
        Object objM2724o = m2724o(i3);
        Object object = unsafe.getObject(obj, j3);
        this.f3311n.getClass();
        if (C1247N.m2674c(object)) {
            C1246M c1246mM2676e = C1247N.m2676e();
            C1247N.m2675d(c1246mM2676e, object);
            unsafe.putObject(obj, j3, c1246mM2676e);
        }
        C1247N.m2672a(objM2724o);
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public final int m2696I(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, C1265d c1265d) throws C1236C {
        Unsafe unsafe = f3297p;
        long j4 = this.f3298a[i10 + 2] & 1048575;
        switch (i9) {
            case 51:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Double.valueOf(AbstractC0872a.m1672s(bArr, i3)));
                int i11 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i11;
            case 52:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Float.valueOf(AbstractC0872a.m1684y(bArr, i3)));
                int i12 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i12;
            case 53:
            case 54:
                if (i7 != 0) {
                    return i3;
                }
                int iM1638W = AbstractC0872a.m1638W(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, Long.valueOf(c1265d.f3331b));
                unsafe.putInt(obj, j4, i6);
                return iM1638W;
            case 55:
            case 62:
                if (i7 != 0) {
                    return i3;
                }
                int iM1636U = AbstractC0872a.m1636U(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, Integer.valueOf(c1265d.f3330a));
                unsafe.putInt(obj, j4, i6);
                return iM1636U;
            case 56:
            case 65:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Long.valueOf(AbstractC0872a.m1680w(bArr, i3)));
                int i13 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i13;
            case 57:
            case 64:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Integer.valueOf(AbstractC0872a.m1676u(bArr, i3)));
                int i14 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i14;
            case 58:
                if (i7 != 0) {
                    return i3;
                }
                int iM1638W2 = AbstractC0872a.m1638W(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, Boolean.valueOf(c1265d.f3331b != 0));
                unsafe.putInt(obj, j4, i6);
                return iM1638W2;
            case 59:
                if (i7 != 2) {
                    return i3;
                }
                int iM1636U2 = AbstractC0872a.m1636U(bArr, i3, c1265d);
                int i15 = c1265d.f3330a;
                if (i15 == 0) {
                    unsafe.putObject(obj, j3, "");
                } else {
                    if ((i8 & 536870912) != 0 && !AbstractC1294r0.m2913e(bArr, iM1636U2, iM1636U2 + i15)) {
                        throw C1236C.m2633b();
                    }
                    unsafe.putObject(obj, j3, new String(bArr, iM1636U2, i15, AbstractC1234A.f3270a));
                    iM1636U2 += i15;
                }
                unsafe.putInt(obj, j4, i6);
                return iM1636U2;
            case 60:
                if (i7 != 2) {
                    return i3;
                }
                Object objM2694B = m2694B(obj, i6, i10);
                int iM1661l0 = AbstractC0872a.m1661l0(objM2694B, m2725p(i10), bArr, i3, i4, c1265d);
                m2708V(obj, i6, i10, objM2694B);
                return iM1661l0;
            case 61:
                if (i7 != 2) {
                    return i3;
                }
                int iM1668q = AbstractC0872a.m1668q(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, c1265d.f3332c);
                unsafe.putInt(obj, j4, i6);
                return iM1668q;
            case 63:
                if (i7 != 0) {
                    return i3;
                }
                int iM1636U3 = AbstractC0872a.m1636U(bArr, i3, c1265d);
                int i16 = c1265d.f3330a;
                m2723n(i10);
                unsafe.putObject(obj, j3, Integer.valueOf(i16));
                unsafe.putInt(obj, j4, i6);
                return iM1636U3;
            case 66:
                if (i7 != 0) {
                    return i3;
                }
                int iM1636U4 = AbstractC0872a.m1636U(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, Integer.valueOf(AbstractC0870d.m1573d(c1265d.f3330a)));
                unsafe.putInt(obj, j4, i6);
                return iM1636U4;
            case 67:
                if (i7 != 0) {
                    return i3;
                }
                int iM1638W3 = AbstractC0872a.m1638W(bArr, i3, c1265d);
                unsafe.putObject(obj, j3, Long.valueOf(AbstractC0870d.m1574e(c1265d.f3331b)));
                unsafe.putInt(obj, j4, i6);
                return iM1638W3;
            case 68:
                if (i7 != 3) {
                    return i3;
                }
                Object objM2694B2 = m2694B(obj, i6, i10);
                int iM1659k0 = AbstractC0872a.m1659k0(objM2694B2, m2725p(i10), bArr, i3, i4, (i5 & (-8)) | 4, c1265d);
                m2708V(obj, i6, i10, objM2694B2);
                return iM1659k0;
            default:
                return i3;
        }
    }

    /* JADX WARN: Type update failed for variable: r31v0 'this'  ??, new type: com.google.crypto.tink.shaded.protobuf.T
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11201. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX INFO: renamed from: J */
    public final int m2697J(Object obj, byte[] bArr, int i3, int i4, int i5, C1265d c1265d) {
        Unsafe unsafe;
        int i6;
        int i7;
        int iM1635T;
        int i8;
        int iM2706T;
        int iM2706T2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iM1638W;
        int i22;
        int i23;
        C1252T c1252t = this;
        byte[] bArr2 = bArr;
        int i24 = i4;
        int i25 = i5;
        C1265d c1265d2 = c1265d;
        m2690l(obj);
        Unsafe unsafe2 = f3297p;
        int iM1634R = i3;
        int i26 = -1;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 1048575;
        while (true) {
            if (iM1634R < i24) {
                int i31 = iM1634R + 1;
                byte b3 = bArr2[iM1634R];
                if (b3 < 0) {
                    iM1635T = AbstractC0872a.m1635T(b3, bArr2, i31, c1265d2);
                    i7 = c1265d2.f3330a;
                } else {
                    i7 = b3;
                    iM1635T = i31;
                }
                int i32 = i7 >>> 3;
                int i33 = i7 & 7;
                int i34 = c1252t.f3301d;
                int i35 = iM1635T;
                int i36 = c1252t.f3300c;
                int i37 = i7;
                if (i32 > i26) {
                    iM2706T2 = (i32 < i36 || i32 > i34) ? -1 : c1252t.m2706T(i32, i27 / 3);
                    i9 = -1;
                    i8 = 0;
                } else {
                    if (i32 < i36 || i32 > i34) {
                        i8 = 0;
                        iM2706T = -1;
                    } else {
                        i8 = 0;
                        iM2706T = c1252t.m2706T(i32, 0);
                    }
                    iM2706T2 = iM2706T;
                    i9 = -1;
                }
                if (iM2706T2 == i9) {
                    i10 = i30;
                    i11 = i32;
                    i12 = i8;
                    unsafe = unsafe2;
                    i6 = i25;
                    i13 = i35;
                    i14 = i37;
                    i15 = i29;
                } else {
                    int[] iArr = c1252t.f3298a;
                    int i38 = iArr[iM2706T2 + 1];
                    int iM2688W = m2688W(i38);
                    long j3 = i38 & 1048575;
                    if (iM2688W <= 17) {
                        int i39 = iArr[iM2706T2 + 2];
                        int i40 = 1 << (i39 >>> 20);
                        int i41 = i39 & 1048575;
                        if (i41 != i30) {
                            if (i30 != 1048575) {
                                unsafe2.putInt(obj, i30, i29);
                            }
                            i17 = i41;
                            i16 = unsafe2.getInt(obj, i41);
                        } else {
                            i16 = i29;
                            i17 = i30;
                        }
                        switch (iM2688W) {
                            case 0:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 1) {
                                    AbstractC1288o0.m2902r(obj, j3, AbstractC0872a.m1672s(bArr2, i18));
                                    iM1634R = i18 + 8;
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 1:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 5) {
                                    AbstractC1288o0.m2903s(obj, j3, AbstractC0872a.m1684y(bArr2, i18));
                                    iM1634R = i18 + 4;
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 2:
                            case 3:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    iM1638W = AbstractC0872a.m1638W(bArr2, i18, c1265d2);
                                    unsafe2.putLong(obj, j3, c1265d2.f3331b);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iM1634R = iM1638W;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 4:
                            case 11:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    iM1634R = AbstractC0872a.m1636U(bArr2, i18, c1265d2);
                                    unsafe2.putInt(obj, j3, c1265d2.f3330a);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 5:
                            case 14:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 1) {
                                    unsafe2.putLong(obj, j3, AbstractC0872a.m1680w(bArr2, i22));
                                    iM1634R = i22 + 8;
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 13:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 5) {
                                    unsafe2.putInt(obj, j3, AbstractC0872a.m1676u(bArr2, i22));
                                    iM1634R = i22 + 4;
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    int iM1638W2 = AbstractC0872a.m1638W(bArr2, i22, c1265d2);
                                    AbstractC1288o0.m2898n(obj, j3, c1265d2.f3331b != 0);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iM1634R = iM1638W2;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 2) {
                                    iM1634R = (i38 & 536870912) == 0 ? AbstractC0872a.m1630N(bArr2, i22, c1265d2) : AbstractC0872a.m1633Q(bArr2, i22, c1265d2);
                                    unsafe2.putObject(obj, j3, c1265d2.f3332c);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 9:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 2) {
                                    Object objM2693A = c1252t.m2693A(i21, obj);
                                    iM1634R = AbstractC0872a.m1661l0(objM2693A, c1252t.m2725p(i21), bArr, i22, i4, c1265d);
                                    c1252t.m2707U(obj, i21, objM2693A);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 10:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 2) {
                                    iM1634R = AbstractC0872a.m1668q(bArr2, i22, c1265d2);
                                    unsafe2.putObject(obj, j3, c1265d2.f3332c);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 12:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    iM1634R = AbstractC0872a.m1636U(bArr2, i22, c1265d2);
                                    int i42 = c1265d2.f3330a;
                                    c1252t.m2723n(i21);
                                    unsafe2.putInt(obj, j3, i42);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 15:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    iM1634R = AbstractC0872a.m1636U(bArr2, i22, c1265d2);
                                    unsafe2.putInt(obj, j3, AbstractC0870d.m1573d(c1265d2.f3330a));
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 16:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                if (i33 == 0) {
                                    iM1638W = AbstractC0872a.m1638W(bArr2, i22, c1265d2);
                                    unsafe2.putLong(obj, j3, AbstractC0870d.m1574e(c1265d2.f3331b));
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iM1634R = iM1638W;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            case 17:
                                if (i33 == 3) {
                                    Object objM2693A2 = c1252t.m2693A(iM2706T2, obj);
                                    i20 = i17;
                                    i19 = i37;
                                    i21 = iM2706T2;
                                    i11 = i32;
                                    iM1634R = AbstractC0872a.m1659k0(objM2693A2, c1252t.m2725p(iM2706T2), bArr, i35, i4, (i32 << 3) | 4, c1265d);
                                    c1252t.m2707U(obj, i21, objM2693A2);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    i27 = i21;
                                    i26 = i11;
                                    i28 = i19;
                                    i30 = i20;
                                    i25 = i5;
                                } else {
                                    i11 = i32;
                                    i22 = i35;
                                    i19 = i37;
                                    i20 = i17;
                                    i21 = iM2706T2;
                                    i18 = i22;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i12 = i21;
                                    i14 = i19;
                                    i10 = i20;
                                    i6 = i5;
                                    i15 = i16;
                                }
                                break;
                            default:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iM2706T2;
                                i13 = i18;
                                unsafe = unsafe2;
                                i12 = i21;
                                i14 = i19;
                                i10 = i20;
                                i6 = i5;
                                i15 = i16;
                                break;
                        }
                    } else {
                        i11 = i32;
                        int i43 = iM2706T2;
                        if (iM2688W != 27) {
                            i15 = i29;
                            i10 = i30;
                            if (iM2688W <= 49) {
                                unsafe = unsafe2;
                                i12 = i43;
                                iM1634R = m2699L(obj, bArr, i35, i4, i37, i33, i43, i38, iM2688W, j3, c1265d);
                                if (iM1634R != i35) {
                                    c1252t = this;
                                    bArr2 = bArr;
                                    i24 = i4;
                                    i25 = i5;
                                    c1265d2 = c1265d;
                                    i26 = i11;
                                    i28 = i37;
                                    i29 = i15;
                                    i30 = i10;
                                    unsafe2 = unsafe;
                                    i27 = i12;
                                } else {
                                    i6 = i5;
                                    i13 = iM1634R;
                                }
                            } else {
                                i23 = i35;
                                unsafe = unsafe2;
                                i12 = i43;
                                if (iM2688W != 50) {
                                    iM1634R = m2696I(obj, bArr, i23, i4, i37, i11, i33, i38, iM2688W, j3, i12, c1265d);
                                    if (iM1634R != i23) {
                                        c1252t = this;
                                        bArr2 = bArr;
                                        i24 = i4;
                                        i25 = i5;
                                        c1265d2 = c1265d;
                                        i27 = i12;
                                        i26 = i11;
                                        i28 = i37;
                                        i29 = i15;
                                        i30 = i10;
                                        unsafe2 = unsafe;
                                    } else {
                                        i6 = i5;
                                        i13 = iM1634R;
                                        i12 = i12;
                                    }
                                } else if (i33 == 2) {
                                    m2695H(i12, j3, obj);
                                    throw null;
                                }
                            }
                            i14 = i37;
                        } else if (i33 == 2) {
                            AbstractC1261b abstractC1261b = (AbstractC1261b) ((InterfaceC1302z) unsafe2.getObject(obj, j3));
                            boolean zM2742h = abstractC1261b.m2742h();
                            AbstractC1261b abstractC1261b2 = abstractC1261b;
                            if (!zM2742h) {
                                int size = abstractC1261b.size();
                                InterfaceC1302z interfaceC1302zMo2641d = abstractC1261b.mo2641d(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj, j3, interfaceC1302zMo2641d);
                                abstractC1261b2 = interfaceC1302zMo2641d;
                            }
                            iM1634R = AbstractC0872a.m1610B(c1252t.m2725p(i43), i37, bArr, i35, i4, abstractC1261b2, c1265d);
                            i24 = i4;
                            i27 = i43;
                            i26 = i11;
                            i28 = i37;
                            i29 = i29;
                            i30 = i30;
                            i25 = i5;
                        } else {
                            i15 = i29;
                            i10 = i30;
                            i23 = i35;
                            unsafe = unsafe2;
                            i12 = i43;
                        }
                        i6 = i5;
                        i13 = i23;
                        i14 = i37;
                    }
                }
                if (i14 != i6 || i6 == 0) {
                    AbstractC1299w abstractC1299w = (AbstractC1299w) obj;
                    C1270f0 c1270f0M2796c = abstractC1299w.unknownFields;
                    if (c1270f0M2796c == C1270f0.f3338f) {
                        c1270f0M2796c = C1270f0.m2796c();
                        abstractC1299w.unknownFields = c1270f0M2796c;
                    }
                    iM1634R = AbstractC0872a.m1634R(i14, bArr, i13, i4, c1270f0M2796c, c1265d);
                    c1252t = this;
                    bArr2 = bArr;
                    i24 = i4;
                    c1265d2 = c1265d;
                    i25 = i6;
                    i28 = i14;
                    i26 = i11;
                    i29 = i15;
                    i30 = i10;
                    unsafe2 = unsafe;
                    i27 = i12;
                } else {
                    iM1634R = i13;
                    i28 = i14;
                    i29 = i15;
                    i30 = i10;
                }
            } else {
                unsafe = unsafe2;
                i6 = i25;
            }
        }
        if (i30 != 1048575) {
            unsafe.putInt(obj, i30, i29);
        }
        for (int i44 = this.f3306i; i44 < this.f3307j; i44++) {
            m2722m(obj, this.f3305h[i44], null);
        }
        if (i6 == 0) {
            if (iM1634R != i4) {
                throw C1236C.m2637f();
            }
        } else if (iM1634R > i4 || i28 != i6) {
            throw C1236C.m2637f();
        }
        return iM1634R;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x009c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Type update failed for variable: r30v0 'this'  ??, new type: com.google.crypto.tink.shaded.protobuf.T
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8321. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:507)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.suggestAllSameListener(TypeUpdate.java:513)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.arithListener(TypeUpdate.java:497)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.ifListener(TypeUpdate.java:640)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:381)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2698K(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.crypto.tink.shaded.protobuf.C1265d r35) throws com.google.crypto.tink.shaded.protobuf.C1236C {
        /*
            Method dump skipped, instruction units count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.m2698K(java.lang.Object, byte[], int, int, com.google.crypto.tink.shaded.protobuf.d):void");
    }

    /* JADX INFO: renamed from: L */
    public final int m2699L(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, long j3, int i8, long j4, C1265d c1265d) throws C1236C {
        int iM1637V;
        Unsafe unsafe = f3297p;
        AbstractC1261b abstractC1261b = (AbstractC1261b) ((InterfaceC1302z) unsafe.getObject(obj, j4));
        boolean zM2742h = abstractC1261b.m2742h();
        AbstractC1261b abstractC1261b2 = abstractC1261b;
        if (!zM2742h) {
            int size = abstractC1261b.size();
            InterfaceC1302z interfaceC1302zMo2641d = abstractC1261b.mo2641d(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j4, interfaceC1302zMo2641d);
            abstractC1261b2 = interfaceC1302zMo2641d;
        }
        switch (i8) {
            case 18:
            case 35:
                return i6 == 2 ? AbstractC0872a.m1613D(bArr, i3, abstractC1261b2, c1265d) : i6 == 1 ? AbstractC0872a.m1674t(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 19:
            case 36:
                return i6 == 2 ? AbstractC0872a.m1619G(bArr, i3, abstractC1261b2, c1265d) : i6 == 5 ? AbstractC0872a.m1686z(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 20:
            case 21:
            case 37:
            case 38:
                return i6 == 2 ? AbstractC0872a.m1627K(bArr, i3, abstractC1261b2, c1265d) : i6 == 0 ? AbstractC0872a.m1639X(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 22:
            case 29:
            case 39:
            case 43:
                return i6 == 2 ? AbstractC0872a.m1625J(bArr, i3, abstractC1261b2, c1265d) : i6 == 0 ? AbstractC0872a.m1637V(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 23:
            case 32:
            case 40:
            case 46:
                return i6 == 2 ? AbstractC0872a.m1617F(bArr, i3, abstractC1261b2, c1265d) : i6 == 1 ? AbstractC0872a.m1682x(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 24:
            case 31:
            case 41:
            case 45:
                return i6 == 2 ? AbstractC0872a.m1615E(bArr, i3, abstractC1261b2, c1265d) : i6 == 5 ? AbstractC0872a.m1678v(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 25:
            case 42:
                return i6 == 2 ? AbstractC0872a.m1611C(bArr, i3, abstractC1261b2, c1265d) : i6 == 0 ? AbstractC0872a.m1666p(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 26:
                return i6 == 2 ? (j3 & 536870912) == 0 ? AbstractC0872a.m1631O(i5, bArr, i3, i4, abstractC1261b2, c1265d) : AbstractC0872a.m1632P(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 27:
                return i6 == 2 ? AbstractC0872a.m1610B(m2725p(i7), i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 28:
                return i6 == 2 ? AbstractC0872a.m1670r(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 30:
            case 44:
                if (i6 == 2) {
                    iM1637V = AbstractC0872a.m1625J(bArr, i3, abstractC1261b2, c1265d);
                } else {
                    if (i6 != 0) {
                        return i3;
                    }
                    iM1637V = AbstractC0872a.m1637V(i5, bArr, i3, i4, abstractC1261b2, c1265d);
                }
                m2723n(i7);
                Class cls = AbstractC1266d0.f3333a;
                return iM1637V;
            case 33:
            case 47:
                return i6 == 2 ? AbstractC0872a.m1621H(bArr, i3, abstractC1261b2, c1265d) : i6 == 0 ? AbstractC0872a.m1628L(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 34:
            case 48:
                return i6 == 2 ? AbstractC0872a.m1623I(bArr, i3, abstractC1261b2, c1265d) : i6 == 0 ? AbstractC0872a.m1629M(i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            case 49:
                return i6 == 3 ? AbstractC0872a.m1608A(m2725p(i7), i5, bArr, i3, i4, abstractC1261b2, c1265d) : i3;
            default:
                return i3;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m2700M(Object obj, long j3, C0936j c0936j, InterfaceC1264c0 interfaceC1264c0, C1287o c1287o) throws C1235B {
        int iMo1578C;
        List listMo2647c = this.f3309l.mo2647c(j3, obj);
        int i3 = c0936j.f2617b;
        if ((i3 & 7) != 3) {
            throw C1236C.m2634c();
        }
        do {
            Object objMo2713c = interfaceC1264c0.mo2713c();
            c0936j.m2020c(objMo2713c, interfaceC1264c0, c1287o);
            interfaceC1264c0.mo2714d(objMo2713c);
            listMo2647c.add(objMo2713c);
            AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
            if (abstractC0870d.mo1586g() || c0936j.f2619d != 0) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == i3);
        c0936j.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: N */
    public final void m2701N(Object obj, int i3, C0936j c0936j, InterfaceC1264c0 interfaceC1264c0, C1287o c1287o) throws C1236C {
        int iMo1578C;
        List listMo2647c = this.f3309l.mo2647c(i3 & 1048575, obj);
        int i4 = c0936j.f2617b;
        if ((i4 & 7) != 2) {
            throw C1236C.m2634c();
        }
        do {
            Object objMo2713c = interfaceC1264c0.mo2713c();
            c0936j.m2022e(objMo2713c, interfaceC1264c0, c1287o);
            interfaceC1264c0.mo2714d(objMo2713c);
            listMo2647c.add(objMo2713c);
            AbstractC0870d abstractC0870d = (AbstractC0870d) c0936j.f2620e;
            if (abstractC0870d.mo1586g() || c0936j.f2619d != 0) {
                return;
            } else {
                iMo1578C = abstractC0870d.mo1578C();
            }
        } while (iMo1578C == i4);
        c0936j.f2619d = iMo1578C;
    }

    /* JADX INFO: renamed from: O */
    public final void m2702O(int i3, C0936j c0936j, Object obj) throws C0960y, C1235B {
        if ((536870912 & i3) != 0) {
            c0936j.m2016P(2);
            AbstractC1288o0.m2906v(i3 & 1048575, obj, ((AbstractC0870d) c0936j.f2620e).mo1577B());
        } else if (!this.f3303f) {
            AbstractC1288o0.m2906v(i3 & 1048575, obj, c0936j.m2026i());
        } else {
            c0936j.m2016P(2);
            AbstractC1288o0.m2906v(i3 & 1048575, obj, ((AbstractC0870d) c0936j.f2620e).mo1576A());
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m2703P(int i3, C0936j c0936j, Object obj) throws C0960y, C1235B {
        boolean z3 = (536870912 & i3) != 0;
        AbstractC1242I abstractC1242I = this.f3309l;
        if (z3) {
            c0936j.m2010J(abstractC1242I.mo2647c(i3 & 1048575, obj), true);
        } else {
            c0936j.m2010J(abstractC1242I.mo2647c(i3 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m2704R(int i3, Object obj) {
        int i4 = this.f3298a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        AbstractC1288o0.m2904t((1 << (i4 >>> 20)) | AbstractC1288o0.f3381c.m2877g(j3, obj), j3, obj);
    }

    /* JADX INFO: renamed from: S */
    public final void m2705S(Object obj, int i3, int i4) {
        AbstractC1288o0.m2904t(i3, this.f3298a[i4 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: T */
    public final int m2706T(int i3, int i4) {
        int[] iArr = this.f3298a;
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

    /* JADX INFO: renamed from: U */
    public final void m2707U(Object obj, int i3, Object obj2) {
        f3297p.putObject(obj, m2709X(i3) & 1048575, obj2);
        m2704R(i3, obj);
    }

    /* JADX INFO: renamed from: V */
    public final void m2708V(Object obj, int i3, int i4, Object obj2) {
        f3297p.putObject(obj, m2709X(i4) & 1048575, obj2);
        m2705S(obj, i3, i4);
    }

    /* JADX INFO: renamed from: X */
    public final int m2709X(int i3) {
        return this.f3298a[i3 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: Y */
    public final void m2710Y(Object obj, C1245L c1245l) throws C0938k {
        int i3;
        boolean z3;
        int[] iArr = this.f3298a;
        int length = iArr.length;
        Unsafe unsafe = f3297p;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int iM2709X = m2709X(i6);
            int i8 = iArr[i6];
            int iM2688W = m2688W(iM2709X);
            if (iM2688W <= 17) {
                int i9 = iArr[i6 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i3 = 1 << (i9 >>> 20);
            } else {
                i3 = 0;
            }
            int i11 = i3;
            long j3 = iM2709X & i4;
            switch (iM2688W) {
                case 0:
                    if ((i7 & i11) != 0) {
                        c1245l.m2654c(i8, AbstractC1288o0.f3381c.mo2866e(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if ((i7 & i11) != 0) {
                        c1245l.m2658g(i8, AbstractC1288o0.f3381c.mo2867f(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 2:
                    if ((i7 & i11) != 0) {
                        c1245l.m2661j(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 3:
                    if ((i7 & i11) != 0) {
                        c1245l.m2668q(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 4:
                    if ((i7 & i11) != 0) {
                        c1245l.m2660i(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 5:
                    if ((i7 & i11) != 0) {
                        c1245l.m2657f(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i7 & i11) != 0) {
                        c1245l.m2656e(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i7 & i11) != 0) {
                        c1245l.m2652a(i8, AbstractC1288o0.f3381c.mo2864c(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i7 & i11) != 0) {
                        m2689Z(i8, unsafe.getObject(obj, j3), c1245l);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 9:
                    if ((i7 & i11) != 0) {
                        c1245l.m2662k(i8, unsafe.getObject(obj, j3), m2725p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if ((i7 & i11) != 0) {
                        c1245l.m2653b(i8, (AbstractC1275i) unsafe.getObject(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 11:
                    if ((i7 & i11) != 0) {
                        c1245l.m2667p(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 12:
                    if ((i7 & i11) != 0) {
                        c1245l.m2655d(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 13:
                    if ((i7 & i11) != 0) {
                        c1245l.m2663l(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 14:
                    if ((i7 & i11) != 0) {
                        c1245l.m2664m(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 15:
                    if ((i7 & i11) != 0) {
                        c1245l.m2665n(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 16:
                    if ((i7 & i11) != 0) {
                        c1245l.m2666o(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 17:
                    if ((i7 & i11) != 0) {
                        c1245l.m2659h(i8, unsafe.getObject(obj, j3), m2725p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    AbstractC1266d0.m2753F(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 19:
                    AbstractC1266d0.m2757J(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    AbstractC1266d0.m2760M(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    AbstractC1266d0.m2768U(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    AbstractC1266d0.m2759L(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    AbstractC1266d0.m2756I(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    AbstractC1266d0.m2755H(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 25:
                    AbstractC1266d0.m2751D(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 26:
                    AbstractC1266d0.m2766S(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 27:
                    AbstractC1266d0.m2761N(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, m2725p(i6));
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 28:
                    AbstractC1266d0.m2752E(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 29:
                    z3 = false;
                    AbstractC1266d0.m2767T(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    z3 = false;
                    AbstractC1266d0.m2754G(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 31:
                    z3 = false;
                    AbstractC1266d0.m2762O(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    z3 = false;
                    AbstractC1266d0.m2763P(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 33:
                    z3 = false;
                    AbstractC1266d0.m2764Q(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 34:
                    z3 = false;
                    AbstractC1266d0.m2765R(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 35:
                    AbstractC1266d0.m2753F(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 36:
                    AbstractC1266d0.m2757J(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 37:
                    AbstractC1266d0.m2760M(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 38:
                    AbstractC1266d0.m2768U(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 39:
                    AbstractC1266d0.m2759L(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    AbstractC1266d0.m2756I(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 41:
                    AbstractC1266d0.m2755H(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 42:
                    AbstractC1266d0.m2751D(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 43:
                    AbstractC1266d0.m2767T(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    AbstractC1266d0.m2754G(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    AbstractC1266d0.m2762O(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    AbstractC1266d0.m2763P(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    AbstractC1266d0.m2764Q(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 48:
                    AbstractC1266d0.m2765R(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    AbstractC1266d0.m2758K(iArr[i6], (List) unsafe.getObject(obj, j3), c1245l, m2725p(i6));
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        Object objM2724o = m2724o(i6);
                        this.f3311n.getClass();
                        AbstractC0010h.m20o(objM2724o);
                        throw null;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 51:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2654c(i8, ((Double) AbstractC1288o0.f3381c.m2879i(j3, obj)).doubleValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2658g(i8, ((Float) AbstractC1288o0.f3381c.m2879i(j3, obj)).floatValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2661j(m2686G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2668q(m2686G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2660i(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 56:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2657f(m2686G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2656e(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2652a(i8, ((Boolean) AbstractC1288o0.f3381c.m2879i(j3, obj)).booleanValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (m2729u(obj, i8, i6)) {
                        m2689Z(i8, unsafe.getObject(obj, j3), c1245l);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 60:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2662k(i8, unsafe.getObject(obj, j3), m2725p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2653b(i8, (AbstractC1275i) unsafe.getObject(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2667p(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 63:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2655d(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2663l(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2664m(m2686G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2665n(i8, m2685F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2666o(m2686G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (m2729u(obj, i8, i6)) {
                        c1245l.m2659h(i8, unsafe.getObject(obj, j3), m2725p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                default:
                    i6 += 3;
                    i4 = 1048575;
                    break;
            }
        }
        this.f3310m.getClass();
        ((AbstractC1299w) obj).unknownFields.m2800e(c1245l);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo2711a(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.mo2711a(java.lang.Object):boolean");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: b */
    public final void mo2712b(Object obj, Object obj2) {
        m2690l(obj);
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3298a;
            if (i3 >= iArr.length) {
                AbstractC1266d0.m2749B(this.f3310m, obj, obj2);
                return;
            }
            int iM2709X = m2709X(i3);
            long j3 = 1048575 & iM2709X;
            int i4 = iArr[i3];
            switch (m2688W(iM2709X)) {
                case 0:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2902r(obj, j3, AbstractC1288o0.f3381c.mo2866e(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 1:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2903s(obj, j3, AbstractC1288o0.f3381c.mo2867f(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 2:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2905u(obj, j3, AbstractC1288o0.f3381c.m2878h(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 3:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2905u(obj, j3, AbstractC1288o0.f3381c.m2878h(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 4:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case 5:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2905u(obj, j3, AbstractC1288o0.f3381c.m2878h(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2898n(obj, j3, AbstractC1288o0.f3381c.mo2864c(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2906v(j3, obj, AbstractC1288o0.f3381c.m2879i(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 9:
                    m2732y(obj, i3, obj2);
                    break;
                case 10:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2906v(j3, obj, AbstractC1288o0.f3381c.m2879i(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 11:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case 12:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case 13:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case 14:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2905u(obj, j3, AbstractC1288o0.f3381c.m2878h(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 15:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2904t(AbstractC1288o0.f3381c.m2877g(j3, obj2), j3, obj);
                        m2704R(i3, obj);
                    }
                    break;
                case 16:
                    if (m2728s(i3, obj2)) {
                        AbstractC1288o0.m2905u(obj, j3, AbstractC1288o0.f3381c.m2878h(j3, obj2));
                        m2704R(i3, obj);
                    }
                    break;
                case 17:
                    m2732y(obj, i3, obj2);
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
                    this.f3309l.mo2646b(j3, obj, obj2);
                    break;
                case 50:
                    Class cls = AbstractC1266d0.f3333a;
                    AbstractC1286n0 abstractC1286n0 = AbstractC1288o0.f3381c;
                    Object objM2879i = abstractC1286n0.m2879i(j3, obj);
                    Object objM2879i2 = abstractC1286n0.m2879i(j3, obj2);
                    this.f3311n.getClass();
                    AbstractC1288o0.m2906v(j3, obj, C1247N.m2675d(objM2879i, objM2879i2));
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
                    if (m2729u(obj2, i4, i3)) {
                        AbstractC1288o0.m2906v(j3, obj, AbstractC1288o0.f3381c.m2879i(j3, obj2));
                        m2705S(obj, i4, i3);
                    }
                    break;
                case 60:
                    m2733z(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m2729u(obj2, i4, i3)) {
                        AbstractC1288o0.m2906v(j3, obj, AbstractC1288o0.f3381c.m2879i(j3, obj2));
                        m2705S(obj, i4, i3);
                    }
                    break;
                case 68:
                    m2733z(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: c */
    public final Object mo2713c() {
        this.f3308k.getClass();
        return ((AbstractC1299w) this.f3302e).m2935s();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2714d(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = m2691t(r8)
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r8 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1299w
            if (r0 == 0) goto L17
            r0 = r8
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC1299w) r0
            r0.m2928i()
            r0.m2927h()
            r0.m2933q()
        L17:
            int[] r0 = r7.f3298a
            int r0 = r0.length
            r1 = 0
        L1b:
            if (r1 >= r0) goto L62
            int r2 = r7.m2709X(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r3 = (long) r3
            int r2 = m2688W(r2)
            r5 = 9
            if (r2 == r5) goto L4c
            switch(r2) {
                case 17: goto L4c;
                case 18: goto L46;
                case 19: goto L46;
                case 20: goto L46;
                case 21: goto L46;
                case 22: goto L46;
                case 23: goto L46;
                case 24: goto L46;
                case 25: goto L46;
                case 26: goto L46;
                case 27: goto L46;
                case 28: goto L46;
                case 29: goto L46;
                case 30: goto L46;
                case 31: goto L46;
                case 32: goto L46;
                case 33: goto L46;
                case 34: goto L46;
                case 35: goto L46;
                case 36: goto L46;
                case 37: goto L46;
                case 38: goto L46;
                case 39: goto L46;
                case 40: goto L46;
                case 41: goto L46;
                case 42: goto L46;
                case 43: goto L46;
                case 44: goto L46;
                case 45: goto L46;
                case 46: goto L46;
                case 47: goto L46;
                case 48: goto L46;
                case 49: goto L46;
                case 50: goto L32;
                default: goto L31;
            }
        L31:
            goto L5f
        L32:
            sun.misc.Unsafe r2 = com.google.crypto.tink.shaded.protobuf.C1252T.f3297p
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L5f
            com.google.crypto.tink.shaded.protobuf.N r6 = r7.f3311n
            r6.getClass()
            com.google.crypto.tink.shaded.protobuf.C1247N.m2677f(r5)
            r2.putObject(r8, r3, r5)
            goto L5f
        L46:
            com.google.crypto.tink.shaded.protobuf.I r2 = r7.f3309l
            r2.mo2645a(r3, r8)
            goto L5f
        L4c:
            boolean r2 = r7.m2728s(r1, r8)
            if (r2 == 0) goto L5f
            com.google.crypto.tink.shaded.protobuf.c0 r2 = r7.m2725p(r1)
            sun.misc.Unsafe r5 = com.google.crypto.tink.shaded.protobuf.C1252T.f3297p
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo2714d(r3)
        L5f:
            int r1 = r1 + 3
            goto L1b
        L62:
            com.google.crypto.tink.shaded.protobuf.g0 r0 = r7.f3310m
            r0.getClass()
            com.google.crypto.tink.shaded.protobuf.C1272g0.m2806b(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.mo2714d(java.lang.Object):void");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: e */
    public final int mo2715e(AbstractC1299w abstractC1299w) {
        return this.f3304g ? m2727r(abstractC1299w) : m2726q(abstractC1299w);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo2716f(com.google.crypto.tink.shaded.protobuf.AbstractC1299w r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.mo2716f(com.google.crypto.tink.shaded.protobuf.w, java.lang.Object):boolean");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: g */
    public final void mo2717g(Object obj, byte[] bArr, int i3, int i4, C1265d c1265d) throws C1236C {
        if (this.f3304g) {
            m2698K(obj, bArr, i3, i4, c1265d);
        } else {
            m2697J(obj, bArr, i3, i4, 0, c1265d);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: h */
    public final void mo2718h(Object obj, C1245L c1245l) throws C0938k {
        c1245l.getClass();
        if (!this.f3304g) {
            m2710Y(obj, c1245l);
            return;
        }
        int[] iArr = this.f3298a;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iM2709X = m2709X(i3);
            int i4 = iArr[i3];
            switch (m2688W(iM2709X)) {
                case 0:
                    if (m2728s(i3, obj)) {
                        c1245l.m2654c(i4, AbstractC1288o0.f3381c.mo2866e(iM2709X & 1048575, obj));
                    }
                    break;
                case 1:
                    if (m2728s(i3, obj)) {
                        c1245l.m2658g(i4, AbstractC1288o0.f3381c.mo2867f(iM2709X & 1048575, obj));
                    }
                    break;
                case 2:
                    if (m2728s(i3, obj)) {
                        c1245l.m2661j(AbstractC1288o0.f3381c.m2878h(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 3:
                    if (m2728s(i3, obj)) {
                        c1245l.m2668q(AbstractC1288o0.f3381c.m2878h(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 4:
                    if (m2728s(i3, obj)) {
                        c1245l.m2660i(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case 5:
                    if (m2728s(i3, obj)) {
                        c1245l.m2657f(AbstractC1288o0.f3381c.m2878h(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (m2728s(i3, obj)) {
                        c1245l.m2656e(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (m2728s(i3, obj)) {
                        c1245l.m2652a(i4, AbstractC1288o0.f3381c.mo2864c(iM2709X & 1048575, obj));
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (m2728s(i3, obj)) {
                        m2689Z(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l);
                    }
                    break;
                case 9:
                    if (m2728s(i3, obj)) {
                        c1245l.m2662k(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), m2725p(i3));
                    }
                    break;
                case 10:
                    if (m2728s(i3, obj)) {
                        c1245l.m2653b(i4, (AbstractC1275i) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj));
                    }
                    break;
                case 11:
                    if (m2728s(i3, obj)) {
                        c1245l.m2667p(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case 12:
                    if (m2728s(i3, obj)) {
                        c1245l.m2655d(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case 13:
                    if (m2728s(i3, obj)) {
                        c1245l.m2663l(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case 14:
                    if (m2728s(i3, obj)) {
                        c1245l.m2664m(AbstractC1288o0.f3381c.m2878h(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 15:
                    if (m2728s(i3, obj)) {
                        c1245l.m2665n(i4, AbstractC1288o0.f3381c.m2877g(iM2709X & 1048575, obj));
                    }
                    break;
                case 16:
                    if (m2728s(i3, obj)) {
                        c1245l.m2666o(AbstractC1288o0.f3381c.m2878h(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 17:
                    if (m2728s(i3, obj)) {
                        c1245l.m2659h(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), m2725p(i3));
                    }
                    break;
                case 18:
                    AbstractC1266d0.m2753F(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 19:
                    AbstractC1266d0.m2757J(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 20:
                    AbstractC1266d0.m2760M(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 21:
                    AbstractC1266d0.m2768U(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 22:
                    AbstractC1266d0.m2759L(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 23:
                    AbstractC1266d0.m2756I(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 24:
                    AbstractC1266d0.m2755H(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 25:
                    AbstractC1266d0.m2751D(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 26:
                    AbstractC1266d0.m2766S(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l);
                    break;
                case 27:
                    AbstractC1266d0.m2761N(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, m2725p(i3));
                    break;
                case 28:
                    AbstractC1266d0.m2752E(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l);
                    break;
                case 29:
                    AbstractC1266d0.m2767T(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 30:
                    AbstractC1266d0.m2754G(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 31:
                    AbstractC1266d0.m2762O(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 32:
                    AbstractC1266d0.m2763P(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 33:
                    AbstractC1266d0.m2764Q(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 34:
                    AbstractC1266d0.m2765R(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, false);
                    break;
                case 35:
                    AbstractC1266d0.m2753F(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 36:
                    AbstractC1266d0.m2757J(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 37:
                    AbstractC1266d0.m2760M(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 38:
                    AbstractC1266d0.m2768U(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 39:
                    AbstractC1266d0.m2759L(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 40:
                    AbstractC1266d0.m2756I(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 41:
                    AbstractC1266d0.m2755H(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 42:
                    AbstractC1266d0.m2751D(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 43:
                    AbstractC1266d0.m2767T(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 44:
                    AbstractC1266d0.m2754G(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 45:
                    AbstractC1266d0.m2762O(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 46:
                    AbstractC1266d0.m2763P(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 47:
                    AbstractC1266d0.m2764Q(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 48:
                    AbstractC1266d0.m2765R(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, true);
                    break;
                case 49:
                    AbstractC1266d0.m2758K(iArr[i3], (List) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l, m2725p(i3));
                    break;
                case 50:
                    if (AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj) != null) {
                        Object objM2724o = m2724o(i3);
                        this.f3311n.getClass();
                        AbstractC0010h.m20o(objM2724o);
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2654c(i4, ((Double) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2658g(i4, ((Float) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2661j(m2686G(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 54:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2668q(m2686G(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 55:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2660i(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 56:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2657f(m2686G(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 57:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2656e(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 58:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2652a(i4, ((Boolean) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m2729u(obj, i4, i3)) {
                        m2689Z(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), c1245l);
                    }
                    break;
                case 60:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2662k(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), m2725p(i3));
                    }
                    break;
                case 61:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2653b(i4, (AbstractC1275i) AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj));
                    }
                    break;
                case 62:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2667p(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 63:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2655d(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 64:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2663l(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 65:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2664m(m2686G(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 66:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2665n(i4, m2685F(iM2709X & 1048575, obj));
                    }
                    break;
                case 67:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2666o(m2686G(iM2709X & 1048575, obj), i4);
                    }
                    break;
                case 68:
                    if (m2729u(obj, i4, i3)) {
                        c1245l.m2659h(i4, AbstractC1288o0.f3381c.m2879i(iM2709X & 1048575, obj), m2725p(i3));
                    }
                    break;
            }
        }
        this.f3310m.getClass();
        ((AbstractC1299w) obj).unknownFields.m2800e(c1245l);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo2719i(com.google.crypto.tink.shaded.protobuf.AbstractC1299w r12) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.mo2719i(com.google.crypto.tink.shaded.protobuf.w):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: j */
    public final void mo2720j(Object obj, C0936j c0936j, C1287o c1287o) throws Throwable {
        c1287o.getClass();
        m2690l(obj);
        m2730w(this.f3310m, obj, c0936j, c1287o);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2721k(AbstractC1299w abstractC1299w, Object obj, int i3) {
        return m2728s(i3, abstractC1299w) == m2728s(i3, obj);
    }

    /* JADX INFO: renamed from: m */
    public final void m2722m(Object obj, int i3, Object obj2) {
        int i4 = this.f3298a[i3];
        if (AbstractC1288o0.f3381c.m2879i(m2709X(i3) & 1048575, obj) == null) {
            return;
        }
        m2723n(i3);
    }

    /* JADX INFO: renamed from: n */
    public final void m2723n(int i3) {
        if (this.f3299b[((i3 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: o */
    public final Object m2724o(int i3) {
        return this.f3299b[(i3 / 3) * 2];
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1264c0 m2725p(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f3299b;
        InterfaceC1264c0 interfaceC1264c0 = (InterfaceC1264c0) objArr[i4];
        if (interfaceC1264c0 != null) {
            return interfaceC1264c0;
        }
        InterfaceC1264c0 interfaceC1264c0M2734a = C1258Z.f3317c.m2734a((Class) objArr[i4 + 1]);
        objArr[i4] = interfaceC1264c0M2734a;
        return interfaceC1264c0M2734a;
    }

    /* JADX INFO: renamed from: q */
    public final int m2726q(AbstractC1299w abstractC1299w) {
        int i3;
        int iM2833Q;
        int iM2831O;
        Unsafe unsafe = f3297p;
        int i4 = 0;
        int iM13h = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = this.f3298a;
            if (i4 >= iArr.length) {
                this.f3310m.getClass();
                return abstractC1299w.unknownFields.m2798b() + iM13h;
            }
            int iM2709X = m2709X(i4);
            int i7 = iArr[i4];
            int iM2688W = m2688W(iM2709X);
            if (iM2688W <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & 1048575;
                i3 = 1 << (i8 >>> 20);
                if (i9 != i6) {
                    i5 = unsafe.getInt(abstractC1299w, i9);
                    i6 = i9;
                }
            } else {
                i3 = 0;
            }
            long j3 = iM2709X & 1048575;
            switch (iM2688W) {
                case 0:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2833Q(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 1:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2837U(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 2:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2841Y(unsafe.getLong(abstractC1299w, j3), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 3:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2851i0(unsafe.getLong(abstractC1299w, j3), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 4:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2839W(i7, unsafe.getInt(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 5:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2836T(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2835S(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2830N(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i3 & i5) != 0) {
                        Object object = unsafe.getObject(abstractC1299w, j3);
                        iM2831O = object instanceof AbstractC1275i ? C1281l.m2831O(i7, (AbstractC1275i) object) : C1281l.m2846d0((String) object, i7);
                        iM13h = iM2831O + iM13h;
                    }
                    break;
                case 9:
                    if ((i3 & i5) != 0) {
                        iM2833Q = AbstractC1266d0.m2783o(i7, unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                        iM13h += iM2833Q;
                    }
                    break;
                case 10:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2831O(i7, (AbstractC1275i) unsafe.getObject(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 11:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2849g0(i7, unsafe.getInt(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 12:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2834R(i7, unsafe.getInt(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 13:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2842Z(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 14:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2843a0(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 15:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2844b0(i7, unsafe.getInt(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 16:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2845c0(unsafe.getLong(abstractC1299w, j3), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 17:
                    if ((i3 & i5) != 0) {
                        iM2833Q = C1281l.m2838V(i7, (AbstractC1259a) unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                        iM13h += iM2833Q;
                    }
                    break;
                case 18:
                    iM2833Q = AbstractC1266d0.m2776h(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 19:
                    iM2833Q = AbstractC1266d0.m2774f(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 20:
                    iM2833Q = AbstractC1266d0.m2781m(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 21:
                    iM2833Q = AbstractC1266d0.m2792x(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 22:
                    iM2833Q = AbstractC1266d0.m2779k(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 23:
                    iM2833Q = AbstractC1266d0.m2776h(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 24:
                    iM2833Q = AbstractC1266d0.m2774f(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 25:
                    iM2833Q = AbstractC1266d0.m2769a(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 26:
                    iM2833Q = AbstractC1266d0.m2789u(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 27:
                    iM2833Q = AbstractC1266d0.m2784p(i7, (List) unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                    iM13h += iM2833Q;
                    break;
                case 28:
                    iM2833Q = AbstractC1266d0.m2771c(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 29:
                    iM2833Q = AbstractC1266d0.m2790v(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 30:
                    iM2833Q = AbstractC1266d0.m2772d(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 31:
                    iM2833Q = AbstractC1266d0.m2774f(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 32:
                    iM2833Q = AbstractC1266d0.m2776h(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 33:
                    iM2833Q = AbstractC1266d0.m2785q(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 34:
                    iM2833Q = AbstractC1266d0.m2787s(i7, (List) unsafe.getObject(abstractC1299w, j3));
                    iM13h += iM2833Q;
                    break;
                case 35:
                    int iM2777i = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i, C1281l.m2848f0(i7), iM2777i, iM13h);
                    }
                    break;
                case 36:
                    int iM2775g = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g, C1281l.m2848f0(i7), iM2775g, iM13h);
                    }
                    break;
                case 37:
                    int iM2782n = AbstractC1266d0.m2782n((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2782n > 0) {
                        iM13h = AbstractC0010h.m13h(iM2782n, C1281l.m2848f0(i7), iM2782n, iM13h);
                    }
                    break;
                case 38:
                    int iM2793y = AbstractC1266d0.m2793y((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2793y > 0) {
                        iM13h = AbstractC0010h.m13h(iM2793y, C1281l.m2848f0(i7), iM2793y, iM13h);
                    }
                    break;
                case 39:
                    int iM2780l = AbstractC1266d0.m2780l((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2780l > 0) {
                        iM13h = AbstractC0010h.m13h(iM2780l, C1281l.m2848f0(i7), iM2780l, iM13h);
                    }
                    break;
                case 40:
                    int iM2777i2 = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i2 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i2, C1281l.m2848f0(i7), iM2777i2, iM13h);
                    }
                    break;
                case 41:
                    int iM2775g2 = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g2 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g2, C1281l.m2848f0(i7), iM2775g2, iM13h);
                    }
                    break;
                case 42:
                    int iM2770b = AbstractC1266d0.m2770b((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2770b > 0) {
                        iM13h = AbstractC0010h.m13h(iM2770b, C1281l.m2848f0(i7), iM2770b, iM13h);
                    }
                    break;
                case 43:
                    int iM2791w = AbstractC1266d0.m2791w((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2791w > 0) {
                        iM13h = AbstractC0010h.m13h(iM2791w, C1281l.m2848f0(i7), iM2791w, iM13h);
                    }
                    break;
                case 44:
                    int iM2773e = AbstractC1266d0.m2773e((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2773e > 0) {
                        iM13h = AbstractC0010h.m13h(iM2773e, C1281l.m2848f0(i7), iM2773e, iM13h);
                    }
                    break;
                case 45:
                    int iM2775g3 = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g3 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g3, C1281l.m2848f0(i7), iM2775g3, iM13h);
                    }
                    break;
                case 46:
                    int iM2777i3 = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i3 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i3, C1281l.m2848f0(i7), iM2777i3, iM13h);
                    }
                    break;
                case 47:
                    int iM2786r = AbstractC1266d0.m2786r((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2786r > 0) {
                        iM13h = AbstractC0010h.m13h(iM2786r, C1281l.m2848f0(i7), iM2786r, iM13h);
                    }
                    break;
                case 48:
                    int iM2788t = AbstractC1266d0.m2788t((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2788t > 0) {
                        iM13h = AbstractC0010h.m13h(iM2788t, C1281l.m2848f0(i7), iM2788t, iM13h);
                    }
                    break;
                case 49:
                    iM2833Q = AbstractC1266d0.m2778j(i7, (List) unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                    iM13h += iM2833Q;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC1299w, j3);
                    Object objM2724o = m2724o(i4);
                    this.f3311n.getClass();
                    C1247N.m2673b(object2, objM2724o);
                    break;
                case 51:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2833Q(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 52:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2837U(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 53:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2841Y(m2686G(j3, abstractC1299w), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 54:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2851i0(m2686G(j3, abstractC1299w), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 55:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2839W(i7, m2685F(j3, abstractC1299w));
                        iM13h += iM2833Q;
                    }
                    break;
                case 56:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2836T(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 57:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2835S(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 58:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2830N(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 59:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        Object object3 = unsafe.getObject(abstractC1299w, j3);
                        iM2831O = object3 instanceof AbstractC1275i ? C1281l.m2831O(i7, (AbstractC1275i) object3) : C1281l.m2846d0((String) object3, i7);
                        iM13h = iM2831O + iM13h;
                    }
                    break;
                case 60:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = AbstractC1266d0.m2783o(i7, unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                        iM13h += iM2833Q;
                    }
                    break;
                case 61:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2831O(i7, (AbstractC1275i) unsafe.getObject(abstractC1299w, j3));
                        iM13h += iM2833Q;
                    }
                    break;
                case 62:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2849g0(i7, m2685F(j3, abstractC1299w));
                        iM13h += iM2833Q;
                    }
                    break;
                case 63:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2834R(i7, m2685F(j3, abstractC1299w));
                        iM13h += iM2833Q;
                    }
                    break;
                case 64:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2842Z(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 65:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2843a0(i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 66:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2844b0(i7, m2685F(j3, abstractC1299w));
                        iM13h += iM2833Q;
                    }
                    break;
                case 67:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2845c0(m2686G(j3, abstractC1299w), i7);
                        iM13h += iM2833Q;
                    }
                    break;
                case 68:
                    if (m2729u(abstractC1299w, i7, i4)) {
                        iM2833Q = C1281l.m2838V(i7, (AbstractC1259a) unsafe.getObject(abstractC1299w, j3), m2725p(i4));
                        iM13h += iM2833Q;
                    }
                    break;
            }
            i4 += 3;
        }
    }

    /* JADX INFO: renamed from: r */
    public final int m2727r(AbstractC1299w abstractC1299w) {
        int iM2833Q;
        Unsafe unsafe = f3297p;
        int i3 = 0;
        int iM13h = 0;
        while (true) {
            int[] iArr = this.f3298a;
            if (i3 >= iArr.length) {
                this.f3310m.getClass();
                return abstractC1299w.unknownFields.m2798b() + iM13h;
            }
            int iM2709X = m2709X(i3);
            int iM2688W = m2688W(iM2709X);
            int i4 = iArr[i3];
            long j3 = iM2709X & 1048575;
            if (iM2688W >= EnumC1293r.f3389g.m2908a() && iM2688W <= EnumC1293r.f3390h.m2908a()) {
                int i5 = iArr[i3 + 2];
            }
            switch (iM2688W) {
                case 0:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2833Q(i4);
                    }
                    break;
                case 1:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2837U(i4);
                    }
                    break;
                case 2:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2841Y(AbstractC1288o0.m2895k(abstractC1299w, j3), i4);
                    }
                    break;
                case 3:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2851i0(AbstractC1288o0.m2895k(abstractC1299w, j3), i4);
                    }
                    break;
                case 4:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2839W(i4, AbstractC1288o0.m2894j(abstractC1299w, j3));
                    }
                    break;
                case 5:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2836T(i4);
                    }
                    break;
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2835S(i4);
                    }
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2830N(i4);
                    }
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        Object objM2896l = AbstractC1288o0.m2896l(abstractC1299w, j3);
                        iM2833Q = !(objM2896l instanceof AbstractC1275i) ? C1281l.m2846d0((String) objM2896l, i4) : C1281l.m2831O(i4, (AbstractC1275i) objM2896l);
                    }
                    break;
                case 9:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = AbstractC1266d0.m2783o(i4, AbstractC1288o0.m2896l(abstractC1299w, j3), m2725p(i3));
                    }
                    break;
                case 10:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2831O(i4, (AbstractC1275i) AbstractC1288o0.m2896l(abstractC1299w, j3));
                    }
                    break;
                case 11:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2849g0(i4, AbstractC1288o0.m2894j(abstractC1299w, j3));
                    }
                    break;
                case 12:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2834R(i4, AbstractC1288o0.m2894j(abstractC1299w, j3));
                    }
                    break;
                case 13:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2842Z(i4);
                    }
                    break;
                case 14:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2843a0(i4);
                    }
                    break;
                case 15:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2844b0(i4, AbstractC1288o0.m2894j(abstractC1299w, j3));
                    }
                    break;
                case 16:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2845c0(AbstractC1288o0.m2895k(abstractC1299w, j3), i4);
                    }
                    break;
                case 17:
                    if (!m2728s(i3, abstractC1299w)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2838V(i4, (AbstractC1259a) AbstractC1288o0.m2896l(abstractC1299w, j3), m2725p(i3));
                    }
                    break;
                case 18:
                    iM2833Q = AbstractC1266d0.m2776h(i4, m2692v(abstractC1299w, j3));
                    break;
                case 19:
                    iM2833Q = AbstractC1266d0.m2774f(i4, m2692v(abstractC1299w, j3));
                    break;
                case 20:
                    iM2833Q = AbstractC1266d0.m2781m(i4, m2692v(abstractC1299w, j3));
                    break;
                case 21:
                    iM2833Q = AbstractC1266d0.m2792x(i4, m2692v(abstractC1299w, j3));
                    break;
                case 22:
                    iM2833Q = AbstractC1266d0.m2779k(i4, m2692v(abstractC1299w, j3));
                    break;
                case 23:
                    iM2833Q = AbstractC1266d0.m2776h(i4, m2692v(abstractC1299w, j3));
                    break;
                case 24:
                    iM2833Q = AbstractC1266d0.m2774f(i4, m2692v(abstractC1299w, j3));
                    break;
                case 25:
                    iM2833Q = AbstractC1266d0.m2769a(i4, m2692v(abstractC1299w, j3));
                    break;
                case 26:
                    iM2833Q = AbstractC1266d0.m2789u(i4, m2692v(abstractC1299w, j3));
                    break;
                case 27:
                    iM2833Q = AbstractC1266d0.m2784p(i4, m2692v(abstractC1299w, j3), m2725p(i3));
                    break;
                case 28:
                    iM2833Q = AbstractC1266d0.m2771c(i4, m2692v(abstractC1299w, j3));
                    break;
                case 29:
                    iM2833Q = AbstractC1266d0.m2790v(i4, m2692v(abstractC1299w, j3));
                    break;
                case 30:
                    iM2833Q = AbstractC1266d0.m2772d(i4, m2692v(abstractC1299w, j3));
                    break;
                case 31:
                    iM2833Q = AbstractC1266d0.m2774f(i4, m2692v(abstractC1299w, j3));
                    break;
                case 32:
                    iM2833Q = AbstractC1266d0.m2776h(i4, m2692v(abstractC1299w, j3));
                    break;
                case 33:
                    iM2833Q = AbstractC1266d0.m2785q(i4, m2692v(abstractC1299w, j3));
                    break;
                case 34:
                    iM2833Q = AbstractC1266d0.m2787s(i4, m2692v(abstractC1299w, j3));
                    break;
                case 35:
                    int iM2777i = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i, C1281l.m2848f0(i4), iM2777i, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 36:
                    int iM2775g = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g, C1281l.m2848f0(i4), iM2775g, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 37:
                    int iM2782n = AbstractC1266d0.m2782n((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2782n > 0) {
                        iM13h = AbstractC0010h.m13h(iM2782n, C1281l.m2848f0(i4), iM2782n, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 38:
                    int iM2793y = AbstractC1266d0.m2793y((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2793y > 0) {
                        iM13h = AbstractC0010h.m13h(iM2793y, C1281l.m2848f0(i4), iM2793y, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 39:
                    int iM2780l = AbstractC1266d0.m2780l((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2780l > 0) {
                        iM13h = AbstractC0010h.m13h(iM2780l, C1281l.m2848f0(i4), iM2780l, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 40:
                    int iM2777i2 = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i2 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i2, C1281l.m2848f0(i4), iM2777i2, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 41:
                    int iM2775g2 = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g2 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g2, C1281l.m2848f0(i4), iM2775g2, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 42:
                    int iM2770b = AbstractC1266d0.m2770b((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2770b > 0) {
                        iM13h = AbstractC0010h.m13h(iM2770b, C1281l.m2848f0(i4), iM2770b, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 43:
                    int iM2791w = AbstractC1266d0.m2791w((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2791w > 0) {
                        iM13h = AbstractC0010h.m13h(iM2791w, C1281l.m2848f0(i4), iM2791w, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 44:
                    int iM2773e = AbstractC1266d0.m2773e((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2773e > 0) {
                        iM13h = AbstractC0010h.m13h(iM2773e, C1281l.m2848f0(i4), iM2773e, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 45:
                    int iM2775g3 = AbstractC1266d0.m2775g((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2775g3 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2775g3, C1281l.m2848f0(i4), iM2775g3, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 46:
                    int iM2777i3 = AbstractC1266d0.m2777i((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2777i3 > 0) {
                        iM13h = AbstractC0010h.m13h(iM2777i3, C1281l.m2848f0(i4), iM2777i3, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 47:
                    int iM2786r = AbstractC1266d0.m2786r((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2786r > 0) {
                        iM13h = AbstractC0010h.m13h(iM2786r, C1281l.m2848f0(i4), iM2786r, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 48:
                    int iM2788t = AbstractC1266d0.m2788t((List) unsafe.getObject(abstractC1299w, j3));
                    if (iM2788t > 0) {
                        iM13h = AbstractC0010h.m13h(iM2788t, C1281l.m2848f0(i4), iM2788t, iM13h);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 49:
                    iM2833Q = AbstractC1266d0.m2778j(i4, m2692v(abstractC1299w, j3), m2725p(i3));
                    break;
                case 50:
                    Object objM2896l2 = AbstractC1288o0.m2896l(abstractC1299w, j3);
                    Object objM2724o = m2724o(i3);
                    this.f3311n.getClass();
                    C1247N.m2673b(objM2896l2, objM2724o);
                    continue;
                    i3 += 3;
                    break;
                case 51:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2833Q(i4);
                    }
                    break;
                case 52:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2837U(i4);
                    }
                    break;
                case 53:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2841Y(m2686G(j3, abstractC1299w), i4);
                    }
                    break;
                case 54:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2851i0(m2686G(j3, abstractC1299w), i4);
                    }
                    break;
                case 55:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2839W(i4, m2685F(j3, abstractC1299w));
                    }
                    break;
                case 56:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2836T(i4);
                    }
                    break;
                case 57:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2835S(i4);
                    }
                    break;
                case 58:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2830N(i4);
                    }
                    break;
                case 59:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        Object objM2896l3 = AbstractC1288o0.m2896l(abstractC1299w, j3);
                        iM2833Q = !(objM2896l3 instanceof AbstractC1275i) ? C1281l.m2846d0((String) objM2896l3, i4) : C1281l.m2831O(i4, (AbstractC1275i) objM2896l3);
                    }
                    break;
                case 60:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = AbstractC1266d0.m2783o(i4, AbstractC1288o0.m2896l(abstractC1299w, j3), m2725p(i3));
                    }
                    break;
                case 61:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2831O(i4, (AbstractC1275i) AbstractC1288o0.m2896l(abstractC1299w, j3));
                    }
                    break;
                case 62:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2849g0(i4, m2685F(j3, abstractC1299w));
                    }
                    break;
                case 63:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2834R(i4, m2685F(j3, abstractC1299w));
                    }
                    break;
                case 64:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2842Z(i4);
                    }
                    break;
                case 65:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2843a0(i4);
                    }
                    break;
                case 66:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2844b0(i4, m2685F(j3, abstractC1299w));
                    }
                    break;
                case 67:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2845c0(m2686G(j3, abstractC1299w), i4);
                    }
                    break;
                case 68:
                    if (!m2729u(abstractC1299w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iM2833Q = C1281l.m2838V(i4, (AbstractC1259a) AbstractC1288o0.m2896l(abstractC1299w, j3), m2725p(i3));
                    }
                    break;
                default:
                    i3 += 3;
                    break;
            }
            iM13h = iM2833Q + iM13h;
            i3 += 3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m2728s(int i3, Object obj) {
        int i4 = this.f3298a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & AbstractC1288o0.f3381c.m2877g(j3, obj)) != 0;
        }
        int iM2709X = m2709X(i3);
        long j4 = iM2709X & 1048575;
        switch (m2688W(iM2709X)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC1288o0.f3381c.mo2866e(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC1288o0.f3381c.mo2867f(j4, obj)) != 0;
            case 2:
                return AbstractC1288o0.f3381c.m2878h(j4, obj) != 0;
            case 3:
                return AbstractC1288o0.f3381c.m2878h(j4, obj) != 0;
            case 4:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case 5:
                return AbstractC1288o0.f3381c.m2878h(j4, obj) != 0;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return AbstractC1288o0.f3381c.mo2864c(j4, obj);
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                Object objM2879i = AbstractC1288o0.f3381c.m2879i(j4, obj);
                if (objM2879i instanceof String) {
                    return !((String) objM2879i).isEmpty();
                }
                if (objM2879i instanceof AbstractC1275i) {
                    return !AbstractC1275i.f3348g.equals(objM2879i);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC1288o0.f3381c.m2879i(j4, obj) != null;
            case 10:
                return !AbstractC1275i.f3348g.equals(AbstractC1288o0.f3381c.m2879i(j4, obj));
            case 11:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case 12:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case 13:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case 14:
                return AbstractC1288o0.f3381c.m2878h(j4, obj) != 0;
            case 15:
                return AbstractC1288o0.f3381c.m2877g(j4, obj) != 0;
            case 16:
                return AbstractC1288o0.f3381c.m2878h(j4, obj) != 0;
            case 17:
                return AbstractC1288o0.f3381c.m2879i(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2729u(Object obj, int i3, int i4) {
        return AbstractC1288o0.f3381c.m2877g((long) (this.f3298a[i4 + 2] & 1048575), obj) == i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x05dd A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x001e, B:20:0x0043, B:22:0x0048, B:23:0x004c, B:31:0x0065, B:32:0x0069, B:36:0x0079, B:38:0x0085, B:45:0x00a0, B:47:0x00b7, B:48:0x00ce, B:49:0x00e5, B:50:0x00fc, B:51:0x0113, B:52:0x012d, B:53:0x0145, B:54:0x0155, B:55:0x016b, B:56:0x0173, B:57:0x018b, B:58:0x01a3, B:59:0x01bb, B:60:0x01d3, B:61:0x01eb, B:62:0x0203, B:63:0x021b, B:64:0x0233, B:66:0x023c, B:130:0x05d8, B:132:0x05dd, B:133:0x05e2, B:111:0x0458, B:112:0x046d, B:113:0x0483, B:114:0x0499, B:115:0x04af, B:116:0x04c5, B:117:0x04de, B:118:0x04f4, B:119:0x0506, B:120:0x051e, B:121:0x0528, B:122:0x053e, B:123:0x0554, B:124:0x056a, B:125:0x0580, B:126:0x0596, B:127:0x05ac, B:128:0x05c2), top: B:148:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0011 A[SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2730w(com.google.crypto.tink.shaded.protobuf.C1272g0 r18, java.lang.Object r19, androidx.datastore.preferences.protobuf.C0936j r20, com.google.crypto.tink.shaded.protobuf.C1287o r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1252T.m2730w(com.google.crypto.tink.shaded.protobuf.g0, java.lang.Object, androidx.datastore.preferences.protobuf.j, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    /* JADX INFO: renamed from: x */
    public final void m2731x(Object obj, int i3, Object obj2) {
        long jM2709X = m2709X(i3) & 1048575;
        Object objM2879i = AbstractC1288o0.f3381c.m2879i(jM2709X, obj);
        C1247N c1247n = this.f3311n;
        if (objM2879i != null) {
            c1247n.getClass();
            if (C1247N.m2674c(objM2879i)) {
                C1246M c1246mM2671c = C1246M.f3291g.m2671c();
                C1247N.m2675d(c1246mM2671c, objM2879i);
                AbstractC1288o0.m2906v(jM2709X, obj, c1246mM2671c);
                objM2879i = c1246mM2671c;
            }
        } else {
            c1247n.getClass();
            objM2879i = C1246M.f3291g.m2671c();
            AbstractC1288o0.m2906v(jM2709X, obj, objM2879i);
        }
        c1247n.getClass();
        AbstractC0010h.m20o(obj2);
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public final void m2732y(Object obj, int i3, Object obj2) {
        if (m2728s(i3, obj2)) {
            long jM2709X = m2709X(i3) & 1048575;
            Unsafe unsafe = f3297p;
            Object object = unsafe.getObject(obj2, jM2709X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f3298a[i3] + " is present but null: " + obj2);
            }
            InterfaceC1264c0 interfaceC1264c0M2725p = m2725p(i3);
            if (!m2728s(i3, obj)) {
                if (m2691t(object)) {
                    Object objMo2713c = interfaceC1264c0M2725p.mo2713c();
                    interfaceC1264c0M2725p.mo2712b(objMo2713c, object);
                    unsafe.putObject(obj, jM2709X, objMo2713c);
                } else {
                    unsafe.putObject(obj, jM2709X, object);
                }
                m2704R(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM2709X);
            if (!m2691t(object2)) {
                Object objMo2713c2 = interfaceC1264c0M2725p.mo2713c();
                interfaceC1264c0M2725p.mo2712b(objMo2713c2, object2);
                unsafe.putObject(obj, jM2709X, objMo2713c2);
                object2 = objMo2713c2;
            }
            interfaceC1264c0M2725p.mo2712b(object2, object);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m2733z(Object obj, int i3, Object obj2) {
        int[] iArr = this.f3298a;
        int i4 = iArr[i3];
        if (m2729u(obj2, i4, i3)) {
            long jM2709X = m2709X(i3) & 1048575;
            Unsafe unsafe = f3297p;
            Object object = unsafe.getObject(obj2, jM2709X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
            }
            InterfaceC1264c0 interfaceC1264c0M2725p = m2725p(i3);
            if (!m2729u(obj, i4, i3)) {
                if (m2691t(object)) {
                    Object objMo2713c = interfaceC1264c0M2725p.mo2713c();
                    interfaceC1264c0M2725p.mo2712b(objMo2713c, object);
                    unsafe.putObject(obj, jM2709X, objMo2713c);
                } else {
                    unsafe.putObject(obj, jM2709X, object);
                }
                m2705S(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM2709X);
            if (!m2691t(object2)) {
                Object objMo2713c2 = interfaceC1264c0M2725p.mo2713c();
                interfaceC1264c0M2725p.mo2712b(objMo2713c2, object2);
                unsafe.putObject(obj, jM2709X, objMo2713c2);
                object2 = objMo2713c2;
            }
            interfaceC1264c0M2725p.mo2712b(object2, object);
        }
    }
}
