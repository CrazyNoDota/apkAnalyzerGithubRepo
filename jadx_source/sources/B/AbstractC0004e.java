package B;

import android.app.ActivityManager;
import android.view.DisplayCutout;

/* JADX INFO: renamed from: B.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0004e {
    public static /* synthetic */ ActivityManager.TaskDescription b(String str, int i3) {
        return new ActivityManager.TaskDescription(str, 0, i3);
    }

    public static /* bridge */ /* synthetic */ DisplayCutout j(Object obj) {
        return (DisplayCutout) obj;
    }

    public static /* bridge */ /* synthetic */ boolean x(Object obj) {
        return obj instanceof DisplayCutout;
    }
}
