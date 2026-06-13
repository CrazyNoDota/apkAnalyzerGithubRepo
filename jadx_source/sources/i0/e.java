package i0;

import A2.i;
import B.I;
import B.K;
import B.L;
import B.W;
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
import d0.C0299b;
import g0.C0321b;
import g0.C0322c;
import g0.C0329j;
import g0.C0330k;
import g0.C0332m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static C0322c a(C0330k c0330k, FoldingFeature foldingFeature) {
        C0321b c0321b;
        C0321b c0321b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c0321b = C0321b.f3441l;
        } else {
            if (type != 2) {
                return null;
            }
            c0321b = C0321b.f3442m;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c0321b2 = C0321b.f3439j;
        } else {
            if (state != 2) {
                return null;
            }
            c0321b2 = C0321b.f3440k;
        }
        Rect bounds = foldingFeature.getBounds();
        i.d(bounds, "oemFeature.bounds");
        C0299b c0299b = new C0299b(bounds);
        Rect rectC = c0330k.f3463a.c();
        if (c0299b.a() == 0 && c0299b.b() == 0) {
            return null;
        }
        if (c0299b.b() != rectC.width() && c0299b.a() != rectC.height()) {
            return null;
        }
        if (c0299b.b() < rectC.width() && c0299b.a() < rectC.height()) {
            return null;
        }
        if (c0299b.b() == rectC.width() && c0299b.a() == rectC.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        i.d(bounds2, "oemFeature.bounds");
        return new C0322c(new C0299b(bounds2), c0321b, c0321b2);
    }

    public static C0329j b(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        C0330k c0330k;
        i.e(windowLayoutInfo, "info");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            if (i3 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i4 = C0332m.f3466b;
            return c(C0332m.a((Activity) context), windowLayoutInfo);
        }
        int i5 = C0332m.f3466b;
        if (i3 < 30) {
            Context baseContext = context;
            while (baseContext instanceof ContextWrapper) {
                boolean z3 = baseContext instanceof Activity;
                if (!z3 && !(baseContext instanceof InputMethodService)) {
                    ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                    if (contextWrapper.getBaseContext() != null) {
                        baseContext = contextWrapper.getBaseContext();
                        i.d(baseContext, "iterator.baseContext");
                    }
                }
                if (z3) {
                    c0330k = C0332m.a((Activity) context);
                } else {
                    if (!(baseContext instanceof InputMethodService)) {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                    Object systemService = context.getSystemService("window");
                    i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                    i.d(defaultDisplay, "wm.defaultDisplay");
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Rect rect = new Rect(0, 0, point.x, point.y);
                    int i6 = Build.VERSION.SDK_INT;
                    W wB = (i6 >= 30 ? new L() : i6 >= 29 ? new K() : new I()).b();
                    i.d(wB, "Builder().build()");
                    c0330k = new C0330k(rect, wB);
                }
            }
            throw new IllegalArgumentException("Context " + context + " is not a UiContext");
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        W wA = W.a(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        i.d(bounds, "wm.currentWindowMetrics.bounds");
        c0330k = new C0330k(bounds, wA);
        return c(c0330k, windowLayoutInfo);
    }

    public static C0329j c(C0330k c0330k, WindowLayoutInfo windowLayoutInfo) {
        C0322c c0322cA;
        i.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        i.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                i.d(foldingFeature, "feature");
                c0322cA = a(c0330k, foldingFeature);
            } else {
                c0322cA = null;
            }
            if (c0322cA != null) {
                arrayList.add(c0322cA);
            }
        }
        return new C0329j(arrayList);
    }
}
