package I1;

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

/* JADX INFO: renamed from: I1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC0034i extends Service {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q f606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f609j;

    public AbstractServiceC0034i() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new L0.a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f605f = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f607h = new Object();
        this.f609j = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            P.b(intent);
        }
        synchronized (this.f607h) {
            try {
                int i3 = this.f609j - 1;
                this.f609j = i3;
                if (i3 == 0) {
                    stopSelfResult(this.f608i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f606g == null) {
                this.f606g = new Q(new K1.c(5, this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f606g;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f605f.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        synchronized (this.f607h) {
            this.f608i = i4;
            this.f609j++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) C.e().f515i).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        W0.i iVar = new W0.i();
        this.f605f.execute(new RunnableC0033h(this, intent2, iVar, 0));
        W0.q qVar = iVar.f1900a;
        if (qVar.e()) {
            a(intent);
            return 2;
        }
        qVar.h(new R.d(), new C0032g(this, 0, intent));
        return 3;
    }
}
