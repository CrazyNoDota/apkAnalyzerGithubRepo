package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: renamed from: io.flutter.plugin.platform.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1504z implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4111f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f4112g;

    public /* synthetic */ RunnableC1504z(int i3, Object obj) {
        this.f4111f = i3;
        this.f4112g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4111f) {
            case 0:
                ViewOnAttachStateChangeListenerC1475A viewOnAttachStateChangeListenerC1475A = (ViewOnAttachStateChangeListenerC1475A) this.f4112g;
                ((View) viewOnAttachStateChangeListenerC1475A.f4007b).postDelayed((RunnableC1491m) viewOnAttachStateChangeListenerC1475A.f4008c, 128L);
                break;
            default:
                ViewTreeObserverOnDrawListenerC1476B viewTreeObserverOnDrawListenerC1476B = (ViewTreeObserverOnDrawListenerC1476B) this.f4112g;
                viewTreeObserverOnDrawListenerC1476B.f4009f.getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC1476B);
                break;
        }
    }
}
