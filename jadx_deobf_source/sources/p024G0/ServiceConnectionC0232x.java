package p024G0;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p036J0.C0432a;

/* JADX INFO: renamed from: G0.x */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0232x implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f448a = new HashMap();

    /* JADX INFO: renamed from: b */
    public int f449b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f450c;

    /* JADX INFO: renamed from: d */
    public IBinder f451d;

    /* JADX INFO: renamed from: e */
    public final C0230v f452e;

    /* JADX INFO: renamed from: f */
    public ComponentName f453f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0233y f454g;

    public ServiceConnectionC0232x(C0233y c0233y, C0230v c0230v) {
        this.f454g = c0233y;
        this.f452e = c0230v;
    }

    /* JADX INFO: renamed from: a */
    public final void m651a(String str, Executor executor) {
        this.f449b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            C0233y c0233y = this.f454g;
            C0432a c0432a = c0233y.f461d;
            Context context = c0233y.f459b;
            boolean zM906c = c0432a.m906c(context, str, this.f452e.m639a(context), this, 4225, executor);
            this.f450c = zM906c;
            if (zM906c) {
                this.f454g.f460c.sendMessageDelayed(this.f454g.f460c.obtainMessage(1, this.f452e), this.f454g.f463f);
            } else {
                this.f449b = 2;
                try {
                    C0233y c0233y2 = this.f454g;
                    c0233y2.f461d.m905b(c0233y2.f459b, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f454g.f458a) {
            try {
                this.f454g.f460c.removeMessages(1, this.f452e);
                this.f451d = iBinder;
                this.f453f = componentName;
                Iterator it = this.f448a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f449b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f454g.f458a) {
            try {
                this.f454g.f460c.removeMessages(1, this.f452e);
                this.f451d = null;
                this.f453f = componentName;
                Iterator it = this.f448a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f449b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
