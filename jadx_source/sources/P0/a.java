package P0;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f1344a;

    static {
        f1344a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
