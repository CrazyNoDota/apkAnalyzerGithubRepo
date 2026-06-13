package p024G0;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import p009C0.C0106l;
import p036J0.C0432a;
import p054O0.HandlerC0599e;

/* JADX INFO: renamed from: G0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0233y {

    /* JADX INFO: renamed from: g */
    public static final Object f455g = new Object();

    /* JADX INFO: renamed from: h */
    public static C0233y f456h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f457i;

    /* JADX INFO: renamed from: a */
    public final HashMap f458a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f459b;

    /* JADX INFO: renamed from: c */
    public volatile HandlerC0599e f460c;

    /* JADX INFO: renamed from: d */
    public final C0432a f461d;

    /* JADX INFO: renamed from: e */
    public final long f462e;

    /* JADX INFO: renamed from: f */
    public final long f463f;

    public C0233y(Context context, Looper looper) {
        C0106l c0106l = new C0106l(1, this);
        this.f459b = context.getApplicationContext();
        HandlerC0599e handlerC0599e = new HandlerC0599e(looper, c0106l);
        Looper.getMainLooper();
        this.f460c = handlerC0599e;
        this.f461d = C0432a.m904a();
        this.f462e = 5000L;
        this.f463f = 300000L;
    }

    /* JADX INFO: renamed from: a */
    public final void m652a(String str, ServiceConnection serviceConnection, boolean z3) {
        C0230v c0230v = new C0230v(str, z3);
        AbstractC0223o.m637g(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f458a) {
            try {
                ServiceConnectionC0232x serviceConnectionC0232x = (ServiceConnectionC0232x) this.f458a.get(c0230v);
                if (serviceConnectionC0232x == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(c0230v.toString()));
                }
                if (!serviceConnectionC0232x.f448a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(c0230v.toString()));
                }
                serviceConnectionC0232x.f448a.remove(serviceConnection);
                if (serviceConnectionC0232x.f448a.isEmpty()) {
                    this.f460c.sendMessageDelayed(this.f460c.obtainMessage(0, c0230v), this.f462e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m653b(C0230v c0230v, ServiceConnectionC0226r serviceConnectionC0226r, String str) {
        boolean z3;
        synchronized (this.f458a) {
            try {
                ServiceConnectionC0232x serviceConnectionC0232x = (ServiceConnectionC0232x) this.f458a.get(c0230v);
                if (serviceConnectionC0232x == null) {
                    serviceConnectionC0232x = new ServiceConnectionC0232x(this, c0230v);
                    serviceConnectionC0232x.f448a.put(serviceConnectionC0226r, serviceConnectionC0226r);
                    serviceConnectionC0232x.m651a(str, null);
                    this.f458a.put(c0230v, serviceConnectionC0232x);
                } else {
                    this.f460c.removeMessages(0, c0230v);
                    if (serviceConnectionC0232x.f448a.containsKey(serviceConnectionC0226r)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(c0230v.toString()));
                    }
                    serviceConnectionC0232x.f448a.put(serviceConnectionC0226r, serviceConnectionC0226r);
                    int i3 = serviceConnectionC0232x.f449b;
                    if (i3 == 1) {
                        serviceConnectionC0226r.onServiceConnected(serviceConnectionC0232x.f453f, serviceConnectionC0232x.f451d);
                    } else if (i3 == 2) {
                        serviceConnectionC0232x.m651a(str, null);
                    }
                }
                z3 = serviceConnectionC0232x.f450c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
