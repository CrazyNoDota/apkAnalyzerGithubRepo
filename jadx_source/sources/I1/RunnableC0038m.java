package I1;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import g2.C0336c;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import k.d0;
import m2.C0557C;
import m2.C0568N;
import m2.C0577d;
import m2.C0588o;
import m2.C0590q;
import m2.C0596w;
import q1.ThreadFactoryC0641a;
import q2.AbstractC0646e;

/* JADX INFO: renamed from: I1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0038m implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f621h;

    public /* synthetic */ RunnableC0038m(Intent intent, CountDownLatch countDownLatch) {
        this.f619f = 5;
        this.f621h = intent;
        this.f620g = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0568N c0568n;
        int i3 = 0;
        switch (this.f619f) {
            case 0:
                Intent intent = (Intent) this.f621h;
                ((C0039n) this.f620g).getClass();
                C0039n.a(intent);
                return;
            case 1:
                W0.i iVar = (W0.i) this.f621h;
                try {
                    iVar.b(((w) this.f620g).a());
                    return;
                } catch (Exception e) {
                    iVar.a(e);
                    return;
                }
            case 2:
                ((M1.c) ((M1.c) this.f620g).f1161b).b(this.f621h);
                return;
            case 3:
                ((ProfileInstallerInitializer) this.f620g).getClass();
                (Build.VERSION.SDK_INT >= 28 ? R.j.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new R.g((Context) this.f621h, i3), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 4:
                String str = (String) this.f620g;
                W0.i iVar2 = (W0.i) this.f621h;
                HashMap map = C0336c.f3474h;
                try {
                    try {
                        m1.g.e(str).b();
                        break;
                    } catch (IllegalStateException unused) {
                    }
                    iVar2.b(null);
                    return;
                } catch (Exception e3) {
                    iVar2.a(e3);
                    return;
                }
            case 5:
                FlutterFirebaseMessagingBackgroundService.f3934n.p((Intent) this.f621h, (CountDownLatch) this.f620g);
                return;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                C0590q c0590q = new C0590q(i3);
                C0596w c0596w = (C0596w) this.f620g;
                C0588o c0588o = c0596w.f5022b;
                String str2 = (String) this.f621h;
                A2.i.e(str2, "messageArg");
                E e4 = c0588o.f5001a;
                e4.getClass();
                if (((C0577d) e4.f520h).d(c0596w)) {
                    new C((b2.g) e4.f519g, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", e4.d(), (G0.f) null).o(AbstractC0646e.N(c0596w, str2), new C0557C(3, c0590q));
                    return;
                } else {
                    d0.g("missing-instance-error", "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager.", "");
                    return;
                }
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                p1.n nVar = (p1.n) this.f620g;
                B1.a aVar = (B1.a) this.f621h;
                if (nVar.f5156b != p1.n.f5154d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (nVar) {
                    c0568n = nVar.f5155a;
                    nVar.f5155a = null;
                    nVar.f5156b = aVar;
                    break;
                }
                c0568n.getClass();
                return;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                p1.m mVar = (p1.m) this.f620g;
                B1.a aVar2 = (B1.a) this.f621h;
                synchronized (mVar) {
                    try {
                        if (mVar.f5152b == null) {
                            mVar.f5151a.add(aVar2);
                        } else {
                            mVar.f5152b.add(aVar2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 9:
                ThreadFactoryC0641a threadFactoryC0641a = (ThreadFactoryC0641a) this.f620g;
                Process.setThreadPriority(threadFactoryC0641a.f5244c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC0641a.f5245d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f621h).run();
                return;
            case 10:
                Callable callable = (Callable) this.f620g;
                b0.n nVar2 = (b0.n) this.f621h;
                try {
                    Object objCall = callable.call();
                    q1.i iVar3 = (q1.i) nVar2.f2760f;
                    iVar3.getClass();
                    if (objCall == null) {
                        objCall = p.g.f5105l;
                    }
                    if (p.g.f5104k.c(iVar3, null, objCall)) {
                        p.g.d(iVar3);
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    nVar2.k(e5);
                    return;
                }
            case 11:
                ((C0.q) this.f620g).b((Typeface) this.f621h);
                return;
            default:
                int i4 = JobInfoSchedulerService.f2820f;
                ((JobInfoSchedulerService) this.f620g).jobFinished((JobParameters) this.f621h, false);
                return;
        }
    }

    public /* synthetic */ RunnableC0038m(Object obj, int i3, Object obj2) {
        this.f619f = i3;
        this.f620g = obj;
        this.f621h = obj2;
    }
}
