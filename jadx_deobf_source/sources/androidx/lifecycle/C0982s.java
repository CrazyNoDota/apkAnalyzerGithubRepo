package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: androidx.lifecycle.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0982s extends AbstractC0964a {
    final /* synthetic */ C0983t this$0;

    /* JADX INFO: renamed from: androidx.lifecycle.s$a */
    public static final class a extends AbstractC0964a {
        final /* synthetic */ C0983t this$0;

        public a(C0983t c0983t) {
            this.this$0 = c0983t;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            this.this$0.m2132a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC0011i.m26e(activity, "activity");
            C0983t c0983t = this.this$0;
            int i3 = c0983t.f2706f + 1;
            c0983t.f2706f = i3;
            if (i3 == 1 && c0983t.f2709i) {
                c0983t.f2711k.m2122e(EnumC0968e.ON_START);
                c0983t.f2709i = false;
            }
        }
    }

    public C0982s(C0983t c0983t) {
        this.this$0 = c0983t;
    }

    @Override // androidx.lifecycle.AbstractC0964a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC0011i.m26e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i3 = FragmentC0986w.f2714g;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC0011i.m24c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((FragmentC0986w) fragmentFindFragmentByTag).f2715f = this.this$0.f2713m;
        }
    }

    @Override // androidx.lifecycle.AbstractC0964a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC0011i.m26e(activity, "activity");
        C0983t c0983t = this.this$0;
        int i3 = c0983t.f2707g - 1;
        c0983t.f2707g = i3;
        if (i3 == 0) {
            Handler handler = c0983t.f2710j;
            AbstractC0011i.m23b(handler);
            handler.postDelayed(c0983t.f2712l, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC0011i.m26e(activity, "activity");
        AbstractC0981r.m2131a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0964a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC0011i.m26e(activity, "activity");
        C0983t c0983t = this.this$0;
        int i3 = c0983t.f2706f - 1;
        c0983t.f2706f = i3;
        if (i3 == 0 && c0983t.f2708h) {
            c0983t.f2711k.m2122e(EnumC0968e.ON_STOP);
            c0983t.f2709i = true;
        }
    }
}
