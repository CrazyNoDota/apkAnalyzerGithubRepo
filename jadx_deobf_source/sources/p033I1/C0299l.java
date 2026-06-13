package p033I1;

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
import p004B.C0050c;
import p039K0.AbstractC0443b;
import p046M0.AbstractC0511a;
import p064R.ExecutorC0636d;
import p081W0.AbstractC0804h;
import p081W0.C0813q;
import p081W0.InterfaceC0797a;
import p143o.C1892b;

/* JADX INFO: renamed from: I1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0299l {

    /* JADX INFO: renamed from: c */
    public static final Object f653c = new Object();

    /* JADX INFO: renamed from: d */
    public static ServiceConnectionC0287T f654d;

    /* JADX INFO: renamed from: a */
    public final Object f655a;

    /* JADX INFO: renamed from: b */
    public final Object f656b;

    public C0299l(ExecutorService executorService) {
        this.f656b = new C1892b();
        this.f655a = executorService;
    }

    /* JADX INFO: renamed from: a */
    public static C0813q m750a(Context context, Intent intent, boolean z3) {
        ServiceConnectionC0287T serviceConnectionC0287T;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f653c) {
            try {
                if (f654d == null) {
                    f654d = new ServiceConnectionC0287T(context);
                }
                serviceConnectionC0287T = f654d;
            } finally {
            }
        }
        if (!z3) {
            return serviceConnectionC0287T.m740b(intent).m1502i(new ExecutorC0636d(), new C0050c(4));
        }
        if (C0271C.m685e().m692h(context)) {
            synchronized (AbstractC0284P.f602b) {
                try {
                    AbstractC0284P.m735a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        AbstractC0284P.f603c.m1471a(AbstractC0284P.f601a);
                    }
                    serviceConnectionC0287T.m740b(intent).m1500g(new C0304q(2, intent));
                } finally {
                }
            }
        } else {
            serviceConnectionC0287T.m740b(intent);
        }
        return AbstractC0511a.m1033r(-1);
    }

    /* JADX INFO: renamed from: b */
    public C0813q m751b(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        boolean zM912b = AbstractC0443b.m912b();
        final Context context = (Context) this.f655a;
        boolean z3 = zM912b && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z4 = (intent.getFlags() & 268435456) != 0;
        if (z3 && !z4) {
            return m750a(context, intent, z4);
        }
        ExecutorC0636d executorC0636d = (ExecutorC0636d) this.f656b;
        return AbstractC0511a.m1026d(executorC0636d, new Callable() { // from class: I1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                ServiceInfo serviceInfo;
                String str2;
                int i3;
                ComponentName componentNameStartService;
                Context context2 = context;
                Intent intent2 = intent;
                C0271C c0271cM685e = C0271C.m685e();
                c0271cM685e.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) c0271cM685e.f549i).offer(intent2);
                Intent intent3 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent3.setPackage(context2.getPackageName());
                synchronized (c0271cM685e) {
                    try {
                        str = (String) c0271cM685e.f546f;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(intent3, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else {
                                if (context2.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                    if (str2.startsWith(".")) {
                                        c0271cM685e.f546f = context2.getPackageName() + serviceInfo.name;
                                    } else {
                                        c0271cM685e.f546f = serviceInfo.name;
                                    }
                                    str = (String) c0271cM685e.f546f;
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
                    if (c0271cM685e.m692h(context2)) {
                        componentNameStartService = AbstractC0284P.m737c(context2, intent3);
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
        }).m1503j(executorC0636d, new InterfaceC0797a() { // from class: I1.k
            @Override // p081W0.InterfaceC0797a
            /* JADX INFO: renamed from: m */
            public final Object mo156m(AbstractC0804h abstractC0804h) {
                if (!AbstractC0443b.m912b() || ((Integer) abstractC0804h.mo1490c()).intValue() != 402) {
                    return abstractC0804h;
                }
                return C0299l.m750a(context, intent, z4).m1502i(new ExecutorC0636d(), new C0050c(3));
            }
        });
    }

    public C0299l(Context context) {
        this.f655a = context;
        this.f656b = new ExecutorC0636d();
    }
}
