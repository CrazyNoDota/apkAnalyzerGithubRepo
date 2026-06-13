package A2;

import b1.AbstractC0183a;
import com.google.android.gms.internal.play_billing.C0200b1;
import com.google.android.gms.internal.play_billing.E1;
import com.google.android.gms.internal.play_billing.InterfaceC0233m1;
import com.google.crypto.tink.shaded.protobuf.C0283l;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static int a(String str) throws NoSuchFieldException {
        String str2;
        for (int i3 : M.j.c(2)) {
            if (i3 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i3 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i3;
            }
        }
        throw new NoSuchFieldException(l("No such Brightness: ", str));
    }

    public static int b(String str) throws NoSuchFieldException {
        for (int i3 : M.j.c(5)) {
            String str2 = null;
            if (i3 != 1) {
                if (i3 == 2) {
                    str2 = "HapticFeedbackType.lightImpact";
                } else if (i3 == 3) {
                    str2 = "HapticFeedbackType.mediumImpact";
                } else if (i3 == 4) {
                    str2 = "HapticFeedbackType.heavyImpact";
                } else {
                    if (i3 != 5) {
                        throw null;
                    }
                    str2 = "HapticFeedbackType.selectionClick";
                }
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i3;
            }
        }
        throw new NoSuchFieldException(l("No such HapticFeedbackType: ", str));
    }

    public static int c(String str) throws NoSuchFieldException {
        String str2;
        for (int i3 : M.j.c(3)) {
            if (i3 == 1) {
                str2 = "SystemSoundType.click";
            } else if (i3 == 2) {
                str2 = "SystemSoundType.tick";
            } else {
                if (i3 != 3) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i3;
            }
        }
        throw new NoSuchFieldException(l("No such SoundType: ", str));
    }

    public static final boolean d(int i3) {
        return !AbstractC0183a.f2764b.get();
    }

    public static final boolean e(int i3) {
        Boolean bool;
        if (AbstractC0183a.f2764b.get()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                AbstractC0183a.f2763a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int f(int i3) {
        switch (i3) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return 32;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return 64;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            case 30:
                return 536870912;
            case 31:
                return 1073741824;
            default:
                throw null;
        }
    }

    public static int g(int i3, int i4, int i5) {
        return C0200b1.m0(i3) + i4 + i5;
    }

    public static int h(int i3, int i4, int i5, int i6) {
        return C0283l.h0(i3) + i4 + i5 + i6;
    }

    public static String i(int i3, String str, String str2) {
        return str + i3 + str2;
    }

    public static String j(String str, int i3) {
        return str + i3;
    }

    public static String k(String str, int i3, String str2, int i4) {
        return str + i3 + str2 + i4;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static /* synthetic */ void m(InterfaceC0233m1 interfaceC0233m1) {
        if (interfaceC0233m1 != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void n(E1 e12) {
        if (e12 != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void o(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void p(String str, int i3) {
        if (i3 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = i.class.getName();
            int i4 = 0;
            while (!stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            while (stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            StackTraceElement stackTraceElement = stackTrace[i4];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            i.f(nullPointerException, i.class.getName());
            throw nullPointerException;
        }
    }
}
