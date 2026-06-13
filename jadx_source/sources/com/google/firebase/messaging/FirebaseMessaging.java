package com.google.firebase.messaging;

import A1.a;
import C1.e;
import G0.o;
import I1.B;
import I1.C0032g;
import I1.C0037l;
import I1.C0039n;
import I1.C0040o;
import I1.C0042q;
import I1.F;
import I1.G;
import I1.I;
import I1.M;
import I1.RunnableC0044t;
import I1.r;
import I1.u;
import I1.v;
import I1.x;
import W0.h;
import W0.i;
import W0.q;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import e1.n;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m1.g;
import o.C0609b;
import o0.f;
import p1.j;
import x1.c;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f3268l = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static G f3269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static f f3270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f3271o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f3273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f3275d;
    public final C0037l e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f3276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadPoolExecutor f3278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f3279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f3280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3281k;

    public FirebaseMessaging(g gVar, a aVar, B1.a aVar2, B1.a aVar3, e eVar, f fVar, c cVar) {
        final int i3 = 1;
        final int i4 = 0;
        gVar.a();
        Context context = gVar.f4863a;
        final x xVar = new x(context, i4);
        gVar.a();
        C0.a aVar4 = new C0.a(gVar.f4863a);
        final n nVar = new n();
        nVar.f3353a = gVar;
        nVar.f3354b = xVar;
        nVar.f3355c = aVar4;
        nVar.f3356d = aVar2;
        nVar.e = aVar3;
        nVar.f3357f = eVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new L0.a("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new L0.a("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new L0.a("Firebase-Messaging-File-Io"));
        this.f3281k = false;
        f3270n = fVar;
        this.f3272a = gVar;
        this.f3273b = aVar;
        this.f3276f = new v(this, cVar);
        gVar.a();
        final Context context2 = gVar.f4863a;
        this.f3274c = context2;
        C0039n c0039n = new C0039n();
        this.f3280j = xVar;
        this.f3275d = nVar;
        this.e = new C0037l(executorServiceNewSingleThreadExecutor);
        this.f3277g = scheduledThreadPoolExecutor;
        this.f3278h = threadPoolExecutor;
        gVar.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c0039n);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            ((z1.f) aVar).f5608a.f3266h.add(new C0040o(this));
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: I1.p

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f625g;

            {
                this.f625g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context applicationContext;
                PackageManager packageManager;
                ApplicationInfo applicationInfo;
                Bundle bundle;
                switch (i4) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f625g;
                        if (firebaseMessaging.f3276f.b()) {
                            firebaseMessaging.k();
                        }
                        break;
                    default:
                        final Context context3 = this.f625g.f3274c;
                        Context applicationContext2 = context3.getApplicationContext();
                        if (applicationContext2 == null) {
                            applicationContext2 = context3;
                        }
                        if (!applicationContext2.getSharedPreferences("com.google.firebase.messaging", 0).getBoolean("proxy_notification_initialized", false)) {
                            try {
                                applicationContext = context3.getApplicationContext();
                                packageManager = applicationContext.getPackageManager();
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            final boolean z3 = (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled") : true;
                            if (Build.VERSION.SDK_INT < 29) {
                                M0.a.r(null);
                            } else {
                                final W0.i iVar = new W0.i();
                                new Runnable() { // from class: I1.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Context context4 = context3;
                                        W0.i iVar2 = iVar;
                                        try {
                                            if (Binder.getCallingUid() == context4.getApplicationInfo().uid) {
                                                Context applicationContext3 = context4.getApplicationContext();
                                                if (applicationContext3 == null) {
                                                    applicationContext3 = context4;
                                                }
                                                SharedPreferences.Editor editorEdit = applicationContext3.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                                                editorEdit.putBoolean("proxy_notification_initialized", true);
                                                editorEdit.apply();
                                                NotificationManager notificationManager = (NotificationManager) context4.getSystemService(NotificationManager.class);
                                                if (z3) {
                                                    notificationManager.setNotificationDelegate("com.google.android.gms");
                                                } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                                                    notificationManager.setNotificationDelegate(null);
                                                }
                                            } else {
                                                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context4.getPackageName());
                                            }
                                            iVar2.d(null);
                                        } catch (Throwable th) {
                                            iVar2.d(null);
                                            throw th;
                                        }
                                    }
                                }.run();
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new L0.a("Firebase-Messaging-Topics-Io"));
        int i5 = M.f547j;
        q qVarD = M0.a.d(scheduledThreadPoolExecutor2, new Callable() { // from class: I1.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                K k3;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                x xVar2 = xVar;
                e1.n nVar2 = nVar;
                synchronized (K.class) {
                    try {
                        WeakReference weakReference = K.f540b;
                        k3 = weakReference != null ? (K) weakReference.get() : null;
                        if (k3 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            K k4 = new K();
                            synchronized (k4) {
                                k4.f541a = E.c(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            K.f540b = new WeakReference(k4);
                            k3 = k4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new M(firebaseMessaging, xVar2, k3, nVar2, context3, scheduledThreadPoolExecutor3);
            }
        });
        this.f3279i = qVarD;
        qVarD.a(scheduledThreadPoolExecutor, new C0042q(i4, this));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: I1.p

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f625g;

            {
                this.f625g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context applicationContext;
                PackageManager packageManager;
                ApplicationInfo applicationInfo;
                Bundle bundle;
                switch (i3) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f625g;
                        if (firebaseMessaging.f3276f.b()) {
                            firebaseMessaging.k();
                        }
                        break;
                    default:
                        final Context context3 = this.f625g.f3274c;
                        Context applicationContext2 = context3.getApplicationContext();
                        if (applicationContext2 == null) {
                            applicationContext2 = context3;
                        }
                        if (!applicationContext2.getSharedPreferences("com.google.firebase.messaging", 0).getBoolean("proxy_notification_initialized", false)) {
                            try {
                                applicationContext = context3.getApplicationContext();
                                packageManager = applicationContext.getPackageManager();
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            final boolean z3 = (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled") : true;
                            if (Build.VERSION.SDK_INT < 29) {
                                M0.a.r(null);
                            } else {
                                final W0.i iVar = new W0.i();
                                new Runnable() { // from class: I1.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Context context4 = context3;
                                        W0.i iVar2 = iVar;
                                        try {
                                            if (Binder.getCallingUid() == context4.getApplicationInfo().uid) {
                                                Context applicationContext3 = context4.getApplicationContext();
                                                if (applicationContext3 == null) {
                                                    applicationContext3 = context4;
                                                }
                                                SharedPreferences.Editor editorEdit = applicationContext3.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                                                editorEdit.putBoolean("proxy_notification_initialized", true);
                                                editorEdit.apply();
                                                NotificationManager notificationManager = (NotificationManager) context4.getSystemService(NotificationManager.class);
                                                if (z3) {
                                                    notificationManager.setNotificationDelegate("com.google.android.gms");
                                                } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                                                    notificationManager.setNotificationDelegate(null);
                                                }
                                            } else {
                                                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context4.getPackageName());
                                            }
                                            iVar2.d(null);
                                        } catch (Throwable th) {
                                            iVar2.d(null);
                                            throw th;
                                        }
                                    }
                                }.run();
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    public static void c(Runnable runnable, long j3) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f3271o == null) {
                    f3271o = new ScheduledThreadPoolExecutor(1, new L0.a("TAG"));
                }
                f3271o.schedule(runnable, j3, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized FirebaseMessaging d() {
        return getInstance(g.d());
    }

    public static synchronized G e(Context context) {
        try {
            if (f3269m == null) {
                f3269m = new G(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3269m;
    }

    public static synchronized FirebaseMessaging getInstance(g gVar) {
        FirebaseMessaging firebaseMessaging;
        gVar.a();
        firebaseMessaging = (FirebaseMessaging) gVar.f4866d.a(FirebaseMessaging.class);
        o.g(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() {
        h hVarJ;
        a aVar = this.f3273b;
        if (aVar != null) {
            try {
                return (String) M0.a.b(((z1.f) aVar).b());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        F fG = g();
        if (!m(fG)) {
            return fG.f525a;
        }
        String strB = x.b(this.f3272a);
        C0037l c0037l = this.e;
        synchronized (c0037l) {
            hVarJ = (h) ((C0609b) c0037l.f618b).getOrDefault(strB, null);
            if (hVarJ == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strB);
                }
                n nVar = this.f3275d;
                hVarJ = nVar.l(nVar.r(x.b((g) nVar.f3353a), "*", new Bundle())).k(this.f3278h, new r(this, strB, fG, 0)).j((ExecutorService) c0037l.f617a, new C0032g(c0037l, 1, strB));
                ((C0609b) c0037l.f618b).put(strB, hVarJ);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strB);
            }
        }
        try {
            return (String) M0.a.b(hVarJ);
        } catch (InterruptedException | ExecutionException e3) {
            throw new IOException(e3);
        }
    }

    public final q b() {
        if (this.f3273b != null) {
            i iVar = new i();
            this.f3277g.execute(new RunnableC0044t(this, iVar, 1));
            return iVar.f1900a;
        }
        if (g() == null) {
            return M0.a.r(null);
        }
        i iVar2 = new i();
        Executors.newSingleThreadExecutor(new L0.a("Firebase-Messaging-Network-Io")).execute(new RunnableC0044t(this, iVar2, 2));
        return iVar2.f1900a;
    }

    public final String f() {
        g gVar = this.f3272a;
        gVar.a();
        return "[DEFAULT]".equals(gVar.f4864b) ? "" : gVar.f();
    }

    public final F g() {
        F fB;
        G gE = e(this.f3274c);
        String strF = f();
        String strB = x.b(this.f3272a);
        synchronized (gE) {
            fB = F.b(gE.f529a.getString(G.a(strF, strB), null));
        }
        return fB;
    }

    public final void h(String str) {
        g gVar = this.f3272a;
        gVar.a();
        String str2 = gVar.f4864b;
        if ("[DEFAULT]".equals(str2)) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                gVar.a();
                sb.append(str2);
                Log.d("FirebaseMessaging", sb.toString());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C0037l(this.f3274c).b(intent);
        }
    }

    public final void i(B b3) {
        if (TextUtils.isEmpty(b3.f508a.getString("google.to"))) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        Context context = this.f3274c;
        intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        intent.putExtras(b3.f508a);
        context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public final void j(boolean z3) {
        v vVar = this.f3276f;
        synchronized (vVar) {
            try {
                vVar.a();
                u uVar = (u) vVar.f640c;
                if (uVar != null) {
                    ((j) ((c) vVar.f639b)).c(uVar);
                    vVar.f640c = null;
                }
                g gVar = ((FirebaseMessaging) vVar.e).f3272a;
                gVar.a();
                SharedPreferences.Editor editorEdit = gVar.f4863a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z3);
                editorEdit.apply();
                if (z3) {
                    ((FirebaseMessaging) vVar.e).k();
                }
                vVar.f641d = Boolean.valueOf(z3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        a aVar = this.f3273b;
        if (aVar != null) {
            ((z1.f) aVar).f5608a.h();
        } else if (m(g())) {
            synchronized (this) {
                if (!this.f3281k) {
                    l(0L);
                }
            }
        }
    }

    public final synchronized void l(long j3) {
        c(new I(this, Math.min(Math.max(30L, 2 * j3), f3268l)), j3);
        this.f3281k = true;
    }

    public final boolean m(F f2) {
        if (f2 != null) {
            String strA = this.f3280j.a();
            if (System.currentTimeMillis() <= f2.f527c + F.f524d && strA.equals(f2.f526b)) {
                return false;
            }
        }
        return true;
    }
}
