package p024G0;

import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1175k2;
import p033I1.C0273E;
import p066R1.C0675v;
import p144o0.C1903a;

/* JADX INFO: renamed from: G0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0234z {

    /* JADX INFO: renamed from: a */
    public boolean f464a;

    /* JADX INFO: renamed from: b */
    public Object f465b;

    /* JADX INFO: renamed from: a */
    public void m654a(boolean z3) {
        if (this.f464a) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f464a = true;
        C0675v c0675v = (C0675v) this.f465b;
        int i3 = c0675v.f1629b - 1;
        c0675v.f1629b = i3;
        boolean z4 = z3 | c0675v.f1630c;
        c0675v.f1630c = z4;
        if (i3 != 0 || z4) {
            return;
        }
        c0675v.f1631d.m418J(c0675v.f1628a);
    }

    /* JADX INFO: renamed from: b */
    public void m655b(C1175k2 c1175k2) {
        if (this.f464a) {
            AbstractC1197q0.m2555g("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((C0273E) this.f465b).m707g(new C1903a(c1175k2, null));
        } catch (Throwable unused) {
            AbstractC1197q0.m2555g("BillingLogger", "logging failed.");
        }
    }
}
