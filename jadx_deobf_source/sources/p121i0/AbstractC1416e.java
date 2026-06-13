package p121i0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import p003A2.AbstractC0011i;
import p004B.C0031I;
import p004B.C0033K;
import p004B.C0034L;
import p004B.C0044W;
import p104d0.C1312b;
import p113g0.C1364b;
import p113g0.C1365c;
import p113g0.C1372j;
import p113g0.C1373k;
import p113g0.C1375m;

/* JADX INFO: renamed from: i0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1416e {
    /* JADX INFO: renamed from: a */
    public static C1365c m3066a(C1373k c1373k, FoldingFeature foldingFeature) {
        C1364b c1364b;
        C1364b c1364b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c1364b = C1364b.f3595l;
        } else {
            if (type != 2) {
                return null;
            }
            c1364b = C1364b.f3596m;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c1364b2 = C1364b.f3593j;
        } else {
            if (state != 2) {
                return null;
            }
            c1364b2 = C1364b.f3594k;
        }
        Rect bounds = foldingFeature.getBounds();
        AbstractC0011i.m25d(bounds, "oemFeature.bounds");
        C1312b c1312b = new C1312b(bounds);
        Rect rectM2975c = c1373k.f3617a.m2975c();
        if (c1312b.m2973a() == 0 && c1312b.m2974b() == 0) {
            return null;
        }
        if (c1312b.m2974b() != rectM2975c.width() && c1312b.m2973a() != rectM2975c.height()) {
            return null;
        }
        if (c1312b.m2974b() < rectM2975c.width() && c1312b.m2973a() < rectM2975c.height()) {
            return null;
        }
        if (c1312b.m2974b() == rectM2975c.width() && c1312b.m2973a() == rectM2975c.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        AbstractC0011i.m25d(bounds2, "oemFeature.bounds");
        return new C1365c(new C1312b(bounds2), c1364b, c1364b2);
    }

    /* JADX INFO: renamed from: b */
    public static C1372j m3067b(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        C1373k c1373k;
        AbstractC0011i.m26e(windowLayoutInfo, "info");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            if (i3 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i4 = C1375m.f3620b;
            return m3068c(C1375m.m3045a((Activity) context), windowLayoutInfo);
        }
        int i5 = C1375m.f3620b;
        if (i3 < 30) {
            Context baseContext = context;
            while (baseContext instanceof ContextWrapper) {
                boolean z3 = baseContext instanceof Activity;
                if (!z3 && !(baseContext instanceof InputMethodService)) {
                    ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                    if (contextWrapper.getBaseContext() != null) {
                        baseContext = contextWrapper.getBaseContext();
                        AbstractC0011i.m25d(baseContext, "iterator.baseContext");
                    }
                }
                if (z3) {
                    c1373k = C1375m.m3045a((Activity) context);
                } else {
                    if (!(baseContext instanceof InputMethodService)) {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                    Object systemService = context.getSystemService("window");
                    AbstractC0011i.m24c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                    AbstractC0011i.m25d(defaultDisplay, "wm.defaultDisplay");
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Rect rect = new Rect(0, 0, point.x, point.y);
                    int i6 = Build.VERSION.SDK_INT;
                    C0044W c0044wMo55b = (i6 >= 30 ? new C0034L() : i6 >= 29 ? new C0033K() : new C0031I()).mo55b();
                    AbstractC0011i.m25d(c0044wMo55b, "Builder().build()");
                    c1373k = new C1373k(rect, c0044wMo55b);
                }
            }
            throw new IllegalArgumentException("Context " + context + " is not a UiContext");
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        C0044W c0044wM142a = C0044W.m142a(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        AbstractC0011i.m25d(bounds, "wm.currentWindowMetrics.bounds");
        c1373k = new C1373k(bounds, c0044wM142a);
        return m3068c(c1373k, windowLayoutInfo);
    }

    /* JADX INFO: renamed from: c */
    public static C1372j m3068c(C1373k c1373k, WindowLayoutInfo windowLayoutInfo) {
        C1365c c1365cM3066a;
        AbstractC0011i.m26e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        AbstractC0011i.m25d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                AbstractC0011i.m25d(foldingFeature, "feature");
                c1365cM3066a = m3066a(c1373k, foldingFeature);
            } else {
                c1365cM3066a = null;
            }
            if (c1365cM3066a != null) {
                arrayList.add(c1365cM3066a);
            }
        }
        return new C1372j(arrayList);
    }
}
