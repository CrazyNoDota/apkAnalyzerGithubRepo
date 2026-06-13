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

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0212f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3005f;

    public /* synthetic */ AbstractC0212f1(int i3) {
        this.f3005f = i3;
    }

    public static /* bridge */ /* synthetic */ boolean B(byte b3) {
        return b3 >= 0;
    }

    public static int D(F1 f12, int i3, byte[] bArr, int i4, int i5, InterfaceC0233m1 interfaceC0233m1, X0 x02) throws C0242p1 {
        AbstractC0221i1 abstractC0221i1I = f12.i();
        int iS = S(abstractC0221i1I, f12, bArr, i4, i5, x02);
        f12.b(abstractC0221i1I);
        x02.f2950c = abstractC0221i1I;
        interfaceC0233m1.add(abstractC0221i1I);
        while (iS < i5) {
            int iN = N(bArr, iS, x02);
            if (i3 != x02.f2948a) {
                break;
            }
            AbstractC0221i1 abstractC0221i1I2 = f12.i();
            int iS2 = S(abstractC0221i1I2, f12, bArr, iN, i5, x02);
            f12.b(abstractC0221i1I2);
            x02.f2950c = abstractC0221i1I2;
            interfaceC0233m1.add(abstractC0221i1I2);
            iS = iS2;
        }
        return iS;
    }

    public static void E(int i3, int i4, int i5) {
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            throw new IndexOutOfBoundsException((i3 < 0 || i3 > i5) ? J(i3, "start index", i5) : (i4 < 0 || i4 > i5) ? J(i4, "end index", i5) : f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3)));
        }
    }

    public static boolean F(byte b3) {
        return b3 > -65;
    }

    public static int I(byte[] bArr, int i3, InterfaceC0233m1 interfaceC0233m1, X0 x02) throws C0242p1 {
        C0224j1 c0224j1 = (C0224j1) interfaceC0233m1;
        int iN = N(bArr, i3, x02);
        int i4 = x02.f2948a + iN;
        while (iN < i4) {
            iN = N(bArr, iN, x02);
            c0224j1.k(x02.f2948a);
        }
        if (iN == i4) {
            return iN;
        }
        throw new C0242p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static String J(int i3, String str, int i4) {
        if (i3 < 0) {
            return f("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException(A2.h.j("negative size: ", i4));
    }

    public static int L(int i3, byte[] bArr, int i4, int i5, J1 j12, X0 x02) throws C0242p1 {
        if ((i3 >>> 3) == 0) {
            throw new C0242p1("Protocol message contained an invalid tag (zero).");
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iQ = Q(bArr, i4, x02);
            j12.c(i3, Long.valueOf(x02.f2949b));
            return iQ;
        }
        if (i6 == 1) {
            j12.c(i3, Long.valueOf(T(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iN = N(bArr, i4, x02);
            int i7 = x02.f2948a;
            if (i7 < 0) {
                throw new C0242p1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i7 > bArr.length - iN) {
                throw new C0242p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i7 == 0) {
                j12.c(i3, C0197a1.f2979h);
            } else {
                j12.c(i3, C0197a1.k(bArr, iN, i7));
            }
            return iN + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw new C0242p1("Protocol message contained an invalid tag (zero).");
            }
            j12.c(i3, Integer.valueOf(p(bArr, i4)));
            return i4 + 4;
        }
        int i8 = (i3 & (-8)) | 4;
        J1 j1B = J1.b();
        int i9 = x02.f2951d + 1;
        x02.f2951d = i9;
        if (i9 >= 100) {
            throw new C0242p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i10 = 0;
        while (true) {
            if (i4 >= i5) {
                break;
            }
            int iN2 = N(bArr, i4, x02);
            i10 = x02.f2948a;
            if (i10 == i8) {
                i4 = iN2;
                break;
            }
            i4 = L(i10, bArr, iN2, i5, j1B, x02);
        }
        x02.f2951d--;
        if (i4 > i5 || i10 != i8) {
            throw new C0242p1("Failed to parse the message.");
        }
        j12.c(i3, j1B);
        return i4;
    }

    public static int N(byte[] bArr, int i3, X0 x02) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return O(b3, bArr, i4, x02);
        }
        x02.f2948a = b3;
        return i4;
    }

    public static int O(int i3, byte[] bArr, int i4, X0 x02) {
        byte b3 = bArr[i4];
        int i5 = i4 + 1;
        int i6 = i3 & 127;
        if (b3 >= 0) {
            x02.f2948a = i6 | (b3 << 7);
            return i5;
        }
        int i7 = i6 | ((b3 & 127) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            x02.f2948a = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            x02.f2948a = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            x02.f2948a = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & 127) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                x02.f2948a = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    public static int P(int i3, byte[] bArr, int i4, int i5, InterfaceC0233m1 interfaceC0233m1, X0 x02) {
        C0224j1 c0224j1 = (C0224j1) interfaceC0233m1;
        int iN = N(bArr, i4, x02);
        c0224j1.k(x02.f2948a);
        while (iN < i5) {
            int iN2 = N(bArr, iN, x02);
            if (i3 != x02.f2948a) {
                break;
            }
            iN = N(bArr, iN2, x02);
            c0224j1.k(x02.f2948a);
        }
        return iN;
    }

    public static int Q(byte[] bArr, int i3, X0 x02) {
        long j3 = bArr[i3];
        int i4 = i3 + 1;
        if (j3 >= 0) {
            x02.f2949b = j3;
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
        x02.f2949b = j4;
        return i5;
    }

    public static int R(Object obj, F1 f12, byte[] bArr, int i3, int i4, int i5, X0 x02) throws C0242p1 {
        C0268y1 c0268y1 = (C0268y1) f12;
        int i6 = x02.f2951d + 1;
        x02.f2951d = i6;
        if (i6 >= 100) {
            throw new C0242p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iT = c0268y1.t(obj, bArr, i3, i4, i5, x02);
        x02.f2951d--;
        x02.f2950c = obj;
        return iT;
    }

    public static int S(Object obj, F1 f12, byte[] bArr, int i3, int i4, X0 x02) throws C0242p1 {
        int iO = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iO = O(i5, bArr, iO, x02);
            i5 = x02.f2948a;
        }
        int i6 = iO;
        if (i5 < 0 || i5 > i4 - i6) {
            throw new C0242p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i7 = x02.f2951d + 1;
        x02.f2951d = i7;
        if (i7 >= 100) {
            throw new C0242p1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = i5 + i6;
        f12.c(obj, bArr, i6, i8, x02);
        x02.f2951d--;
        x02.f2950c = obj;
        return i8;
    }

    public static long T(byte[] bArr, int i3) {
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48) | ((((long) bArr[i3 + 7]) & 255) << 56);
    }

    public static int b(int i3) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i3) * (-862048943)), 15)) * 461845907);
    }

    public static int c(byte[] bArr, int i3, X0 x02) throws C0242p1 {
        int iN = N(bArr, i3, x02);
        int i4 = x02.f2948a;
        if (i4 < 0) {
            throw new C0242p1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 > bArr.length - iN) {
            throw new C0242p1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            x02.f2950c = C0197a1.f2979h;
            return iN;
        }
        x02.f2950c = C0197a1.k(bArr, iN, i4);
        return iN + i4;
    }

    public static String e(C0197a1 c0197a1) {
        StringBuilder sb = new StringBuilder(c0197a1.i());
        for (int i3 = 0; i3 < c0197a1.i(); i3++) {
            byte bG = c0197a1.g(i3);
            if (bG == 34) {
                sb.append("\\\"");
            } else if (bG == 39) {
                sb.append("\\'");
            } else if (bG != 92) {
                switch (bG) {
                    case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case M.k.BYTES_FIELD_NUMBER /* 8 */:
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
                        if (bG < 32 || bG > 126) {
                            sb.append('\\');
                            sb.append((char) (((bG >>> 6) & 3) + 48));
                            sb.append((char) (((bG >>> 3) & 7) + 48));
                            sb.append((char) ((bG & 7) + 48));
                        } else {
                            sb.append((char) bG);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String f(String str, Object... objArr) {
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

    public static void g(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws C0242p1 {
        if (!F(b4)) {
            if ((((b4 + 112) + (b3 << 28)) >> 30) == 0 && !F(b5) && !F(b6)) {
                int i4 = ((b3 & 7) << 18) | ((b4 & 63) << 12) | ((b5 & 63) << 6) | (b6 & 63);
                cArr[i3] = (char) ((i4 >>> 10) + 55232);
                cArr[i3 + 1] = (char) ((i4 & 1023) + 56320);
                return;
            }
        }
        throw new C0242p1("Protocol message had invalid UTF-8.");
    }

    public static void h(int i3, int i4) {
        String strF;
        if (i3 < 0 || i3 >= i4) {
            if (i3 < 0) {
                strF = f("%s (%s) must not be negative", "index", Integer.valueOf(i3));
            } else {
                if (i4 < 0) {
                    throw new IllegalArgumentException(A2.h.j("negative size: ", i4));
                }
                strF = f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void j(String str, int i3) {
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i3);
    }

    public static boolean k(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = N.f2913f;
            }
        } else {
            if (!(collection instanceof InterfaceC0202c0)) {
                return false;
            }
            objComparator = ((J) ((InterfaceC0202c0) collection)).f2890h;
        }
        return comparator.equals(objComparator);
    }

    public static /* synthetic */ boolean l(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC0241p0 abstractC0241p0, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC0241p0, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC0241p0) != obj && atomicReferenceFieldUpdater.get(abstractC0241p0) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, t2 t2Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(t2Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(t2Var) != obj && atomicReferenceFieldUpdater.get(t2Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static int n(int i3) {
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
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return 7;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return 8;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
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

    public static int o(int i3) {
        return (i3 >>> 1) ^ (-(i3 & 1));
    }

    public static int p(byte[] bArr, int i3) {
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16);
    }

    public static AbstractC0203c1 r() {
        String str;
        ClassLoader classLoader = AbstractC0212f1.class.getClassLoader();
        if (AbstractC0203c1.class.equals(AbstractC0203c1.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!AbstractC0203c1.class.getPackage().equals(AbstractC0212f1.class.getPackage())) {
                throw new IllegalArgumentException(AbstractC0203c1.class.getName());
            }
            str = AbstractC0203c1.class.getPackage().getName() + ".BlazeGenerated" + AbstractC0203c1.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    A2.h.o(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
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
                Iterator it = Arrays.asList(new AbstractC0212f1[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(C0200b1.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(AbstractC0203c1.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (AbstractC0203c1) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (AbstractC0203c1) AbstractC0203c1.class.getMethod("combine", Collection.class).invoke(null, arrayList);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void s(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.gms.internal.play_billing.C0242p1 {
        /*
            boolean r0 = F(r3)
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
            boolean r0 = F(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC0212f1.s(byte, byte, byte, char[], int):void");
    }

    public static void t(int i3, int i4) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(J(i3, "index", i4));
        }
    }

    public static int v(F1 f12, byte[] bArr, int i3, int i4, int i5, X0 x02) throws C0242p1 {
        AbstractC0221i1 abstractC0221i1I = f12.i();
        int iR = R(abstractC0221i1I, f12, bArr, i3, i4, i5, x02);
        f12.b(abstractC0221i1I);
        x02.f2950c = abstractC0221i1I;
        return iR;
    }

    public static long w(long j3) {
        return (j3 >>> 1) ^ (-(1 & j3));
    }

    public static void x(byte b3, byte b4, char[] cArr, int i3) throws C0242p1 {
        if (b3 < -62 || F(b4)) {
            throw new C0242p1("Protocol message had invalid UTF-8.");
        }
        cArr[i3] = (char) (((b3 & 31) << 6) | (b4 & 63));
    }

    public abstract void A(C0238o0 c0238o0, Thread thread);

    public abstract boolean C(t2 t2Var, Object obj, Object obj2);

    public abstract boolean G(AbstractC0241p0 abstractC0241p0, C0217h0 c0217h0, C0217h0 c0217h02);

    public abstract boolean H(t2 t2Var, s2 s2Var, s2 s2Var2);

    public abstract boolean K(AbstractC0241p0 abstractC0241p0, Object obj, Object obj2);

    public abstract boolean M(AbstractC0241p0 abstractC0241p0, C0238o0 c0238o0, C0238o0 c0238o02);

    public abstract C0217h0 d(AbstractC0241p0 abstractC0241p0);

    public abstract void i(s2 s2Var, s2 s2Var2);

    public abstract C0238o0 q(AbstractC0241p0 abstractC0241p0);

    public String toString() {
        switch (this.f3005f) {
            case 4:
                return ((E0) this).f2871g.toString();
            default:
                return super.toString();
        }
    }

    public abstract void u(s2 s2Var, Thread thread);

    public abstract void y(C0238o0 c0238o0, C0238o0 c0238o02);

    public abstract boolean z(t2 t2Var, H1 h12, H1 h13);
}
