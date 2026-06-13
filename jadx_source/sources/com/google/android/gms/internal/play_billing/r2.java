package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends AbstractC0212f1 {
    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean C(t2 t2Var, Object obj, Object obj2) {
        synchronized (t2Var) {
            try {
                if (t2Var.f3085f != obj) {
                    return false;
                }
                t2Var.f3085f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean H(t2 t2Var, s2 s2Var, s2 s2Var2) {
        synchronized (t2Var) {
            try {
                if (t2Var.f3087h != s2Var) {
                    return false;
                }
                t2Var.f3087h = s2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void i(s2 s2Var, s2 s2Var2) {
        s2Var.f3075b = s2Var2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final void u(s2 s2Var, Thread thread) {
        s2Var.f3074a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0212f1
    public final boolean z(t2 t2Var, H1 h12, H1 h13) {
        synchronized (t2Var) {
            try {
                if (t2Var.f3086g != h12) {
                    return false;
                }
                t2Var.f3086g = h13;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
