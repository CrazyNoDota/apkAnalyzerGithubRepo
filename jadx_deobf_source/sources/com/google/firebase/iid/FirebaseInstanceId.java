package com.google.firebase.iid;

import android.content.SharedPreferences;
import android.os.Looper;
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
import p006B1.InterfaceC0075a;
import p009C0.C0095a;
import p010C1.C0116d;
import p010C1.InterfaceC0117e;
import p024G0.AbstractC0223o;
import p033I1.C0311x;
import p033I1.RunnableC0277I;
import p043L0.ThreadFactoryC0478a;
import p046M0.AbstractC0511a;
import p081W0.C0807k;
import p081W0.C0813q;
import p098b2.C1024a;
import p108e1.C1338n;
import p137m1.C1825g;
import p137m1.C1826h;
import p183z1.AbstractC2181b;
import p183z1.C2182c;
import p183z1.C2183d;
import p183z1.C2187h;
import p183z1.ExecutorC2180a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FirebaseInstanceId {

    /* JADX INFO: renamed from: j */
    public static C1024a f3404j;

    /* JADX INFO: renamed from: l */
    public static ScheduledThreadPoolExecutor f3406l;

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f3407a;

    /* JADX INFO: renamed from: b */
    public final C1825g f3408b;

    /* JADX INFO: renamed from: c */
    public final C0311x f3409c;

    /* JADX INFO: renamed from: d */
    public final C1338n f3410d;

    /* JADX INFO: renamed from: e */
    public final C1024a f3411e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0117e f3412f;

    /* JADX INFO: renamed from: g */
    public boolean f3413g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f3414h;

    /* JADX INFO: renamed from: i */
    public static final long f3403i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: k */
    public static final Pattern f3405k = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId(C1825g c1825g, InterfaceC0075a interfaceC0075a, InterfaceC0075a interfaceC0075a2, InterfaceC0117e interfaceC0117e) {
        c1825g.m3742a();
        C0311x c0311x = new C0311x(c1825g.f5092a, 1);
        ThreadPoolExecutor threadPoolExecutorM4024a = AbstractC2181b.m4024a();
        ThreadPoolExecutor threadPoolExecutorM4024a2 = AbstractC2181b.m4024a();
        this.f3413g = false;
        this.f3414h = new ArrayList();
        if (C0311x.m764c(c1825g) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (f3404j == null) {
                    c1825g.m3742a();
                    f3404j = new C1024a(c1825g.f5092a, 22);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3408b = c1825g;
        this.f3409c = c0311x;
        c1825g.m3742a();
        C0095a c0095a = new C0095a(c1825g.f5092a);
        C1338n c1338n = new C1338n();
        c1338n.f3502a = c1825g;
        c1338n.f3503b = c0311x;
        c1338n.f3504c = c0095a;
        c1338n.f3505d = interfaceC0075a;
        c1338n.f3506e = interfaceC0075a2;
        c1338n.f3507f = interfaceC0117e;
        this.f3410d = c1338n;
        this.f3407a = threadPoolExecutorM4024a2;
        this.f3411e = new C1024a(threadPoolExecutorM4024a);
        this.f3412f = interfaceC0117e;
    }

    /* JADX INFO: renamed from: b */
    public static Object m2942b(C0813q c0813q) throws InterruptedException {
        AbstractC0223o.m637g(c0813q, "Task must not be null");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c0813q.m1501h(ExecutorC2180a.f5861h, new C0807k(countDownLatch));
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        if (c0813q.mo1493f()) {
            return c0813q.mo1490c();
        }
        if (c0813q.f2007d) {
            throw new CancellationException("Task is already canceled");
        }
        if (c0813q.mo1492e()) {
            throw new IllegalStateException(c0813q.mo1489b());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    /* JADX INFO: renamed from: d */
    public static void m2943d(C1825g c1825g) {
        c1825g.m3742a();
        C1826h c1826h = c1825g.f5094c;
        AbstractC0223o.m634d(c1826h.f5108g, "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        c1825g.m3742a();
        String str = c1826h.f5103b;
        AbstractC0223o.m634d(str, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        c1825g.m3742a();
        String str2 = c1826h.f5102a;
        AbstractC0223o.m634d(str2, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        c1825g.m3742a();
        AbstractC0223o.m631a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        c1825g.m3742a();
        AbstractC0223o.m631a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", f3405k.matcher(str2).matches());
    }

    /* JADX INFO: renamed from: e */
    public static void m2944e(Runnable runnable, long j3) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (f3406l == null) {
                    f3406l = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0478a("FirebaseInstanceId"));
                }
                f3406l.schedule(runnable, j3, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseInstanceId getInstance(C1825g c1825g) {
        m2943d(c1825g);
        c1825g.m3742a();
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) c1825g.f5095d.mo3010a(FirebaseInstanceId.class);
        AbstractC0223o.m637g(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2945a(C0813q c0813q) throws IOException {
        try {
            return AbstractC0511a.m1025c(c0813q, 30000L, TimeUnit.MILLISECONDS);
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
                    f3404j.m2230t();
                }
            }
            throw ((IOException) cause);
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m2946c() throws IOException {
        C1825g c1825g = this.f3408b;
        String strM764c = C0311x.m764c(c1825g);
        m2943d(c1825g);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        return ((C2183d) m2945a(AbstractC0511a.m1033r(null).m1503j(this.f3407a, new C2182c(this, strM764c, "*")))).f5867a;
    }

    /* JADX INFO: renamed from: f */
    public final String m2947f() {
        try {
            f3404j.m2236z(this.f3408b.m3744f());
            return (String) m2942b(((C0116d) this.f3412f).m467c());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m2948g() {
        C1825g c1825g = this.f3408b;
        c1825g.m3742a();
        return "[DEFAULT]".equals(c1825g.f5093b) ? "" : c1825g.m3744f();
    }

    /* JADX INFO: renamed from: h */
    public final String m2949h() {
        m2943d(this.f3408b);
        C2187h c2187hM2950i = m2950i(C0311x.m764c(this.f3408b), "*");
        if (m2953l(c2187hM2950i)) {
            synchronized (this) {
                if (!this.f3413g) {
                    m2952k(0L);
                }
            }
        }
        if (c2187hM2950i != null) {
            return c2187hM2950i.f5880a;
        }
        int i3 = C2187h.f5879e;
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final C2187h m2950i(String str, String str2) {
        C2187h c2187hM4049b;
        C1024a c1024a = f3404j;
        String strM2948g = m2948g();
        synchronized (c1024a) {
            c2187hM4049b = C2187h.m4049b(((SharedPreferences) c1024a.f2902g).getString(C1024a.m2218s(strM2948g, str, str2), null));
        }
        return c2187hM4049b;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x001d, B:16:0x0029, B:18:0x002f, B:20:0x0041, B:23:0x0048, B:26:0x004d, B:28:0x0060, B:31:0x0067, B:34:0x006c, B:36:0x0079, B:37:0x007d), top: B:46:0x0003 }] */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m2951j() {
        /*
            r6 = this;
            I1.x r0 = r6.f3409c
            monitor-enter(r0)
            int r1 = r0.f689f     // Catch: java.lang.Throwable -> L27
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lc
            monitor-exit(r0)
            goto L81
        Lc:
            android.content.Context r1 = r0.f685b     // Catch: java.lang.Throwable -> L27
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
            boolean r4 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L27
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
            r0.f689f = r2     // Catch: java.lang.Throwable -> L27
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
            r0.f689f = r4     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            r1 = r4
            goto L81
        L6c:
            java.lang.String r1 = "FirebaseInstanceId"
            java.lang.String r5 = "Failed to resolve IID implementation package, falling back"
            android.util.Log.w(r1, r5)     // Catch: java.lang.Throwable -> L27
            boolean r1 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L7d
            r0.f689f = r4     // Catch: java.lang.Throwable -> L27
            r1 = r4
            goto L80
        L7d:
            r0.f689f = r2     // Catch: java.lang.Throwable -> L27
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.FirebaseInstanceId.m2951j():boolean");
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m2952k(long j3) {
        m2944e(new RunnableC0277I(this, Math.min(Math.max(30L, j3 + j3), f3403i)), j3);
        this.f3413g = true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2953l(C2187h c2187h) {
        if (c2187h != null) {
            return System.currentTimeMillis() > c2187h.f5882c + C2187h.f5878d || !this.f3409c.m765a().equals(c2187h.f5881b);
        }
        return true;
    }
}
