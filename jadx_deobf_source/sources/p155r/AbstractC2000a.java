package p155r;

import android.app.Activity;
import android.app.SharedElementCallback;

/* JADX INFO: renamed from: r.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2000a {
    /* JADX INFO: renamed from: a */
    public static void m3826a(Object obj) {
        ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
    }

    /* JADX INFO: renamed from: b */
    public static void m3827b(Activity activity, String[] strArr, int i3) {
        activity.requestPermissions(strArr, i3);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3828c(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
