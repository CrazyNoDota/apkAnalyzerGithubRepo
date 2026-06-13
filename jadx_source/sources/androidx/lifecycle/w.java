package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class w extends Fragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f2587g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C.k f2588f;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final v Companion = new v();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            A2.i.e(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            A2.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            A2.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            A2.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            A2.i.e(activity, "activity");
            int i3 = w.f2587g;
            u.a(activity, e.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            A2.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            A2.i.e(activity, "activity");
            A2.i.e(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            A2.i.e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            A2.i.e(activity, "activity");
        }
    }

    public final void a(e eVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            A2.i.d(activity, "activity");
            u.a(activity, eVar);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(e.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(e.ON_DESTROY);
        this.f2588f = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(e.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C.k kVar = this.f2588f;
        if (kVar != null) {
            ((t) kVar.f99g).a();
        }
        a(e.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C.k kVar = this.f2588f;
        if (kVar != null) {
            t tVar = (t) kVar.f99g;
            int i3 = tVar.f2579f + 1;
            tVar.f2579f = i3;
            if (i3 == 1 && tVar.f2582i) {
                tVar.f2584k.e(e.ON_START);
                tVar.f2582i = false;
            }
        }
        a(e.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(e.ON_STOP);
    }
}
