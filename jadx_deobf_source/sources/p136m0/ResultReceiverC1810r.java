package p136m0;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractC1154f1;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import p033I1.C0304q;
import p046M0.AbstractC0511a;
import p115g2.C1383g;

/* JADX INFO: renamed from: m0.r */
/* JADX INFO: loaded from: classes.dex */
public final class ResultReceiverC1810r extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0304q f5057a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1796d f5058b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC1810r(C1796d c1796d, Handler handler, C0304q c0304q) {
        super(handler);
        this.f5057a = c0304q;
        this.f5058b = c1796d;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        C1799g c1799gM3728a = C1800h.m3728a();
        c1799gM3728a.f5009a = i3;
        C0304q c0304q = this.f5057a;
        if (i3 != 0) {
            C1796d c1796d = this.f5058b;
            if (bundle == null) {
                c1796d.m3703G(c0304q, AbstractC1790H.f4940i, 73, null);
                return;
            } else {
                c1799gM3728a.f5010b = AbstractC1197q0.m2553e("BillingClient", bundle);
                int i4 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
                c1796d.m3717r(AbstractC1788F.m3688c(i4 != 0 ? AbstractC1154f1.m2485n(i4) : 23, 16, c1799gM3728a.m3727a(), bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS")));
            }
        }
        ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s(c1799gM3728a.m3727a()));
    }
}
