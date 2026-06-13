package G0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f406b;

    public r(com.google.android.gms.common.internal.a aVar, int i3) {
        this.f406b = aVar;
        this.f405a = i3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i3;
        int i4;
        com.google.android.gms.common.internal.a aVar = this.f406b;
        if (iBinder == null) {
            synchronized (aVar.f2834f) {
                i3 = aVar.f2841m;
            }
            if (i3 == 3) {
                aVar.f2848t = true;
                i4 = 5;
            } else {
                i4 = 4;
            }
            p pVar = aVar.e;
            pVar.sendMessage(pVar.obtainMessage(i4, aVar.f2850v.get(), 16));
            return;
        }
        synchronized (aVar.f2835g) {
            try {
                com.google.android.gms.common.internal.a aVar2 = this.f406b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar2.f2836h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) ? new n(iBinder) : (n) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.common.internal.a aVar3 = this.f406b;
        int i5 = this.f405a;
        aVar3.getClass();
        t tVar = new t(aVar3, 0);
        p pVar2 = aVar3.e;
        pVar2.sendMessage(pVar2.obtainMessage(7, i5, -1, tVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.a aVar;
        synchronized (this.f406b.f2835g) {
            aVar = this.f406b;
            aVar.f2836h = null;
        }
        int i3 = this.f405a;
        p pVar = aVar.e;
        pVar.sendMessage(pVar.obtainMessage(6, i3, 1));
    }
}
