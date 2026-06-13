package p009C0;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import p024G0.AbstractC0223o;
import p024G0.C0230v;
import p024G0.C0233y;
import p024G0.ServiceConnectionC0232x;

/* JADX INFO: renamed from: C0.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0106l implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f140b;

    public /* synthetic */ C0106l(int i3, Object obj) {
        this.f139a = i3;
        this.f140b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f139a) {
            case 0:
                int i3 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i3);
                }
                ServiceConnectionC0107m serviceConnectionC0107m = (ServiceConnectionC0107m) this.f140b;
                synchronized (serviceConnectionC0107m) {
                    try {
                        C0108n c0108n = (C0108n) serviceConnectionC0107m.f145e.get(i3);
                        if (c0108n == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i3);
                            return true;
                        }
                        serviceConnectionC0107m.f145e.remove(i3);
                        serviceConnectionC0107m.m453c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            c0108n.m456b(new C0109o("Not supported by GmsCore", null));
                            return true;
                        }
                        switch (c0108n.f151e) {
                            case 0:
                                if (data.getBoolean("ack", false)) {
                                    c0108n.m457c(null);
                                    return true;
                                }
                                c0108n.m456b(new C0109o("Invalid response to one way request", null));
                                return true;
                            default:
                                Bundle bundle = data.getBundle("data");
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                c0108n.m457c(bundle);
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
                    synchronized (((C0233y) this.f140b).f458a) {
                        try {
                            C0230v c0230v = (C0230v) message.obj;
                            ServiceConnectionC0232x serviceConnectionC0232x = (ServiceConnectionC0232x) ((C0233y) this.f140b).f458a.get(c0230v);
                            if (serviceConnectionC0232x != null && serviceConnectionC0232x.f449b == 3) {
                                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(c0230v)), new Exception());
                                ComponentName componentName = serviceConnectionC0232x.f453f;
                                if (componentName == null) {
                                    c0230v.getClass();
                                    componentName = null;
                                }
                                if (componentName == null) {
                                    String str = c0230v.f446b;
                                    AbstractC0223o.m636f(str);
                                    componentName = new ComponentName(str, "unknown");
                                }
                                serviceConnectionC0232x.onServiceDisconnected(componentName);
                            }
                        } finally {
                        }
                        break;
                    }
                } else {
                    synchronized (((C0233y) this.f140b).f458a) {
                        try {
                            C0230v c0230v2 = (C0230v) message.obj;
                            ServiceConnectionC0232x serviceConnectionC0232x2 = (ServiceConnectionC0232x) ((C0233y) this.f140b).f458a.get(c0230v2);
                            if (serviceConnectionC0232x2 != null && serviceConnectionC0232x2.f448a.isEmpty()) {
                                if (serviceConnectionC0232x2.f450c) {
                                    serviceConnectionC0232x2.f454g.f460c.removeMessages(1, serviceConnectionC0232x2.f452e);
                                    C0233y c0233y = serviceConnectionC0232x2.f454g;
                                    c0233y.f461d.m905b(c0233y.f459b, serviceConnectionC0232x2);
                                    serviceConnectionC0232x2.f450c = false;
                                    serviceConnectionC0232x2.f449b = 2;
                                }
                                ((C0233y) this.f140b).f458a.remove(c0230v2);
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
