package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0931g0 extends AbstractC0933h0 {
    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: c */
    public final boolean mo1945c(long j3, Object obj) {
        return this.f2600a.getBoolean(obj, j3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: d */
    public final double mo1946d(long j3, Object obj) {
        return this.f2600a.getDouble(obj, j3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: e */
    public final float mo1947e(long j3, Object obj) {
        return this.f2600a.getFloat(obj, j3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: j */
    public final void mo1948j(Object obj, long j3, boolean z3) {
        this.f2600a.putBoolean(obj, j3, z3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: k */
    public final void mo1949k(Object obj, long j3, byte b3) {
        this.f2600a.putByte(obj, j3, b3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: l */
    public final void mo1950l(Object obj, long j3, double d3) {
        this.f2600a.putDouble(obj, j3, d3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: m */
    public final void mo1951m(Object obj, long j3, float f2) {
        this.f2600a.putFloat(obj, j3, f2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: q */
    public final boolean mo1955q() {
        if (!super.mo1955q()) {
            return false;
        }
        try {
            Class<?> cls = this.f2600a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            AbstractC0935i0.m1984a(th);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0933h0
    /* JADX INFO: renamed from: r */
    public final boolean mo1952r() {
        Unsafe unsafe = this.f2600a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC0935i0.m1990g() != null) {
                    try {
                        Class<?> cls3 = this.f2600a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        AbstractC0935i0.m1984a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC0935i0.m1984a(th2);
            }
        }
        return false;
    }
}
