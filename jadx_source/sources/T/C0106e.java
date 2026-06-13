package T;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: T.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0106e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1733a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0108g f1734b;

    public C0106e(C0108g c0108g) {
        this.f1734b = c0108g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1733a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f1733a) {
            this.f1733a = false;
            return;
        }
        C0108g c0108g = this.f1734b;
        if (((Float) c0108g.f1757u.getAnimatedValue()).floatValue() == 0.0f) {
            c0108g.f1758v = 0;
            c0108g.e(0);
        } else {
            c0108g.f1758v = 2;
            c0108g.f1750n.invalidate();
        }
    }
}
