package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1288o0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f3379a;

    /* JADX INFO: renamed from: b */
    public static final Class f3380b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1286n0 f3381c;

    /* JADX INFO: renamed from: d */
    public static final boolean f3382d;

    /* JADX INFO: renamed from: e */
    public static final boolean f3383e;

    /* JADX INFO: renamed from: f */
    public static final long f3384f;

    /* JADX INFO: renamed from: g */
    public static final boolean f3385g;

    static {
        Unsafe unsafeM2897m = m2897m();
        f3379a = unsafeM2897m;
        f3380b = AbstractC1263c.f3328a;
        boolean zM2890f = m2890f(Long.TYPE);
        boolean zM2890f2 = m2890f(Integer.TYPE);
        AbstractC1286n0 c1284m0 = null;
        if (unsafeM2897m != null) {
            if (!AbstractC1263c.m2747a()) {
                c1284m0 = new C1284m0(unsafeM2897m);
            } else if (zM2890f) {
                c1284m0 = new C1282l0(unsafeM2897m, 1);
            } else if (zM2890f2) {
                c1284m0 = new C1282l0(unsafeM2897m, 0);
            }
        }
        f3381c = c1284m0;
        f3382d = c1284m0 == null ? false : c1284m0.mo2872s();
        f3383e = c1284m0 == null ? false : c1284m0.mo2874r();
        f3384f = m2887c(byte[].class);
        m2887c(boolean[].class);
        m2888d(boolean[].class);
        m2887c(int[].class);
        m2888d(int[].class);
        m2887c(long[].class);
        m2888d(long[].class);
        m2887c(float[].class);
        m2888d(float[].class);
        m2887c(double[].class);
        m2888d(double[].class);
        m2887c(Object[].class);
        m2888d(Object[].class);
        Field fieldM2889e = m2889e();
        if (fieldM2889e != null && c1284m0 != null) {
            c1284m0.m2880j(fieldM2889e);
        }
        f3385g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m2885a(Throwable th) {
        Logger.getLogger(AbstractC1288o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static Object m2886b(Class cls) {
        try {
            return f3379a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m2887c(Class cls) {
        if (f3383e) {
            return f3381c.m2875a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static void m2888d(Class cls) {
        if (f3383e) {
            f3381c.m2876b(cls);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Field m2889e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1263c.m2747a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2890f(Class cls) {
        if (!AbstractC1263c.m2747a()) {
            return false;
        }
        try {
            Class cls2 = f3380b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static byte m2891g(byte[] bArr, long j3) {
        return f3381c.mo2865d(f3384f + j3, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static byte m2892h(long j3, Object obj) {
        return (byte) ((f3381c.m2877g((-4) & j3, obj) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: i */
    public static byte m2893i(long j3, Object obj) {
        return (byte) ((f3381c.m2877g((-4) & j3, obj) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: j */
    public static int m2894j(AbstractC1299w abstractC1299w, long j3) {
        return f3381c.m2877g(j3, abstractC1299w);
    }

    /* JADX INFO: renamed from: k */
    public static long m2895k(AbstractC1299w abstractC1299w, long j3) {
        return f3381c.m2878h(j3, abstractC1299w);
    }

    /* JADX INFO: renamed from: l */
    public static Object m2896l(AbstractC1299w abstractC1299w, long j3) {
        return f3381c.m2879i(j3, abstractC1299w);
    }

    /* JADX INFO: renamed from: m */
    public static Unsafe m2897m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1280k0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m2898n(Object obj, long j3, boolean z3) {
        f3381c.mo2868k(obj, j3, z3);
    }

    /* JADX INFO: renamed from: o */
    public static void m2899o(byte[] bArr, long j3, byte b3) {
        f3381c.mo2869l(bArr, f3384f + j3, b3);
    }

    /* JADX INFO: renamed from: p */
    public static void m2900p(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iM2877g = f3381c.m2877g(j4, obj);
        int i3 = ((~((int) j3)) & 3) << 3;
        m2904t(((255 & b3) << i3) | (iM2877g & (~(255 << i3))), j4, obj);
    }

    /* JADX INFO: renamed from: q */
    public static void m2901q(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        m2904t(((255 & b3) << i3) | (f3381c.m2877g(j4, obj) & (~(255 << i3))), j4, obj);
    }

    /* JADX INFO: renamed from: r */
    public static void m2902r(Object obj, long j3, double d3) {
        f3381c.mo2870m(obj, j3, d3);
    }

    /* JADX INFO: renamed from: s */
    public static void m2903s(Object obj, long j3, float f2) {
        f3381c.mo2871n(obj, j3, f2);
    }

    /* JADX INFO: renamed from: t */
    public static void m2904t(int i3, long j3, Object obj) {
        f3381c.m2881o(i3, j3, obj);
    }

    /* JADX INFO: renamed from: u */
    public static void m2905u(Object obj, long j3, long j4) {
        f3381c.m2882p(obj, j3, j4);
    }

    /* JADX INFO: renamed from: v */
    public static void m2906v(long j3, Object obj, Object obj2) {
        f3381c.m2883q(j3, obj, obj2);
    }
}
