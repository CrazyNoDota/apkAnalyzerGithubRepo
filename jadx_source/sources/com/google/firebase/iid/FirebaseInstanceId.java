package com.google.firebase.iid;

import B1.a;
import C1.e;
import G0.o;
import I1.I;
import I1.x;
import W0.k;
import W0.q;
import android.content.SharedPreferences;
import android.os.Looper;
import b2.C0184a;
import e1.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import m1.g;
import m1.h;
import z1.b;
import z1.c;
import z1.d;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FirebaseInstanceId {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C0184a f3257j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f3259l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f3260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f3262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f3263d;
    public final C0184a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f3264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f3256i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f3258k = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId(g gVar, a aVar, a aVar2, e eVar) {
        gVar.a();
        x xVar = new x(gVar.f4863a, 1);
        ThreadPoolExecutor threadPoolExecutorA = b.a();
        ThreadPoolExecutor threadPoolExecutorA2 = b.a();
        this.f3265g = false;
        this.f3266h = new ArrayList();
        if (x.c(gVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (f3257j == null) {
                    gVar.a();
                    f3257j = new C0184a(gVar.f4863a, 22);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3261b = gVar;
        this.f3262c = xVar;
        gVar.a();
        C0.a aVar3 = new C0.a(gVar.f4863a);
        n nVar = new n();
        nVar.f3353a = gVar;
        nVar.f3354b = xVar;
        nVar.f3355c = aVar3;
        nVar.f3356d = aVar;
        nVar.e = aVar2;
        nVar.f3357f = eVar;
        this.f3263d = nVar;
        this.f3260a = threadPoolExecutorA2;
        this.e = new C0184a(threadPoolExecutorA);
        this.f3264f = eVar;
    }

    public static Object b(q qVar) throws InterruptedException {
        o.g(qVar, "Task must not be null");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        qVar.h(z1.a.f5597h, new k(countDownLatch));
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        if (qVar.f()) {
            return qVar.c();
        }
        if (qVar.f1917d) {
            throw new CancellationException("Task is already canceled");
        }
        if (qVar.e()) {
            throw new IllegalStateException(qVar.b());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    public static void d(g gVar) {
        gVar.a();
        h hVar = gVar.f4865c;
        o.d(hVar.f4877g, "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        gVar.a();
        String str = hVar.f4873b;
        o.d(str, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        gVar.a();
        String str2 = hVar.f4872a;
        o.d(str2, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        gVar.a();
        o.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        gVar.a();
        o.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", f3258k.matcher(str2).matches());
    }

    public static void e(Runnable runnable, long j3) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (f3259l == null) {
                    f3259l = new ScheduledThreadPoolExecutor(1, new L0.a("FirebaseInstanceId"));
                }
                f3259l.schedule(runnable, j3, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseInstanceId getInstance(g gVar) {
        d(gVar);
        gVar.a();
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) gVar.f4866d.a(FirebaseInstanceId.class);
        o.g(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public final Object a(q qVar) throws IOException {
        try {
            return M0.a.c(qVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e);
            }
            if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                synchronized (this) {
                    f3257j.t();
                }
            }
            throw ((IOException) cause);
        }
    }

    public final String c() throws IOException {
        g gVar = this.f3261b;
        String strC = x.c(gVar);
        d(gVar);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        return ((d) a(M0.a.r(null).j(this.f3260a, new c(this, strC, "*")))).f5603a;
    }

    public final String f() {
        try {
            f3257j.z(this.f3261b.f());
            return (String) b(((C1.d) this.f3264f).c());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    public final String g() {
        g gVar = this.f3261b;
        gVar.a();
        return "[DEFAULT]".equals(gVar.f4864b) ? "" : gVar.f();
    }

    public final String h() {
        d(this.f3261b);
        z1.h hVarI = i(x.c(this.f3261b), "*");
        if (l(hVarI)) {
            synchronized (this) {
                if (!this.f3265g) {
                    k(0L);
                }
            }
        }
        if (hVarI != null) {
            return hVarI.f5615a;
        }
        int i3 = z1.h.e;
        return null;
    }

    public final z1.h i(String str, String str2) {
        z1.h hVarB;
        C0184a c0184a = f3257j;
        String strG = g();
        synchronized (c0184a) {
            hVarB = z1.h.b(((SharedPreferences) c0184a.f2767g).getString(C0184a.s(strG, str, str2), null));
        }
        return hVarB;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x001d, B:16:0x0029, B:18:0x002f, B:20:0x0041, B:23:0x0048, B:26:0x004d, B:28:0x0060, B:31:0x0067, B:34:0x006c, B:36:0x0079, B:37:0x007d), top: B:46:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j() {
        /*
            r6 = this;
            I1.x r0 = r6.f3262c
            monitor-enter(r0)
            int r1 = r0.f649f     // Catch: java.lang.Throwable -> L27
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lc
            monitor-exit(r0)
            goto L81
        Lc:
            android.content.Context r1 = r0.f646b     // Catch: java.lang.Throwable -> L27
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L27
            java.lang.String r4 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r5 = "com.google.android.gms"
            int r4 = r1.checkPermission(r4, r5)     // Catch: java.lang.Throwable -> L27
            r5 = -1
            if (r4 != r5) goto L29
            java.lang.String r1 = "FirebaseInstanceId"
            java.lang.String r4 = "Google Play services missing or without correct permission."
            android.util.Log.e(r1, r4)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            r1 = r3
            goto L81
        L27:
            r1 = move-exception
            goto L86
        L29:
            boolean r4 = K0.b.b()     // Catch: java.lang.Throwable -> L27
            if (r4 != 0) goto L4d
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = "com.google.android.c2dm.intent.REGISTER"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = "com.google.android.gms"
            r4.setPackage(r5)     // Catch: java.lang.Throwable -> L27
            java.util.List r4 = r1.queryIntentServices(r4, r3)     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L4d
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L27
            if (r4 > 0) goto L48
            goto L4d
        L48:
            r0.f649f = r2     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            r1 = r2
            goto L81
        L4d:
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = "com.google.iid.TOKEN_REQUEST"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = "com.google.android.gms"
            r4.setPackage(r5)     // Catch: java.lang.Throwable -> L27
            java.util.List r1 = r1.queryBroadcastReceivers(r4, r3)     // Catch: java.lang.Throwable -> L27
            r4 = 2
            if (r1 == 0) goto L6c
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L27
            if (r1 > 0) goto L67
            goto L6c
        L67:
            r0.f649f = r4     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            r1 = r4
            goto L81
        L6c:
            java.lang.String r1 = "FirebaseInstanceId"
            java.lang.String r5 = "Failed to resolve IID implementation package, falling back"
            android.util.Log.w(r1, r5)     // Catch: java.lang.Throwable -> L27
            boolean r1 = K0.b.b()     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L7d
            r0.f649f = r4     // Catch: java.lang.Throwable -> L27
            r1 = r4
            goto L80
        L7d:
            r0.f649f = r2     // Catch: java.lang.Throwable -> L27
            r1 = r2
        L80:
            monitor-exit(r0)
        L81:
            if (r1 == 0) goto L84
            goto L85
        L84:
            r2 = r3
        L85:
            return r2
        L86:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.FirebaseInstanceId.j():boolean");
    }

    public final synchronized void k(long j3) {
        e(new I(this, Math.min(Math.max(30L, j3 + j3), f3256i)), j3);
        this.f3265g = true;
    }

    public final boolean l(z1.h hVar) {
        if (hVar != null) {
            return System.currentTimeMillis() > hVar.f5617c + z1.h.f5614d || !this.f3262c.a().equals(hVar.f5616b);
        }
        return true;
    }
}
