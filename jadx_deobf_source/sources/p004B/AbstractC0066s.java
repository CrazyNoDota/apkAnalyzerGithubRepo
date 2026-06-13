package p004B;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import kz.oigroup.sapar.R;
import p165u.C2088c;

/* JADX INFO: renamed from: B.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0066s {
    /* JADX INFO: renamed from: a */
    public static void m226a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C0044W m227b(View view, C0044W c0044w, Rect rect) {
        C0042U c0042u = c0044w.f59a;
        WindowInsets windowInsets = c0042u instanceof AbstractC0036N ? ((AbstractC0036N) c0042u).f47c : null;
        if (windowInsets != null) {
            return C0044W.m142a(view.computeSystemWindowInsets(windowInsets, rect), view);
        }
        rect.setEmpty();
        return c0044w;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m228c(View view, float f2, float f3, boolean z3) {
        return view.dispatchNestedFling(f2, f3, z3);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m229d(View view, float f2, float f3) {
        return view.dispatchNestedPreFling(f2, f3);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m230e(View view, int i3, int i4, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i3, i4, iArr, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m231f(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        return view.dispatchNestedScroll(i3, i4, i5, i6, iArr);
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m232g(View view) {
        return view.getBackgroundTintList();
    }

    /* JADX INFO: renamed from: h */
    public static PorterDuff.Mode m233h(View view) {
        return view.getBackgroundTintMode();
    }

    /* JADX INFO: renamed from: i */
    public static float m234i(View view) {
        return view.getElevation();
    }

    /* JADX INFO: renamed from: j */
    public static C0044W m235j(View view) {
        if (!AbstractC0030H.f34d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = AbstractC0030H.f31a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) AbstractC0030H.f32b.get(obj);
            Rect rect2 = (Rect) AbstractC0030H.f33c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i3 = Build.VERSION.SDK_INT;
            AbstractC0035M c0034l = i3 >= 30 ? new C0034L() : i3 >= 29 ? new C0033K() : new C0031I();
            c0034l.mo56c(C2088c.m3930a(rect.left, rect.top, rect.right, rect.bottom));
            c0034l.mo57d(C2088c.m3930a(rect2.left, rect2.top, rect2.right, rect2.bottom));
            C0044W c0044wMo55b = c0034l.mo55b();
            c0044wMo55b.f59a.mo97o(c0044wMo55b);
            c0044wMo55b.f59a.mo92d(view.getRootView());
            return c0044wMo55b;
        } catch (IllegalAccessException e) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m236k(View view) {
        return view.getTransitionName();
    }

    /* JADX INFO: renamed from: l */
    public static float m237l(View view) {
        return view.getTranslationZ();
    }

    /* JADX INFO: renamed from: m */
    public static float m238m(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m239n(View view) {
        return view.hasNestedScrollingParent();
    }

    /* JADX INFO: renamed from: o */
    public static boolean m240o(View view) {
        return view.isImportantForAccessibility();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m241p(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* JADX INFO: renamed from: q */
    public static void m242q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* JADX INFO: renamed from: r */
    public static void m243r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* JADX INFO: renamed from: s */
    public static void m244s(View view, float f2) {
        view.setElevation(f2);
    }

    /* JADX INFO: renamed from: t */
    public static void m245t(View view, boolean z3) {
        view.setNestedScrollingEnabled(z3);
    }

    /* JADX INFO: renamed from: u */
    public static void m246u(View view, InterfaceC0060m interfaceC0060m) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC0060m);
        }
        if (interfaceC0060m == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0065r(view, interfaceC0060m));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m247v(View view, String str) {
        view.setTransitionName(str);
    }

    /* JADX INFO: renamed from: w */
    public static void m248w(View view, float f2) {
        view.setTranslationZ(f2);
    }

    /* JADX INFO: renamed from: x */
    public static void m249x(View view, float f2) {
        view.setZ(f2);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m250y(View view, int i3) {
        return view.startNestedScroll(i3);
    }

    /* JADX INFO: renamed from: z */
    public static void m251z(View view) {
        view.stopNestedScroll();
    }
}
