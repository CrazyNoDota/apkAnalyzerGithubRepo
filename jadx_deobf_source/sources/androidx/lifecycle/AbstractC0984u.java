package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.FragmentC0986w;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: androidx.lifecycle.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0984u {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m2133a(Activity activity, EnumC0968e enumC0968e) {
        C0976m c0976mMo1122e;
        AbstractC0011i.m26e(activity, "activity");
        AbstractC0011i.m26e(enumC0968e, "event");
        if (!(activity instanceof InterfaceC0974k) || (c0976mMo1122e = ((InterfaceC0974k) activity).mo1122e()) == null) {
            return;
        }
        c0976mMo1122e.m2122e(enumC0968e);
    }

    /* JADX INFO: renamed from: b */
    public static void m2134b(Activity activity) {
        AbstractC0011i.m26e(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC0986w.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC0986w.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0986w(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
