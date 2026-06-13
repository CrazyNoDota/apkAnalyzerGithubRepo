package G0;

import I1.E;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.k2;
import o0.C0620a;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f433b;

    public void a(boolean z3) {
        if (this.f432a) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f432a = true;
        R1.v vVar = (R1.v) this.f433b;
        int i3 = vVar.f1562b - 1;
        vVar.f1562b = i3;
        boolean z4 = z3 | vVar.f1563c;
        vVar.f1563c = z4;
        if (i3 != 0 || z4) {
            return;
        }
        vVar.f1564d.J(vVar.f1561a);
    }

    public void b(k2 k2Var) {
        if (this.f432a) {
            AbstractC0244q0.g("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((E) this.f433b).g(new C0620a(k2Var, null));
        } catch (Throwable unused) {
            AbstractC0244q0.g("BillingLogger", "logging failed.");
        }
    }
}
