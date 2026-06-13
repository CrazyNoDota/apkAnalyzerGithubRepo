package com.google.firebase.messaging;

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
import p002A1.InterfaceC0002a;
import p006B1.InterfaceC0075a;
import p009C0.C0095a;
import p010C1.InterfaceC0117e;
import p024G0.AbstractC0223o;
import p033I1.C0270B;
import p033I1.C0274F;
import p033I1.C0275G;
import p033I1.C0281M;
import p033I1.C0294g;
import p033I1.C0299l;
import p033I1.C0301n;
import p033I1.C0302o;
import p033I1.C0304q;
import p033I1.C0305r;
import p033I1.C0308u;
import p033I1.C0309v;
import p033I1.C0311x;
import p033I1.RunnableC0277I;
import p033I1.RunnableC0307t;
import p043L0.ThreadFactoryC0478a;
import p046M0.AbstractC0511a;
import p081W0.AbstractC0804h;
import p081W0.C0805i;
import p081W0.C0813q;
import p108e1.C1338n;
import p137m1.C1825g;
import p143o.C1892b;
import p144o0.InterfaceC1908f;
import p149p1.C1934j;
import p177x1.InterfaceC2146c;
import p183z1.C2185f;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: l */
    public static final long f3416l = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: m */
    public static C0275G f3417m;

    /* JADX INFO: renamed from: n */
    public static InterfaceC1908f f3418n;

    /* JADX INFO: renamed from: o */
    public static ScheduledThreadPoolExecutor f3419o;

    /* JADX INFO: renamed from: a */
    public final C1825g f3420a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0002a f3421b;

    /* JADX INFO: renamed from: c */
    public final Context f3422c;

    /* JADX INFO: renamed from: d */
    public final C1338n f3423d;

    /* JADX INFO: renamed from: e */
    public final C0299l f3424e;

    /* JADX INFO: renamed from: f */
    public final C0309v f3425f;

    /* JADX INFO: renamed from: g */
    public final ScheduledThreadPoolExecutor f3426g;

    /* JADX INFO: renamed from: h */
    public final ThreadPoolExecutor f3427h;

    /* JADX INFO: renamed from: i */
    public final C0813q f3428i;

    /* JADX INFO: renamed from: j */
    public final C0311x f3429j;

    /* JADX INFO: renamed from: k */
    public boolean f3430k;

    public FirebaseMessaging(C1825g c1825g, InterfaceC0002a interfaceC0002a, InterfaceC0075a interfaceC0075a, InterfaceC0075a interfaceC0075a2, InterfaceC0117e interfaceC0117e, InterfaceC1908f interfaceC1908f, InterfaceC2146c interfaceC2146c) {
        final int i3 = 1;
        final int i4 = 0;
        c1825g.m3742a();
        Context context = c1825g.f5092a;
        final C0311x c0311x = new C0311x(context, i4);
        c1825g.m3742a();
        C0095a c0095a = new C0095a(c1825g.f5092a);
        final C1338n c1338n = new C1338n();
        c1338n.f3502a = c1825g;
        c1338n.f3503b = c0311x;
        c1338n.f3504c = c0095a;
        c1338n.f3505d = interfaceC0075a;
        c1338n.f3506e = interfaceC0075a2;
        c1338n.f3507f = interfaceC0117e;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0478a("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0478a("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0478a("Firebase-Messaging-File-Io"));
        this.f3430k = false;
        f3418n = interfaceC1908f;
        this.f3420a = c1825g;
        this.f3421b = interfaceC0002a;
        this.f3425f = new C0309v(this, interfaceC2146c);
        c1825g.m3742a();
        final Context context2 = c1825g.f5092a;
        this.f3422c = context2;
        C0301n c0301n = new C0301n();
        this.f3429j = c0311x;
        this.f3423d = c1338n;
        this.f3424e = new C0299l(executorServiceNewSingleThreadExecutor);
        this.f3426g = scheduledThreadPoolExecutor;
        this.f3427h = threadPoolExecutor;
        c1825g.m3742a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c0301n);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (interfaceC0002a != null) {
            ((C2185f) interfaceC0002a).f5872a.f3414h.add(new C0302o(this));
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: I1.p

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ FirebaseMessaging f663g;

            {
                this.f663g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context applicationContext;
                PackageManager packageManager;
                ApplicationInfo applicationInfo;
                Bundle bundle;
                switch (i4) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f663g;
                        if (firebaseMessaging.f3425f.m760b()) {
                            firebaseMessaging.m2967k();
                        }
                        break;
                    default:
                        final Context context3 = this.f663g.f3422c;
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
                                AbstractC0511a.m1033r(null);
                            } else {
                                final C0805i c0805i = new C0805i();
                                new Runnable() { // from class: I1.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Context context4 = context3;
                                        C0805i c0805i2 = c0805i;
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
                                            c0805i2.m1497d(null);
                                        } catch (Throwable th) {
                                            c0805i2.m1497d(null);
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
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0478a("Firebase-Messaging-Topics-Io"));
        int i5 = C0281M.f582j;
        C0813q c0813qM1026d = AbstractC0511a.m1026d(scheduledThreadPoolExecutor2, new Callable() { // from class: I1.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0279K c0279k;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                C0311x c0311x2 = c0311x;
                C1338n c1338n2 = c1338n;
                synchronized (C0279K.class) {
                    try {
                        WeakReference weakReference = C0279K.f574b;
                        c0279k = weakReference != null ? (C0279K) weakReference.get() : null;
                        if (c0279k == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            C0279K c0279k2 = new C0279K();
                            synchronized (c0279k2) {
                                c0279k2.f575a = C0273E.m701c(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            C0279K.f574b = new WeakReference(c0279k2);
                            c0279k = c0279k2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new C0281M(firebaseMessaging, c0311x2, c0279k, c1338n2, context3, scheduledThreadPoolExecutor3);
            }
        });
        this.f3428i = c0813qM1026d;
        c0813qM1026d.mo1488a(scheduledThreadPoolExecutor, new C0304q(i4, this));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: I1.p

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ FirebaseMessaging f663g;

            {
                this.f663g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Context applicationContext;
                PackageManager packageManager;
                ApplicationInfo applicationInfo;
                Bundle bundle;
                switch (i3) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f663g;
                        if (firebaseMessaging.f3425f.m760b()) {
                            firebaseMessaging.m2967k();
                        }
                        break;
                    default:
                        final Context context3 = this.f663g.f3422c;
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
                                AbstractC0511a.m1033r(null);
                            } else {
                                final C0805i c0805i = new C0805i();
                                new Runnable() { // from class: I1.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Context context4 = context3;
                                        C0805i c0805i2 = c0805i;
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
                                            c0805i2.m1497d(null);
                                        } catch (Throwable th) {
                                            c0805i2.m1497d(null);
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

    /* JADX INFO: renamed from: c */
    public static void m2957c(Runnable runnable, long j3) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f3419o == null) {
                    f3419o = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0478a("TAG"));
                }
                f3419o.schedule(runnable, j3, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized FirebaseMessaging m2958d() {
        return getInstance(C1825g.m3738d());
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C0275G m2959e(Context context) {
        try {
            if (f3417m == null) {
                f3417m = new C0275G(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3417m;
    }

    public static synchronized FirebaseMessaging getInstance(C1825g c1825g) {
        FirebaseMessaging firebaseMessaging;
        c1825g.m3742a();
        firebaseMessaging = (FirebaseMessaging) c1825g.f5095d.mo3010a(FirebaseMessaging.class);
        AbstractC0223o.m637g(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: a */
    public final String m2960a() {
        AbstractC0804h abstractC0804hM1503j;
        InterfaceC0002a interfaceC0002a = this.f3421b;
        if (interfaceC0002a != null) {
            try {
                return (String) AbstractC0511a.m1024b(((C2185f) interfaceC0002a).m4026b());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        C0274F c0274fM2963g = m2963g();
        if (!m2969m(c0274fM2963g)) {
            return c0274fM2963g.f559a;
        }
        String strM763b = C0311x.m763b(this.f3420a);
        C0299l c0299l = this.f3424e;
        synchronized (c0299l) {
            abstractC0804hM1503j = (AbstractC0804h) ((C1892b) c0299l.f656b).getOrDefault(strM763b, null);
            if (abstractC0804hM1503j == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strM763b);
                }
                C1338n c1338n = this.f3423d;
                abstractC0804hM1503j = c1338n.m3018l(c1338n.m3023r(C0311x.m763b((C1825g) c1338n.f3502a), "*", new Bundle())).m1504k(this.f3427h, new C0305r(this, strM763b, c0274fM2963g, 0)).m1503j((ExecutorService) c0299l.f655a, new C0294g(c0299l, 1, strM763b));
                ((C1892b) c0299l.f656b).put(strM763b, abstractC0804hM1503j);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strM763b);
            }
        }
        try {
            return (String) AbstractC0511a.m1024b(abstractC0804hM1503j);
        } catch (InterruptedException | ExecutionException e3) {
            throw new IOException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0813q m2961b() {
        if (this.f3421b != null) {
            C0805i c0805i = new C0805i();
            this.f3426g.execute(new RunnableC0307t(this, c0805i, 1));
            return c0805i.f1990a;
        }
        if (m2963g() == null) {
            return AbstractC0511a.m1033r(null);
        }
        C0805i c0805i2 = new C0805i();
        Executors.newSingleThreadExecutor(new ThreadFactoryC0478a("Firebase-Messaging-Network-Io")).execute(new RunnableC0307t(this, c0805i2, 2));
        return c0805i2.f1990a;
    }

    /* JADX INFO: renamed from: f */
    public final String m2962f() {
        C1825g c1825g = this.f3420a;
        c1825g.m3742a();
        return "[DEFAULT]".equals(c1825g.f5093b) ? "" : c1825g.m3744f();
    }

    /* JADX INFO: renamed from: g */
    public final C0274F m2963g() {
        C0274F c0274fM709b;
        C0275G c0275gM2959e = m2959e(this.f3422c);
        String strM2962f = m2962f();
        String strM763b = C0311x.m763b(this.f3420a);
        synchronized (c0275gM2959e) {
            c0274fM709b = C0274F.m709b(c0275gM2959e.f563a.getString(C0275G.m710a(strM2962f, strM763b), null));
        }
        return c0274fM709b;
    }

    /* JADX INFO: renamed from: h */
    public final void m2964h(String str) {
        C1825g c1825g = this.f3420a;
        c1825g.m3742a();
        String str2 = c1825g.f5093b;
        if ("[DEFAULT]".equals(str2)) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                c1825g.m3742a();
                sb.append(str2);
                Log.d("FirebaseMessaging", sb.toString());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C0299l(this.f3422c).m751b(intent);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2965i(C0270B c0270b) {
        if (TextUtils.isEmpty(c0270b.f542a.getString("google.to"))) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        Context context = this.f3422c;
        intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        intent.putExtras(c0270b.f542a);
        context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    /* JADX INFO: renamed from: j */
    public final void m2966j(boolean z3) {
        C0309v c0309v = this.f3425f;
        synchronized (c0309v) {
            try {
                c0309v.m759a();
                C0308u c0308u = (C0308u) c0309v.f678c;
                if (c0308u != null) {
                    ((C1934j) ((InterfaceC2146c) c0309v.f677b)).m3805c(c0308u);
                    c0309v.f678c = null;
                }
                C1825g c1825g = ((FirebaseMessaging) c0309v.f680e).f3420a;
                c1825g.m3742a();
                SharedPreferences.Editor editorEdit = c1825g.f5092a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z3);
                editorEdit.apply();
                if (z3) {
                    ((FirebaseMessaging) c0309v.f680e).m2967k();
                }
                c0309v.f679d = Boolean.valueOf(z3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2967k() {
        InterfaceC0002a interfaceC0002a = this.f3421b;
        if (interfaceC0002a != null) {
            ((C2185f) interfaceC0002a).f5872a.m2949h();
        } else if (m2969m(m2963g())) {
            synchronized (this) {
                if (!this.f3430k) {
                    m2968l(0L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m2968l(long j3) {
        m2957c(new RunnableC0277I(this, Math.min(Math.max(30L, 2 * j3), f3416l)), j3);
        this.f3430k = true;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2969m(C0274F c0274f) {
        if (c0274f != null) {
            String strM765a = this.f3429j.m765a();
            if (System.currentTimeMillis() <= c0274f.f561c + C0274F.f558d && strM765a.equals(c0274f.f560b)) {
                return false;
            }
        }
        return true;
    }
}
