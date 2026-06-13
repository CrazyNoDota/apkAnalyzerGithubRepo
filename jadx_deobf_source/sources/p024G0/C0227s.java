package p024G0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1054a;
import p008C.C0087k;
import p013D0.C0130a;
import p017E0.InterfaceC0152c;
import p017E0.InterfaceC0153d;
import p040K1.C0448c;

/* JADX INFO: renamed from: G0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0227s extends AbstractC0220l {

    /* JADX INFO: renamed from: g */
    public final IBinder f437g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC1054a f438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0227s(AbstractC1054a abstractC1054a, int i3, IBinder iBinder, Bundle bundle) {
        super(abstractC1054a, i3, bundle);
        this.f438h = abstractC1054a;
        this.f437g = iBinder;
    }

    @Override // p024G0.AbstractC0220l
    /* JADX INFO: renamed from: a */
    public final void mo627a(C0130a c0130a) {
        C0448c c0448c = this.f438h.f2980o;
        if (c0448c != null) {
            ((InterfaceC0153d) c0448c.f1015g).mo517c(c0130a);
        }
        System.currentTimeMillis();
    }

    @Override // p024G0.AbstractC0220l
    /* JADX INFO: renamed from: b */
    public final boolean mo628b() {
        IBinder iBinder = this.f437g;
        try {
            AbstractC0223o.m636f(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC1054a abstractC1054a = this.f438h;
            if (!abstractC1054a.mo679r().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + abstractC1054a.mo679r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceMo676o = abstractC1054a.mo676o(iBinder);
            if (iInterfaceMo676o == null || !(AbstractC1054a.m2272u(abstractC1054a, 2, 4, iInterfaceMo676o) || AbstractC1054a.m2272u(abstractC1054a, 3, 4, iInterfaceMo676o))) {
                return false;
            }
            abstractC1054a.f2984s = null;
            C0087k c0087k = abstractC1054a.f2979n;
            if (c0087k == null) {
                return true;
            }
            ((InterfaceC0152c) c0087k.f107g).mo516b();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
