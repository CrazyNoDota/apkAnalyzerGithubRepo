package T;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: T.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f1736x = {R.attr.state_pressed};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f1737y = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StateListDrawable f1739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f1740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1741d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final StateListDrawable f1742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f1743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1747k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RecyclerView f1750n;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ValueAnimator f1757u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1758v;
    public final C0.c w;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1748l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1749m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1751o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1752p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1753q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1754r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f1755s = new int[2];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f1756t = new int[2];

    public C0108g(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i4, int i5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1757u = valueAnimatorOfFloat;
        this.f1758v = 0;
        C0.c cVar = new C0.c(6, this);
        this.w = cVar;
        C0105d c0105d = new C0105d();
        this.f1739b = stateListDrawable;
        this.f1740c = drawable;
        this.f1742f = stateListDrawable2;
        this.f1743g = drawable2;
        this.f1741d = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.e = Math.max(i3, drawable.getIntrinsicWidth());
        this.f1744h = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f1745i = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f1738a = i5;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0106e(this));
        valueAnimatorOfFloat.addUpdateListener(new C0107f(this));
        RecyclerView recyclerView2 = this.f1750n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            t tVar = recyclerView2.f2667n;
            if (tVar != null) {
                tVar.a("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f2668o;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1750n;
            recyclerView3.f2669p.remove(this);
            if (recyclerView3.f2670q == this) {
                recyclerView3.f2670q = null;
            }
            ArrayList arrayList2 = this.f1750n.f2652d0;
            if (arrayList2 != null) {
                arrayList2.remove(c0105d);
            }
            this.f1750n.removeCallbacks(cVar);
        }
        this.f1750n = recyclerView;
        if (recyclerView != null) {
            t tVar2 = recyclerView.f2667n;
            if (tVar2 != null) {
                tVar2.a("Cannot add item decoration during a scroll  or layout");
            }
            ArrayList arrayList3 = recyclerView.f2668o;
            if (arrayList3.isEmpty()) {
                recyclerView.setWillNotDraw(false);
            }
            arrayList3.add(this);
            recyclerView.m();
            recyclerView.requestLayout();
            this.f1750n.f2669p.add(this);
            RecyclerView recyclerView4 = this.f1750n;
            if (recyclerView4.f2652d0 == null) {
                recyclerView4.f2652d0 = new ArrayList();
            }
            recyclerView4.f2652d0.add(c0105d);
        }
    }

    public static int d(float f2, float f3, int[] iArr, int i3, int i4, int i5) {
        int i6 = iArr[1] - iArr[0];
        if (i6 == 0) {
            return 0;
        }
        int i7 = i3 - i5;
        int i8 = (int) (((f3 - f2) / i6) * i7);
        int i9 = i4 + i8;
        if (i9 >= i7 || i9 < 0) {
            return 0;
        }
        return i8;
    }

    public final boolean a(float f2, float f3) {
        return f3 >= ((float) (this.f1749m - this.f1744h)) && f2 >= ((float) (0 - (0 / 2))) && f2 <= ((float) ((0 / 2) + 0));
    }

    public final boolean b(float f2, float f3) {
        RecyclerView recyclerView = this.f1750n;
        Field field = B.B.f28a;
        boolean z3 = recyclerView.getLayoutDirection() == 1;
        int i3 = this.f1741d;
        if (z3) {
            if (f2 > i3 / 2) {
                return false;
            }
        } else if (f2 < this.f1748l - i3) {
            return false;
        }
        int i4 = 0 / 2;
        return f3 >= ((float) (0 - i4)) && f3 <= ((float) (i4 + 0));
    }

    public final boolean c(MotionEvent motionEvent) {
        int i3 = this.f1753q;
        if (i3 == 1) {
            boolean zB = b(motionEvent.getX(), motionEvent.getY());
            boolean zA = a(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zB && !zA) {
                return false;
            }
            if (zA) {
                this.f1754r = 1;
                this.f1747k = (int) motionEvent.getX();
            } else if (zB) {
                this.f1754r = 2;
                this.f1746j = (int) motionEvent.getY();
            }
            e(2);
        } else if (i3 != 2) {
            return false;
        }
        return true;
    }

    public final void e(int i3) {
        C0.c cVar = this.w;
        StateListDrawable stateListDrawable = this.f1739b;
        if (i3 == 2 && this.f1753q != 2) {
            stateListDrawable.setState(f1736x);
            this.f1750n.removeCallbacks(cVar);
        }
        if (i3 == 0) {
            this.f1750n.invalidate();
        } else {
            f();
        }
        if (this.f1753q == 2 && i3 != 2) {
            stateListDrawable.setState(f1737y);
            this.f1750n.removeCallbacks(cVar);
            this.f1750n.postDelayed(cVar, 1200);
        } else if (i3 == 1) {
            this.f1750n.removeCallbacks(cVar);
            this.f1750n.postDelayed(cVar, 1500);
        }
        this.f1753q = i3;
    }

    public final void f() {
        int i3 = this.f1758v;
        ValueAnimator valueAnimator = this.f1757u;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f1758v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
