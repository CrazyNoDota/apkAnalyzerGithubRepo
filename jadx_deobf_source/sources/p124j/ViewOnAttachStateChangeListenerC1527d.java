package p124j;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: j.d */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1527d implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1535l f4280b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC1527d(AbstractC1535l abstractC1535l, int i3) {
        this.f4279a = i3;
        this.f4280b = abstractC1535l;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i3 = this.f4279a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f4279a) {
            case 0:
                ViewOnKeyListenerC1530g viewOnKeyListenerC1530g = (ViewOnKeyListenerC1530g) this.f4280b;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC1530g.f4290C;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC1530g.f4290C = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1530g.f4290C.removeGlobalOnLayoutListener(viewOnKeyListenerC1530g.f4300n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC1542s viewOnKeyListenerC1542s = (ViewOnKeyListenerC1542s) this.f4280b;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC1542s.f4394t;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC1542s.f4394t = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1542s.f4394t.removeGlobalOnLayoutListener(viewOnKeyListenerC1542s.f4388n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m3242a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m3243b(View view) {
    }
}
