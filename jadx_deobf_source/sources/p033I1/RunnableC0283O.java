package p033I1;

import android.content.Context;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: I1.O */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0283O implements Runnable {

    /* JADX INFO: renamed from: k */
    public static final Object f593k = new Object();

    /* JADX INFO: renamed from: l */
    public static Boolean f594l;

    /* JADX INFO: renamed from: m */
    public static Boolean f595m;

    /* JADX INFO: renamed from: f */
    public final Context f596f;

    /* JADX INFO: renamed from: g */
    public final C0311x f597g;

    /* JADX INFO: renamed from: h */
    public final PowerManager.WakeLock f598h;

    /* JADX INFO: renamed from: i */
    public final C0281M f599i;

    /* JADX INFO: renamed from: j */
    public final long f600j;

    public RunnableC0283O(C0281M c0281m, Context context, C0311x c0311x, long j3) {
        this.f599i = c0281m;
        this.f596f = context;
        this.f600j = j3;
        this.f597g = c0311x;
        this.f598h = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m731a(Context context) {
        boolean zBooleanValue;
        synchronized (f593k) {
            try {
                Boolean bool = f595m;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m732b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f595m = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m732b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z3 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z3 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m733c(Context context) {
        boolean zBooleanValue;
        synchronized (f593k) {
            try {
                Boolean bool = f594l;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m732b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f594l = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m734d() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.f596f     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.RunnableC0283O.m734d():boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0281M c0281m = this.f599i;
        Context context = this.f596f;
        boolean zM733c = m733c(context);
        PowerManager.WakeLock wakeLock = this.f598h;
        if (zM733c) {
            wakeLock.acquire(AbstractC0293f.f635a);
        }
        try {
            try {
                c0281m.m726e(true);
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                c0281m.m726e(false);
                if (!m733c(context)) {
                    return;
                }
            }
            if (!this.f597g.m767e()) {
                c0281m.m726e(false);
                if (m733c(context)) {
                    try {
                        wakeLock.release();
                        return;
                    } catch (RuntimeException unused) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        return;
                    }
                }
                return;
            }
            if (m731a(context) && !m734d()) {
                new C0282N(this, this).m730a();
                if (m733c(context)) {
                    try {
                        wakeLock.release();
                        return;
                    } catch (RuntimeException unused2) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        return;
                    }
                }
                return;
            }
            if (c0281m.m728g()) {
                c0281m.m726e(false);
            } else {
                c0281m.m729h(this.f600j);
            }
            if (!m733c(context)) {
                return;
            }
            try {
                wakeLock.release();
            } catch (RuntimeException unused3) {
                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
            }
        } catch (Throwable th) {
            if (m733c(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
