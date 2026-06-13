package io.flutter.plugins.firebase.messaging;

import D0.g;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import h2.AsyncTaskC0351h;
import h2.C0352i;
import h2.C0353j;
import h2.m;
import h2.n;
import h2.o;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Service {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f3936k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f3937l = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f3938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f3939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AsyncTaskC0351h f3940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3941i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f3942j = new ArrayList();

    public static o b(Context context, ComponentName componentName, boolean z3, int i3, boolean z4) {
        o c0352i;
        g gVar = new g(12);
        HashMap map = f3937l;
        o oVar = (o) map.get(gVar);
        if (oVar == null) {
            if (Build.VERSION.SDK_INT < 26 || z4) {
                c0352i = new C0352i(context, componentName);
            } else {
                if (!z3) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                c0352i = new n(context, componentName, i3);
            }
            oVar = c0352i;
            map.put(gVar, oVar);
        }
        return oVar;
    }

    public final void a(boolean z3) {
        if (this.f3940h == null) {
            this.f3940h = new AsyncTaskC0351h(this);
            o oVar = this.f3939g;
            if (oVar != null && z3) {
                oVar.d();
            }
            this.f3940h.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void c() {
        ArrayList arrayList = this.f3942j;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f3940h = null;
                    ArrayList arrayList2 = this.f3942j;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f3941i) {
                        this.f3939g.c();
                    }
                } finally {
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        m mVar = this.f3938f;
        if (mVar != null) {
            return mVar.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3938f = new m(this);
            this.f3939g = null;
        }
        this.f3939g = b(this, new ComponentName(this, getClass()), false, 0, true);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        AsyncTaskC0351h asyncTaskC0351h = this.f3940h;
        if (asyncTaskC0351h != null) {
            asyncTaskC0351h.cancel(false);
        }
        synchronized (this.f3942j) {
            this.f3941i = true;
            this.f3939g.c();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        this.f3939g.e();
        synchronized (this.f3942j) {
            ArrayList arrayList = this.f3942j;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0353j(this, intent, i4));
            a(true);
        }
        return 3;
    }
}
