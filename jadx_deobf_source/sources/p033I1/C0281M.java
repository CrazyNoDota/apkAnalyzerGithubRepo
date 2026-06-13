package p033I1;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p046M0.AbstractC0511a;
import p081W0.C0805i;
import p081W0.C0813q;
import p108e1.C1338n;
import p143o.C1892b;

/* JADX INFO: renamed from: I1.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0281M {

    /* JADX INFO: renamed from: i */
    public static final long f581i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f582j = 0;

    /* JADX INFO: renamed from: a */
    public final Context f583a;

    /* JADX INFO: renamed from: b */
    public final C0311x f584b;

    /* JADX INFO: renamed from: c */
    public final C1338n f585c;

    /* JADX INFO: renamed from: d */
    public final FirebaseMessaging f586d;

    /* JADX INFO: renamed from: f */
    public final ScheduledThreadPoolExecutor f588f;

    /* JADX INFO: renamed from: h */
    public final C0279K f590h;

    /* JADX INFO: renamed from: e */
    public final C1892b f587e = new C1892b();

    /* JADX INFO: renamed from: g */
    public boolean f589g = false;

    public C0281M(FirebaseMessaging firebaseMessaging, C0311x c0311x, C0279K c0279k, C1338n c1338n, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f586d = firebaseMessaging;
        this.f584b = c0311x;
        this.f590h = c0279k;
        this.f585c = c1338n;
        this.f583a = context;
        this.f588f = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public static void m722a(C0813q c0813q) throws IOException {
        try {
            AbstractC0511a.m1025c(c0813q, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e3);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m723b(String str) throws IOException {
        String strM2960a = this.f586d.m2960a();
        C1338n c1338n = this.f585c;
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        m722a(c1338n.m3018l(c1338n.m3023r(strM2960a, "/topics/" + str, bundle)));
    }

    /* JADX INFO: renamed from: c */
    public final void m724c(String str) throws IOException {
        String strM2960a = this.f586d.m2960a();
        C1338n c1338n = this.f585c;
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        m722a(c1338n.m3018l(c1338n.m3023r(strM2960a, "/topics/" + str, bundle)));
    }

    /* JADX INFO: renamed from: d */
    public final C0813q m725d(C0278J c0278j) {
        ArrayDeque arrayDeque;
        C0279K c0279k = this.f590h;
        synchronized (c0279k) {
            C0273E c0273e = c0279k.f575a;
            String str = c0278j.f573c;
            c0273e.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) c0273e.f555i)) {
                synchronized (((ArrayDeque) c0273e.f556j)) {
                    if (((ArrayDeque) c0273e.f556j).add(str)) {
                        ((ScheduledThreadPoolExecutor) c0273e.f557k).execute(new RunnableC0272D(0, c0273e));
                    }
                }
            }
        }
        C0805i c0805i = new C0805i();
        synchronized (this.f587e) {
            try {
                String str2 = c0278j.f573c;
                if (this.f587e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.f587e.getOrDefault(str2, null);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f587e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c0805i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0805i.f1990a;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m726e(boolean z3) {
        this.f589g = z3;
    }

    /* JADX INFO: renamed from: f */
    public final void m727f() {
        boolean z3;
        if (this.f590h.m721a() != null) {
            synchronized (this) {
                z3 = this.f589g;
            }
            if (z3) {
                return;
            }
            m729h(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m728g() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.C0281M.m728g():boolean");
    }

    /* JADX INFO: renamed from: h */
    public final void m729h(long j3) {
        long jMin = Math.min(Math.max(30L, 2 * j3), f581i);
        this.f588f.schedule(new RunnableC0283O(this, this.f583a, this.f584b, jMin), j3, TimeUnit.SECONDS);
        m726e(true);
    }
}
