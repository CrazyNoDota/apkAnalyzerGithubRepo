package p033I1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p036J0.C0432a;
import p043L0.ThreadFactoryC0478a;
import p081W0.C0813q;

/* JADX INFO: renamed from: I1.T */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0287T implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f607a;

    /* JADX INFO: renamed from: b */
    public final Intent f608b;

    /* JADX INFO: renamed from: c */
    public final ScheduledThreadPoolExecutor f609c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f610d;

    /* JADX INFO: renamed from: e */
    public BinderC0285Q f611e;

    /* JADX INFO: renamed from: f */
    public boolean f612f;

    public ServiceConnectionC0287T(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new ThreadFactoryC0478a("Firebase-FirebaseInstanceIdServiceConnection"));
        this.f610d = new ArrayDeque();
        this.f612f = false;
        Context applicationContext = context.getApplicationContext();
        this.f607a = applicationContext;
        this.f608b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f609c = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m739a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f610d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                BinderC0285Q binderC0285Q = this.f611e;
                if (binderC0285Q == null || !binderC0285Q.isBinderAlive()) {
                    m741c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f611e.m738a((C0286S) this.f610d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C0813q m740b(Intent intent) {
        C0286S c0286s;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            c0286s = new C0286S(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f609c;
            c0286s.f606b.f1990a.m1501h(scheduledThreadPoolExecutor, new C0304q(4, scheduledThreadPoolExecutor.schedule(new RunnableC0272D(1, c0286s), 20L, TimeUnit.SECONDS)));
            this.f610d.add(c0286s);
            m739a();
        } catch (Throwable th) {
            throw th;
        }
        return c0286s.f606b.f1990a;
    }

    /* JADX INFO: renamed from: c */
    public final void m741c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f612f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f612f) {
            return;
        }
        this.f612f = true;
        try {
            C0432a c0432aM904a = C0432a.m904a();
            Context context = this.f607a;
            if (c0432aM904a.m906c(context, context.getClass().getName(), this.f608b, this, 65, null)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e);
        }
        this.f612f = false;
        while (true) {
            ArrayDeque arrayDeque = this.f610d;
            if (arrayDeque.isEmpty()) {
                return;
            } else {
                ((C0286S) arrayDeque.poll()).f606b.m1497d(null);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f612f = false;
            if (iBinder instanceof BinderC0285Q) {
                this.f611e = (BinderC0285Q) iBinder;
                m739a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            while (true) {
                ArrayDeque arrayDeque = this.f610d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((C0286S) arrayDeque.poll()).f606b.m1497d(null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m739a();
    }
}
