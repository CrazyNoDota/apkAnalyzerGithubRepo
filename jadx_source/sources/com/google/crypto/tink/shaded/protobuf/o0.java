package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f3233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f3234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f3235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f3236d;
    public static final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f3237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3238g;

    static {
        Unsafe unsafeM = m();
        f3233a = unsafeM;
        f3234b = AbstractC0274c.f3185a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        n0 m0Var = null;
        if (unsafeM != null) {
            if (!AbstractC0274c.a()) {
                m0Var = new m0(unsafeM);
            } else if (zF) {
                m0Var = new l0(unsafeM, 1);
            } else if (zF2) {
                m0Var = new l0(unsafeM, 0);
            }
        }
        f3235c = m0Var;
        f3236d = m0Var == null ? false : m0Var.s();
        e = m0Var == null ? false : m0Var.r();
        f3237f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        if (fieldE != null && m0Var != null) {
            m0Var.j(fieldE);
        }
        f3238g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f3233a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static int c(Class cls) {
        if (e) {
            return f3235c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (e) {
            f3235c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0274c.a()) {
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

    public static boolean f(Class cls) {
        if (!AbstractC0274c.a()) {
            return false;
        }
        try {
            Class cls2 = f3234b;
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

    public static byte g(byte[] bArr, long j3) {
        return f3235c.d(f3237f + j3, bArr);
    }

    public static byte h(long j3, Object obj) {
        return (byte) ((f3235c.g((-4) & j3, obj) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }

    public static byte i(long j3, Object obj) {
        return (byte) ((f3235c.g((-4) & j3, obj) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    public static int j(AbstractC0293w abstractC0293w, long j3) {
        return f3235c.g(j3, abstractC0293w);
    }

    public static long k(AbstractC0293w abstractC0293w, long j3) {
        return f3235c.h(j3, abstractC0293w);
    }

    public static Object l(AbstractC0293w abstractC0293w, long j3) {
        return f3235c.i(j3, abstractC0293w);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new k0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(Object obj, long j3, boolean z3) {
        f3235c.k(obj, j3, z3);
    }

    public static void o(byte[] bArr, long j3, byte b3) {
        f3235c.l(bArr, f3237f + j3, b3);
    }

    public static void p(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iG = f3235c.g(j4, obj);
        int i3 = ((~((int) j3)) & 3) << 3;
        t(((255 & b3) << i3) | (iG & (~(255 << i3))), j4, obj);
    }

    public static void q(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        t(((255 & b3) << i3) | (f3235c.g(j4, obj) & (~(255 << i3))), j4, obj);
    }

    public static void r(Object obj, long j3, double d3) {
        f3235c.m(obj, j3, d3);
    }

    public static void s(Object obj, long j3, float f2) {
        f3235c.n(obj, j3, f2);
    }

    public static void t(int i3, long j3, Object obj) {
        f3235c.o(i3, j3, obj);
    }

    public static void u(Object obj, long j3, long j4) {
        f3235c.p(obj, j3, j4);
    }

    public static void v(long j3, Object obj, Object obj2) {
        f3235c.q(j3, obj, obj2);
    }
}
