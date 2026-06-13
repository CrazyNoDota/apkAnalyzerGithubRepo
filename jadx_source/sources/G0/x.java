package G0;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f418a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f419b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f421d;
    public final v e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f423g;

    public x(y yVar, v vVar) {
        this.f423g = yVar;
        this.e = vVar;
    }

    public final void a(String str, Executor executor) {
        this.f419b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            y yVar = this.f423g;
            J0.a aVar = yVar.f430d;
            Context context = yVar.f428b;
            boolean zC = aVar.c(context, str, this.e.a(context), this, 4225, executor);
            this.f420c = zC;
            if (zC) {
                this.f423g.f429c.sendMessageDelayed(this.f423g.f429c.obtainMessage(1, this.e), this.f423g.f431f);
            } else {
                this.f419b = 2;
                try {
                    y yVar2 = this.f423g;
                    yVar2.f430d.b(yVar2.f428b, this);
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
        synchronized (this.f423g.f427a) {
            try {
                this.f423g.f429c.removeMessages(1, this.e);
                this.f421d = iBinder;
                this.f422f = componentName;
                Iterator it = this.f418a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f419b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f423g.f427a) {
            try {
                this.f423g.f429c.removeMessages(1, this.e);
                this.f421d = null;
                this.f422f = componentName;
                Iterator it = this.f418a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f419b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
