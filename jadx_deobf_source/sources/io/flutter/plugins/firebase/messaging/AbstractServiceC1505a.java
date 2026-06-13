package io.flutter.plugins.firebase.messaging;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import p013D0.C0136g;
import p119h2.AbstractC1407o;
import p119h2.AsyncTaskC1400h;
import p119h2.C1401i;
import p119h2.C1402j;
import p119h2.C1406n;
import p119h2.JobServiceEngineC1405m;

/* JADX INFO: renamed from: io.flutter.plugins.firebase.messaging.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC1505a extends Service {

    /* JADX INFO: renamed from: k */
    public static final Object f4116k = new Object();

    /* JADX INFO: renamed from: l */
    public static final HashMap f4117l = new HashMap();

    /* JADX INFO: renamed from: f */
    public JobServiceEngineC1405m f4118f;

    /* JADX INFO: renamed from: g */
    public AbstractC1407o f4119g;

    /* JADX INFO: renamed from: h */
    public AsyncTaskC1400h f4120h;

    /* JADX INFO: renamed from: i */
    public boolean f4121i = false;

    /* JADX INFO: renamed from: j */
    public final ArrayList f4122j = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static AbstractC1407o m3182b(Context context, ComponentName componentName, boolean z3, int i3, boolean z4) {
        AbstractC1407o c1401i;
        C0136g c0136g = new C0136g(12);
        HashMap map = f4117l;
        AbstractC1407o abstractC1407o = (AbstractC1407o) map.get(c0136g);
        if (abstractC1407o == null) {
            if (Build.VERSION.SDK_INT < 26 || z4) {
                c1401i = new C1401i(context, componentName);
            } else {
                if (!z3) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                c1401i = new C1406n(context, componentName, i3);
            }
            abstractC1407o = c1401i;
            map.put(c0136g, abstractC1407o);
        }
        return abstractC1407o;
    }

    /* JADX INFO: renamed from: a */
    public final void m3183a(boolean z3) {
        if (this.f4120h == null) {
            this.f4120h = new AsyncTaskC1400h(this);
            AbstractC1407o abstractC1407o = this.f4119g;
            if (abstractC1407o != null && z3) {
                abstractC1407o.mo3058d();
            }
            this.f4120h.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3184c() {
        ArrayList arrayList = this.f4122j;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f4120h = null;
                    ArrayList arrayList2 = this.f4122j;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        m3183a(false);
                    } else if (!this.f4121i) {
                        this.f4119g.mo3057c();
                    }
                } finally {
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        JobServiceEngineC1405m jobServiceEngineC1405m = this.f4118f;
        if (jobServiceEngineC1405m != null) {
            return jobServiceEngineC1405m.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4118f = new JobServiceEngineC1405m(this);
            this.f4119g = null;
        }
        this.f4119g = m3182b(this, new ComponentName(this, getClass()), false, 0, true);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        AsyncTaskC1400h asyncTaskC1400h = this.f4120h;
        if (asyncTaskC1400h != null) {
            asyncTaskC1400h.cancel(false);
        }
        synchronized (this.f4122j) {
            this.f4121i = true;
            this.f4119g.mo3057c();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        this.f4119g.mo3059e();
        synchronized (this.f4122j) {
            ArrayList arrayList = this.f4122j;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C1402j(this, intent, i4));
            m3183a(true);
        }
        return 3;
    }
}
