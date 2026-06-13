package G0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q extends O0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.common.internal.a f403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f404c;

    public q(com.google.android.gms.common.internal.a aVar, int i3) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f403b = aVar;
        this.f404c = i3;
    }

    @Override // O0.a
    public final boolean d(int i3, Parcel parcel, Parcel parcel2) {
        if (i3 == 1) {
            int i4 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) Q0.a.a(parcel, Bundle.CREATOR);
            Q0.a.b(parcel);
            o.g(this.f403b, "onPostInitComplete can be called only once per call to getRemoteService");
            com.google.android.gms.common.internal.a aVar = this.f403b;
            aVar.getClass();
            s sVar = new s(aVar, i4, strongBinder, bundle);
            p pVar = aVar.e;
            pVar.sendMessage(pVar.obtainMessage(1, this.f404c, -1, sVar));
            this.f403b = null;
        } else if (i3 == 2) {
            parcel.readInt();
            Q0.a.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i3 != 3) {
                return false;
            }
            int i5 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            u uVar = (u) Q0.a.a(parcel, u.CREATOR);
            Q0.a.b(parcel);
            com.google.android.gms.common.internal.a aVar2 = this.f403b;
            o.g(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            o.f(uVar);
            aVar2.f2849u = uVar;
            Bundle bundle2 = uVar.f410a;
            o.g(this.f403b, "onPostInitComplete can be called only once per call to getRemoteService");
            com.google.android.gms.common.internal.a aVar3 = this.f403b;
            aVar3.getClass();
            s sVar2 = new s(aVar3, i5, strongBinder2, bundle2);
            p pVar2 = aVar3.e;
            pVar2.sendMessage(pVar2.obtainMessage(1, this.f404c, -1, sVar2));
            this.f403b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
