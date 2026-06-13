package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0935i0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f2609a;

    /* JADX INFO: renamed from: b */
    public static final Class f2610b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC0933h0 f2611c;

    /* JADX INFO: renamed from: d */
    public static final boolean f2612d;

    /* JADX INFO: renamed from: e */
    public static final boolean f2613e;

    /* JADX INFO: renamed from: f */
    public static final long f2614f;

    /* JADX INFO: renamed from: g */
    public static final boolean f2615g;

    static {
        Unsafe unsafeM1992i = m1992i();
        f2609a = unsafeM1992i;
        f2610b = AbstractC0922c.f2573a;
        boolean zM1991h = m1991h(Long.TYPE);
        boolean zM1991h2 = m1991h(Integer.TYPE);
        AbstractC0933h0 c0931g0 = null;
        if (unsafeM1992i != null) {
            if (!AbstractC0922c.m1932a()) {
                c0931g0 = new C0931g0(unsafeM1992i);
            } else if (zM1991h) {
                c0931g0 = new C0929f0(unsafeM1992i, 1);
            } else if (zM1991h2) {
                c0931g0 = new C0929f0(unsafeM1992i, 0);
            }
        }
        f2611c = c0931g0;
        f2612d = c0931g0 == null ? false : c0931g0.mo1952r();
        f2613e = c0931g0 == null ? false : c0931g0.mo1955q();
        f2614f = m1988e(byte[].class);
        m1988e(boolean[].class);
        m1989f(boolean[].class);
        m1988e(int[].class);
        m1989f(int[].class);
        m1988e(long[].class);
        m1989f(long[].class);
        m1988e(float[].class);
        m1989f(float[].class);
        m1988e(double[].class);
        m1989f(double[].class);
        m1988e(Object[].class);
        m1989f(Object[].class);
        Field fieldM1990g = m1990g();
        if (fieldM1990g != null && c0931g0 != null) {
            c0931g0.m1968i(fieldM1990g);
        }
        f2615g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m1984a(Throwable th) {
        Logger.getLogger(AbstractC0935i0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1985b(long j3, Object obj) {
        return ((byte) ((f2611c.m1965f((-4) & j3, obj) >>> ((int) (((~j3) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1986c(long j3, Object obj) {
        return ((byte) ((f2611c.m1965f((-4) & j3, obj) >>> ((int) ((j3 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Object m1987d(Class cls) {
        try {
            return f2609a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m1988e(Class cls) {
        if (f2613e) {
            return f2611c.m1963a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m1989f(Class cls) {
        if (f2613e) {
            f2611c.m1964b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m1990g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0922c.m1932a()) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m1991h(Class cls) {
        if (!AbstractC0922c.m1932a()) {
            return false;
        }
        try {
            Class cls2 = f2610b;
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

    /* JADX INFO: renamed from: i */
    public static Unsafe m1992i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C0927e0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m1993j(byte[] bArr, long j3, byte b3) {
        f2611c.mo1949k(bArr, f2614f + j3, b3);
    }

    /* JADX INFO: renamed from: k */
    public static void m1994k(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iM1965f = f2611c.m1965f(j4, obj);
        int i3 = ((~((int) j3)) & 3) << 3;
        m1996m(((255 & b3) << i3) | (iM1965f & (~(255 << i3))), j4, obj);
    }

    /* JADX INFO: renamed from: l */
    public static void m1995l(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        m1996m(((255 & b3) << i3) | (f2611c.m1965f(j4, obj) & (~(255 << i3))), j4, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m1996m(int i3, long j3, Object obj) {
        f2611c.m1969n(i3, j3, obj);
    }

    /* JADX INFO: renamed from: n */
    public static void m1997n(Object obj, long j3, long j4) {
        f2611c.m1970o(obj, j3, j4);
    }

    /* JADX INFO: renamed from: o */
    public static void m1998o(long j3, Object obj, Object obj2) {
        f2611c.m1971p(j3, obj, obj2);
    }
}
