package p175x;

import android.content.Context;
import android.os.UserManager;

/* JADX INFO: renamed from: x.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2132e {
    /* JADX INFO: renamed from: a */
    public static boolean m3983a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
