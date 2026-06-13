package com.google.android.gms.internal.play_billing;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import p003A2.AbstractC0010h;
import p045M.C0510k;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1154f1 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3146f;

    public /* synthetic */ AbstractC1154f1(int i3) {
        this.f3146f = i3;
    }

    /* JADX INFO: renamed from: B */
    public static /* bridge */ /* synthetic */ boolean m2461B(byte b3) {
        return b3 >= 0;
    }

    /* JADX INFO: renamed from: D */
    public static int m2462D(InterfaceC1072F1 interfaceC1072F1, int i3, byte[] bArr, int i4, int i5, InterfaceC1182m1 interfaceC1182m1, C1124X0 c1124x0) throws C1194p1 {
        AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1.mo2304i();
        int iM2473S = m2473S(abstractC1166i1Mo2304i, interfaceC1072F1, bArr, i4, i5, c1124x0);
        interfaceC1072F1.mo2297b(abstractC1166i1Mo2304i);
        c1124x0.f3091c = abstractC1166i1Mo2304i;
        interfaceC1182m1.add(abstractC1166i1Mo2304i);
        while (iM2473S < i5) {
            int iM2468N = m2468N(bArr, iM2473S, c1124x0);
            if (i3 != c1124x0.f3089a) {
                break;
            }
            AbstractC1166i1 abstractC1166i1Mo2304i2 = interfaceC1072F1.mo2304i();
            int iM2473S2 = m2473S(abstractC1166i1Mo2304i2, interfaceC1072F1, bArr, iM2468N, i5, c1124x0);
            interfaceC1072F1.mo2297b(abstractC1166i1Mo2304i2);
            c1124x0.f3091c = abstractC1166i1Mo2304i2;
            interfaceC1182m1.add(abstractC1166i1Mo2304i2);
            iM2473S = iM2473S2;
        }
        return iM2473S;
    }

    /* JADX INFO: renamed from: E */
    public static void m2463E(int i3, int i4, int i5) {
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            throw new IndexOutOfBoundsException((i3 < 0 || i3 > i5) ? m2466J(i3, "start index", i5) : (i4 < 0 || i4 > i5) ? m2466J(i4, "end index", i5) : m2478f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m2464F(byte b3) {
        return b3 > -65;
    }

    /* JADX INFO: renamed from: I */
    public static int m2465I(byte[] bArr, int i3, InterfaceC1182m1 interfaceC1182m1, C1124X0 c1124x0) throws C1194p1 {
        C1170j1 c1170j1 = (C1170j1) interfaceC1182m1;
        int iM2468N = m2468N(bArr, i3, c1124x0);
        int i4 = c1124x0.f3089a + iM2468N;
        while (iM2468N < i4) {
            iM2468N = m2468N(bArr, iM2468N, c1124x0);
            c1170j1.m2527k(c1124x0.f3089a);
        }
        if (iM2468N == i4) {
            return iM2468N;
        }
        throw new C1194p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: J */
    public static String m2466J(int i3, String str, int i4) {
        if (i3 < 0) {
            return m2478f("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return m2478f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException(AbstractC0010h.m15j("negative size: ", i4));
    }

    /* JADX INFO: renamed from: L */
    public static int m2467L(int i3, byte[] bArr, int i4, int i5, C1084J1 c1084j1, C1124X0 c1124x0) throws C1194p1 {
        if ((i3 >>> 3) == 0) {
            throw new C1194p1("Protocol message contained an invalid tag (zero).");
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iM2471Q = m2471Q(bArr, i4, c1124x0);
            c1084j1.m2341c(i3, Long.valueOf(c1124x0.f3090b));
            return iM2471Q;
        }
        if (i6 == 1) {
            c1084j1.m2341c(i3, Long.valueOf(m2474T(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iM2468N = m2468N(bArr, i4, c1124x0);
            int i7 = c1124x0.f3089a;
            if (i7 < 0) {
                throw new C1194p1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i7 > bArr.length - iM2468N) {
                throw new C1194p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i7 == 0) {
                c1084j1.m2341c(i3, C1134a1.f3120h);
            } else {
                c1084j1.m2341c(i3, C1134a1.m2417k(bArr, iM2468N, i7));
            }
            return iM2468N + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw new C1194p1("Protocol message contained an invalid tag (zero).");
            }
            c1084j1.m2341c(i3, Integer.valueOf(m2487p(bArr, i4)));
            return i4 + 4;
        }
        int i8 = (i3 & (-8)) | 4;
        C1084J1 c1084j1M2339b = C1084J1.m2339b();
        int i9 = c1124x0.f3092d + 1;
        c1124x0.f3092d = i9;
        if (i9 >= 100) {
            throw new C1194p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i10 = 0;
        while (true) {
            if (i4 >= i5) {
                break;
            }
            int iM2468N2 = m2468N(bArr, i4, c1124x0);
            i10 = c1124x0.f3089a;
            if (i10 == i8) {
                i4 = iM2468N2;
                break;
            }
            i4 = m2467L(i10, bArr, iM2468N2, i5, c1084j1M2339b, c1124x0);
        }
        c1124x0.f3092d--;
        if (i4 > i5 || i10 != i8) {
            throw new C1194p1("Failed to parse the message.");
        }
        c1084j1.m2341c(i3, c1084j1M2339b);
        return i4;
    }

    /* JADX INFO: renamed from: N */
    public static int m2468N(byte[] bArr, int i3, C1124X0 c1124x0) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return m2469O(b3, bArr, i4, c1124x0);
        }
        c1124x0.f3089a = b3;
        return i4;
    }

    /* JADX INFO: renamed from: O */
    public static int m2469O(int i3, byte[] bArr, int i4, C1124X0 c1124x0) {
        byte b3 = bArr[i4];
        int i5 = i4 + 1;
        int i6 = i3 & 127;
        if (b3 >= 0) {
            c1124x0.f3089a = i6 | (b3 << 7);
            return i5;
        }
        int i7 = i6 | ((b3 & 127) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            c1124x0.f3089a = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            c1124x0.f3089a = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            c1124x0.f3089a = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & 127) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                c1124x0.f3089a = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    /* JADX INFO: renamed from: P */
    public static int m2470P(int i3, byte[] bArr, int i4, int i5, InterfaceC1182m1 interfaceC1182m1, C1124X0 c1124x0) {
        C1170j1 c1170j1 = (C1170j1) interfaceC1182m1;
        int iM2468N = m2468N(bArr, i4, c1124x0);
        c1170j1.m2527k(c1124x0.f3089a);
        while (iM2468N < i5) {
            int iM2468N2 = m2468N(bArr, iM2468N, c1124x0);
            if (i3 != c1124x0.f3089a) {
                break;
            }
            iM2468N = m2468N(bArr, iM2468N2, c1124x0);
            c1170j1.m2527k(c1124x0.f3089a);
        }
        return iM2468N;
    }

    /* JADX INFO: renamed from: Q */
    public static int m2471Q(byte[] bArr, int i3, C1124X0 c1124x0) {
        long j3 = bArr[i3];
        int i4 = i3 + 1;
        if (j3 >= 0) {
            c1124x0.f3090b = j3;
            return i4;
        }
        int i5 = i3 + 2;
        byte b3 = bArr[i4];
        long j4 = (j3 & 127) | (((long) (b3 & 127)) << 7);
        int i6 = 7;
        while (b3 < 0) {
            int i7 = i5 + 1;
            byte b4 = bArr[i5];
            i6 += 7;
            j4 |= ((long) (b4 & 127)) << i6;
            b3 = b4;
            i5 = i7;
        }
        c1124x0.f3090b = j4;
        return i5;
    }

    /* JADX INFO: renamed from: R */
    public static int m2472R(Object obj, InterfaceC1072F1 interfaceC1072F1, byte[] bArr, int i3, int i4, int i5, C1124X0 c1124x0) throws C1194p1 {
        C1230y1 c1230y1 = (C1230y1) interfaceC1072F1;
        int i6 = c1124x0.f3092d + 1;
        c1124x0.f3092d = i6;
        if (i6 >= 100) {
            throw new C1194p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM2626t = c1230y1.m2626t(obj, bArr, i3, i4, i5, c1124x0);
        c1124x0.f3092d--;
        c1124x0.f3091c = obj;
        return iM2626t;
    }

    /* JADX INFO: renamed from: S */
    public static int m2473S(Object obj, InterfaceC1072F1 interfaceC1072F1, byte[] bArr, int i3, int i4, C1124X0 c1124x0) throws C1194p1 {
        int iM2469O = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iM2469O = m2469O(i5, bArr, iM2469O, c1124x0);
            i5 = c1124x0.f3089a;
        }
        int i6 = iM2469O;
        if (i5 < 0 || i5 > i4 - i6) {
            throw new C1194p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i7 = c1124x0.f3092d + 1;
        c1124x0.f3092d = i7;
        if (i7 >= 100) {
            throw new C1194p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = i5 + i6;
        interfaceC1072F1.mo2298c(obj, bArr, i6, i8, c1124x0);
        c1124x0.f3092d--;
        c1124x0.f3091c = obj;
        return i8;
    }

    /* JADX INFO: renamed from: T */
    public static long m2474T(byte[] bArr, int i3) {
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48) | ((((long) bArr[i3 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: b */
    public static int m2475b(int i3) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i3) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: c */
    public static int m2476c(byte[] bArr, int i3, C1124X0 c1124x0) throws C1194p1 {
        int iM2468N = m2468N(bArr, i3, c1124x0);
        int i4 = c1124x0.f3089a;
        if (i4 < 0) {
            throw new C1194p1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 > bArr.length - iM2468N) {
            throw new C1194p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            c1124x0.f3091c = C1134a1.f3120h;
            return iM2468N;
        }
        c1124x0.f3091c = C1134a1.m2417k(bArr, iM2468N, i4);
        return iM2468N + i4;
    }

    /* JADX INFO: renamed from: e */
    public static String m2477e(C1134a1 c1134a1) {
        StringBuilder sb = new StringBuilder(c1134a1.mo2412i());
        for (int i3 = 0; i3 < c1134a1.mo2412i(); i3++) {
            byte bMo2410g = c1134a1.mo2410g(i3);
            if (bMo2410g == 34) {
                sb.append("\\\"");
            } else if (bMo2410g == 39) {
                sb.append("\\'");
            } else if (bMo2410g != 92) {
                switch (bMo2410g) {
                    case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo2410g < 32 || bMo2410g > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo2410g >>> 6) & 3) + 48));
                            sb.append((char) (((bMo2410g >>> 3) & 7) + 48));
                            sb.append((char) ((bMo2410g & 7) + 48));
                        } else {
                            sb.append((char) bMo2410g);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static String m2478f(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            length = objArr.length;
            if (i4 >= length) {
                break;
            }
            Object obj = objArr[i4];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    string = "<" + str2 + " threw " + e.getClass().getName() + ">";
                }
            }
            objArr[i4] = string;
            i4++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i5 = 0;
        while (true) {
            length2 = objArr.length;
            if (i3 >= length2 || (iIndexOf = str.indexOf("%s", i5)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i5, iIndexOf);
            sb.append(objArr[i3]);
            i5 = iIndexOf + 2;
            i3++;
        }
        sb.append((CharSequence) str, i5, str.length());
        if (i3 < length2) {
            sb.append(" [");
            sb.append(objArr[i3]);
            for (int i6 = i3 + 1; i6 < objArr.length; i6++) {
                sb.append(", ");
                sb.append(objArr[i6]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public static void m2479g(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws C1194p1 {
        if (!m2464F(b4)) {
            if ((((b4 + 112) + (b3 << 28)) >> 30) == 0 && !m2464F(b5) && !m2464F(b6)) {
                int i4 = ((b3 & 7) << 18) | ((b4 & 63) << 12) | ((b5 & 63) << 6) | (b6 & 63);
                cArr[i3] = (char) ((i4 >>> 10) + 55232);
                cArr[i3 + 1] = (char) ((i4 & 1023) + 56320);
                return;
            }
        }
        throw new C1194p1("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: h */
    public static void m2480h(int i3, int i4) {
        String strM2478f;
        if (i3 < 0 || i3 >= i4) {
            if (i3 < 0) {
                strM2478f = m2478f("%s (%s) must not be negative", "index", Integer.valueOf(i3));
            } else {
                if (i4 < 0) {
                    throw new IllegalArgumentException(AbstractC0010h.m15j("negative size: ", i4));
                }
                strM2478f = m2478f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strM2478f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m2481j(String str, int i3) {
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i3);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2482k(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = C1094N.f3052f;
            }
        } else {
            if (!(collection instanceof InterfaceC1141c0)) {
                return false;
            }
            objComparator = ((AbstractC1082J) ((InterfaceC1141c0) collection)).f3028h;
        }
        return comparator.equals(objComparator);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ boolean m2483l(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC1193p0 abstractC1193p0, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC1193p0, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC1193p0) != obj && atomicReferenceFieldUpdater.get(abstractC1193p0) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m2484m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C1211t2 c1211t2, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c1211t2, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(c1211t2) != obj && atomicReferenceFieldUpdater.get(c1211t2) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static int m2485n(int i3) {
        if (i3 == 90) {
            return 91;
        }
        if (i3 == 91) {
            return 92;
        }
        if (i3 == 93) {
            return 94;
        }
        if (i3 == 94) {
            return 95;
        }
        switch (i3) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return 7;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return 8;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
                return 16;
            case 16:
                return 17;
            case 17:
                return 18;
            case 18:
                return 19;
            case 19:
                return 20;
            case 20:
                return 21;
            case 21:
                return 22;
            case 22:
                return 23;
            case 23:
                return 24;
            case 24:
                return 25;
            case 25:
                return 26;
            case 26:
                return 27;
            case 27:
                return 28;
            case 28:
                return 29;
            case 29:
                return 30;
            case 30:
                return 31;
            case 31:
                return 32;
            case 32:
                return 33;
            case 33:
                return 34;
            case 34:
                return 35;
            case 35:
                return 36;
            case 36:
                return 37;
            case 37:
                return 38;
            case 38:
                return 39;
            case 39:
                return 40;
            case 40:
                return 41;
            case 41:
                return 42;
            case 42:
                return 43;
            case 43:
                return 44;
            case 44:
                return 45;
            case 45:
                return 46;
            case 46:
                return 47;
            case 47:
                return 48;
            case 48:
                return 49;
            case 49:
                return 50;
            case 50:
                return 51;
            case 51:
                return 52;
            case 52:
                return 53;
            case 53:
                return 54;
            case 54:
                return 55;
            case 55:
                return 56;
            case 56:
                return 57;
            case 57:
                return 58;
            case 58:
                return 59;
            case 59:
                return 60;
            case 60:
                return 61;
            case 61:
                return 62;
            case 62:
                return 63;
            case 63:
                return 64;
            case 64:
                return 65;
            case 65:
                return 66;
            case 66:
                return 67;
            case 67:
                return 68;
            case 68:
                return 69;
            case 69:
                return 70;
            case 70:
                return 71;
            case 71:
                return 72;
            case 72:
                return 73;
            case 73:
                return 74;
            case 74:
                return 75;
            case 75:
                return 76;
            case 76:
                return 77;
            case 77:
                return 78;
            case 78:
                return 79;
            case 79:
                return 80;
            default:
                switch (i3) {
                    case 96:
                        return 97;
                    case 97:
                        return 98;
                    case 98:
                        return 99;
                    case 99:
                        return 100;
                    case 100:
                        return 101;
                    case 101:
                        return 102;
                    case 102:
                        return 103;
                    case 103:
                        return 104;
                    case 104:
                        return 105;
                    case 105:
                        return 106;
                    case 106:
                        return 107;
                    case 107:
                        return 108;
                    case 108:
                        return 109;
                    case 109:
                        return 110;
                    case 110:
                        return 111;
                    case 111:
                        return 112;
                    case 112:
                        return 113;
                    case 113:
                        return 114;
                    case 114:
                        return 115;
                    case 115:
                        return 116;
                    case 116:
                        return 117;
                    case 117:
                        return 118;
                    case 118:
                        return 119;
                    case 119:
                        return 120;
                    case 120:
                        return 121;
                    case 121:
                        return 122;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m2486o(int i3) {
        return (i3 >>> 1) ^ (-(i3 & 1));
    }

    /* JADX INFO: renamed from: p */
    public static int m2487p(byte[] bArr, int i3) {
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16);
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC1142c1 m2488r() {
        String str;
        ClassLoader classLoader = AbstractC1154f1.class.getClassLoader();
        if (AbstractC1142c1.class.equals(AbstractC1142c1.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!AbstractC1142c1.class.getPackage().equals(AbstractC1154f1.class.getPackage())) {
                throw new IllegalArgumentException(AbstractC1142c1.class.getName());
            }
            str = AbstractC1142c1.class.getPackage().getName() + ".BlazeGenerated" + AbstractC1142c1.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    AbstractC0010h.m20o(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                } catch (InvocationTargetException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (InstantiationException e4) {
                throw new IllegalStateException(e4);
            } catch (NoSuchMethodException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new AbstractC1154f1[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(C1138b1.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(AbstractC1142c1.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (AbstractC1142c1) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (AbstractC1142c1) AbstractC1142c1.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e7) {
                    throw new IllegalStateException(e7);
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException(e8);
                } catch (InvocationTargetException e9) {
                    throw new IllegalStateException(e9);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m2489s(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.gms.internal.play_billing.C1194p1 {
        /*
            boolean r0 = m2464F(r3)
            if (r0 != 0) goto L2c
            r0 = -96
            r1 = -32
            if (r2 != r1) goto Lf
            if (r3 < r0) goto L2c
            r2 = r1
        Lf:
            r1 = -19
            if (r2 != r1) goto L16
            if (r3 >= r0) goto L2c
            r2 = r1
        L16:
            boolean r0 = m2464F(r4)
            if (r0 != 0) goto L2c
            r2 = r2 & 15
            r3 = r3 & 63
            r4 = r4 & 63
            int r2 = r2 << 12
            int r3 = r3 << 6
            r2 = r2 | r3
            r2 = r2 | r4
            char r2 = (char) r2
            r5[r6] = r2
            return
        L2c:
            com.google.android.gms.internal.play_billing.p1 r2 = new com.google.android.gms.internal.play_billing.p1
            java.lang.String r3 = "Protocol message had invalid UTF-8."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1154f1.m2489s(byte, byte, byte, char[], int):void");
    }

    /* JADX INFO: renamed from: t */
    public static void m2490t(int i3, int i4) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(m2466J(i3, "index", i4));
        }
    }

    /* JADX INFO: renamed from: v */
    public static int m2491v(InterfaceC1072F1 interfaceC1072F1, byte[] bArr, int i3, int i4, int i5, C1124X0 c1124x0) throws C1194p1 {
        AbstractC1166i1 abstractC1166i1Mo2304i = interfaceC1072F1.mo2304i();
        int iM2472R = m2472R(abstractC1166i1Mo2304i, interfaceC1072F1, bArr, i3, i4, i5, c1124x0);
        interfaceC1072F1.mo2297b(abstractC1166i1Mo2304i);
        c1124x0.f3091c = abstractC1166i1Mo2304i;
        return iM2472R;
    }

    /* JADX INFO: renamed from: w */
    public static long m2492w(long j3) {
        return (j3 >>> 1) ^ (-(1 & j3));
    }

    /* JADX INFO: renamed from: x */
    public static void m2493x(byte b3, byte b4, char[] cArr, int i3) throws C1194p1 {
        if (b3 < -62 || m2464F(b4)) {
            throw new C1194p1("Protocol message had invalid UTF-8.");
        }
        cArr[i3] = (char) (((b3 & 31) << 6) | (b4 & 63));
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo2494A(C1189o0 c1189o0, Thread thread);

    /* JADX INFO: renamed from: C */
    public abstract boolean mo2495C(C1211t2 c1211t2, Object obj, Object obj2);

    /* JADX INFO: renamed from: G */
    public abstract boolean mo2496G(AbstractC1193p0 abstractC1193p0, C1161h0 c1161h0, C1161h0 c1161h02);

    /* JADX INFO: renamed from: H */
    public abstract boolean mo2497H(C1211t2 c1211t2, C1207s2 c1207s2, C1207s2 c1207s22);

    /* JADX INFO: renamed from: K */
    public abstract boolean mo2498K(AbstractC1193p0 abstractC1193p0, Object obj, Object obj2);

    /* JADX INFO: renamed from: M */
    public abstract boolean mo2499M(AbstractC1193p0 abstractC1193p0, C1189o0 c1189o0, C1189o0 c1189o02);

    /* JADX INFO: renamed from: d */
    public abstract C1161h0 mo2500d(AbstractC1193p0 abstractC1193p0);

    /* JADX INFO: renamed from: i */
    public abstract void mo2501i(C1207s2 c1207s2, C1207s2 c1207s22);

    /* JADX INFO: renamed from: q */
    public abstract C1189o0 mo2502q(AbstractC1193p0 abstractC1193p0);

    public String toString() {
        switch (this.f3146f) {
            case 4:
                return ((ScheduledFutureC1068E0) this).f3009g.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo2503u(C1207s2 c1207s2, Thread thread);

    /* JADX INFO: renamed from: y */
    public abstract void mo2504y(C1189o0 c1189o0, C1189o0 c1189o02);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo2505z(C1211t2 c1211t2, C1078H1 c1078h1, C1078H1 c1078h12);
}
