package p009C0;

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
import p036J0.C0432a;
import p054O0.HandlerC0599e;
import p183z1.C2186g;

/* JADX INFO: renamed from: C0.m */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0107m implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public int f141a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f142b;

    /* JADX INFO: renamed from: c */
    public C2186g f143c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f144d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f145e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0110p f146f;

    public ServiceConnectionC0107m(C0110p c0110p) {
        this.f146f = c0110p;
        HandlerC0599e handlerC0599e = new HandlerC0599e(Looper.getMainLooper(), new C0106l(0, this));
        Looper.getMainLooper();
        this.f142b = new Messenger(handlerC0599e);
        this.f144d = new ArrayDeque();
        this.f145e = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m451a(String str, int i3) {
        m452b(str, null);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m452b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i3 = this.f141a;
            if (i3 == 0) {
                throw new IllegalStateException();
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.f141a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f141a = 4;
            C0432a.m904a().m905b((Context) this.f146f.f154g, this);
            C0109o c0109o = new C0109o(str, securityException);
            Iterator it = this.f144d.iterator();
            while (it.hasNext()) {
                ((C0108n) it.next()).m456b(c0109o);
            }
            this.f144d.clear();
            for (int i4 = 0; i4 < this.f145e.size(); i4++) {
                ((C0108n) this.f145e.valueAt(i4)).m456b(c0109o);
            }
            this.f145e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m453c() {
        try {
            if (this.f141a == 2 && this.f144d.isEmpty() && this.f145e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f141a = 3;
                C0432a.m904a().m905b((Context) this.f146f.f154g, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m454d(C0108n c0108n) {
        int i3 = this.f141a;
        if (i3 != 0) {
            if (i3 == 1) {
                this.f144d.add(c0108n);
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            this.f144d.add(c0108n);
            ((ScheduledExecutorService) this.f146f.f155h).execute(new RunnableC0105k(this, 0));
            return true;
        }
        this.f144d.add(c0108n);
        if (this.f141a != 0) {
            throw new IllegalStateException();
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f141a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            C0432a c0432aM904a = C0432a.m904a();
            Context context = (Context) this.f146f.f154g;
            if (c0432aM904a.m906c(context, context.getClass().getName(), intent, this, 1, null)) {
                ((ScheduledExecutorService) this.f146f.f155h).schedule(new RunnableC0105k(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                m451a("Unable to bind to service", 0);
            }
        } catch (SecurityException e) {
            m452b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f146f.f155h).execute(new RunnableC0104j(this, 0, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f146f.f155h).execute(new RunnableC0105k(this, 2));
    }
}
