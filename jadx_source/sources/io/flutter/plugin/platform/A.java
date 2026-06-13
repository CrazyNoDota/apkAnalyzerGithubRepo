package io.flutter.plugin.platform;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class A implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3829a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3831c;

    public A(View view, m mVar) {
        this.f3830b = view;
        this.f3831c = mVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f3829a) {
            case 0:
                z zVar = new z(0, this);
                View view2 = (View) this.f3830b;
                view2.getViewTreeObserver().addOnDrawListener(new B(view2, zVar));
                view2.removeOnAttachStateChangeListener(this);
                break;
            default:
                A2.i.e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f3831c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((j0.i) this.f3830b).g(iBinder, activity);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f3829a) {
            case 0:
                break;
            default:
                A2.i.e(view, "view");
                break;
        }
    }

    public A(j0.i iVar, Activity activity) {
        A2.i.e(iVar, "sidecarCompat");
        this.f3830b = iVar;
        this.f3831c = new WeakReference(activity);
    }

    private final void a(View view) {
    }
}
