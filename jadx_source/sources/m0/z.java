package m0;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.AbstractC0210f;
import com.google.android.gms.internal.play_billing.t2;
import com.google.android.gms.internal.play_billing.u2;
import com.google.android.gms.internal.play_billing.v2;
import com.google.android.gms.internal.play_billing.w2;

/* JADX INFO: loaded from: classes.dex */
public final class z extends O0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u2 f4845b;

    public z(u2 u2Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 2);
        this.f4845b = u2Var;
    }

    @Override // O0.a
    public final boolean e(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 != 1) {
            return false;
        }
        int i4 = parcel.readInt();
        AbstractC0210f.b(parcel);
        Integer numValueOf = Integer.valueOf(i4);
        u2 u2Var = this.f4845b;
        u2Var.f3096d = true;
        w2 w2Var = u2Var.f3094b;
        if (w2Var != null) {
            v2 v2Var = w2Var.f3106g;
            v2Var.getClass();
            if (t2.f3083k.C(v2Var, null, numValueOf)) {
                t2.c(v2Var);
                u2Var.f3093a = null;
                u2Var.f3094b = null;
                u2Var.f3095c = null;
            }
        }
        return true;
    }
}
