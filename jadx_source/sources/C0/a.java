package C0;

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
import o.C0618k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f102j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f106d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f108g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0618k f103a = new C0618k();
    public final Messenger e = new Messenger(new e(this, Looper.getMainLooper()));

    public a(Context context) {
        this.f104b = context;
        this.f105c = new q(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f106d = scheduledThreadPoolExecutor;
    }

    public final W0.q a(Bundle bundle) {
        int i3;
        q qVar = this.f105c;
        int iC = qVar.c();
        r rVar = r.f149f;
        if (iC >= 12000000) {
            p pVarC = p.c(this.f104b);
            synchronized (pVarC) {
                i3 = pVarC.f142f;
                pVarC.f142f = i3 + 1;
            }
            return pVarC.d(new n(i3, 1, bundle, 1)).i(rVar, b.f109f);
        }
        if (qVar.d() != 0) {
            return b(bundle).j(rVar, new z1.g(this, 2, bundle));
        }
        IOException iOException = new IOException("MISSING_INSTANCEID_SERVICE");
        W0.q qVar2 = new W0.q();
        qVar2.l(iOException);
        return qVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final W0.q b(android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.a.b(android.os.Bundle):W0.q");
    }

    public final void c(String str, Bundle bundle) {
        synchronized (this.f103a) {
            try {
                W0.i iVar = (W0.i) this.f103a.remove(str);
                if (iVar != null) {
                    iVar.b(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
