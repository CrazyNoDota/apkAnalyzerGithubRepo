package p071T;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: T.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0740f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0741g f1816a;

    public C0740f(C0741g c0741g) {
        this.f1816a = c0741g;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0741g c0741g = this.f1816a;
        c0741g.f1820b.setAlpha(iFloatValue);
        c0741g.f1821c.setAlpha(iFloatValue);
        c0741g.f1832n.invalidate();
    }
}
