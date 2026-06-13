package p004B;

import android.app.ActivityManager;
import android.view.DisplayCutout;

/* JADX INFO: renamed from: B.e */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0052e {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ActivityManager.TaskDescription m162b(String str, int i3) {
        return new ActivityManager.TaskDescription(str, 0, i3);
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ DisplayCutout m170j(Object obj) {
        return (DisplayCutout) obj;
    }

    /* JADX INFO: renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m184x(Object obj) {
        return obj instanceof DisplayCutout;
    }
}
