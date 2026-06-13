package m0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.play_billing.AbstractBinderC0216h;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C0213g;
import com.google.android.gms.internal.play_billing.InterfaceC0219i;
import com.google.android.gms.internal.play_billing.U1;
import java.util.Objects;

/* JADX INFO: renamed from: m0.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0539B implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f4702a;

    public /* synthetic */ ServiceConnectionC0539B(C c3) {
        this.f4702a = c3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0219i c0213g;
        AbstractC0244q0.f("BillingClientTesting", "Billing Override Service connected.");
        C c3 = this.f4702a;
        int i3 = AbstractBinderC0216h.f3015b;
        if (iBinder == null) {
            c0213g = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            c0213g = iInterfaceQueryLocalInterface instanceof InterfaceC0219i ? (InterfaceC0219i) iInterfaceQueryLocalInterface : new C0213g(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        }
        c3.f4705H = c0213g;
        this.f4702a.f4704G = 2;
        C c4 = this.f4702a;
        c4.getClass();
        U1 u1D = F.d(26);
        Objects.requireNonNull(u1D, "ApiSuccess should not be null");
        c4.f4762g.C(u1D);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0244q0.g("BillingClientTesting", "Billing Override Service disconnected.");
        this.f4702a.f4705H = null;
        this.f4702a.f4704G = 0;
    }
}
