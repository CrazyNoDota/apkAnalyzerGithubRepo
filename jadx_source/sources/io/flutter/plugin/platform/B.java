package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class B implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f3832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f3833g;

    public B(View view, z zVar) {
        this.f3832f = view;
        this.f3833g = zVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        z zVar = this.f3833g;
        if (zVar == null) {
            return;
        }
        zVar.run();
        this.f3833g = null;
        this.f3832f.post(new z(1, this));
    }
}
