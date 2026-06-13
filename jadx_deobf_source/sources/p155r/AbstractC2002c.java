package p155r;

import android.app.AppOpsManager;
import android.content.Context;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2002c {
    /* JADX INFO: renamed from: a */
    public static <T> T m3830a(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* JADX INFO: renamed from: b */
    public static int m3831b(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOp(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m3832c(AppOpsManager appOpsManager, String str, String str2) {
        return appOpsManager.noteProxyOpNoThrow(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static String m3833d(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}
