package G0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class s extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f408h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(com.google.android.gms.common.internal.a aVar, int i3, IBinder iBinder, Bundle bundle) {
        super(aVar, i3, bundle);
        this.f408h = aVar;
        this.f407g = iBinder;
    }

    @Override // G0.l
    public final void a(D0.a aVar) {
        K1.c cVar = this.f408h.f2843o;
        if (cVar != null) {
            ((E0.d) cVar.f970g).c(aVar);
        }
        System.currentTimeMillis();
    }

    @Override // G0.l
    public final boolean b() {
        IBinder iBinder = this.f407g;
        try {
            o.f(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.a aVar = this.f408h;
            if (!aVar.r().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + aVar.r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceO = aVar.o(iBinder);
            if (iInterfaceO == null || !(com.google.android.gms.common.internal.a.u(aVar, 2, 4, iInterfaceO) || com.google.android.gms.common.internal.a.u(aVar, 3, 4, iInterfaceO))) {
                return false;
            }
            aVar.f2847s = null;
            C.k kVar = aVar.f2842n;
            if (kVar == null) {
                return true;
            }
            ((E0.c) kVar.f99g).b();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
