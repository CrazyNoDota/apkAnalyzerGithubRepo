package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0226k0 extends AbstractC0212f1 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void A(C0238o0 c0238o0, Thread thread) {
        c0238o0.f3047a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean G(AbstractC0241p0 abstractC0241p0, C0217h0 c0217h0, C0217h0 c0217h02) {
        synchronized (abstractC0241p0) {
            try {
                if (abstractC0241p0.f3055g != c0217h0) {
                    return false;
                }
                abstractC0241p0.f3055g = c0217h02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean K(AbstractC0241p0 abstractC0241p0, Object obj, Object obj2) {
        synchronized (abstractC0241p0) {
            try {
                if (abstractC0241p0.f3054f != obj) {
                    return false;
                }
                abstractC0241p0.f3054f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean M(AbstractC0241p0 abstractC0241p0, C0238o0 c0238o0, C0238o0 c0238o02) {
        synchronized (abstractC0241p0) {
            try {
                if (abstractC0241p0.f3056h != c0238o0) {
                    return false;
                }
                abstractC0241p0.f3056h = c0238o02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0217h0 d(AbstractC0241p0 abstractC0241p0) {
        C0217h0 c0217h0;
        C0217h0 c0217h02 = C0217h0.f3016d;
        synchronized (abstractC0241p0) {
            c0217h0 = abstractC0241p0.f3055g;
            if (c0217h0 != c0217h02) {
                abstractC0241p0.f3055g = c0217h02;
            }
        }
        return c0217h0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final C0238o0 q(AbstractC0241p0 abstractC0241p0) {
        C0238o0 c0238o0;
        C0238o0 c0238o02 = C0238o0.f3046c;
        synchronized (abstractC0241p0) {
            c0238o0 = abstractC0241p0.f3056h;
            if (c0238o0 != c0238o02) {
                abstractC0241p0.f3056h = c0238o02;
            }
        }
        return c0238o0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void y(C0238o0 c0238o0, C0238o0 c0238o02) {
        c0238o0.f3048b = c0238o02;
    }
}
