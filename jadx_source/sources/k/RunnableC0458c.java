package k;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: k.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0458c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f4344g;

    public /* synthetic */ RunnableC0458c(ActionBarOverlayLayout actionBarOverlayLayout, int i3) {
        this.f4343f = i3;
        this.f4344g = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4343f) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4344g;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f2195y = actionBarOverlayLayout.f2179h.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f2196z);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4344g;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f2195y = actionBarOverlayLayout2.f2179h.animate().translationY(-actionBarOverlayLayout2.f2179h.getHeight()).setListener(actionBarOverlayLayout2.f2196z);
                break;
        }
    }
}
