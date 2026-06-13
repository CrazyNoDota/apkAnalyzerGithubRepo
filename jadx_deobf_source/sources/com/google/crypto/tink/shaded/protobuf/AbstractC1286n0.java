package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1286n0 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f3376a;

    public AbstractC1286n0(Unsafe unsafe) {
        this.f3376a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m2875a(Class cls) {
        return this.f3376a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m2876b(Class cls) {
        return this.f3376a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo2864c(long j3, Object obj);

    /* JADX INFO: renamed from: d */
    public abstract byte mo2865d(long j3, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract double mo2866e(long j3, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract float mo2867f(long j3, Object obj);

    /* JADX INFO: renamed from: g */
    public final int m2877g(long j3, Object obj) {
        return this.f3376a.getInt(obj, j3);
    }

    /* JADX INFO: renamed from: h */
    public final long m2878h(long j3, Object obj) {
        return this.f3376a.getLong(obj, j3);
    }

    /* JADX INFO: renamed from: i */
    public final Object m2879i(long j3, Object obj) {
        return this.f3376a.getObject(obj, j3);
    }

    /* JADX INFO: renamed from: j */
    public final long m2880j(Field field) {
        return this.f3376a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo2868k(Object obj, long j3, boolean z3);

    /* JADX INFO: renamed from: l */
    public abstract void mo2869l(Object obj, long j3, byte b3);

    /* JADX INFO: renamed from: m */
    public abstract void mo2870m(Object obj, long j3, double d3);

    /* JADX INFO: renamed from: n */
    public abstract void mo2871n(Object obj, long j3, float f2);

    /* JADX INFO: renamed from: o */
    public final void m2881o(int i3, long j3, Object obj) {
        this.f3376a.putInt(obj, j3, i3);
    }

    /* JADX INFO: renamed from: p */
    public final void m2882p(Object obj, long j3, long j4) {
        this.f3376a.putLong(obj, j3, j4);
    }

    /* JADX INFO: renamed from: q */
    public final void m2883q(long j3, Object obj, Object obj2) {
        this.f3376a.putObject(obj, j3, obj2);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo2874r() {
        Unsafe unsafe = this.f3376a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            AbstractC1288o0.m2885a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: s */
    public abstract boolean mo2872s();
}
