package p064R;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: R.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0643k {
    /* JADX INFO: renamed from: a */
    public static PackageInfo m1208a(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}
