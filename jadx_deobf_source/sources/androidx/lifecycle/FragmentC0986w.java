package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import p003A2.AbstractC0011i;
import p008C.C0087k;

/* JADX INFO: renamed from: androidx.lifecycle.w */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC0986w extends Fragment {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f2714g = 0;

    /* JADX INFO: renamed from: f */
    public C0087k f2715f;

    /* JADX INFO: renamed from: androidx.lifecycle.w$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C0985v Companion = new C0985v();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC0011i.m26e(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC0011i.m26e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            int i3 = FragmentC0986w.f2714g;
            AbstractC0984u.m2133a(activity, EnumC0968e.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC0011i.m26e(activity, "activity");
            AbstractC0011i.m26e(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2135a(EnumC0968e enumC0968e) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC0011i.m25d(activity, "activity");
            AbstractC0984u.m2133a(activity, enumC0968e);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m2135a(EnumC0968e.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m2135a(EnumC0968e.ON_DESTROY);
        this.f2715f = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m2135a(EnumC0968e.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0087k c0087k = this.f2715f;
        if (c0087k != null) {
            ((C0983t) c0087k.f107g).m2132a();
        }
        m2135a(EnumC0968e.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0087k c0087k = this.f2715f;
        if (c0087k != null) {
            C0983t c0983t = (C0983t) c0087k.f107g;
            int i3 = c0983t.f2706f + 1;
            c0983t.f2706f = i3;
            if (i3 == 1 && c0983t.f2709i) {
                c0983t.f2711k.m2122e(EnumC0968e.ON_START);
                c0983t.f2709i = false;
            }
        }
        m2135a(EnumC0968e.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m2135a(EnumC0968e.ON_STOP);
    }
}
