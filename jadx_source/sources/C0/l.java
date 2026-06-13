package C0;

import G0.v;
import G0.x;
import G0.y;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f131b;

    public /* synthetic */ l(int i3, Object obj) {
        this.f130a = i3;
        this.f131b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f130a) {
            case 0:
                int i3 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i3);
                }
                m mVar = (m) this.f131b;
                synchronized (mVar) {
                    try {
                        n nVar = (n) mVar.e.get(i3);
                        if (nVar == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i3);
                            return true;
                        }
                        mVar.e.remove(i3);
                        mVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            nVar.b(new o("Not supported by GmsCore", null));
                            return true;
                        }
                        switch (nVar.e) {
                            case 0:
                                if (data.getBoolean("ack", false)) {
                                    nVar.c(null);
                                    return true;
                                }
                                nVar.b(new o("Invalid response to one way request", null));
                                return true;
                            default:
                                Bundle bundle = data.getBundle("data");
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                nVar.c(bundle);
                                return true;
                        }
                    } finally {
                    }
                }
            default:
                int i4 = message.what;
                if (i4 != 0) {
                    if (i4 != 1) {
                        return false;
                    }
                    synchronized (((y) this.f131b).f427a) {
                        try {
                            v vVar = (v) message.obj;
                            x xVar = (x) ((y) this.f131b).f427a.get(vVar);
                            if (xVar != null && xVar.f419b == 3) {
                                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(vVar)), new Exception());
                                ComponentName componentName = xVar.f422f;
                                if (componentName == null) {
                                    vVar.getClass();
                                    componentName = null;
                                }
                                if (componentName == null) {
                                    String str = vVar.f416b;
                                    G0.o.f(str);
                                    componentName = new ComponentName(str, "unknown");
                                }
                                xVar.onServiceDisconnected(componentName);
                            }
                        } finally {
                        }
                        break;
                    }
                } else {
                    synchronized (((y) this.f131b).f427a) {
                        try {
                            v vVar2 = (v) message.obj;
                            x xVar2 = (x) ((y) this.f131b).f427a.get(vVar2);
                            if (xVar2 != null && xVar2.f418a.isEmpty()) {
                                if (xVar2.f420c) {
                                    xVar2.f423g.f429c.removeMessages(1, xVar2.e);
                                    y yVar = xVar2.f423g;
                                    yVar.f430d.b(yVar.f428b, xVar2);
                                    xVar2.f420c = false;
                                    xVar2.f419b = 2;
                                }
                                ((y) this.f131b).f427a.remove(vVar2);
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return true;
        }
    }
}
