package G0;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f424g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static y f425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f426i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f427a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile O0.e f429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J0.a f430d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f431f;

    public y(Context context, Looper looper) {
        C0.l lVar = new C0.l(1, this);
        this.f428b = context.getApplicationContext();
        O0.e eVar = new O0.e(looper, lVar);
        Looper.getMainLooper();
        this.f429c = eVar;
        this.f430d = J0.a.a();
        this.e = 5000L;
        this.f431f = 300000L;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z3) {
        v vVar = new v(str, z3);
        o.g(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f427a) {
            try {
                x xVar = (x) this.f427a.get(vVar);
                if (xVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(vVar.toString()));
                }
                if (!xVar.f418a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(vVar.toString()));
                }
                xVar.f418a.remove(serviceConnection);
                if (xVar.f418a.isEmpty()) {
                    this.f429c.sendMessageDelayed(this.f429c.obtainMessage(0, vVar), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(v vVar, r rVar, String str) {
        boolean z3;
        synchronized (this.f427a) {
            try {
                x xVar = (x) this.f427a.get(vVar);
                if (xVar == null) {
                    xVar = new x(this, vVar);
                    xVar.f418a.put(rVar, rVar);
                    xVar.a(str, null);
                    this.f427a.put(vVar, xVar);
                } else {
                    this.f429c.removeMessages(0, vVar);
                    if (xVar.f418a.containsKey(rVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(vVar.toString()));
                    }
                    xVar.f418a.put(rVar, rVar);
                    int i3 = xVar.f419b;
                    if (i3 == 1) {
                        rVar.onServiceConnected(xVar.f422f, xVar.f421d);
                    } else if (i3 == 2) {
                        xVar.a(str, null);
                    }
                }
                z3 = xVar.f420c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
