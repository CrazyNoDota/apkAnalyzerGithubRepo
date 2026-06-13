package B;

import android.view.View;
import java.util.Objects;
import kz.oigroup.sapar.R;
import o.C0618k;

/* JADX INFO: renamed from: B.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0021w {
    public static void a(View view, InterfaceC0024z interfaceC0024z) {
        C0618k c0618k = (C0618k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0618k == null) {
            c0618k = new C0618k();
            view.setTag(R.id.tag_unhandled_key_listeners, c0618k);
        }
        Objects.requireNonNull(interfaceC0024z);
        View.OnUnhandledKeyEventListener viewOnUnhandledKeyEventListenerC0020v = new ViewOnUnhandledKeyEventListenerC0020v();
        c0618k.put(interfaceC0024z, viewOnUnhandledKeyEventListenerC0020v);
        view.addOnUnhandledKeyEventListener(viewOnUnhandledKeyEventListenerC0020v);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, InterfaceC0024z interfaceC0024z) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0618k c0618k = (C0618k) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0618k == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c0618k.getOrDefault(interfaceC0024z, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i3) {
        return (T) view.requireViewById(i3);
    }

    public static void g(View view, boolean z3) {
        view.setAccessibilityHeading(z3);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, D.a aVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z3) {
        view.setScreenReaderFocusable(z3);
    }
}
