package p158s;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: renamed from: s.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2049a {
    /* JADX INFO: renamed from: a */
    public static File m3899a(Context context) {
        return context.getCodeCacheDir();
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m3900b(Context context, int i3) {
        return context.getDrawable(i3);
    }

    /* JADX INFO: renamed from: c */
    public static File m3901c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
