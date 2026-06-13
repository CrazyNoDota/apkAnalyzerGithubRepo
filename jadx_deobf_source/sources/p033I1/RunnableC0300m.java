package p033I1;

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
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import p003A2.AbstractC0011i;
import p006B1.InterfaceC0075a;
import p009C0.C0111q;
import p024G0.C0214f;
import p045M.C0510k;
import p047M1.C0515c;
import p064R.AbstractC0642j;
import p064R.RunnableC0639g;
import p081W0.C0805i;
import p096b0.C1021n;
import p098b2.InterfaceC1030g;
import p115g2.C1379c;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p138m2.C1829C;
import p138m2.C1840N;
import p138m2.C1858d;
import p138m2.C1871o;
import p138m2.C1873q;
import p138m2.C1879w;
import p147p.AbstractFutureC1920g;
import p149p1.C1937m;
import p149p1.C1938n;
import p153q1.ScheduledFutureC1982i;
import p153q1.ThreadFactoryC1974a;
import p154q2.AbstractC1989e;

/* JADX INFO: renamed from: I1.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0300m implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f657f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f658g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f659h;

    public /* synthetic */ RunnableC0300m(Intent intent, CountDownLatch countDownLatch) {
        this.f657f = 5;
        this.f659h = intent;
        this.f658g = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1840N c1840n;
        int i3 = 0;
        switch (this.f657f) {
            case 0:
                Intent intent = (Intent) this.f659h;
                ((C0301n) this.f658g).getClass();
                C0301n.m752a(intent);
                return;
            case 1:
                C0805i c0805i = (C0805i) this.f659h;
                try {
                    c0805i.m1495b(((C0310w) this.f658g).m762a());
                    return;
                } catch (Exception e) {
                    c0805i.m1494a(e);
                    return;
                }
            case 2:
                ((C0515c) ((C0515c) this.f658g).f1211b).mo1061b(this.f659h);
                return;
            case 3:
                ((ProfileInstallerInitializer) this.f658g).getClass();
                (Build.VERSION.SDK_INT >= 28 ? AbstractC0642j.m1207a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0639g((Context) this.f659h, i3), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 4:
                String str = (String) this.f658g;
                C0805i c0805i2 = (C0805i) this.f659h;
                HashMap map = C1379c.f3628h;
                try {
                    try {
                        C1825g.m3739e(str).m3743b();
                        break;
                    } catch (IllegalStateException unused) {
                    }
                    c0805i2.m1495b(null);
                    return;
                } catch (Exception e3) {
                    c0805i2.m1494a(e3);
                    return;
                }
            case 5:
                FlutterFirebaseMessagingBackgroundService.f4114n.m439p((Intent) this.f659h, (CountDownLatch) this.f658g);
                return;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                C1873q c1873q = new C1873q(i3);
                C1879w c1879w = (C1879w) this.f658g;
                C1871o c1871o = c1879w.f5255b;
                String str2 = (String) this.f659h;
                AbstractC0011i.m26e(str2, "messageArg");
                C0273E c0273e = c1871o.f5234a;
                c0273e.getClass();
                if (((C1858d) c0273e.f554h).m3754d(c1879w)) {
                    new C0271C((InterfaceC1030g) c0273e.f553g, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", c0273e.m705d(), (C0214f) null).m699o(AbstractC1989e.m3823N(c1879w, str2), new C1829C(3, c1873q));
                    return;
                } else {
                    AbstractC1664d0.m3557g("missing-instance-error", "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager.", "");
                    return;
                }
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                C1938n c1938n = (C1938n) this.f658g;
                InterfaceC0075a interfaceC0075a = (InterfaceC0075a) this.f659h;
                if (c1938n.f5396b != C1938n.f5394d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (c1938n) {
                    c1840n = c1938n.f5395a;
                    c1938n.f5395a = null;
                    c1938n.f5396b = interfaceC0075a;
                    break;
                }
                c1840n.getClass();
                return;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                C1937m c1937m = (C1937m) this.f658g;
                InterfaceC0075a interfaceC0075a2 = (InterfaceC0075a) this.f659h;
                synchronized (c1937m) {
                    try {
                        if (c1937m.f5392b == null) {
                            c1937m.f5391a.add(interfaceC0075a2);
                        } else {
                            c1937m.f5392b.add(interfaceC0075a2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 9:
                ThreadFactoryC1974a threadFactoryC1974a = (ThreadFactoryC1974a) this.f658g;
                Process.setThreadPriority(threadFactoryC1974a.f5491c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC1974a.f5492d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f659h).run();
                return;
            case 10:
                Callable callable = (Callable) this.f658g;
                C1021n c1021n = (C1021n) this.f659h;
                try {
                    Object objCall = callable.call();
                    ScheduledFutureC1982i scheduledFutureC1982i = (ScheduledFutureC1982i) c1021n.f2895f;
                    scheduledFutureC1982i.getClass();
                    if (objCall == null) {
                        objCall = AbstractFutureC1920g.f5341l;
                    }
                    if (AbstractFutureC1920g.f5340k.mo1692c(scheduledFutureC1982i, null, objCall)) {
                        AbstractFutureC1920g.m3786d(scheduledFutureC1982i);
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    c1021n.m2207k(e4);
                    return;
                }
            case 11:
                ((C0111q) this.f658g).m462b((Typeface) this.f659h);
                return;
            default:
                int i4 = JobInfoSchedulerService.f2956f;
                ((JobInfoSchedulerService) this.f658g).jobFinished((JobParameters) this.f659h, false);
                return;
        }
    }

    public /* synthetic */ RunnableC0300m(Object obj, int i3, Object obj2) {
        this.f657f = i3;
        this.f658g = obj;
        this.f659h = obj2;
    }
}
