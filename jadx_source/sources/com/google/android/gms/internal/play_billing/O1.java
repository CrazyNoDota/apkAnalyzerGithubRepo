package com.google.android.gms.internal.play_billing;

import java.security.AccessController;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class O1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f2915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f2916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N1 f2917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f2918d;
    public static final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f2920g;

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0165 A[PHI: r0
      0x0165: PHI (r0v42 java.lang.reflect.Field) = (r0v35 java.lang.reflect.Field), (r0v37 java.lang.reflect.Field) binds: [B:43:0x0153, B:49:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.O1.<clinit>():void");
    }

    public static void a(Class cls) {
        if (e) {
            f2917c.f2914a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j3, byte b3) {
        N1 n12 = f2917c;
        long j4 = (-4) & j3;
        int i3 = n12.f2914a.getInt(obj, j4);
        int i4 = ((~((int) j3)) & 3) << 3;
        n12.f2914a.putInt(obj, j4, ((255 & b3) << i4) | (i3 & (~(255 << i4))));
    }

    public static void c(Object obj, long j3, byte b3) {
        N1 n12 = f2917c;
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        n12.f2914a.putInt(obj, j4, ((255 & b3) << i3) | (n12.f2914a.getInt(obj, j4) & (~(255 << i3))));
    }

    public static double d(long j3, Object obj) {
        return f2917c.a(j3, obj);
    }

    public static float e(long j3, Object obj) {
        return f2917c.b(j3, obj);
    }

    public static int f(long j3, Object obj) {
        return f2917c.f2914a.getInt(obj, j3);
    }

    public static long g(long j3, Object obj) {
        return f2917c.f2914a.getLong(obj, j3);
    }

    public static Object h(Class cls) {
        try {
            return f2915a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static Object i(long j3, Object obj) {
        return f2917c.f2914a.getObject(obj, j3);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new K1());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j3, boolean z3) {
        f2917c.c(obj, j3, z3);
    }

    public static void l(Object obj, long j3, double d3) {
        f2917c.e(obj, j3, d3);
    }

    public static void m(Object obj, long j3, float f2) {
        f2917c.f(obj, j3, f2);
    }

    public static void n(int i3, long j3, Object obj) {
        f2917c.f2914a.putInt(obj, j3, i3);
    }

    public static void o(Object obj, long j3, long j4) {
        f2917c.f2914a.putLong(obj, j3, j4);
    }

    public static void p(long j3, Object obj, Object obj2) {
        f2917c.f2914a.putObject(obj, j3, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean q(long j3, Object obj) {
        return ((byte) ((f2917c.f2914a.getInt(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean r(long j3, Object obj) {
        return ((byte) ((f2917c.f2914a.getInt(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255)) != 0;
    }

    public static boolean s(Class cls) {
        int i3 = W0.f2944a;
        try {
            Class cls2 = f2916b;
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

    public static boolean t(long j3, Object obj) {
        return f2917c.g(j3, obj);
    }

    public static int u(Class cls) {
        if (e) {
            return f2917c.f2914a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
