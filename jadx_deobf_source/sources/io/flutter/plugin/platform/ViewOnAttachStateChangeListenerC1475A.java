package io.flutter.plugin.platform;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import p003A2.AbstractC0011i;
import p125j0.C1552i;

/* JADX INFO: renamed from: io.flutter.plugin.platform.A */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1475A implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4006a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f4007b;

    /* JADX INFO: renamed from: c */
    public final Object f4008c;

    public ViewOnAttachStateChangeListenerC1475A(View view, RunnableC1491m runnableC1491m) {
        this.f4007b = view;
        this.f4008c = runnableC1491m;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f4006a) {
            case 0:
                RunnableC1504z runnableC1504z = new RunnableC1504z(0, this);
                View view2 = (View) this.f4007b;
                view2.getViewTreeObserver().addOnDrawListener(new ViewTreeObserverOnDrawListenerC1476B(view2, runnableC1504z));
                view2.removeOnAttachStateChangeListener(this);
                break;
            default:
                AbstractC0011i.m26e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f4008c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((C1552i) this.f4007b).m3322g(iBinder, activity);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f4006a) {
            case 0:
                break;
            default:
                AbstractC0011i.m26e(view, "view");
                break;
        }
    }

    public ViewOnAttachStateChangeListenerC1475A(C1552i c1552i, Activity activity) {
        AbstractC0011i.m26e(c1552i, "sidecarCompat");
        this.f4007b = c1552i;
        this.f4008c = new WeakReference(activity);
    }

    /* JADX INFO: renamed from: a */
    private final void m3140a(View view) {
    }
}
