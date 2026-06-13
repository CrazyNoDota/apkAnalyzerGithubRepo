package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: io.flutter.plugin.platform.B */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC1476B implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: f */
    public final View f4009f;

    /* JADX INFO: renamed from: g */
    public RunnableC1504z f4010g;

    public ViewTreeObserverOnDrawListenerC1476B(View view, RunnableC1504z runnableC1504z) {
        this.f4009f = view;
        this.f4010g = runnableC1504z;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        RunnableC1504z runnableC1504z = this.f4010g;
        if (runnableC1504z == null) {
            return;
        }
        runnableC1504z.run();
        this.f4010g = null;
        this.f4009f.post(new RunnableC1504z(1, this));
    }
}
