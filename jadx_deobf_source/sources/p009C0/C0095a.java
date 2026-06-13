package p009C0;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p081W0.C0805i;
import p081W0.C0813q;
import p143o.C1901k;
import p183z1.C2186g;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0095a {

    /* JADX INFO: renamed from: h */
    public static int f108h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f109i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f110j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b */
    public final Context f112b;

    /* JADX INFO: renamed from: c */
    public final C0111q f113c;

    /* JADX INFO: renamed from: d */
    public final ScheduledThreadPoolExecutor f114d;

    /* JADX INFO: renamed from: f */
    public Messenger f116f;

    /* JADX INFO: renamed from: g */
    public C0102h f117g;

    /* JADX INFO: renamed from: a */
    public final C1901k f111a = new C1901k();

    /* JADX INFO: renamed from: e */
    public final Messenger f115e = new Messenger(new HandlerC0099e(this, Looper.getMainLooper()));

    public C0095a(Context context) {
        this.f112b = context;
        this.f113c = new C0111q(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f114d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final C0813q m403a(Bundle bundle) {
        int i3;
        C0111q c0111q = this.f113c;
        int iM463c = c0111q.m463c();
        ExecutorC0112r executorC0112r = ExecutorC0112r.f160f;
        if (iM463c >= 12000000) {
            C0110p c0110pM458c = C0110p.m458c(this.f112b);
            synchronized (c0110pM458c) {
                i3 = c0110pM458c.f153f;
                c0110pM458c.f153f = i3 + 1;
            }
            return c0110pM458c.m460d(new C0108n(i3, 1, bundle, 1)).m1502i(executorC0112r, C0096b.f118f);
        }
        if (c0111q.m464d() != 0) {
            return m404b(bundle).m1503j(executorC0112r, new C2186g(this, 2, bundle));
        }
        IOException iOException = new IOException("MISSING_INSTANCEID_SERVICE");
        C0813q c0813q = new C0813q();
        c0813q.m1505l(iOException);
        return c0813q;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p081W0.C0813q m404b(android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0095a.m404b(android.os.Bundle):W0.q");
    }

    /* JADX INFO: renamed from: c */
    public final void m405c(String str, Bundle bundle) {
        synchronized (this.f111a) {
            try {
                C0805i c0805i = (C0805i) this.f111a.remove(str);
                if (c0805i != null) {
                    c0805i.m1495b(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
