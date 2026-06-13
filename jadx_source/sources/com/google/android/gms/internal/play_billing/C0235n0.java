package com.google.android.gms.internal.play_billing;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0235n0 extends AbstractC0212f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Unsafe f3037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f3038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f3039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f3040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f3041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f3042l;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C0232m0());
        }
        try {
            f3039i = unsafe.objectFieldOffset(AbstractC0241p0.class.getDeclaredField("h"));
            f3038h = unsafe.objectFieldOffset(AbstractC0241p0.class.getDeclaredField("g"));
            f3040j = unsafe.objectFieldOffset(AbstractC0241p0.class.getDeclaredField("f"));
            f3041k = unsafe.objectFieldOffset(C0238o0.class.getDeclaredField("a"));
            f3042l = unsafe.objectFieldOffset(C0238o0.class.getDeclaredField("b"));
            f3037g = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void A(C0238o0 c0238o0, Thread thread) {
        f3037g.putObject(c0238o0, f3041k, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean G(AbstractC0241p0 abstractC0241p0, C0217h0 c0217h0, C0217h0 c0217h02) {
        return AbstractC0249s0.a(f3037g, abstractC0241p0, f3038h, c0217h0, c0217h02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean K(AbstractC0241p0 abstractC0241p0, Object obj, Object obj2) {
        return AbstractC0249s0.a(f3037g, abstractC0241p0, f3040j, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean M(AbstractC0241p0 abstractC0241p0, C0238o0 c0238o0, C0238o0 c0238o02) {
        return AbstractC0249s0.a(f3037g, abstractC0241p0, f3039i, c0238o0, c0238o02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0217h0 d(AbstractC0241p0 abstractC0241p0) {
        C0217h0 c0217h0;
        C0217h0 c0217h02 = C0217h0.f3016d;
        do {
            c0217h0 = abstractC0241p0.f3055g;
            if (c0217h02 == c0217h0) {
                break;
            }
        } while (!G(abstractC0241p0, c0217h0, c0217h02));
        return c0217h0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0238o0 q(AbstractC0241p0 abstractC0241p0) {
        C0238o0 c0238o0;
        C0238o0 c0238o02 = C0238o0.f3046c;
        do {
            c0238o0 = abstractC0241p0.f3056h;
            if (c0238o02 == c0238o0) {
                break;
            }
        } while (!M(abstractC0241p0, c0238o0, c0238o02));
        return c0238o0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void y(C0238o0 c0238o0, C0238o0 c0238o02) {
        f3037g.putObject(c0238o0, f3042l, c0238o02);
    }
}
