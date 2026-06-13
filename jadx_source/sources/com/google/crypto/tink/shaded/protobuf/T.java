package com.google.crypto.tink.shaded.protobuf;

import a.AbstractC0119a;
import androidx.datastore.preferences.protobuf.C0146j;
import androidx.datastore.preferences.protobuf.C0147k;
import androidx.datastore.preferences.protobuf.C0160y;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class T implements c0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f3154o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Unsafe f3155p = o0.m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3159d;
    public final AbstractC0272a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f3162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V f3165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f3166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g0 f3167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final N f3168n;

    public T(int[] iArr, Object[] objArr, int i3, int i4, AbstractC0272a abstractC0272a, boolean z3, int[] iArr2, int i5, int i6, V v3, I i7, g0 g0Var, C0287p c0287p, N n3) {
        this.f3156a = iArr;
        this.f3157b = objArr;
        this.f3158c = i3;
        this.f3159d = i4;
        this.f3160f = abstractC0272a instanceof AbstractC0293w;
        this.f3161g = z3;
        this.f3162h = iArr2;
        this.f3163i = i5;
        this.f3164j = i6;
        this.f3165k = v3;
        this.f3166l = i7;
        this.f3167m = g0Var;
        this.e = abstractC0272a;
        this.f3168n = n3;
    }

    public static T C(b0 b0Var, V v3, I i3, g0 g0Var, C0287p c0287p, N n3) {
        if (b0Var instanceof b0) {
            return D(b0Var, v3, i3, g0Var, c0287p, n3);
        }
        b0Var.getClass();
        throw new ClassCastException();
    }

    public static T D(b0 b0Var, V v3, I i3, g0 g0Var, C0287p c0287p, N n3) {
        int i4;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iObjectFieldOffset;
        int i22;
        int i23;
        int iObjectFieldOffset2;
        int i24;
        Field fieldQ;
        char cCharAt9;
        int i25;
        int i26;
        int i27;
        Field fieldQ2;
        Field fieldQ3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        int i32 = 0;
        boolean z3 = b0Var.d() == 2;
        String strC = b0Var.c();
        int length = strC.length();
        if (strC.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i4 = i33 + 1;
                if (strC.charAt(i33) < 55296) {
                    break;
                }
                i33 = i4;
            }
        } else {
            i4 = 1;
        }
        int i34 = i4 + 1;
        int iCharAt4 = strC.charAt(i4);
        if (iCharAt4 >= 55296) {
            int i35 = iCharAt4 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = strC.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt4 = i35 | (cCharAt13 << i36);
            i34 = i31;
        }
        if (iCharAt4 == 0) {
            i7 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            iCharAt3 = 0;
            iArr = f3154o;
            i6 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt5 = strC.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = strC.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt5 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt6 = strC.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = strC.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt6 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strC.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = strC.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt7 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            iCharAt = strC.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = strC.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            int iCharAt8 = strC.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = strC.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt8 = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            iCharAt2 = strC.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = strC.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt9 = strC.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = strC.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt9 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            iCharAt3 = strC.charAt(i55);
            if (iCharAt3 >= 55296) {
                int i59 = iCharAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i8 = i60 + 1;
                    cCharAt = strC.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i60 = i8;
                }
                iCharAt3 = i59 | (cCharAt << i61);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i5 = (iCharAt5 * 2) + iCharAt6;
            i6 = iCharAt7;
            i7 = iCharAt8;
            iArr = iArr2;
            i32 = iCharAt5;
            i34 = i58;
        }
        Unsafe unsafe = f3155p;
        Object[] objArrB = b0Var.b();
        Class<?> cls = b0Var.a().getClass();
        int[] iArr3 = new int[i7 * 3];
        Object[] objArr = new Object[i7 * 2];
        int i62 = iCharAt2 + iCharAt3;
        int i63 = i62;
        int i64 = iCharAt3;
        int i65 = 0;
        int i66 = 0;
        while (i34 < length) {
            int i67 = i34 + 1;
            int iCharAt10 = strC.charAt(i34);
            if (iCharAt10 >= 55296) {
                int i68 = iCharAt10 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    cCharAt12 = strC.charAt(i69);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                    length = i16;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i17 = i30;
            } else {
                i16 = length;
                i17 = i67;
            }
            int i71 = i17 + 1;
            int iCharAt11 = strC.charAt(i17);
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i29 = i73 + 1;
                    cCharAt11 = strC.charAt(i73);
                    i18 = i62;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i73 = i29;
                    i62 = i18;
                }
                iCharAt11 = i72 | (cCharAt11 << i74);
                i19 = i29;
            } else {
                i18 = i62;
                i19 = i71;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            if (i75 >= 51) {
                int i77 = i19 + 1;
                int iCharAt12 = strC.charAt(i19);
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i28 = i79 + 1;
                        cCharAt10 = strC.charAt(i79);
                        i20 = iCharAt;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i79 = i28;
                        iCharAt = i20;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i80);
                    i26 = i28;
                } else {
                    i20 = iCharAt;
                    i26 = i77;
                }
                int i81 = i75 - 51;
                int i82 = i26;
                if (i81 == 9 || i81 == 17) {
                    i27 = 2;
                    objArr[((i66 / 3) * 2) + 1] = objArrB[i5];
                    i5++;
                } else {
                    if (i81 == 12 && !z3) {
                        objArr[((i66 / 3) * 2) + 1] = objArrB[i5];
                        i5++;
                    }
                    i27 = 2;
                }
                int i83 = iCharAt12 * i27;
                Object obj = objArrB[i83];
                if (obj instanceof Field) {
                    fieldQ2 = (Field) obj;
                } else {
                    fieldQ2 = Q(cls, (String) obj);
                    objArrB[i83] = fieldQ2;
                }
                int i84 = i5;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldQ2);
                int i85 = i83 + 1;
                Object obj2 = objArrB[i85];
                if (obj2 instanceof Field) {
                    fieldQ3 = (Field) obj2;
                } else {
                    fieldQ3 = Q(cls, (String) obj2);
                    objArrB[i85] = fieldQ3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldQ3);
                i23 = 0;
                i21 = i6;
                i24 = i84;
                i22 = i82;
            } else {
                i20 = iCharAt;
                int i86 = i5 + 1;
                Field fieldQ4 = Q(cls, (String) objArrB[i5]);
                i21 = i6;
                if (i75 == 9 || i75 == 17) {
                    objArr[((i66 / 3) * 2) + 1] = fieldQ4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i25 = i5 + 2;
                        objArr[((i66 / 3) * 2) + 1] = objArrB[i86];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        if (!z3) {
                            i25 = i5 + 2;
                            objArr[((i66 / 3) * 2) + 1] = objArrB[i86];
                        }
                    } else if (i75 == 50) {
                        int i87 = i64 + 1;
                        iArr[i64] = i66;
                        int i88 = (i66 / 3) * 2;
                        int i89 = i5 + 2;
                        objArr[i88] = objArrB[i86];
                        if ((iCharAt11 & 2048) != 0) {
                            i86 = i5 + 3;
                            objArr[i88 + 1] = objArrB[i89];
                            i64 = i87;
                        } else {
                            i64 = i87;
                            i86 = i89;
                        }
                    }
                    i86 = i25;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldQ4);
                if ((iCharAt11 & 4096) != 4096 || i75 > 17) {
                    iObjectFieldOffset = 1048575;
                    i22 = i19;
                    i23 = 0;
                } else {
                    int i90 = i19 + 1;
                    int iCharAt13 = strC.charAt(i19);
                    if (iCharAt13 >= 55296) {
                        int i91 = iCharAt13 & 8191;
                        int i92 = 13;
                        while (true) {
                            i22 = i90 + 1;
                            cCharAt9 = strC.charAt(i90);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i91 |= (cCharAt9 & 8191) << i92;
                            i92 += 13;
                            i90 = i22;
                        }
                        iCharAt13 = i91 | (cCharAt9 << i92);
                    } else {
                        i22 = i90;
                    }
                    int i93 = (iCharAt13 / 32) + (i32 * 2);
                    Object obj3 = objArrB[i93];
                    if (obj3 instanceof Field) {
                        fieldQ = (Field) obj3;
                    } else {
                        fieldQ = Q(cls, (String) obj3);
                        objArrB[i93] = fieldQ;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldQ);
                    i23 = iCharAt13 % 32;
                }
                if (i75 >= 18 && i75 <= 49) {
                    iArr[i63] = iObjectFieldOffset3;
                    i63++;
                }
                int i94 = i86;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i24 = i94;
            }
            int i95 = i66 + 1;
            iArr3[i66] = iCharAt10;
            int i96 = i66 + 2;
            String str = strC;
            iArr3[i95] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i75 << 20) | iObjectFieldOffset2;
            i66 += 3;
            iArr3[i96] = (i23 << 20) | iObjectFieldOffset;
            i5 = i24;
            iCharAt3 = i76;
            strC = str;
            i6 = i21;
            length = i16;
            i62 = i18;
            i34 = i22;
            iCharAt = i20;
        }
        return new T(iArr3, objArr, i6, iCharAt, b0Var.a(), z3, iArr, iCharAt3, i62, v3, i3, g0Var, c0287p, n3);
    }

    public static long E(int i3) {
        return i3 & 1048575;
    }

    public static int F(long j3, Object obj) {
        return ((Integer) o0.f3235c.i(j3, obj)).intValue();
    }

    public static long G(long j3, Object obj) {
        return ((Long) o0.f3235c.i(j3, obj)).longValue();
    }

    public static Field Q(Class cls, String str) {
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

    public static int W(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    public static void Z(int i3, Object obj, L l3) throws C0147k {
        if (!(obj instanceof String)) {
            l3.b(i3, (AbstractC0280i) obj);
            return;
        }
        String str = (String) obj;
        C0283l c0283l = (C0283l) l3.f3148a;
        c0283l.r0(i3, 2);
        int i4 = c0283l.f3227i;
        try {
            int iH0 = C0283l.h0(str.length() * 3);
            int iH02 = C0283l.h0(str.length());
            byte[] bArr = c0283l.f3225g;
            int i5 = c0283l.f3226h;
            if (iH02 == iH0) {
                int i6 = i4 + iH02;
                c0283l.f3227i = i6;
                int iM = r0.f3247a.m(str, bArr, i6, i5 - i6);
                c0283l.f3227i = i4;
                c0283l.s0((iM - i4) - iH02);
                c0283l.f3227i = iM;
            } else {
                c0283l.s0(r0.b(str));
                int i7 = c0283l.f3227i;
                c0283l.f3227i = r0.f3247a.m(str, bArr, i7, i5 - i7);
            }
        } catch (q0 e) {
            c0283l.f3227i = i4;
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

    public static void l(Object obj) {
        if (t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0293w) {
            return ((AbstractC0293w) obj).p();
        }
        return true;
    }

    public static List v(AbstractC0293w abstractC0293w, long j3) {
        return (List) o0.f3235c.i(j3, abstractC0293w);
    }

    public final Object A(int i3, Object obj) {
        c0 c0VarP = p(i3);
        long jX = X(i3) & 1048575;
        if (!s(i3, obj)) {
            return c0VarP.c();
        }
        Object object = f3155p.getObject(obj, jX);
        if (t(object)) {
            return object;
        }
        Object objC = c0VarP.c();
        if (object != null) {
            c0VarP.b(objC, object);
        }
        return objC;
    }

    public final Object B(Object obj, int i3, int i4) {
        c0 c0VarP = p(i4);
        if (!u(obj, i3, i4)) {
            return c0VarP.c();
        }
        Object object = f3155p.getObject(obj, X(i4) & 1048575);
        if (t(object)) {
            return object;
        }
        Object objC = c0VarP.c();
        if (object != null) {
            c0VarP.b(objC, object);
        }
        return objC;
    }

    public final void H(int i3, long j3, Object obj) {
        Unsafe unsafe = f3155p;
        Object objO = o(i3);
        Object object = unsafe.getObject(obj, j3);
        this.f3168n.getClass();
        if (N.c(object)) {
            M mE = N.e();
            N.d(mE, object);
            unsafe.putObject(obj, j3, mE);
        }
        N.a(objO);
        throw null;
    }

    public final int I(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, C0275d c0275d) throws C {
        Unsafe unsafe = f3155p;
        long j4 = this.f3156a[i10 + 2] & 1048575;
        switch (i9) {
            case 51:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Double.valueOf(AbstractC0119a.s(bArr, i3)));
                int i11 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i11;
            case 52:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Float.valueOf(AbstractC0119a.y(bArr, i3)));
                int i12 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i12;
            case 53:
            case 54:
                if (i7 != 0) {
                    return i3;
                }
                int iW = AbstractC0119a.W(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, Long.valueOf(c0275d.f3188b));
                unsafe.putInt(obj, j4, i6);
                return iW;
            case 55:
            case 62:
                if (i7 != 0) {
                    return i3;
                }
                int iU = AbstractC0119a.U(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, Integer.valueOf(c0275d.f3187a));
                unsafe.putInt(obj, j4, i6);
                return iU;
            case 56:
            case 65:
                if (i7 != 1) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Long.valueOf(AbstractC0119a.w(bArr, i3)));
                int i13 = i3 + 8;
                unsafe.putInt(obj, j4, i6);
                return i13;
            case 57:
            case 64:
                if (i7 != 5) {
                    return i3;
                }
                unsafe.putObject(obj, j3, Integer.valueOf(AbstractC0119a.u(bArr, i3)));
                int i14 = i3 + 4;
                unsafe.putInt(obj, j4, i6);
                return i14;
            case 58:
                if (i7 != 0) {
                    return i3;
                }
                int iW2 = AbstractC0119a.W(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, Boolean.valueOf(c0275d.f3188b != 0));
                unsafe.putInt(obj, j4, i6);
                return iW2;
            case 59:
                if (i7 != 2) {
                    return i3;
                }
                int iU2 = AbstractC0119a.U(bArr, i3, c0275d);
                int i15 = c0275d.f3187a;
                if (i15 == 0) {
                    unsafe.putObject(obj, j3, "");
                } else {
                    if ((i8 & 536870912) != 0 && !r0.e(bArr, iU2, iU2 + i15)) {
                        throw C.b();
                    }
                    unsafe.putObject(obj, j3, new String(bArr, iU2, i15, A.f3128a));
                    iU2 += i15;
                }
                unsafe.putInt(obj, j4, i6);
                return iU2;
            case 60:
                if (i7 != 2) {
                    return i3;
                }
                Object objB = B(obj, i6, i10);
                int iL0 = AbstractC0119a.l0(objB, p(i10), bArr, i3, i4, c0275d);
                V(obj, i6, i10, objB);
                return iL0;
            case 61:
                if (i7 != 2) {
                    return i3;
                }
                int iQ = AbstractC0119a.q(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, c0275d.f3189c);
                unsafe.putInt(obj, j4, i6);
                return iQ;
            case 63:
                if (i7 != 0) {
                    return i3;
                }
                int iU3 = AbstractC0119a.U(bArr, i3, c0275d);
                int i16 = c0275d.f3187a;
                n(i10);
                unsafe.putObject(obj, j3, Integer.valueOf(i16));
                unsafe.putInt(obj, j4, i6);
                return iU3;
            case 66:
                if (i7 != 0) {
                    return i3;
                }
                int iU4 = AbstractC0119a.U(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, Integer.valueOf(Z0.d.d(c0275d.f3187a)));
                unsafe.putInt(obj, j4, i6);
                return iU4;
            case 67:
                if (i7 != 0) {
                    return i3;
                }
                int iW3 = AbstractC0119a.W(bArr, i3, c0275d);
                unsafe.putObject(obj, j3, Long.valueOf(Z0.d.e(c0275d.f3188b)));
                unsafe.putInt(obj, j4, i6);
                return iW3;
            case 68:
                if (i7 != 3) {
                    return i3;
                }
                Object objB2 = B(obj, i6, i10);
                int iK0 = AbstractC0119a.k0(objB2, p(i10), bArr, i3, i4, (i5 & (-8)) | 4, c0275d);
                V(obj, i6, i10, objB2);
                return iK0;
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
    public final int J(Object obj, byte[] bArr, int i3, int i4, int i5, C0275d c0275d) {
        Unsafe unsafe;
        int i6;
        int i7;
        int iT;
        int i8;
        int iT2;
        int iT3;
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
        int iW;
        int i22;
        int i23;
        T t3 = this;
        byte[] bArr2 = bArr;
        int i24 = i4;
        int i25 = i5;
        C0275d c0275d2 = c0275d;
        l(obj);
        Unsafe unsafe2 = f3155p;
        int iR = i3;
        int i26 = -1;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 1048575;
        while (true) {
            if (iR < i24) {
                int i31 = iR + 1;
                byte b3 = bArr2[iR];
                if (b3 < 0) {
                    iT = AbstractC0119a.T(b3, bArr2, i31, c0275d2);
                    i7 = c0275d2.f3187a;
                } else {
                    i7 = b3;
                    iT = i31;
                }
                int i32 = i7 >>> 3;
                int i33 = i7 & 7;
                int i34 = t3.f3159d;
                int i35 = iT;
                int i36 = t3.f3158c;
                int i37 = i7;
                if (i32 > i26) {
                    iT3 = (i32 < i36 || i32 > i34) ? -1 : t3.T(i32, i27 / 3);
                    i9 = -1;
                    i8 = 0;
                } else {
                    if (i32 < i36 || i32 > i34) {
                        i8 = 0;
                        iT2 = -1;
                    } else {
                        i8 = 0;
                        iT2 = t3.T(i32, 0);
                    }
                    iT3 = iT2;
                    i9 = -1;
                }
                if (iT3 == i9) {
                    i10 = i30;
                    i11 = i32;
                    i12 = i8;
                    unsafe = unsafe2;
                    i6 = i25;
                    i13 = i35;
                    i14 = i37;
                    i15 = i29;
                } else {
                    int[] iArr = t3.f3156a;
                    int i38 = iArr[iT3 + 1];
                    int iW2 = W(i38);
                    long j3 = i38 & 1048575;
                    if (iW2 <= 17) {
                        int i39 = iArr[iT3 + 2];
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
                        switch (iW2) {
                            case 0:
                                i11 = i32;
                                i18 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iT3;
                                if (i33 == 1) {
                                    o0.r(obj, j3, AbstractC0119a.s(bArr2, i18));
                                    iR = i18 + 8;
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
                                i21 = iT3;
                                if (i33 == 5) {
                                    o0.s(obj, j3, AbstractC0119a.y(bArr2, i18));
                                    iR = i18 + 4;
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
                                i21 = iT3;
                                if (i33 == 0) {
                                    iW = AbstractC0119a.W(bArr2, i18, c0275d2);
                                    unsafe2.putLong(obj, j3, c0275d2.f3188b);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iR = iW;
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
                                i21 = iT3;
                                if (i33 == 0) {
                                    iR = AbstractC0119a.U(bArr2, i18, c0275d2);
                                    unsafe2.putInt(obj, j3, c0275d2.f3187a);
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
                                i21 = iT3;
                                if (i33 == 1) {
                                    unsafe2.putLong(obj, j3, AbstractC0119a.w(bArr2, i22));
                                    iR = i22 + 8;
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
                            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            case 13:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iT3;
                                if (i33 == 5) {
                                    unsafe2.putInt(obj, j3, AbstractC0119a.u(bArr2, i22));
                                    iR = i22 + 4;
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
                            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iT3;
                                if (i33 == 0) {
                                    int iW3 = AbstractC0119a.W(bArr2, i22, c0275d2);
                                    o0.n(obj, j3, c0275d2.f3188b != 0);
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iR = iW3;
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
                            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                                i11 = i32;
                                i22 = i35;
                                i19 = i37;
                                i20 = i17;
                                i21 = iT3;
                                if (i33 == 2) {
                                    iR = (i38 & 536870912) == 0 ? AbstractC0119a.N(bArr2, i22, c0275d2) : AbstractC0119a.Q(bArr2, i22, c0275d2);
                                    unsafe2.putObject(obj, j3, c0275d2.f3189c);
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
                                i21 = iT3;
                                if (i33 == 2) {
                                    Object objA = t3.A(i21, obj);
                                    iR = AbstractC0119a.l0(objA, t3.p(i21), bArr, i22, i4, c0275d);
                                    t3.U(obj, i21, objA);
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
                                i21 = iT3;
                                if (i33 == 2) {
                                    iR = AbstractC0119a.q(bArr2, i22, c0275d2);
                                    unsafe2.putObject(obj, j3, c0275d2.f3189c);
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
                                i21 = iT3;
                                if (i33 == 0) {
                                    iR = AbstractC0119a.U(bArr2, i22, c0275d2);
                                    int i42 = c0275d2.f3187a;
                                    t3.n(i21);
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
                                i21 = iT3;
                                if (i33 == 0) {
                                    iR = AbstractC0119a.U(bArr2, i22, c0275d2);
                                    unsafe2.putInt(obj, j3, Z0.d.d(c0275d2.f3187a));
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
                                i21 = iT3;
                                if (i33 == 0) {
                                    iW = AbstractC0119a.W(bArr2, i22, c0275d2);
                                    unsafe2.putLong(obj, j3, Z0.d.e(c0275d2.f3188b));
                                    i29 = i16 | i40;
                                    i24 = i4;
                                    iR = iW;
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
                                    Object objA2 = t3.A(iT3, obj);
                                    i20 = i17;
                                    i19 = i37;
                                    i21 = iT3;
                                    i11 = i32;
                                    iR = AbstractC0119a.k0(objA2, t3.p(iT3), bArr, i35, i4, (i32 << 3) | 4, c0275d);
                                    t3.U(obj, i21, objA2);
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
                                    i21 = iT3;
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
                                i21 = iT3;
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
                        int i43 = iT3;
                        if (iW2 != 27) {
                            i15 = i29;
                            i10 = i30;
                            if (iW2 <= 49) {
                                unsafe = unsafe2;
                                i12 = i43;
                                iR = L(obj, bArr, i35, i4, i37, i33, i43, i38, iW2, j3, c0275d);
                                if (iR != i35) {
                                    t3 = this;
                                    bArr2 = bArr;
                                    i24 = i4;
                                    i25 = i5;
                                    c0275d2 = c0275d;
                                    i26 = i11;
                                    i28 = i37;
                                    i29 = i15;
                                    i30 = i10;
                                    unsafe2 = unsafe;
                                    i27 = i12;
                                } else {
                                    i6 = i5;
                                    i13 = iR;
                                }
                            } else {
                                i23 = i35;
                                unsafe = unsafe2;
                                i12 = i43;
                                if (iW2 != 50) {
                                    iR = I(obj, bArr, i23, i4, i37, i11, i33, i38, iW2, j3, i12, c0275d);
                                    if (iR != i23) {
                                        t3 = this;
                                        bArr2 = bArr;
                                        i24 = i4;
                                        i25 = i5;
                                        c0275d2 = c0275d;
                                        i27 = i12;
                                        i26 = i11;
                                        i28 = i37;
                                        i29 = i15;
                                        i30 = i10;
                                        unsafe2 = unsafe;
                                    } else {
                                        i6 = i5;
                                        i13 = iR;
                                        i12 = i12;
                                    }
                                } else if (i33 == 2) {
                                    H(i12, j3, obj);
                                    throw null;
                                }
                            }
                            i14 = i37;
                        } else if (i33 == 2) {
                            AbstractC0273b abstractC0273b = (AbstractC0273b) ((InterfaceC0296z) unsafe2.getObject(obj, j3));
                            boolean zH = abstractC0273b.h();
                            AbstractC0273b abstractC0273b2 = abstractC0273b;
                            if (!zH) {
                                int size = abstractC0273b.size();
                                InterfaceC0296z interfaceC0296zD = abstractC0273b.d(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj, j3, interfaceC0296zD);
                                abstractC0273b2 = interfaceC0296zD;
                            }
                            iR = AbstractC0119a.B(t3.p(i43), i37, bArr, i35, i4, abstractC0273b2, c0275d);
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
                    AbstractC0293w abstractC0293w = (AbstractC0293w) obj;
                    f0 f0VarC = abstractC0293w.unknownFields;
                    if (f0VarC == f0.f3195f) {
                        f0VarC = f0.c();
                        abstractC0293w.unknownFields = f0VarC;
                    }
                    iR = AbstractC0119a.R(i14, bArr, i13, i4, f0VarC, c0275d);
                    t3 = this;
                    bArr2 = bArr;
                    i24 = i4;
                    c0275d2 = c0275d;
                    i25 = i6;
                    i28 = i14;
                    i26 = i11;
                    i29 = i15;
                    i30 = i10;
                    unsafe2 = unsafe;
                    i27 = i12;
                } else {
                    iR = i13;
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
        for (int i44 = this.f3163i; i44 < this.f3164j; i44++) {
            m(obj, this.f3162h[i44], null);
        }
        if (i6 == 0) {
            if (iR != i4) {
                throw C.f();
            }
        } else if (iR > i4 || i28 != i6) {
            throw C.f();
        }
        return iR;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.crypto.tink.shaded.protobuf.C0275d r35) throws com.google.crypto.tink.shaded.protobuf.C {
        /*
            Method dump skipped, instruction units count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.K(java.lang.Object, byte[], int, int, com.google.crypto.tink.shaded.protobuf.d):void");
    }

    public final int L(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, long j3, int i8, long j4, C0275d c0275d) throws C {
        int iV;
        Unsafe unsafe = f3155p;
        AbstractC0273b abstractC0273b = (AbstractC0273b) ((InterfaceC0296z) unsafe.getObject(obj, j4));
        boolean zH = abstractC0273b.h();
        AbstractC0273b abstractC0273b2 = abstractC0273b;
        if (!zH) {
            int size = abstractC0273b.size();
            InterfaceC0296z interfaceC0296zD = abstractC0273b.d(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j4, interfaceC0296zD);
            abstractC0273b2 = interfaceC0296zD;
        }
        switch (i8) {
            case 18:
            case 35:
                return i6 == 2 ? AbstractC0119a.D(bArr, i3, abstractC0273b2, c0275d) : i6 == 1 ? AbstractC0119a.t(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 19:
            case 36:
                return i6 == 2 ? AbstractC0119a.G(bArr, i3, abstractC0273b2, c0275d) : i6 == 5 ? AbstractC0119a.z(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 20:
            case 21:
            case 37:
            case 38:
                return i6 == 2 ? AbstractC0119a.K(bArr, i3, abstractC0273b2, c0275d) : i6 == 0 ? AbstractC0119a.X(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 22:
            case 29:
            case 39:
            case 43:
                return i6 == 2 ? AbstractC0119a.J(bArr, i3, abstractC0273b2, c0275d) : i6 == 0 ? AbstractC0119a.V(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 23:
            case 32:
            case 40:
            case 46:
                return i6 == 2 ? AbstractC0119a.F(bArr, i3, abstractC0273b2, c0275d) : i6 == 1 ? AbstractC0119a.x(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 24:
            case 31:
            case 41:
            case 45:
                return i6 == 2 ? AbstractC0119a.E(bArr, i3, abstractC0273b2, c0275d) : i6 == 5 ? AbstractC0119a.v(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 25:
            case 42:
                return i6 == 2 ? AbstractC0119a.C(bArr, i3, abstractC0273b2, c0275d) : i6 == 0 ? AbstractC0119a.p(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 26:
                return i6 == 2 ? (j3 & 536870912) == 0 ? AbstractC0119a.O(i5, bArr, i3, i4, abstractC0273b2, c0275d) : AbstractC0119a.P(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 27:
                return i6 == 2 ? AbstractC0119a.B(p(i7), i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 28:
                return i6 == 2 ? AbstractC0119a.r(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 30:
            case 44:
                if (i6 == 2) {
                    iV = AbstractC0119a.J(bArr, i3, abstractC0273b2, c0275d);
                } else {
                    if (i6 != 0) {
                        return i3;
                    }
                    iV = AbstractC0119a.V(i5, bArr, i3, i4, abstractC0273b2, c0275d);
                }
                n(i7);
                Class cls = d0.f3190a;
                return iV;
            case 33:
            case 47:
                return i6 == 2 ? AbstractC0119a.H(bArr, i3, abstractC0273b2, c0275d) : i6 == 0 ? AbstractC0119a.L(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 34:
            case 48:
                return i6 == 2 ? AbstractC0119a.I(bArr, i3, abstractC0273b2, c0275d) : i6 == 0 ? AbstractC0119a.M(i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            case 49:
                return i6 == 3 ? AbstractC0119a.A(p(i7), i5, bArr, i3, i4, abstractC0273b2, c0275d) : i3;
            default:
                return i3;
        }
    }

    public final void M(Object obj, long j3, C0146j c0146j, c0 c0Var, C0286o c0286o) throws B {
        int iC;
        List listC = this.f3166l.c(j3, obj);
        int i3 = c0146j.f2494b;
        if ((i3 & 7) != 3) {
            throw C.c();
        }
        do {
            Object objC = c0Var.c();
            c0146j.c(objC, c0Var, c0286o);
            c0Var.d(objC);
            listC.add(objC);
            Z0.d dVar = (Z0.d) c0146j.e;
            if (dVar.g() || c0146j.f2496d != 0) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == i3);
        c0146j.f2496d = iC;
    }

    public final void N(Object obj, int i3, C0146j c0146j, c0 c0Var, C0286o c0286o) throws C {
        int iC;
        List listC = this.f3166l.c(i3 & 1048575, obj);
        int i4 = c0146j.f2494b;
        if ((i4 & 7) != 2) {
            throw C.c();
        }
        do {
            Object objC = c0Var.c();
            c0146j.e(objC, c0Var, c0286o);
            c0Var.d(objC);
            listC.add(objC);
            Z0.d dVar = (Z0.d) c0146j.e;
            if (dVar.g() || c0146j.f2496d != 0) {
                return;
            } else {
                iC = dVar.C();
            }
        } while (iC == i4);
        c0146j.f2496d = iC;
    }

    public final void O(int i3, C0146j c0146j, Object obj) throws C0160y, B {
        if ((536870912 & i3) != 0) {
            c0146j.P(2);
            o0.v(i3 & 1048575, obj, ((Z0.d) c0146j.e).B());
        } else if (!this.f3160f) {
            o0.v(i3 & 1048575, obj, c0146j.i());
        } else {
            c0146j.P(2);
            o0.v(i3 & 1048575, obj, ((Z0.d) c0146j.e).A());
        }
    }

    public final void P(int i3, C0146j c0146j, Object obj) throws C0160y, B {
        boolean z3 = (536870912 & i3) != 0;
        I i4 = this.f3166l;
        if (z3) {
            c0146j.J(i4.c(i3 & 1048575, obj), true);
        } else {
            c0146j.J(i4.c(i3 & 1048575, obj), false);
        }
    }

    public final void R(int i3, Object obj) {
        int i4 = this.f3156a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        o0.t((1 << (i4 >>> 20)) | o0.f3235c.g(j3, obj), j3, obj);
    }

    public final void S(Object obj, int i3, int i4) {
        o0.t(i3, this.f3156a[i4 + 2] & 1048575, obj);
    }

    public final int T(int i3, int i4) {
        int[] iArr = this.f3156a;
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

    public final void U(Object obj, int i3, Object obj2) {
        f3155p.putObject(obj, X(i3) & 1048575, obj2);
        R(i3, obj);
    }

    public final void V(Object obj, int i3, int i4, Object obj2) {
        f3155p.putObject(obj, X(i4) & 1048575, obj2);
        S(obj, i3, i4);
    }

    public final int X(int i3) {
        return this.f3156a[i3 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void Y(Object obj, L l3) throws C0147k {
        int i3;
        boolean z3;
        int[] iArr = this.f3156a;
        int length = iArr.length;
        Unsafe unsafe = f3155p;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int iX = X(i6);
            int i8 = iArr[i6];
            int iW = W(iX);
            if (iW <= 17) {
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
            long j3 = iX & i4;
            switch (iW) {
                case 0:
                    if ((i7 & i11) != 0) {
                        l3.c(i8, o0.f3235c.e(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if ((i7 & i11) != 0) {
                        l3.g(i8, o0.f3235c.f(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 2:
                    if ((i7 & i11) != 0) {
                        l3.j(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 3:
                    if ((i7 & i11) != 0) {
                        l3.q(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 4:
                    if ((i7 & i11) != 0) {
                        l3.i(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 5:
                    if ((i7 & i11) != 0) {
                        l3.f(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i7 & i11) != 0) {
                        l3.e(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i7 & i11) != 0) {
                        l3.a(i8, o0.f3235c.c(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i7 & i11) != 0) {
                        Z(i8, unsafe.getObject(obj, j3), l3);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 9:
                    if ((i7 & i11) != 0) {
                        l3.k(i8, unsafe.getObject(obj, j3), p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if ((i7 & i11) != 0) {
                        l3.b(i8, (AbstractC0280i) unsafe.getObject(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 11:
                    if ((i7 & i11) != 0) {
                        l3.p(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 12:
                    if ((i7 & i11) != 0) {
                        l3.d(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 13:
                    if ((i7 & i11) != 0) {
                        l3.l(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 14:
                    if ((i7 & i11) != 0) {
                        l3.m(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 15:
                    if ((i7 & i11) != 0) {
                        l3.n(i8, unsafe.getInt(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 16:
                    if ((i7 & i11) != 0) {
                        l3.o(unsafe.getLong(obj, j3), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 17:
                    if ((i7 & i11) != 0) {
                        l3.h(i8, unsafe.getObject(obj, j3), p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    d0.F(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 19:
                    d0.J(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    d0.M(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    d0.U(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    d0.L(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    d0.I(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    d0.H(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 25:
                    d0.D(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 26:
                    d0.S(iArr[i6], (List) unsafe.getObject(obj, j3), l3);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 27:
                    d0.N(iArr[i6], (List) unsafe.getObject(obj, j3), l3, p(i6));
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 28:
                    d0.E(iArr[i6], (List) unsafe.getObject(obj, j3), l3);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 29:
                    z3 = false;
                    d0.T(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    z3 = false;
                    d0.G(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 31:
                    z3 = false;
                    d0.O(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    z3 = false;
                    d0.P(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 33:
                    z3 = false;
                    d0.Q(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 34:
                    z3 = false;
                    d0.R(iArr[i6], (List) unsafe.getObject(obj, j3), l3, false);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 35:
                    d0.F(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 36:
                    d0.J(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 37:
                    d0.M(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 38:
                    d0.U(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 39:
                    d0.L(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    d0.I(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 41:
                    d0.H(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 42:
                    d0.D(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 43:
                    d0.T(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    d0.G(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    d0.O(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    d0.P(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    d0.Q(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 48:
                    d0.R(iArr[i6], (List) unsafe.getObject(obj, j3), l3, true);
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    d0.K(iArr[i6], (List) unsafe.getObject(obj, j3), l3, p(i6));
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j3) != null) {
                        Object objO = o(i6);
                        this.f3168n.getClass();
                        A2.h.o(objO);
                        throw null;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 51:
                    if (u(obj, i8, i6)) {
                        l3.c(i8, ((Double) o0.f3235c.i(j3, obj)).doubleValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (u(obj, i8, i6)) {
                        l3.g(i8, ((Float) o0.f3235c.i(j3, obj)).floatValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (u(obj, i8, i6)) {
                        l3.j(G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (u(obj, i8, i6)) {
                        l3.q(G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (u(obj, i8, i6)) {
                        l3.i(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 56:
                    if (u(obj, i8, i6)) {
                        l3.f(G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (u(obj, i8, i6)) {
                        l3.e(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (u(obj, i8, i6)) {
                        l3.a(i8, ((Boolean) o0.f3235c.i(j3, obj)).booleanValue());
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (u(obj, i8, i6)) {
                        Z(i8, unsafe.getObject(obj, j3), l3);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 60:
                    if (u(obj, i8, i6)) {
                        l3.k(i8, unsafe.getObject(obj, j3), p(i6));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (u(obj, i8, i6)) {
                        l3.b(i8, (AbstractC0280i) unsafe.getObject(obj, j3));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (u(obj, i8, i6)) {
                        l3.p(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 63:
                    if (u(obj, i8, i6)) {
                        l3.d(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (u(obj, i8, i6)) {
                        l3.l(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (u(obj, i8, i6)) {
                        l3.m(G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (u(obj, i8, i6)) {
                        l3.n(i8, F(j3, obj));
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (u(obj, i8, i6)) {
                        l3.o(G(j3, obj), i8);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (u(obj, i8, i6)) {
                        l3.h(i8, unsafe.getObject(obj, j3), p(i6));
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
        this.f3167m.getClass();
        ((AbstractC0293w) obj).unknownFields.e(l3);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    @Override // com.google.crypto.tink.shaded.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.a(java.lang.Object):boolean");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void b(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3156a;
            if (i3 >= iArr.length) {
                d0.B(this.f3167m, obj, obj2);
                return;
            }
            int iX = X(i3);
            long j3 = 1048575 & iX;
            int i4 = iArr[i3];
            switch (W(iX)) {
                case 0:
                    if (s(i3, obj2)) {
                        o0.r(obj, j3, o0.f3235c.e(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 1:
                    if (s(i3, obj2)) {
                        o0.s(obj, j3, o0.f3235c.f(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 2:
                    if (s(i3, obj2)) {
                        o0.u(obj, j3, o0.f3235c.h(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 3:
                    if (s(i3, obj2)) {
                        o0.u(obj, j3, o0.f3235c.h(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 4:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case 5:
                    if (s(i3, obj2)) {
                        o0.u(obj, j3, o0.f3235c.h(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (s(i3, obj2)) {
                        o0.n(obj, j3, o0.f3235c.c(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (s(i3, obj2)) {
                        o0.v(j3, obj, o0.f3235c.i(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 9:
                    y(obj, i3, obj2);
                    break;
                case 10:
                    if (s(i3, obj2)) {
                        o0.v(j3, obj, o0.f3235c.i(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 11:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case 12:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case 13:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case 14:
                    if (s(i3, obj2)) {
                        o0.u(obj, j3, o0.f3235c.h(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 15:
                    if (s(i3, obj2)) {
                        o0.t(o0.f3235c.g(j3, obj2), j3, obj);
                        R(i3, obj);
                    }
                    break;
                case 16:
                    if (s(i3, obj2)) {
                        o0.u(obj, j3, o0.f3235c.h(j3, obj2));
                        R(i3, obj);
                    }
                    break;
                case 17:
                    y(obj, i3, obj2);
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
                    this.f3166l.b(j3, obj, obj2);
                    break;
                case 50:
                    Class cls = d0.f3190a;
                    n0 n0Var = o0.f3235c;
                    Object objI = n0Var.i(j3, obj);
                    Object objI2 = n0Var.i(j3, obj2);
                    this.f3168n.getClass();
                    o0.v(j3, obj, N.d(objI, objI2));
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
                    if (u(obj2, i4, i3)) {
                        o0.v(j3, obj, o0.f3235c.i(j3, obj2));
                        S(obj, i4, i3);
                    }
                    break;
                case 60:
                    z(obj, i3, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (u(obj2, i4, i3)) {
                        o0.v(j3, obj, o0.f3235c.i(j3, obj2));
                        S(obj, i4, i3);
                    }
                    break;
                case 68:
                    z(obj, i3, obj2);
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final Object c() {
        this.f3165k.getClass();
        return ((AbstractC0293w) this.e).s();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // com.google.crypto.tink.shaded.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = t(r8)
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r8 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC0293w
            if (r0 == 0) goto L17
            r0 = r8
            com.google.crypto.tink.shaded.protobuf.w r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC0293w) r0
            r0.i()
            r0.h()
            r0.q()
        L17:
            int[] r0 = r7.f3156a
            int r0 = r0.length
            r1 = 0
        L1b:
            if (r1 >= r0) goto L62
            int r2 = r7.X(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r3 = (long) r3
            int r2 = W(r2)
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
            sun.misc.Unsafe r2 = com.google.crypto.tink.shaded.protobuf.T.f3155p
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L5f
            com.google.crypto.tink.shaded.protobuf.N r6 = r7.f3168n
            r6.getClass()
            com.google.crypto.tink.shaded.protobuf.N.f(r5)
            r2.putObject(r8, r3, r5)
            goto L5f
        L46:
            com.google.crypto.tink.shaded.protobuf.I r2 = r7.f3166l
            r2.a(r3, r8)
            goto L5f
        L4c:
            boolean r2 = r7.s(r1, r8)
            if (r2 == 0) goto L5f
            com.google.crypto.tink.shaded.protobuf.c0 r2 = r7.p(r1)
            sun.misc.Unsafe r5 = com.google.crypto.tink.shaded.protobuf.T.f3155p
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.d(r3)
        L5f:
            int r1 = r1 + 3
            goto L1b
        L62:
            com.google.crypto.tink.shaded.protobuf.g0 r0 = r7.f3167m
            r0.getClass()
            com.google.crypto.tink.shaded.protobuf.g0.b(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.d(java.lang.Object):void");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final int e(AbstractC0293w abstractC0293w) {
        return this.f3161g ? r(abstractC0293w) : q(abstractC0293w);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(com.google.crypto.tink.shaded.protobuf.AbstractC0293w r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.f(com.google.crypto.tink.shaded.protobuf.w, java.lang.Object):boolean");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void g(Object obj, byte[] bArr, int i3, int i4, C0275d c0275d) throws C {
        if (this.f3161g) {
            K(obj, bArr, i3, i4, c0275d);
        } else {
            J(obj, bArr, i3, i4, 0, c0275d);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void h(Object obj, L l3) throws C0147k {
        l3.getClass();
        if (!this.f3161g) {
            Y(obj, l3);
            return;
        }
        int[] iArr = this.f3156a;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iX = X(i3);
            int i4 = iArr[i3];
            switch (W(iX)) {
                case 0:
                    if (s(i3, obj)) {
                        l3.c(i4, o0.f3235c.e(iX & 1048575, obj));
                    }
                    break;
                case 1:
                    if (s(i3, obj)) {
                        l3.g(i4, o0.f3235c.f(iX & 1048575, obj));
                    }
                    break;
                case 2:
                    if (s(i3, obj)) {
                        l3.j(o0.f3235c.h(iX & 1048575, obj), i4);
                    }
                    break;
                case 3:
                    if (s(i3, obj)) {
                        l3.q(o0.f3235c.h(iX & 1048575, obj), i4);
                    }
                    break;
                case 4:
                    if (s(i3, obj)) {
                        l3.i(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case 5:
                    if (s(i3, obj)) {
                        l3.f(o0.f3235c.h(iX & 1048575, obj), i4);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (s(i3, obj)) {
                        l3.e(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (s(i3, obj)) {
                        l3.a(i4, o0.f3235c.c(iX & 1048575, obj));
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (s(i3, obj)) {
                        Z(i4, o0.f3235c.i(iX & 1048575, obj), l3);
                    }
                    break;
                case 9:
                    if (s(i3, obj)) {
                        l3.k(i4, o0.f3235c.i(iX & 1048575, obj), p(i3));
                    }
                    break;
                case 10:
                    if (s(i3, obj)) {
                        l3.b(i4, (AbstractC0280i) o0.f3235c.i(iX & 1048575, obj));
                    }
                    break;
                case 11:
                    if (s(i3, obj)) {
                        l3.p(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case 12:
                    if (s(i3, obj)) {
                        l3.d(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case 13:
                    if (s(i3, obj)) {
                        l3.l(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case 14:
                    if (s(i3, obj)) {
                        l3.m(o0.f3235c.h(iX & 1048575, obj), i4);
                    }
                    break;
                case 15:
                    if (s(i3, obj)) {
                        l3.n(i4, o0.f3235c.g(iX & 1048575, obj));
                    }
                    break;
                case 16:
                    if (s(i3, obj)) {
                        l3.o(o0.f3235c.h(iX & 1048575, obj), i4);
                    }
                    break;
                case 17:
                    if (s(i3, obj)) {
                        l3.h(i4, o0.f3235c.i(iX & 1048575, obj), p(i3));
                    }
                    break;
                case 18:
                    d0.F(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 19:
                    d0.J(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 20:
                    d0.M(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 21:
                    d0.U(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 22:
                    d0.L(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 23:
                    d0.I(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 24:
                    d0.H(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 25:
                    d0.D(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 26:
                    d0.S(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3);
                    break;
                case 27:
                    d0.N(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, p(i3));
                    break;
                case 28:
                    d0.E(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3);
                    break;
                case 29:
                    d0.T(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 30:
                    d0.G(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 31:
                    d0.O(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 32:
                    d0.P(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 33:
                    d0.Q(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 34:
                    d0.R(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, false);
                    break;
                case 35:
                    d0.F(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 36:
                    d0.J(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 37:
                    d0.M(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 38:
                    d0.U(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 39:
                    d0.L(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 40:
                    d0.I(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 41:
                    d0.H(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 42:
                    d0.D(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 43:
                    d0.T(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 44:
                    d0.G(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 45:
                    d0.O(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 46:
                    d0.P(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 47:
                    d0.Q(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 48:
                    d0.R(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, true);
                    break;
                case 49:
                    d0.K(iArr[i3], (List) o0.f3235c.i(iX & 1048575, obj), l3, p(i3));
                    break;
                case 50:
                    if (o0.f3235c.i(iX & 1048575, obj) != null) {
                        Object objO = o(i3);
                        this.f3168n.getClass();
                        A2.h.o(objO);
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (u(obj, i4, i3)) {
                        l3.c(i4, ((Double) o0.f3235c.i(iX & 1048575, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (u(obj, i4, i3)) {
                        l3.g(i4, ((Float) o0.f3235c.i(iX & 1048575, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (u(obj, i4, i3)) {
                        l3.j(G(iX & 1048575, obj), i4);
                    }
                    break;
                case 54:
                    if (u(obj, i4, i3)) {
                        l3.q(G(iX & 1048575, obj), i4);
                    }
                    break;
                case 55:
                    if (u(obj, i4, i3)) {
                        l3.i(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 56:
                    if (u(obj, i4, i3)) {
                        l3.f(G(iX & 1048575, obj), i4);
                    }
                    break;
                case 57:
                    if (u(obj, i4, i3)) {
                        l3.e(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 58:
                    if (u(obj, i4, i3)) {
                        l3.a(i4, ((Boolean) o0.f3235c.i(iX & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (u(obj, i4, i3)) {
                        Z(i4, o0.f3235c.i(iX & 1048575, obj), l3);
                    }
                    break;
                case 60:
                    if (u(obj, i4, i3)) {
                        l3.k(i4, o0.f3235c.i(iX & 1048575, obj), p(i3));
                    }
                    break;
                case 61:
                    if (u(obj, i4, i3)) {
                        l3.b(i4, (AbstractC0280i) o0.f3235c.i(iX & 1048575, obj));
                    }
                    break;
                case 62:
                    if (u(obj, i4, i3)) {
                        l3.p(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 63:
                    if (u(obj, i4, i3)) {
                        l3.d(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 64:
                    if (u(obj, i4, i3)) {
                        l3.l(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 65:
                    if (u(obj, i4, i3)) {
                        l3.m(G(iX & 1048575, obj), i4);
                    }
                    break;
                case 66:
                    if (u(obj, i4, i3)) {
                        l3.n(i4, F(iX & 1048575, obj));
                    }
                    break;
                case 67:
                    if (u(obj, i4, i3)) {
                        l3.o(G(iX & 1048575, obj), i4);
                    }
                    break;
                case 68:
                    if (u(obj, i4, i3)) {
                        l3.h(i4, o0.f3235c.i(iX & 1048575, obj), p(i3));
                    }
                    break;
            }
        }
        this.f3167m.getClass();
        ((AbstractC0293w) obj).unknownFields.e(l3);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(com.google.crypto.tink.shaded.protobuf.AbstractC0293w r12) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.i(com.google.crypto.tink.shaded.protobuf.w):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public final void j(Object obj, C0146j c0146j, C0286o c0286o) throws Throwable {
        c0286o.getClass();
        l(obj);
        w(this.f3167m, obj, c0146j, c0286o);
    }

    public final boolean k(AbstractC0293w abstractC0293w, Object obj, int i3) {
        return s(i3, abstractC0293w) == s(i3, obj);
    }

    public final void m(Object obj, int i3, Object obj2) {
        int i4 = this.f3156a[i3];
        if (o0.f3235c.i(X(i3) & 1048575, obj) == null) {
            return;
        }
        n(i3);
    }

    public final void n(int i3) {
        if (this.f3157b[((i3 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Object o(int i3) {
        return this.f3157b[(i3 / 3) * 2];
    }

    public final c0 p(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f3157b;
        c0 c0Var = (c0) objArr[i4];
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0VarA = Z.f3174c.a((Class) objArr[i4 + 1]);
        objArr[i4] = c0VarA;
        return c0VarA;
    }

    public final int q(AbstractC0293w abstractC0293w) {
        int i3;
        int iQ;
        int iO;
        Unsafe unsafe = f3155p;
        int i4 = 0;
        int iH = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = this.f3156a;
            if (i4 >= iArr.length) {
                this.f3167m.getClass();
                return abstractC0293w.unknownFields.b() + iH;
            }
            int iX = X(i4);
            int i7 = iArr[i4];
            int iW = W(iX);
            if (iW <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & 1048575;
                i3 = 1 << (i8 >>> 20);
                if (i9 != i6) {
                    i5 = unsafe.getInt(abstractC0293w, i9);
                    i6 = i9;
                }
            } else {
                i3 = 0;
            }
            long j3 = iX & 1048575;
            switch (iW) {
                case 0:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.Q(i7);
                        iH += iQ;
                    }
                    break;
                case 1:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.U(i7);
                        iH += iQ;
                    }
                    break;
                case 2:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.Y(unsafe.getLong(abstractC0293w, j3), i7);
                        iH += iQ;
                    }
                    break;
                case 3:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.i0(unsafe.getLong(abstractC0293w, j3), i7);
                        iH += iQ;
                    }
                    break;
                case 4:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.W(i7, unsafe.getInt(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 5:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.T(i7);
                        iH += iQ;
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.S(i7);
                        iH += iQ;
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.N(i7);
                        iH += iQ;
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if ((i3 & i5) != 0) {
                        Object object = unsafe.getObject(abstractC0293w, j3);
                        iO = object instanceof AbstractC0280i ? C0283l.O(i7, (AbstractC0280i) object) : C0283l.d0((String) object, i7);
                        iH = iO + iH;
                    }
                    break;
                case 9:
                    if ((i3 & i5) != 0) {
                        iQ = d0.o(i7, unsafe.getObject(abstractC0293w, j3), p(i4));
                        iH += iQ;
                    }
                    break;
                case 10:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.O(i7, (AbstractC0280i) unsafe.getObject(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 11:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.g0(i7, unsafe.getInt(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 12:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.R(i7, unsafe.getInt(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 13:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.Z(i7);
                        iH += iQ;
                    }
                    break;
                case 14:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.a0(i7);
                        iH += iQ;
                    }
                    break;
                case 15:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.b0(i7, unsafe.getInt(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 16:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.c0(unsafe.getLong(abstractC0293w, j3), i7);
                        iH += iQ;
                    }
                    break;
                case 17:
                    if ((i3 & i5) != 0) {
                        iQ = C0283l.V(i7, (AbstractC0272a) unsafe.getObject(abstractC0293w, j3), p(i4));
                        iH += iQ;
                    }
                    break;
                case 18:
                    iQ = d0.h(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 19:
                    iQ = d0.f(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 20:
                    iQ = d0.m(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 21:
                    iQ = d0.x(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 22:
                    iQ = d0.k(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 23:
                    iQ = d0.h(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 24:
                    iQ = d0.f(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 25:
                    iQ = d0.a(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 26:
                    iQ = d0.u(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 27:
                    iQ = d0.p(i7, (List) unsafe.getObject(abstractC0293w, j3), p(i4));
                    iH += iQ;
                    break;
                case 28:
                    iQ = d0.c(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 29:
                    iQ = d0.v(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 30:
                    iQ = d0.d(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 31:
                    iQ = d0.f(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 32:
                    iQ = d0.h(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 33:
                    iQ = d0.q(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 34:
                    iQ = d0.s(i7, (List) unsafe.getObject(abstractC0293w, j3));
                    iH += iQ;
                    break;
                case 35:
                    int i10 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i10 > 0) {
                        iH = A2.h.h(i10, C0283l.f0(i7), i10, iH);
                    }
                    break;
                case 36:
                    int iG = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG > 0) {
                        iH = A2.h.h(iG, C0283l.f0(i7), iG, iH);
                    }
                    break;
                case 37:
                    int iN = d0.n((List) unsafe.getObject(abstractC0293w, j3));
                    if (iN > 0) {
                        iH = A2.h.h(iN, C0283l.f0(i7), iN, iH);
                    }
                    break;
                case 38:
                    int iY = d0.y((List) unsafe.getObject(abstractC0293w, j3));
                    if (iY > 0) {
                        iH = A2.h.h(iY, C0283l.f0(i7), iY, iH);
                    }
                    break;
                case 39:
                    int iL = d0.l((List) unsafe.getObject(abstractC0293w, j3));
                    if (iL > 0) {
                        iH = A2.h.h(iL, C0283l.f0(i7), iL, iH);
                    }
                    break;
                case 40:
                    int i11 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i11 > 0) {
                        iH = A2.h.h(i11, C0283l.f0(i7), i11, iH);
                    }
                    break;
                case 41:
                    int iG2 = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG2 > 0) {
                        iH = A2.h.h(iG2, C0283l.f0(i7), iG2, iH);
                    }
                    break;
                case 42:
                    int iB = d0.b((List) unsafe.getObject(abstractC0293w, j3));
                    if (iB > 0) {
                        iH = A2.h.h(iB, C0283l.f0(i7), iB, iH);
                    }
                    break;
                case 43:
                    int iW2 = d0.w((List) unsafe.getObject(abstractC0293w, j3));
                    if (iW2 > 0) {
                        iH = A2.h.h(iW2, C0283l.f0(i7), iW2, iH);
                    }
                    break;
                case 44:
                    int iE = d0.e((List) unsafe.getObject(abstractC0293w, j3));
                    if (iE > 0) {
                        iH = A2.h.h(iE, C0283l.f0(i7), iE, iH);
                    }
                    break;
                case 45:
                    int iG3 = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG3 > 0) {
                        iH = A2.h.h(iG3, C0283l.f0(i7), iG3, iH);
                    }
                    break;
                case 46:
                    int i12 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i12 > 0) {
                        iH = A2.h.h(i12, C0283l.f0(i7), i12, iH);
                    }
                    break;
                case 47:
                    int iR = d0.r((List) unsafe.getObject(abstractC0293w, j3));
                    if (iR > 0) {
                        iH = A2.h.h(iR, C0283l.f0(i7), iR, iH);
                    }
                    break;
                case 48:
                    int iT = d0.t((List) unsafe.getObject(abstractC0293w, j3));
                    if (iT > 0) {
                        iH = A2.h.h(iT, C0283l.f0(i7), iT, iH);
                    }
                    break;
                case 49:
                    iQ = d0.j(i7, (List) unsafe.getObject(abstractC0293w, j3), p(i4));
                    iH += iQ;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(abstractC0293w, j3);
                    Object objO = o(i4);
                    this.f3168n.getClass();
                    N.b(object2, objO);
                    break;
                case 51:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.Q(i7);
                        iH += iQ;
                    }
                    break;
                case 52:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.U(i7);
                        iH += iQ;
                    }
                    break;
                case 53:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.Y(G(j3, abstractC0293w), i7);
                        iH += iQ;
                    }
                    break;
                case 54:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.i0(G(j3, abstractC0293w), i7);
                        iH += iQ;
                    }
                    break;
                case 55:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.W(i7, F(j3, abstractC0293w));
                        iH += iQ;
                    }
                    break;
                case 56:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.T(i7);
                        iH += iQ;
                    }
                    break;
                case 57:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.S(i7);
                        iH += iQ;
                    }
                    break;
                case 58:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.N(i7);
                        iH += iQ;
                    }
                    break;
                case 59:
                    if (u(abstractC0293w, i7, i4)) {
                        Object object3 = unsafe.getObject(abstractC0293w, j3);
                        iO = object3 instanceof AbstractC0280i ? C0283l.O(i7, (AbstractC0280i) object3) : C0283l.d0((String) object3, i7);
                        iH = iO + iH;
                    }
                    break;
                case 60:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = d0.o(i7, unsafe.getObject(abstractC0293w, j3), p(i4));
                        iH += iQ;
                    }
                    break;
                case 61:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.O(i7, (AbstractC0280i) unsafe.getObject(abstractC0293w, j3));
                        iH += iQ;
                    }
                    break;
                case 62:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.g0(i7, F(j3, abstractC0293w));
                        iH += iQ;
                    }
                    break;
                case 63:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.R(i7, F(j3, abstractC0293w));
                        iH += iQ;
                    }
                    break;
                case 64:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.Z(i7);
                        iH += iQ;
                    }
                    break;
                case 65:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.a0(i7);
                        iH += iQ;
                    }
                    break;
                case 66:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.b0(i7, F(j3, abstractC0293w));
                        iH += iQ;
                    }
                    break;
                case 67:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.c0(G(j3, abstractC0293w), i7);
                        iH += iQ;
                    }
                    break;
                case 68:
                    if (u(abstractC0293w, i7, i4)) {
                        iQ = C0283l.V(i7, (AbstractC0272a) unsafe.getObject(abstractC0293w, j3), p(i4));
                        iH += iQ;
                    }
                    break;
            }
            i4 += 3;
        }
    }

    public final int r(AbstractC0293w abstractC0293w) {
        int iQ;
        Unsafe unsafe = f3155p;
        int i3 = 0;
        int iH = 0;
        while (true) {
            int[] iArr = this.f3156a;
            if (i3 >= iArr.length) {
                this.f3167m.getClass();
                return abstractC0293w.unknownFields.b() + iH;
            }
            int iX = X(i3);
            int iW = W(iX);
            int i4 = iArr[i3];
            long j3 = iX & 1048575;
            if (iW >= r.f3242g.a() && iW <= r.f3243h.a()) {
                int i5 = iArr[i3 + 2];
            }
            switch (iW) {
                case 0:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Q(i4);
                    }
                    break;
                case 1:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.U(i4);
                    }
                    break;
                case 2:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Y(o0.k(abstractC0293w, j3), i4);
                    }
                    break;
                case 3:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.i0(o0.k(abstractC0293w, j3), i4);
                    }
                    break;
                case 4:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.W(i4, o0.j(abstractC0293w, j3));
                    }
                    break;
                case 5:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.T(i4);
                    }
                    break;
                case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.S(i4);
                    }
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.N(i4);
                    }
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        Object objL = o0.l(abstractC0293w, j3);
                        iQ = !(objL instanceof AbstractC0280i) ? C0283l.d0((String) objL, i4) : C0283l.O(i4, (AbstractC0280i) objL);
                    }
                    break;
                case 9:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = d0.o(i4, o0.l(abstractC0293w, j3), p(i3));
                    }
                    break;
                case 10:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.O(i4, (AbstractC0280i) o0.l(abstractC0293w, j3));
                    }
                    break;
                case 11:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.g0(i4, o0.j(abstractC0293w, j3));
                    }
                    break;
                case 12:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.R(i4, o0.j(abstractC0293w, j3));
                    }
                    break;
                case 13:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Z(i4);
                    }
                    break;
                case 14:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.a0(i4);
                    }
                    break;
                case 15:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.b0(i4, o0.j(abstractC0293w, j3));
                    }
                    break;
                case 16:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.c0(o0.k(abstractC0293w, j3), i4);
                    }
                    break;
                case 17:
                    if (!s(i3, abstractC0293w)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.V(i4, (AbstractC0272a) o0.l(abstractC0293w, j3), p(i3));
                    }
                    break;
                case 18:
                    iQ = d0.h(i4, v(abstractC0293w, j3));
                    break;
                case 19:
                    iQ = d0.f(i4, v(abstractC0293w, j3));
                    break;
                case 20:
                    iQ = d0.m(i4, v(abstractC0293w, j3));
                    break;
                case 21:
                    iQ = d0.x(i4, v(abstractC0293w, j3));
                    break;
                case 22:
                    iQ = d0.k(i4, v(abstractC0293w, j3));
                    break;
                case 23:
                    iQ = d0.h(i4, v(abstractC0293w, j3));
                    break;
                case 24:
                    iQ = d0.f(i4, v(abstractC0293w, j3));
                    break;
                case 25:
                    iQ = d0.a(i4, v(abstractC0293w, j3));
                    break;
                case 26:
                    iQ = d0.u(i4, v(abstractC0293w, j3));
                    break;
                case 27:
                    iQ = d0.p(i4, v(abstractC0293w, j3), p(i3));
                    break;
                case 28:
                    iQ = d0.c(i4, v(abstractC0293w, j3));
                    break;
                case 29:
                    iQ = d0.v(i4, v(abstractC0293w, j3));
                    break;
                case 30:
                    iQ = d0.d(i4, v(abstractC0293w, j3));
                    break;
                case 31:
                    iQ = d0.f(i4, v(abstractC0293w, j3));
                    break;
                case 32:
                    iQ = d0.h(i4, v(abstractC0293w, j3));
                    break;
                case 33:
                    iQ = d0.q(i4, v(abstractC0293w, j3));
                    break;
                case 34:
                    iQ = d0.s(i4, v(abstractC0293w, j3));
                    break;
                case 35:
                    int i6 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i6 > 0) {
                        iH = A2.h.h(i6, C0283l.f0(i4), i6, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 36:
                    int iG = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG > 0) {
                        iH = A2.h.h(iG, C0283l.f0(i4), iG, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 37:
                    int iN = d0.n((List) unsafe.getObject(abstractC0293w, j3));
                    if (iN > 0) {
                        iH = A2.h.h(iN, C0283l.f0(i4), iN, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 38:
                    int iY = d0.y((List) unsafe.getObject(abstractC0293w, j3));
                    if (iY > 0) {
                        iH = A2.h.h(iY, C0283l.f0(i4), iY, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 39:
                    int iL = d0.l((List) unsafe.getObject(abstractC0293w, j3));
                    if (iL > 0) {
                        iH = A2.h.h(iL, C0283l.f0(i4), iL, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 40:
                    int i7 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i7 > 0) {
                        iH = A2.h.h(i7, C0283l.f0(i4), i7, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 41:
                    int iG2 = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG2 > 0) {
                        iH = A2.h.h(iG2, C0283l.f0(i4), iG2, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 42:
                    int iB = d0.b((List) unsafe.getObject(abstractC0293w, j3));
                    if (iB > 0) {
                        iH = A2.h.h(iB, C0283l.f0(i4), iB, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 43:
                    int iW2 = d0.w((List) unsafe.getObject(abstractC0293w, j3));
                    if (iW2 > 0) {
                        iH = A2.h.h(iW2, C0283l.f0(i4), iW2, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 44:
                    int iE = d0.e((List) unsafe.getObject(abstractC0293w, j3));
                    if (iE > 0) {
                        iH = A2.h.h(iE, C0283l.f0(i4), iE, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 45:
                    int iG3 = d0.g((List) unsafe.getObject(abstractC0293w, j3));
                    if (iG3 > 0) {
                        iH = A2.h.h(iG3, C0283l.f0(i4), iG3, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 46:
                    int i8 = d0.i((List) unsafe.getObject(abstractC0293w, j3));
                    if (i8 > 0) {
                        iH = A2.h.h(i8, C0283l.f0(i4), i8, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 47:
                    int iR = d0.r((List) unsafe.getObject(abstractC0293w, j3));
                    if (iR > 0) {
                        iH = A2.h.h(iR, C0283l.f0(i4), iR, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 48:
                    int iT = d0.t((List) unsafe.getObject(abstractC0293w, j3));
                    if (iT > 0) {
                        iH = A2.h.h(iT, C0283l.f0(i4), iT, iH);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    break;
                case 49:
                    iQ = d0.j(i4, v(abstractC0293w, j3), p(i3));
                    break;
                case 50:
                    Object objL2 = o0.l(abstractC0293w, j3);
                    Object objO = o(i3);
                    this.f3168n.getClass();
                    N.b(objL2, objO);
                    continue;
                    i3 += 3;
                    break;
                case 51:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Q(i4);
                    }
                    break;
                case 52:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.U(i4);
                    }
                    break;
                case 53:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Y(G(j3, abstractC0293w), i4);
                    }
                    break;
                case 54:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.i0(G(j3, abstractC0293w), i4);
                    }
                    break;
                case 55:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.W(i4, F(j3, abstractC0293w));
                    }
                    break;
                case 56:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.T(i4);
                    }
                    break;
                case 57:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.S(i4);
                    }
                    break;
                case 58:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.N(i4);
                    }
                    break;
                case 59:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        Object objL3 = o0.l(abstractC0293w, j3);
                        iQ = !(objL3 instanceof AbstractC0280i) ? C0283l.d0((String) objL3, i4) : C0283l.O(i4, (AbstractC0280i) objL3);
                    }
                    break;
                case 60:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = d0.o(i4, o0.l(abstractC0293w, j3), p(i3));
                    }
                    break;
                case 61:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.O(i4, (AbstractC0280i) o0.l(abstractC0293w, j3));
                    }
                    break;
                case 62:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.g0(i4, F(j3, abstractC0293w));
                    }
                    break;
                case 63:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.R(i4, F(j3, abstractC0293w));
                    }
                    break;
                case 64:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.Z(i4);
                    }
                    break;
                case 65:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.a0(i4);
                    }
                    break;
                case 66:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.b0(i4, F(j3, abstractC0293w));
                    }
                    break;
                case 67:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.c0(G(j3, abstractC0293w), i4);
                    }
                    break;
                case 68:
                    if (!u(abstractC0293w, i4, i3)) {
                        i3 += 3;
                    } else {
                        iQ = C0283l.V(i4, (AbstractC0272a) o0.l(abstractC0293w, j3), p(i3));
                    }
                    break;
                default:
                    i3 += 3;
                    break;
            }
            iH = iQ + iH;
            i3 += 3;
        }
    }

    public final boolean s(int i3, Object obj) {
        int i4 = this.f3156a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 != 1048575) {
            return ((1 << (i4 >>> 20)) & o0.f3235c.g(j3, obj)) != 0;
        }
        int iX = X(i3);
        long j4 = iX & 1048575;
        switch (W(iX)) {
            case 0:
                return Double.doubleToRawLongBits(o0.f3235c.e(j4, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(o0.f3235c.f(j4, obj)) != 0;
            case 2:
                return o0.f3235c.h(j4, obj) != 0;
            case 3:
                return o0.f3235c.h(j4, obj) != 0;
            case 4:
                return o0.f3235c.g(j4, obj) != 0;
            case 5:
                return o0.f3235c.h(j4, obj) != 0;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return o0.f3235c.g(j4, obj) != 0;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return o0.f3235c.c(j4, obj);
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                Object objI = o0.f3235c.i(j4, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof AbstractC0280i) {
                    return !AbstractC0280i.f3204g.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return o0.f3235c.i(j4, obj) != null;
            case 10:
                return !AbstractC0280i.f3204g.equals(o0.f3235c.i(j4, obj));
            case 11:
                return o0.f3235c.g(j4, obj) != 0;
            case 12:
                return o0.f3235c.g(j4, obj) != 0;
            case 13:
                return o0.f3235c.g(j4, obj) != 0;
            case 14:
                return o0.f3235c.h(j4, obj) != 0;
            case 15:
                return o0.f3235c.g(j4, obj) != 0;
            case 16:
                return o0.f3235c.h(j4, obj) != 0;
            case 17:
                return o0.f3235c.i(j4, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean u(Object obj, int i3, int i4) {
        return o0.f3235c.g((long) (this.f3156a[i4 + 2] & 1048575), obj) == i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x05dd A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x001e, B:20:0x0043, B:22:0x0048, B:23:0x004c, B:31:0x0065, B:32:0x0069, B:36:0x0079, B:38:0x0085, B:45:0x00a0, B:47:0x00b7, B:48:0x00ce, B:49:0x00e5, B:50:0x00fc, B:51:0x0113, B:52:0x012d, B:53:0x0145, B:54:0x0155, B:55:0x016b, B:56:0x0173, B:57:0x018b, B:58:0x01a3, B:59:0x01bb, B:60:0x01d3, B:61:0x01eb, B:62:0x0203, B:63:0x021b, B:64:0x0233, B:66:0x023c, B:130:0x05d8, B:132:0x05dd, B:133:0x05e2, B:111:0x0458, B:112:0x046d, B:113:0x0483, B:114:0x0499, B:115:0x04af, B:116:0x04c5, B:117:0x04de, B:118:0x04f4, B:119:0x0506, B:120:0x051e, B:121:0x0528, B:122:0x053e, B:123:0x0554, B:124:0x056a, B:125:0x0580, B:126:0x0596, B:127:0x05ac, B:128:0x05c2), top: B:148:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(com.google.crypto.tink.shaded.protobuf.g0 r18, java.lang.Object r19, androidx.datastore.preferences.protobuf.C0146j r20, com.google.crypto.tink.shaded.protobuf.C0286o r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.T.w(com.google.crypto.tink.shaded.protobuf.g0, java.lang.Object, androidx.datastore.preferences.protobuf.j, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    public final void x(Object obj, int i3, Object obj2) {
        long jX = X(i3) & 1048575;
        Object objI = o0.f3235c.i(jX, obj);
        N n3 = this.f3168n;
        if (objI != null) {
            n3.getClass();
            if (N.c(objI)) {
                M mC = M.f3149g.c();
                N.d(mC, objI);
                o0.v(jX, obj, mC);
                objI = mC;
            }
        } else {
            n3.getClass();
            objI = M.f3149g.c();
            o0.v(jX, obj, objI);
        }
        n3.getClass();
        A2.h.o(obj2);
        throw null;
    }

    public final void y(Object obj, int i3, Object obj2) {
        if (s(i3, obj2)) {
            long jX = X(i3) & 1048575;
            Unsafe unsafe = f3155p;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f3156a[i3] + " is present but null: " + obj2);
            }
            c0 c0VarP = p(i3);
            if (!s(i3, obj)) {
                if (t(object)) {
                    Object objC = c0VarP.c();
                    c0VarP.b(objC, object);
                    unsafe.putObject(obj, jX, objC);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                R(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!t(object2)) {
                Object objC2 = c0VarP.c();
                c0VarP.b(objC2, object2);
                unsafe.putObject(obj, jX, objC2);
                object2 = objC2;
            }
            c0VarP.b(object2, object);
        }
    }

    public final void z(Object obj, int i3, Object obj2) {
        int[] iArr = this.f3156a;
        int i4 = iArr[i3];
        if (u(obj2, i4, i3)) {
            long jX = X(i3) & 1048575;
            Unsafe unsafe = f3155p;
            Object object = unsafe.getObject(obj2, jX);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
            }
            c0 c0VarP = p(i3);
            if (!u(obj, i4, i3)) {
                if (t(object)) {
                    Object objC = c0VarP.c();
                    c0VarP.b(objC, object);
                    unsafe.putObject(obj, jX, objC);
                } else {
                    unsafe.putObject(obj, jX, object);
                }
                S(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jX);
            if (!t(object2)) {
                Object objC2 = c0VarP.c();
                c0VarP.b(objC2, object2);
                unsafe.putObject(obj, jX, objC2);
                object2 = objC2;
            }
            c0VarP.b(object2, object);
        }
    }
}
