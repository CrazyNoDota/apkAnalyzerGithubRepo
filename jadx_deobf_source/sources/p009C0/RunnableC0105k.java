package p009C0;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p183z1.C2186g;

/* JADX INFO: renamed from: C0.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0105k implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f137f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ServiceConnectionC0107m f138g;

    public /* synthetic */ RunnableC0105k(ServiceConnectionC0107m serviceConnectionC0107m, int i3) {
        this.f137f = i3;
        this.f138g = serviceConnectionC0107m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f137f) {
            case 0:
                break;
            case 1:
                ServiceConnectionC0107m serviceConnectionC0107m = this.f138g;
                synchronized (serviceConnectionC0107m) {
                    if (serviceConnectionC0107m.f141a == 1) {
                        serviceConnectionC0107m.m451a("Timed out while binding", 1);
                    }
                    break;
                }
                return;
            default:
                this.f138g.m451a("Service disconnected", 2);
                return;
        }
        while (true) {
            ServiceConnectionC0107m serviceConnectionC0107m2 = this.f138g;
            synchronized (serviceConnectionC0107m2) {
                try {
                    if (serviceConnectionC0107m2.f141a != 2) {
                        return;
                    }
                    if (serviceConnectionC0107m2.f144d.isEmpty()) {
                        serviceConnectionC0107m2.m453c();
                        return;
                    }
                    C0108n c0108n = (C0108n) serviceConnectionC0107m2.f144d.poll();
                    serviceConnectionC0107m2.f145e.put(c0108n.f147a, c0108n);
                    ((ScheduledExecutorService) serviceConnectionC0107m2.f146f.f155h).schedule(new RunnableC0104j(serviceConnectionC0107m2, 1, c0108n), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(c0108n)));
                    }
                    C0110p c0110p = serviceConnectionC0107m2.f146f;
                    Messenger messenger = serviceConnectionC0107m2.f142b;
                    int i3 = c0108n.f149c;
                    Context context = (Context) c0110p.f154g;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i3;
                    messageObtain.arg1 = c0108n.f147a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", c0108n.m455a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", c0108n.f150d);
                    messageObtain.setData(bundle);
                    try {
                        C2186g c2186g = serviceConnectionC0107m2.f143c;
                        Messenger messenger2 = (Messenger) c2186g.f5876g;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            C0102h c0102h = (C0102h) c2186g.f5877h;
                            if (c0102h == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = c0102h.f128a;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        serviceConnectionC0107m2.m451a(e.getMessage(), 2);
                    }
                } finally {
                }
            }
        }
    }
}
