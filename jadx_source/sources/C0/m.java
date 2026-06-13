package C0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f132a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Messenger f133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z1.g f134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f135d;
    public final SparseArray e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f136f;

    public m(p pVar) {
        this.f136f = pVar;
        O0.e eVar = new O0.e(Looper.getMainLooper(), new l(0, this));
        Looper.getMainLooper();
        this.f133b = new Messenger(eVar);
        this.f135d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized void a(String str, int i3) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i3 = this.f132a;
            if (i3 == 0) {
                throw new IllegalStateException();
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.f132a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f132a = 4;
            J0.a.a().b((Context) this.f136f.f143g, this);
            o oVar = new o(str, securityException);
            Iterator it = this.f135d.iterator();
            while (it.hasNext()) {
                ((n) it.next()).b(oVar);
            }
            this.f135d.clear();
            for (int i4 = 0; i4 < this.e.size(); i4++) {
                ((n) this.e.valueAt(i4)).b(oVar);
            }
            this.e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f132a == 2 && this.f135d.isEmpty() && this.e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f132a = 3;
                J0.a.a().b((Context) this.f136f.f143g, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(n nVar) {
        int i3 = this.f132a;
        if (i3 != 0) {
            if (i3 == 1) {
                this.f135d.add(nVar);
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            this.f135d.add(nVar);
            ((ScheduledExecutorService) this.f136f.f144h).execute(new k(this, 0));
            return true;
        }
        this.f135d.add(nVar);
        if (this.f132a != 0) {
            throw new IllegalStateException();
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f132a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            J0.a aVarA = J0.a.a();
            Context context = (Context) this.f136f.f143g;
            if (aVarA.c(context, context.getClass().getName(), intent, this, 1, null)) {
                ((ScheduledExecutorService) this.f136f.f144h).schedule(new k(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service", 0);
            }
        } catch (SecurityException e) {
            b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f136f.f144h).execute(new j(this, 0, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f136f.f144h).execute(new k(this, 2));
    }
}
