package C0;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f129g;

    public /* synthetic */ k(m mVar, int i3) {
        this.f128f = i3;
        this.f129g = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f128f) {
            case 0:
                break;
            case 1:
                m mVar = this.f129g;
                synchronized (mVar) {
                    if (mVar.f132a == 1) {
                        mVar.a("Timed out while binding", 1);
                    }
                    break;
                }
                return;
            default:
                this.f129g.a("Service disconnected", 2);
                return;
        }
        while (true) {
            m mVar2 = this.f129g;
            synchronized (mVar2) {
                try {
                    if (mVar2.f132a != 2) {
                        return;
                    }
                    if (mVar2.f135d.isEmpty()) {
                        mVar2.c();
                        return;
                    }
                    n nVar = (n) mVar2.f135d.poll();
                    mVar2.e.put(nVar.f137a, nVar);
                    ((ScheduledExecutorService) mVar2.f136f.f144h).schedule(new j(mVar2, 1, nVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(nVar)));
                    }
                    p pVar = mVar2.f136f;
                    Messenger messenger = mVar2.f133b;
                    int i3 = nVar.f139c;
                    Context context = (Context) pVar.f143g;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i3;
                    messageObtain.arg1 = nVar.f137a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", nVar.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", nVar.f140d);
                    messageObtain.setData(bundle);
                    try {
                        z1.g gVar = mVar2.f134c;
                        Messenger messenger2 = (Messenger) gVar.f5612g;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            h hVar = (h) gVar.f5613h;
                            if (hVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = hVar.f119a;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        mVar2.a(e.getMessage(), 2);
                    }
                } finally {
                }
            }
        }
    }
}
