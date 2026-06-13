package p024G0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1054a;
import p054O0.AbstractBinderC0595a;
import p061Q0.AbstractC0621a;

/* JADX INFO: renamed from: G0.q */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0225q extends AbstractBinderC0595a {

    /* JADX INFO: renamed from: b */
    public AbstractC1054a f433b;

    /* JADX INFO: renamed from: c */
    public final int f434c;

    public BinderC0225q(AbstractC1054a abstractC1054a, int i3) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f433b = abstractC1054a;
        this.f434c = i3;
    }

    @Override // p054O0.AbstractBinderC0595a
    /* JADX INFO: renamed from: d */
    public final boolean mo498d(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 == 1) {
            int i4 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC0621a.m1175a(parcel, Bundle.CREATOR);
            AbstractC0621a.m1176b(parcel);
            AbstractC0223o.m637g(this.f433b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1054a abstractC1054a = this.f433b;
            abstractC1054a.getClass();
            C0227s c0227s = new C0227s(abstractC1054a, i4, strongBinder, bundle);
            HandlerC0224p handlerC0224p = abstractC1054a.f2970e;
            handlerC0224p.sendMessage(handlerC0224p.obtainMessage(1, this.f434c, -1, c0227s));
            this.f433b = null;
        } else if (i3 == 2) {
            parcel.readInt();
            AbstractC0621a.m1176b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i3 != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C0229u c0229u = (C0229u) AbstractC0621a.m1175a(parcel, C0229u.CREATOR);
            AbstractC0621a.m1176b(parcel);
            AbstractC1054a abstractC1054a2 = this.f433b;
            AbstractC0223o.m637g(abstractC1054a2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            AbstractC0223o.m636f(c0229u);
            abstractC1054a2.f2986u = c0229u;
            Bundle bundle2 = c0229u.f440a;
            AbstractC0223o.m637g(this.f433b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1054a abstractC1054a3 = this.f433b;
            abstractC1054a3.getClass();
            C0227s c0227s2 = new C0227s(abstractC1054a3, i5, strongBinder2, bundle2);
            HandlerC0224p handlerC0224p2 = abstractC1054a3.f2970e;
            handlerC0224p2.sendMessage(handlerC0224p2.obtainMessage(1, this.f434c, -1, c0227s2));
            this.f433b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
