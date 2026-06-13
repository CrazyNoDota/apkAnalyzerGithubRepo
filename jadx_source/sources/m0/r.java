package m0;

import I1.C0042q;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC0212f1;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import g2.C0340g;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0042q f4829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0543d f4830b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0543d c0543d, Handler handler, C0042q c0042q) {
        super(handler);
        this.f4829a = c0042q;
        this.f4830b = c0543d;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        C0546g c0546gA = C0547h.a();
        c0546gA.f4786a = i3;
        C0042q c0042q = this.f4829a;
        if (i3 != 0) {
            C0543d c0543d = this.f4830b;
            if (bundle == null) {
                c0543d.G(c0042q, H.f4721i, 73, null);
                return;
            } else {
                c0546gA.f4787b = AbstractC0244q0.e("BillingClient", bundle);
                int i4 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
                c0543d.r(F.c(i4 != 0 ? AbstractC0212f1.n(i4) : 23, 16, c0546gA.a(), bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS")));
            }
        }
        ((C0340g) c0042q.f627g).a(M0.a.s(c0546gA.a()));
    }
}
