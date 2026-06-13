package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1284m0 extends AbstractC1286n0 {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: c */
    public final boolean mo2864c(long j3, Object obj) {
        return this.f3376a.getBoolean(obj, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: d */
    public final byte mo2865d(long j3, Object obj) {
        return this.f3376a.getByte(obj, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: e */
    public final double mo2866e(long j3, Object obj) {
        return this.f3376a.getDouble(obj, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: f */
    public final float mo2867f(long j3, Object obj) {
        return this.f3376a.getFloat(obj, j3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: k */
    public final void mo2868k(Object obj, long j3, boolean z3) {
        this.f3376a.putBoolean(obj, j3, z3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: l */
    public final void mo2869l(Object obj, long j3, byte b3) {
        this.f3376a.putByte(obj, j3, b3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: m */
    public final void mo2870m(Object obj, long j3, double d3) {
        this.f3376a.putDouble(obj, j3, d3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: n */
    public final void mo2871n(Object obj, long j3, float f2) {
        this.f3376a.putFloat(obj, j3, f2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: r */
    public final boolean mo2874r() {
        if (!super.mo2874r()) {
            return false;
        }
        try {
            Class<?> cls = this.f3376a.getClass();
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
            AbstractC1288o0.m2885a(th);
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1286n0
    /* JADX INFO: renamed from: s */
    public final boolean mo2872s() {
        Unsafe unsafe = this.f3376a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC1288o0.m2889e() != null) {
                    try {
                        Class<?> cls3 = this.f3376a.getClass();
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
                        AbstractC1288o0.m2885a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC1288o0.m2885a(th2);
            }
        }
        return false;
    }
}
