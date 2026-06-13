package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class s extends AbstractC0162a {
    final /* synthetic */ t this$0;

    public static final class a extends AbstractC0162a {
        final /* synthetic */ t this$0;

        public a(t tVar) {
            this.this$0 = tVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            A2.i.e(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            A2.i.e(activity, "activity");
            t tVar = this.this$0;
            int i3 = tVar.f2579f + 1;
            tVar.f2579f = i3;
            if (i3 == 1 && tVar.f2582i) {
                tVar.f2584k.e(e.ON_START);
                tVar.f2582i = false;
            }
        }
    }

    public s(t tVar) {
        this.this$0 = tVar;
    }

    @Override // androidx.lifecycle.AbstractC0162a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        A2.i.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i3 = w.f2587g;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            A2.i.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((w) fragmentFindFragmentByTag).f2588f = this.this$0.f2586m;
        }
    }

    @Override // androidx.lifecycle.AbstractC0162a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        A2.i.e(activity, "activity");
        t tVar = this.this$0;
        int i3 = tVar.f2580g - 1;
        tVar.f2580g = i3;
        if (i3 == 0) {
            Handler handler = tVar.f2583j;
            A2.i.b(handler);
            handler.postDelayed(tVar.f2585l, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        A2.i.e(activity, "activity");
        r.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0162a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        A2.i.e(activity, "activity");
        t tVar = this.this$0;
        int i3 = tVar.f2579f - 1;
        tVar.f2579f = i3;
        if (i3 == 0 && tVar.f2581h) {
            tVar.f2584k.e(e.ON_STOP);
            tVar.f2582i = true;
        }
    }
}
