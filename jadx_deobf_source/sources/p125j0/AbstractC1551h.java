package p125j0;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import p003A2.AbstractC0011i;
import p104d0.AbstractC1317g;
import p104d0.C1319i;

/* JADX INFO: renamed from: j0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1551h {
    /* JADX INFO: renamed from: a */
    public static IBinder m3313a(Activity activity) {
        Window window;
        WindowManager.LayoutParams attributes;
        if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return null;
        }
        return attributes.token;
    }

    /* JADX INFO: renamed from: b */
    public static SidecarInterface m3314b(Context context) {
        AbstractC0011i.m26e(context, "context");
        return SidecarProvider.getSidecarImpl(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: c */
    public static C1319i m3315c() {
        try {
            String apiVersion = SidecarProvider.getApiVersion();
            if (TextUtils.isEmpty(apiVersion)) {
                return null;
            }
            C1319i c1319i = C1319i.f3465k;
            return AbstractC1317g.m2980c(apiVersion);
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }
}
