package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3932g;

    public /* synthetic */ z(int i3, Object obj) {
        this.f3931f = i3;
        this.f3932g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3931f) {
            case 0:
                A a3 = (A) this.f3932g;
                ((View) a3.f3830b).postDelayed((m) a3.f3831c, 128L);
                break;
            default:
                B b3 = (B) this.f3932g;
                b3.f3832f.getViewTreeObserver().removeOnDrawListener(b3);
                break;
        }
    }
}
