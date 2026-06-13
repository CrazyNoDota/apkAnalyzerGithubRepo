package p024G0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC1054a;

/* JADX INFO: renamed from: G0.r */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0226r implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1054a f436b;

    public ServiceConnectionC0226r(AbstractC1054a abstractC1054a, int i3) {
        this.f436b = abstractC1054a;
        this.f435a = i3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i3;
        int i4;
        AbstractC1054a abstractC1054a = this.f436b;
        if (iBinder == null) {
            synchronized (abstractC1054a.f2971f) {
                i3 = abstractC1054a.f2978m;
            }
            if (i3 == 3) {
                abstractC1054a.f2985t = true;
                i4 = 5;
            } else {
                i4 = 4;
            }
            HandlerC0224p handlerC0224p = abstractC1054a.f2970e;
            handlerC0224p.sendMessage(handlerC0224p.obtainMessage(i4, abstractC1054a.f2987v.get(), 16));
            return;
        }
        synchronized (abstractC1054a.f2972g) {
            try {
                AbstractC1054a abstractC1054a2 = this.f436b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC1054a2.f2973h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C0222n)) ? new C0222n(iBinder) : (C0222n) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1054a abstractC1054a3 = this.f436b;
        int i5 = this.f435a;
        abstractC1054a3.getClass();
        C0228t c0228t = new C0228t(abstractC1054a3, 0);
        HandlerC0224p handlerC0224p2 = abstractC1054a3.f2970e;
        handlerC0224p2.sendMessage(handlerC0224p2.obtainMessage(7, i5, -1, c0228t));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1054a abstractC1054a;
        synchronized (this.f436b.f2972g) {
            abstractC1054a = this.f436b;
            abstractC1054a.f2973h = null;
        }
        int i3 = this.f435a;
        HandlerC0224p handlerC0224p = abstractC1054a.f2970e;
        handlerC0224p.sendMessage(handlerC0224p.obtainMessage(6, i3, 1));
    }
}
