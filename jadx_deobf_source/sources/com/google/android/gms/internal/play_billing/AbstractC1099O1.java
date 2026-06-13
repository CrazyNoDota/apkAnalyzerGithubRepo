package com.google.android.gms.internal.play_billing;

import java.security.AccessController;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1099O1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f3054a;

    /* JADX INFO: renamed from: b */
    public static final Class f3055b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1096N1 f3056c;

    /* JADX INFO: renamed from: d */
    public static final boolean f3057d;

    /* JADX INFO: renamed from: e */
    public static final boolean f3058e;

    /* JADX INFO: renamed from: f */
    public static final long f3059f;

    /* JADX INFO: renamed from: g */
    public static final boolean f3060g;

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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1099O1.<clinit>():void");
    }

    /* JADX INFO: renamed from: a */
    public static void m2355a(Class cls) {
        if (f3058e) {
            f3056c.f3053a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2356b(Object obj, long j3, byte b3) {
        AbstractC1096N1 abstractC1096N1 = f3056c;
        long j4 = (-4) & j3;
        int i3 = abstractC1096N1.f3053a.getInt(obj, j4);
        int i4 = ((~((int) j3)) & 3) << 3;
        abstractC1096N1.f3053a.putInt(obj, j4, ((255 & b3) << i4) | (i3 & (~(255 << i4))));
    }

    /* JADX INFO: renamed from: c */
    public static void m2357c(Object obj, long j3, byte b3) {
        AbstractC1096N1 abstractC1096N1 = f3056c;
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        abstractC1096N1.f3053a.putInt(obj, j4, ((255 & b3) << i3) | (abstractC1096N1.f3053a.getInt(obj, j4) & (~(255 << i3))));
    }

    /* JADX INFO: renamed from: d */
    public static double m2358d(long j3, Object obj) {
        return f3056c.mo2345a(j3, obj);
    }

    /* JADX INFO: renamed from: e */
    public static float m2359e(long j3, Object obj) {
        return f3056c.mo2346b(j3, obj);
    }

    /* JADX INFO: renamed from: f */
    public static int m2360f(long j3, Object obj) {
        return f3056c.f3053a.getInt(obj, j3);
    }

    /* JADX INFO: renamed from: g */
    public static long m2361g(long j3, Object obj) {
        return f3056c.f3053a.getLong(obj, j3);
    }

    /* JADX INFO: renamed from: h */
    public static Object m2362h(Class cls) {
        try {
            return f3054a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Object m2363i(long j3, Object obj) {
        return f3056c.f3053a.getObject(obj, j3);
    }

    /* JADX INFO: renamed from: j */
    public static Unsafe m2364j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1087K1());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m2365k(Object obj, long j3, boolean z3) {
        f3056c.mo2347c(obj, j3, z3);
    }

    /* JADX INFO: renamed from: l */
    public static void m2366l(Object obj, long j3, double d3) {
        f3056c.mo2349e(obj, j3, d3);
    }

    /* JADX INFO: renamed from: m */
    public static void m2367m(Object obj, long j3, float f2) {
        f3056c.mo2350f(obj, j3, f2);
    }

    /* JADX INFO: renamed from: n */
    public static void m2368n(int i3, long j3, Object obj) {
        f3056c.f3053a.putInt(obj, j3, i3);
    }

    /* JADX INFO: renamed from: o */
    public static void m2369o(Object obj, long j3, long j4) {
        f3056c.f3053a.putLong(obj, j3, j4);
    }

    /* JADX INFO: renamed from: p */
    public static void m2370p(long j3, Object obj, Object obj2) {
        f3056c.f3053a.putObject(obj, j3, obj2);
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ boolean m2371q(long j3, Object obj) {
        return ((byte) ((f3056c.f3053a.getInt(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ boolean m2372r(long j3, Object obj) {
        return ((byte) ((f3056c.f3053a.getInt(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m2373s(Class cls) {
        int i3 = AbstractC1121W0.f3085a;
        try {
            Class cls2 = f3055b;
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

    /* JADX INFO: renamed from: t */
    public static boolean m2374t(long j3, Object obj) {
        return f3056c.mo2351g(j3, obj);
    }

    /* JADX INFO: renamed from: u */
    public static int m2375u(Class cls) {
        if (f3058e) {
            return f3056c.f3053a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
