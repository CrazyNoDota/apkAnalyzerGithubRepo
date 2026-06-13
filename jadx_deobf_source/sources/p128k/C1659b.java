package p128k;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: k.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1659b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActionBarOverlayLayout f4542a;

    public C1659b(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f4542a = actionBarOverlayLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4542a;
        actionBarOverlayLayout.f2301y = null;
        actionBarOverlayLayout.f2291o = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4542a;
        actionBarOverlayLayout.f2301y = null;
        actionBarOverlayLayout.f2291o = false;
    }
}
