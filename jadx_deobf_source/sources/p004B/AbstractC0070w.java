package p004B;

import android.view.View;
import java.util.Objects;
import kz.oigroup.sapar.R;
import p012D.AbstractC0129a;
import p143o.C1901k;

/* JADX INFO: renamed from: B.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0070w {
    /* JADX INFO: renamed from: a */
    public static void m272a(View view, InterfaceC0073z interfaceC0073z) {
        C1901k c1901k = (C1901k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c1901k == null) {
            c1901k = new C1901k();
            view.setTag(R.id.tag_unhandled_key_listeners, c1901k);
        }
        Objects.requireNonNull(interfaceC0073z);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC0069v = new ViewOnUnhandledKeyEventListenerC0069v();
        c1901k.put(interfaceC0073z, viewOnUnhandledKeyEventListenerC0069v);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC0069v);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m273b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m274c(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m275d(View view) {
        return view.isScreenReaderFocusable();
    }

    /* JADX INFO: renamed from: e */
    public static void m276e(View view, InterfaceC0073z interfaceC0073z) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C1901k c1901k = (C1901k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c1901k == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c1901k.getOrDefault(interfaceC0073z, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    /* JADX INFO: renamed from: f */
    public static <T> T m277f(View view, int i3) {
        return (T) view.requireViewById(i3);
    }

    /* JADX INFO: renamed from: g */
    public static void m278g(View view, boolean z3) {
        view.setAccessibilityHeading(z3);
    }

    /* JADX INFO: renamed from: h */
    public static void m279h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public static void m280i(View view, AbstractC0129a abstractC0129a) {
        view.setAutofillId(null);
    }

    /* JADX INFO: renamed from: j */
    public static void m281j(View view, boolean z3) {
        view.setScreenReaderFocusable(z3);
    }
}
