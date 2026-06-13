package p129k0;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import p003A2.AbstractC0011i;
import p004B.C0044W;

/* JADX INFO: renamed from: k0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1705a {

    /* JADX INFO: renamed from: a */
    public static final C1705a f4720a = new C1705a();

    /* JADX INFO: renamed from: a */
    public final C0044W m3618a(Context context) {
        AbstractC0011i.m26e(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        AbstractC0011i.m25d(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return C0044W.m142a(windowInsets, null);
    }
}
