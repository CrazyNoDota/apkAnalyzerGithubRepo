package p071T;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import p004B.AbstractC0024B;
import p009C0.RunnableC0097c;

/* JADX INFO: renamed from: T.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0741g {

    /* JADX INFO: renamed from: x */
    public static final int[] f1817x = {R.attr.state_pressed};

    /* JADX INFO: renamed from: y */
    public static final int[] f1818y = new int[0];

    /* JADX INFO: renamed from: a */
    public final int f1819a;

    /* JADX INFO: renamed from: b */
    public final StateListDrawable f1820b;

    /* JADX INFO: renamed from: c */
    public final Drawable f1821c;

    /* JADX INFO: renamed from: d */
    public final int f1822d;

    /* JADX INFO: renamed from: e */
    public final int f1823e;

    /* JADX INFO: renamed from: f */
    public final StateListDrawable f1824f;

    /* JADX INFO: renamed from: g */
    public final Drawable f1825g;

    /* JADX INFO: renamed from: h */
    public final int f1826h;

    /* JADX INFO: renamed from: i */
    public final int f1827i;

    /* JADX INFO: renamed from: j */
    public float f1828j;

    /* JADX INFO: renamed from: k */
    public float f1829k;

    /* JADX INFO: renamed from: n */
    public final RecyclerView f1832n;

    /* JADX INFO: renamed from: u */
    public final ValueAnimator f1839u;

    /* JADX INFO: renamed from: v */
    public int f1840v;

    /* JADX INFO: renamed from: w */
    public final RunnableC0097c f1841w;

    /* JADX INFO: renamed from: l */
    public int f1830l = 0;

    /* JADX INFO: renamed from: m */
    public int f1831m = 0;

    /* JADX INFO: renamed from: o */
    public final boolean f1833o = false;

    /* JADX INFO: renamed from: p */
    public final boolean f1834p = false;

    /* JADX INFO: renamed from: q */
    public int f1835q = 0;

    /* JADX INFO: renamed from: r */
    public int f1836r = 0;

    /* JADX INFO: renamed from: s */
    public final int[] f1837s = new int[2];

    /* JADX INFO: renamed from: t */
    public final int[] f1838t = new int[2];

    public C0741g(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i4, int i5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1839u = valueAnimatorOfFloat;
        this.f1840v = 0;
        RunnableC0097c runnableC0097c = new RunnableC0097c(6, this);
        this.f1841w = runnableC0097c;
        C0738d c0738d = new C0738d();
        this.f1820b = stateListDrawable;
        this.f1821c = drawable;
        this.f1824f = stateListDrawable2;
        this.f1825g = drawable2;
        this.f1822d = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f1823e = Math.max(i3, drawable.getIntrinsicWidth());
        this.f1826h = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f1827i = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f1819a = i5;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0739e(this));
        valueAnimatorOfFloat.addUpdateListener(new C0740f(this));
        RecyclerView recyclerView2 = this.f1832n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            AbstractC0754t abstractC0754t = recyclerView2.f2797n;
            if (abstractC0754t != null) {
                abstractC0754t.mo1374a("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f2798o;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m2162m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1832n;
            recyclerView3.f2799p.remove(this);
            if (recyclerView3.f2800q == this) {
                recyclerView3.f2800q = null;
            }
            ArrayList arrayList2 = this.f1832n.f2780d0;
            if (arrayList2 != null) {
                arrayList2.remove(c0738d);
            }
            this.f1832n.removeCallbacks(runnableC0097c);
        }
        this.f1832n = recyclerView;
        if (recyclerView != null) {
            AbstractC0754t abstractC0754t2 = recyclerView.f2797n;
            if (abstractC0754t2 != null) {
                abstractC0754t2.mo1374a("Cannot add item decoration during a scroll  or layout");
            }
            ArrayList arrayList3 = recyclerView.f2798o;
            if (arrayList3.isEmpty()) {
                recyclerView.setWillNotDraw(false);
            }
            arrayList3.add(this);
            recyclerView.m2162m();
            recyclerView.requestLayout();
            this.f1832n.f2799p.add(this);
            RecyclerView recyclerView4 = this.f1832n;
            if (recyclerView4.f2780d0 == null) {
                recyclerView4.f2780d0 = new ArrayList();
            }
            recyclerView4.f2780d0.add(c0738d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m1354d(float f2, float f3, int[] iArr, int i3, int i4, int i5) {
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

    /* JADX INFO: renamed from: a */
    public final boolean m1355a(float f2, float f3) {
        return f3 >= ((float) (this.f1831m - this.f1826h)) && f2 >= ((float) (0 - (0 / 2))) && f2 <= ((float) ((0 / 2) + 0));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1356b(float f2, float f3) {
        RecyclerView recyclerView = this.f1832n;
        Field field = AbstractC0024B.f28a;
        boolean z3 = recyclerView.getLayoutDirection() == 1;
        int i3 = this.f1822d;
        if (z3) {
            if (f2 > i3 / 2) {
                return false;
            }
        } else if (f2 < this.f1830l - i3) {
            return false;
        }
        int i4 = 0 / 2;
        return f3 >= ((float) (0 - i4)) && f3 <= ((float) (i4 + 0));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1357c(MotionEvent motionEvent) {
        int i3 = this.f1835q;
        if (i3 == 1) {
            boolean zM1356b = m1356b(motionEvent.getX(), motionEvent.getY());
            boolean zM1355a = m1355a(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zM1356b && !zM1355a) {
                return false;
            }
            if (zM1355a) {
                this.f1836r = 1;
                this.f1829k = (int) motionEvent.getX();
            } else if (zM1356b) {
                this.f1836r = 2;
                this.f1828j = (int) motionEvent.getY();
            }
            m1358e(2);
        } else if (i3 != 2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m1358e(int i3) {
        RunnableC0097c runnableC0097c = this.f1841w;
        StateListDrawable stateListDrawable = this.f1820b;
        if (i3 == 2 && this.f1835q != 2) {
            stateListDrawable.setState(f1817x);
            this.f1832n.removeCallbacks(runnableC0097c);
        }
        if (i3 == 0) {
            this.f1832n.invalidate();
        } else {
            m1359f();
        }
        if (this.f1835q == 2 && i3 != 2) {
            stateListDrawable.setState(f1818y);
            this.f1832n.removeCallbacks(runnableC0097c);
            this.f1832n.postDelayed(runnableC0097c, 1200);
        } else if (i3 == 1) {
            this.f1832n.removeCallbacks(runnableC0097c);
            this.f1832n.postDelayed(runnableC0097c, 1500);
        }
        this.f1835q = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m1359f() {
        int i3 = this.f1840v;
        ValueAnimator valueAnimator = this.f1839u;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f1840v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
