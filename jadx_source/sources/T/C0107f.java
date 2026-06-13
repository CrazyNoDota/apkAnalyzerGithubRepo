package T;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: T.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0107f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0108g f1735a;

    public C0107f(C0108g c0108g) {
        this.f1735a = c0108g;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0108g c0108g = this.f1735a;
        c0108g.f1739b.setAlpha(iFloatValue);
        c0108g.f1740c.setAlpha(iFloatValue);
        c0108g.f1750n.invalidate();
    }
}
