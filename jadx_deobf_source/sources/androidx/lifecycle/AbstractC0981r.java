package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: androidx.lifecycle.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0981r {
    /* JADX INFO: renamed from: a */
    public static final void m2131a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        AbstractC0011i.m26e(activity, "activity");
        AbstractC0011i.m26e(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
