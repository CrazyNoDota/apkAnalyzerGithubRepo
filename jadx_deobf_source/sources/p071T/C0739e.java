package p071T;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: T.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0739e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f1814a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0741g f1815b;

    public C0739e(C0741g c0741g) {
        this.f1815b = c0741g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1814a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f1814a) {
            this.f1814a = false;
            return;
        }
        C0741g c0741g = this.f1815b;
        if (((Float) c0741g.f1839u.getAnimatedValue()).floatValue() == 0.0f) {
            c0741g.f1840v = 0;
            c0741g.m1358e(0);
        } else {
            c0741g.f1840v = 2;
            c0741g.f1832n.invalidate();
        }
    }
}
