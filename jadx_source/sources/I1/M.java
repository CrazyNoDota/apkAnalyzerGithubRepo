package I1;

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
import o.C0609b;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f546i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f547j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1.n f550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FirebaseMessaging f551d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f552f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f554h;
    public final C0609b e = new C0609b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f553g = false;

    public M(FirebaseMessaging firebaseMessaging, x xVar, K k3, e1.n nVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f551d = firebaseMessaging;
        this.f549b = xVar;
        this.f554h = k3;
        this.f550c = nVar;
        this.f548a = context;
        this.f552f = scheduledThreadPoolExecutor;
    }

    public static void a(W0.q qVar) throws IOException {
        try {
            M0.a.c(qVar, 30L, TimeUnit.SECONDS);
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

    public final void b(String str) throws IOException {
        String strA = this.f551d.a();
        e1.n nVar = this.f550c;
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(nVar.l(nVar.r(strA, "/topics/" + str, bundle)));
    }

    public final void c(String str) throws IOException {
        String strA = this.f551d.a();
        e1.n nVar = this.f550c;
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(nVar.l(nVar.r(strA, "/topics/" + str, bundle)));
    }

    public final W0.q d(J j3) {
        ArrayDeque arrayDeque;
        K k3 = this.f554h;
        synchronized (k3) {
            E e = k3.f541a;
            String str = j3.f539c;
            e.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) e.f521i)) {
                synchronized (((ArrayDeque) e.f522j)) {
                    if (((ArrayDeque) e.f522j).add(str)) {
                        ((ScheduledThreadPoolExecutor) e.f523k).execute(new D(0, e));
                    }
                }
            }
        }
        W0.i iVar = new W0.i();
        synchronized (this.e) {
            try {
                String str2 = j3.f539c;
                if (this.e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.e.getOrDefault(str2, null);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar.f1900a;
    }

    public final synchronized void e(boolean z3) {
        this.f553g = z3;
    }

    public final void f() {
        boolean z3;
        if (this.f554h.a() != null) {
            synchronized (this) {
                z3 = this.f553g;
            }
            if (z3) {
                return;
            }
            h(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.M.g():boolean");
    }

    public final void h(long j3) {
        long jMin = Math.min(Math.max(30L, 2 * j3), f546i);
        this.f552f.schedule(new O(this, this.f548a, this.f549b, jMin), j3, TimeUnit.SECONDS);
        e(true);
    }
}
