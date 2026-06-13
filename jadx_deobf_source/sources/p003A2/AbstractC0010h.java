package p003A2;

import com.google.android.gms.internal.play_billing.C1069E1;
import com.google.android.gms.internal.play_billing.C1138b1;
import com.google.android.gms.internal.play_billing.InterfaceC1182m1;
import com.google.crypto.tink.shaded.protobuf.C1281l;
import p045M.AbstractC0509j;
import p045M.C0510k;
import p097b1.AbstractC1023a;

/* JADX INFO: renamed from: A2.h */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0010h {
    /* JADX INFO: renamed from: a */
    public static int m6a(String str) throws NoSuchFieldException {
        String str2;
        for (int i3 : AbstractC0509j.m990c(2)) {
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
        throw new NoSuchFieldException(m17l("No such Brightness: ", str));
    }

    /* JADX INFO: renamed from: b */
    public static int m7b(String str) throws NoSuchFieldException {
        for (int i3 : AbstractC0509j.m990c(5)) {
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
        throw new NoSuchFieldException(m17l("No such HapticFeedbackType: ", str));
    }

    /* JADX INFO: renamed from: c */
    public static int m8c(String str) throws NoSuchFieldException {
        String str2;
        for (int i3 : AbstractC0509j.m990c(3)) {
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
        throw new NoSuchFieldException(m17l("No such SoundType: ", str));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m9d(int i3) {
        return !AbstractC1023a.f2899b.get();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m10e(int i3) {
        Boolean bool;
        if (AbstractC1023a.f2899b.get()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                AbstractC1023a.f2898a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m11f(int i3) {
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
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return 32;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return 64;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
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

    /* JADX INFO: renamed from: g */
    public static int m12g(int i3, int i4, int i5) {
        return C1138b1.m2435m0(i3) + i4 + i5;
    }

    /* JADX INFO: renamed from: h */
    public static int m13h(int i3, int i4, int i5, int i6) {
        return C1281l.m2850h0(i3) + i4 + i5 + i6;
    }

    /* JADX INFO: renamed from: i */
    public static String m14i(int i3, String str, String str2) {
        return str + i3 + str2;
    }

    /* JADX INFO: renamed from: j */
    public static String m15j(String str, int i3) {
        return str + i3;
    }

    /* JADX INFO: renamed from: k */
    public static String m16k(String str, int i3, String str2, int i4) {
        return str + i3 + str2 + i4;
    }

    /* JADX INFO: renamed from: l */
    public static String m17l(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m18m(InterfaceC1182m1 interfaceC1182m1) {
        if (interfaceC1182m1 != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m19n(C1069E1 c1069e1) {
        if (c1069e1 != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m20o(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m21p(String str, int i3) {
        if (i3 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC0011i.class.getName();
            int i4 = 0;
            while (!stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            while (stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            StackTraceElement stackTraceElement = stackTrace[i4];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            AbstractC0011i.m27f(nullPointerException, AbstractC0011i.class.getName());
            throw nullPointerException;
        }
    }
}
