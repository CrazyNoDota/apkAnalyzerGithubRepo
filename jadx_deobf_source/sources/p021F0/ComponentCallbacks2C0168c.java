package p021F0;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: F0.c */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C0168c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: j */
    public static final ComponentCallbacks2C0168c f277j = new ComponentCallbacks2C0168c();

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f278f = new AtomicBoolean();

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f279g = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    public final ArrayList f280h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f281i = false;

    /* JADX INFO: renamed from: a */
    public static void m541a(Application application) {
        ComponentCallbacks2C0168c componentCallbacks2C0168c = f277j;
        synchronized (componentCallbacks2C0168c) {
            try {
                if (!componentCallbacks2C0168c.f281i) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0168c);
                    application.registerComponentCallbacks(componentCallbacks2C0168c);
                    componentCallbacks2C0168c.f281i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m542b(boolean z3) {
        synchronized (f277j) {
            try {
                Iterator it = this.f280h.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0167b) it.next()).mo540a(z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f279g;
        boolean zCompareAndSet = this.f278f.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m542b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f279g;
        boolean zCompareAndSet = this.f278f.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m542b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        if (i3 == 20 && this.f278f.compareAndSet(false, true)) {
            this.f279g.set(true);
            m542b(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
