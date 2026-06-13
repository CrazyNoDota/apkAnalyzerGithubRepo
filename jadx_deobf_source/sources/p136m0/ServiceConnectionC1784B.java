package p136m0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.play_billing.AbstractBinderC1160h;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1116U1;
import com.google.android.gms.internal.play_billing.C1156g;
import com.google.android.gms.internal.play_billing.InterfaceC1164i;
import java.util.Objects;

/* JADX INFO: renamed from: m0.B */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1784B implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1785C f4919a;

    public /* synthetic */ ServiceConnectionC1784B(C1785C c1785c) {
        this.f4919a = c1785c;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1164i c1156g;
        AbstractC1197q0.m2554f("BillingClientTesting", "Billing Override Service connected.");
        C1785C c1785c = this.f4919a;
        int i3 = AbstractBinderC1160h.f3156b;
        if (iBinder == null) {
            c1156g = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            c1156g = iInterfaceQueryLocalInterface instanceof InterfaceC1164i ? (InterfaceC1164i) iInterfaceQueryLocalInterface : new C1156g(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        }
        c1785c.f4922H = c1156g;
        this.f4919a.f4921G = 2;
        C1785C c1785c2 = this.f4919a;
        c1785c2.getClass();
        C1116U1 c1116u1M3689d = AbstractC1788F.m3689d(26);
        Objects.requireNonNull(c1116u1M3689d, "ApiSuccess should not be null");
        c1785c2.f4984g.m2221C(c1116u1M3689d);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1197q0.m2555g("BillingClientTesting", "Billing Override Service disconnected.");
        this.f4919a.f4922H = null;
        this.f4919a.f4921G = 0;
    }
}
