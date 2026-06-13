package p033I1;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p040K1.C0448c;
import p043L0.ThreadFactoryC0478a;
import p064R.ExecutorC0636d;
import p081W0.C0805i;
import p081W0.C0813q;

/* JADX INFO: renamed from: I1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC0296i extends Service {

    /* JADX INFO: renamed from: f */
    public final ExecutorService f643f;

    /* JADX INFO: renamed from: g */
    public BinderC0285Q f644g;

    /* JADX INFO: renamed from: h */
    public final Object f645h;

    /* JADX INFO: renamed from: i */
    public int f646i;

    /* JADX INFO: renamed from: j */
    public int f647j;

    public AbstractServiceC0296i() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0478a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f643f = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f645h = new Object();
        this.f647j = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m748a(Intent intent) {
        if (intent != null) {
            AbstractC0284P.m736b(intent);
        }
        synchronized (this.f645h) {
            try {
                int i3 = this.f647j - 1;
                this.f647j = i3;
                if (i3 == 0) {
                    stopSelfResult(this.f646i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo749b(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f644g == null) {
                this.f644g = new BinderC0285Q(new C0448c(5, this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f644g;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f643f.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        synchronized (this.f645h) {
            this.f646i = i4;
            this.f647j++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) C0271C.m685e().f549i).poll();
        if (intent2 == null) {
            m748a(intent);
            return 2;
        }
        C0805i c0805i = new C0805i();
        this.f643f.execute(new RunnableC0295h(this, intent2, c0805i, 0));
        C0813q c0813q = c0805i.f1990a;
        if (c0813q.mo1492e()) {
            m748a(intent);
            return 2;
        }
        c0813q.m1501h(new ExecutorC0636d(), new C0294g(this, 0, intent));
        return 3;
    }
}
