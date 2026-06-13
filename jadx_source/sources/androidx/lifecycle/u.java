package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, e eVar) {
        m mVarE;
        A2.i.e(activity, "activity");
        A2.i.e(eVar, "event");
        if (!(activity instanceof k) || (mVarE = ((k) activity).e()) == null) {
            return;
        }
        mVarE.e(eVar);
    }

    public static void b(Activity activity) {
        A2.i.e(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            w.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new w.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new w(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
