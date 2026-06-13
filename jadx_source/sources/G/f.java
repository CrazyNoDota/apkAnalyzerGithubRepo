package G;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import k.AbstractC0480z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f324r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0.c f328d;
    public final float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC0480z f340q;

    public f(AbstractC0480z abstractC0480z) {
        a aVar = new a();
        aVar.e = Long.MIN_VALUE;
        aVar.f320g = -1L;
        aVar.f319f = 0L;
        this.f325a = aVar;
        this.f326b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f329f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f332i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f333j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f334k = fArr5;
        this.f327c = abstractC0480z;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f330g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f331h = f324r;
        aVar.f315a = 500;
        aVar.f316b = 500;
        this.f340q = abstractC0480z;
    }

    public static float b(float f2, float f3, float f4) {
        return f2 > f4 ? f4 : f2 < f3 ? f3 : f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.e
            r0 = r0[r4]
            float[] r1 = r3.f329f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f326b
            if (r6 >= 0) goto L25
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L2d
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L36
            float r5 = r0.getInterpolation(r5)
        L2d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f332i
            r0 = r0[r4]
            float[] r1 = r3.f333j
            r1 = r1[r4]
            float[] r2 = r3.f334k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L51:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: G.f.a(int, float, float, float):float");
    }

    public final float c(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i3 = this.f330g;
        if (i3 == 0 || i3 == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (this.f338o && i3 == 1) {
                    return 1.0f;
                }
            }
        } else if (i3 == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    public final void d() {
        int i3 = 0;
        if (this.f336m) {
            this.f338o = false;
            return;
        }
        a aVar = this.f325a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i4 = (int) (jCurrentAnimationTimeMillis - aVar.e);
        int i5 = aVar.f316b;
        if (i4 > i5) {
            i3 = i5;
        } else if (i4 >= 0) {
            i3 = i4;
        }
        aVar.f322i = i3;
        aVar.f321h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f320g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        AbstractC0480z abstractC0480z;
        int count;
        a aVar = this.f325a;
        float f2 = aVar.f318d;
        int iAbs = (int) (f2 / Math.abs(f2));
        Math.abs(aVar.f317c);
        if (iAbs == 0 || (count = (abstractC0480z = this.f340q).getCount()) == 0) {
            return false;
        }
        int childCount = abstractC0480z.getChildCount();
        int firstVisiblePosition = abstractC0480z.getFirstVisiblePosition();
        int i3 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i3 >= count && abstractC0480z.getChildAt(childCount - 1).getBottom() <= abstractC0480z.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && abstractC0480z.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f339p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r8 = 3
            if (r0 == r8) goto L16
            goto L7c
        L16:
            r7.d()
            goto L7c
        L1a:
            r7.f337n = r2
            r7.f335l = r1
        L1e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f327c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            G.a r9 = r7.f325a
            r9.f317c = r0
            r9.f318d = r8
            boolean r8 = r7.f338o
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            C0.c r8 = r7.f328d
            if (r8 != 0) goto L60
            C0.c r8 = new C0.c
            r9 = 4
            r8.<init>(r9, r7)
            r7.f328d = r8
        L60:
            r7.f338o = r2
            r7.f336m = r2
            boolean r8 = r7.f335l
            if (r8 != 0) goto L75
            int r8 = r7.f331h
            if (r8 <= 0) goto L75
            C0.c r9 = r7.f328d
            long r5 = (long) r8
            java.lang.reflect.Field r8 = B.B.f28a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            C0.c r8 = r7.f328d
            r8.run()
        L7a:
            r7.f335l = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G.f.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
