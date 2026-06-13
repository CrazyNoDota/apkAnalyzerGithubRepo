package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1203r2 extends AbstractC1154f1 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: C */
    public final boolean mo2495C(C1211t2 c1211t2, Object obj, Object obj2) {
        synchronized (c1211t2) {
            try {
                if (c1211t2.f3226f != obj) {
                    return false;
                }
                c1211t2.f3226f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: H */
    public final boolean mo2497H(C1211t2 c1211t2, C1207s2 c1207s2, C1207s2 c1207s22) {
        synchronized (c1211t2) {
            try {
                if (c1211t2.f3228h != c1207s2) {
                    return false;
                }
                c1211t2.f3228h = c1207s22;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: i */
    public final void mo2501i(C1207s2 c1207s2, C1207s2 c1207s22) {
        c1207s2.f3216b = c1207s22;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: u */
    public final void mo2503u(C1207s2 c1207s2, Thread thread) {
        c1207s2.f3215a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1154f1
    /* JADX INFO: renamed from: z */
    public final boolean mo2505z(C1211t2 c1211t2, C1078H1 c1078h1, C1078H1 c1078h12) {
        synchronized (c1211t2) {
            try {
                if (c1211t2.f3227g != c1078h1) {
                    return false;
                }
                c1211t2.f3227g = c1078h12;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
