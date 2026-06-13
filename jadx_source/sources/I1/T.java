package I1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class T implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f574d;
    public Q e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f575f;

    public T(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new L0.a("Firebase-FirebaseInstanceIdServiceConnection"));
        this.f574d = new ArrayDeque();
        this.f575f = false;
        Context applicationContext = context.getApplicationContext();
        this.f571a = applicationContext;
        this.f572b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f573c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f574d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                Q q3 = this.e;
                if (q3 == null || !q3.isBinderAlive()) {
                    c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.e.a((S) this.f574d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized W0.q b(Intent intent) {
        S s3;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            s3 = new S(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f573c;
            s3.f570b.f1900a.h(scheduledThreadPoolExecutor, new C0042q(4, scheduledThreadPoolExecutor.schedule(new D(1, s3), 20L, TimeUnit.SECONDS)));
            this.f574d.add(s3);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return s3.f570b.f1900a;
    }

    public final void c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f575f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f575f) {
            return;
        }
        this.f575f = true;
        try {
            J0.a aVarA = J0.a.a();
            Context context = this.f571a;
            if (aVarA.c(context, context.getClass().getName(), this.f572b, this, 65, null)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e);
        }
        this.f575f = false;
        while (true) {
            ArrayDeque arrayDeque = this.f574d;
            if (arrayDeque.isEmpty()) {
                return;
            } else {
                ((S) arrayDeque.poll()).f570b.d(null);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f575f = false;
            if (iBinder instanceof Q) {
                this.e = (Q) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            while (true) {
                ArrayDeque arrayDeque = this.f574d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((S) arrayDeque.poll()).f570b.d(null);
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
        a();
    }
}
