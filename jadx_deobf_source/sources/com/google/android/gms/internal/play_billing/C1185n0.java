package com.google.android.gms.internal.play_billing;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1185n0 extends AbstractC1154f1 {

    /* JADX INFO: renamed from: g */
    public static final Unsafe f3178g;

    /* JADX INFO: renamed from: h */
    public static final long f3179h;

    /* JADX INFO: renamed from: i */
    public static final long f3180i;

    /* JADX INFO: renamed from: j */
    public static final long f3181j;

    /* JADX INFO: renamed from: k */
    public static final long f3182k;

    /* JADX INFO: renamed from: l */
    public static final long f3183l;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C1181m0());
        }
        try {
            f3180i = unsafe.objectFieldOffset(AbstractC1193p0.class.getDeclaredField("h"));
            f3179h = unsafe.objectFieldOffset(AbstractC1193p0.class.getDeclaredField("g"));
            f3181j = unsafe.objectFieldOffset(AbstractC1193p0.class.getDeclaredField("f"));
            f3182k = unsafe.objectFieldOffset(C1189o0.class.getDeclaredField("a"));
            f3183l = unsafe.objectFieldOffset(C1189o0.class.getDeclaredField("b"));
            f3178g = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: A */
    public final void mo2494A(C1189o0 c1189o0, Thread thread) {
        f3178g.putObject(c1189o0, f3182k, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: G */
    public final boolean mo2496G(AbstractC1193p0 abstractC1193p0, C1161h0 c1161h0, C1161h0 c1161h02) {
        return AbstractC1205s0.m2564a(f3178g, abstractC1193p0, f3179h, c1161h0, c1161h02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: K */
    public final boolean mo2498K(AbstractC1193p0 abstractC1193p0, Object obj, Object obj2) {
        return AbstractC1205s0.m2564a(f3178g, abstractC1193p0, f3181j, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: M */
    public final boolean mo2499M(AbstractC1193p0 abstractC1193p0, C1189o0 c1189o0, C1189o0 c1189o02) {
        return AbstractC1205s0.m2564a(f3178g, abstractC1193p0, f3180i, c1189o0, c1189o02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: d */
    public final C1161h0 mo2500d(AbstractC1193p0 abstractC1193p0) {
        C1161h0 c1161h0;
        C1161h0 c1161h02 = C1161h0.f3157d;
        do {
            c1161h0 = abstractC1193p0.f3196g;
            if (c1161h02 == c1161h0) {
                break;
            }
        } while (!mo2496G(abstractC1193p0, c1161h0, c1161h02));
        return c1161h0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: q */
    public final C1189o0 mo2502q(AbstractC1193p0 abstractC1193p0) {
        C1189o0 c1189o0;
        C1189o0 c1189o02 = C1189o0.f3187c;
        do {
            c1189o0 = abstractC1193p0.f3197h;
            if (c1189o02 == c1189o0) {
                break;
            }
        } while (!mo2499M(abstractC1193p0, c1189o0, c1189o02));
        return c1189o0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: y */
    public final void mo2504y(C1189o0 c1189o0, C1189o0 c1189o02) {
        f3178g.putObject(c1189o0, f3183l, c1189o02);
    }
}
