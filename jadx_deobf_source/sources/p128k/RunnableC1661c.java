package p128k;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: k.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1661c implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4544f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ActionBarOverlayLayout f4545g;

    public /* synthetic */ RunnableC1661c(ActionBarOverlayLayout actionBarOverlayLayout, int i3) {
        this.f4544f = i3;
        this.f4545g = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4544f) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4545g;
                actionBarOverlayLayout.m1729h();
                actionBarOverlayLayout.f2301y = actionBarOverlayLayout.f2284h.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f2302z);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4545g;
                actionBarOverlayLayout2.m1729h();
                actionBarOverlayLayout2.f2301y = actionBarOverlayLayout2.f2284h.animate().translationY(-actionBarOverlayLayout2.f2284h.getHeight()).setListener(actionBarOverlayLayout2.f2302z);
                break;
        }
    }
}
