package I1;

import B.C0002c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import o.C0609b;

/* JADX INFO: renamed from: I1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0037l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f615c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static T f616d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f618b;

    public C0037l(ExecutorService executorService) {
        this.f618b = new C0609b();
        this.f617a = executorService;
    }

    public static W0.q a(Context context, Intent intent, boolean z3) {
        T t3;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f615c) {
            try {
                if (f616d == null) {
                    f616d = new T(context);
                }
                t3 = f616d;
            } finally {
            }
        }
        if (!z3) {
            return t3.b(intent).i(new R.d(), new C0002c(4));
        }
        if (C.e().h(context)) {
            synchronized (P.f566b) {
                try {
                    P.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        P.f567c.a(P.f565a);
                    }
                    t3.b(intent).g(new C0042q(2, intent));
                } finally {
                }
            }
        } else {
            t3.b(intent);
        }
        return M0.a.r(-1);
    }

    public W0.q b(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        boolean zB = K0.b.b();
        final Context context = (Context) this.f617a;
        boolean z3 = zB && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z4 = (intent.getFlags() & 268435456) != 0;
        if (z3 && !z4) {
            return a(context, intent, z4);
        }
        R.d dVar = (R.d) this.f618b;
        return M0.a.d(dVar, new Callable() { // from class: I1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                ServiceInfo serviceInfo;
                String str2;
                int i3;
                ComponentName componentNameStartService;
                Context context2 = context;
                Intent intent2 = intent;
                C cE = C.e();
                cE.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) cE.f515i).offer(intent2);
                Intent intent3 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent3.setPackage(context2.getPackageName());
                synchronized (cE) {
                    try {
                        str = (String) cE.f512f;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(intent3, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else {
                                if (context2.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                    if (str2.startsWith(".")) {
                                        cE.f512f = context2.getPackageName() + serviceInfo.name;
                                    } else {
                                        cE.f512f = serviceInfo.name;
                                    }
                                    str = (String) cE.f512f;
                                }
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            }
                            str = null;
                        }
                    } finally {
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent3.setClassName(context2.getPackageName(), str);
                }
                try {
                    if (cE.h(context2)) {
                        componentNameStartService = P.c(context2, intent3);
                    } else {
                        componentNameStartService = context2.startService(intent3);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i3 = 404;
                    } else {
                        i3 = -1;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i3 = 402;
                } catch (SecurityException e3) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e3);
                    i3 = 401;
                }
                return Integer.valueOf(i3);
            }
        }).j(dVar, new W0.a() { // from class: I1.k
            @Override // W0.a
            public final Object m(W0.h hVar) {
                if (!K0.b.b() || ((Integer) hVar.c()).intValue() != 402) {
                    return hVar;
                }
                return C0037l.a(context, intent, z4).i(new R.d(), new C0002c(3));
            }
        });
    }

    public C0037l(Context context) {
        this.f617a = context;
        this.f618b = new R.d();
    }
}
