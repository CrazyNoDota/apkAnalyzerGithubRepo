package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1173k0 extends AbstractC1154f1 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: A */
    public final void mo2494A(C1189o0 c1189o0, Thread thread) {
        c1189o0.f3188a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: G */
    public final boolean mo2496G(AbstractC1193p0 abstractC1193p0, C1161h0 c1161h0, C1161h0 c1161h02) {
        synchronized (abstractC1193p0) {
            try {
                if (abstractC1193p0.f3196g != c1161h0) {
                    return false;
                }
                abstractC1193p0.f3196g = c1161h02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: K */
    public final boolean mo2498K(AbstractC1193p0 abstractC1193p0, Object obj, Object obj2) {
        synchronized (abstractC1193p0) {
            try {
                if (abstractC1193p0.f3195f != obj) {
                    return false;
                }
                abstractC1193p0.f3195f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: M */
    public final boolean mo2499M(AbstractC1193p0 abstractC1193p0, C1189o0 c1189o0, C1189o0 c1189o02) {
        synchronized (abstractC1193p0) {
            try {
                if (abstractC1193p0.f3197h != c1189o0) {
                    return false;
                }
                abstractC1193p0.f3197h = c1189o02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: d */
    public final C1161h0 mo2500d(AbstractC1193p0 abstractC1193p0) {
        C1161h0 c1161h0;
        C1161h0 c1161h02 = C1161h0.f3157d;
        synchronized (abstractC1193p0) {
            c1161h0 = abstractC1193p0.f3196g;
            if (c1161h0 != c1161h02) {
                abstractC1193p0.f3196g = c1161h02;
            }
        }
        return c1161h0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: q */
    public final C1189o0 mo2502q(AbstractC1193p0 abstractC1193p0) {
        C1189o0 c1189o0;
        C1189o0 c1189o02 = C1189o0.f3187c;
        synchronized (abstractC1193p0) {
            c1189o0 = abstractC1193p0.f3197h;
            if (c1189o0 != c1189o02) {
                abstractC1193p0.f3197h = c1189o02;
            }
        }
        return c1189o0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: y */
    public final void mo2504y(C1189o0 c1189o0, C1189o0 c1189o02) {
        c1189o0.f3189b = c1189o02;
    }
}
