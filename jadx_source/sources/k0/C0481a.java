package k0;

import A2.i;
import B.W;
import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;

/* JADX INFO: renamed from: k0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0481a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0481a f4508a = new C0481a();

    public final W a(Context context) {
        i.e(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        i.d(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return W.a(windowInsets, null);
    }
}
