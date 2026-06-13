package p158s;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: s.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2051c {
    /* JADX INFO: renamed from: a */
    public static Context m3905a(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    /* JADX INFO: renamed from: b */
    public static File m3906b(Context context) {
        return context.getDataDir();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3907c(Context context) {
        return context.isDeviceProtectedStorage();
    }
}
