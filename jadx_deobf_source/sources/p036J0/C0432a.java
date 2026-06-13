package p036J0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p024G0.AbstractC0223o;
import p024G0.ServiceConnectionC0232x;
import p046M0.C0512b;

/* JADX INFO: renamed from: J0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0432a {

    /* JADX INFO: renamed from: b */
    public static final Object f969b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C0432a f970c;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f971a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static C0432a m904a() {
        if (f970c == null) {
            synchronized (f969b) {
                try {
                    if (f970c == null) {
                        f970c = new C0432a();
                    }
                } finally {
                }
            }
        }
        C0432a c0432a = f970c;
        AbstractC0223o.m636f(c0432a);
        return c0432a;
    }

    /* JADX INFO: renamed from: b */
    public final void m905b(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof ServiceConnectionC0232x)) {
            ConcurrentHashMap concurrentHashMap = this.f971a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m906c(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i3, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((((Context) C0512b.m1049a(context).f1015g).getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof ServiceConnectionC0232x) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i3) : context.bindService(intent, i3, executor, serviceConnection);
        }
        ConcurrentHashMap concurrentHashMap = this.f971a;
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i3) : context.bindService(intent, i3, executor, serviceConnection);
            if (zBindService) {
                return zBindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }
}
