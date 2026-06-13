package j;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: j.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0404d implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0412l f4090b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0404d(AbstractC0412l abstractC0412l, int i3) {
        this.f4089a = i3;
        this.f4090b = abstractC0412l;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i3 = this.f4089a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f4089a) {
            case 0:
                ViewOnKeyListenerC0407g viewOnKeyListenerC0407g = (ViewOnKeyListenerC0407g) this.f4090b;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC0407g.f4100C;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC0407g.f4100C = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC0407g.f4100C.removeGlobalOnLayoutListener(viewOnKeyListenerC0407g.f4110n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC0419s viewOnKeyListenerC0419s = (ViewOnKeyListenerC0419s) this.f4090b;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC0419s.f4199t;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC0419s.f4199t = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC0419s.f4199t.removeGlobalOnLayoutListener(viewOnKeyListenerC0419s.f4193n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
