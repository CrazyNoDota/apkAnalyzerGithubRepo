package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0933h0 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f2600a;

    public AbstractC0933h0(Unsafe unsafe) {
        this.f2600a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m1963a(Class cls) {
        return this.f2600a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m1964b(Class cls) {
        return this.f2600a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1945c(long j3, Object obj);

    /* JADX INFO: renamed from: d */
    public abstract double mo1946d(long j3, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract float mo1947e(long j3, Object obj);

    /* JADX INFO: renamed from: f */
    public final int m1965f(long j3, Object obj) {
        return this.f2600a.getInt(obj, j3);
    }

    /* JADX INFO: renamed from: g */
    public final long m1966g(long j3, Object obj) {
        return this.f2600a.getLong(obj, j3);
    }

    /* JADX INFO: renamed from: h */
    public final Object m1967h(long j3, Object obj) {
        return this.f2600a.getObject(obj, j3);
    }

    /* JADX INFO: renamed from: i */
    public final long m1968i(Field field) {
        return this.f2600a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo1948j(Object obj, long j3, boolean z3);

    /* JADX INFO: renamed from: k */
    public abstract void mo1949k(Object obj, long j3, byte b3);

    /* JADX INFO: renamed from: l */
    public abstract void mo1950l(Object obj, long j3, double d3);

    /* JADX INFO: renamed from: m */
    public abstract void mo1951m(Object obj, long j3, float f2);

    /* JADX INFO: renamed from: n */
    public final void m1969n(int i3, long j3, Object obj) {
        this.f2600a.putInt(obj, j3, i3);
    }

    /* JADX INFO: renamed from: o */
    public final void m1970o(Object obj, long j3, long j4) {
        this.f2600a.putLong(obj, j3, j4);
    }

    /* JADX INFO: renamed from: p */
    public final void m1971p(long j3, Object obj, Object obj2) {
        this.f2600a.putObject(obj, j3, obj2);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo1955q() {
        Unsafe unsafe = this.f2600a;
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
            AbstractC0935i0.m1984a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo1952r();
}
