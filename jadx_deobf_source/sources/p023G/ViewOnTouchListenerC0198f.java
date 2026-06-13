package p023G;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import p009C0.RunnableC0097c;
import p128k.AbstractC1704z;

/* JADX INFO: renamed from: G.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0198f implements View.OnTouchListener {

    /* JADX INFO: renamed from: r */
    public static final int f347r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a */
    public final C0193a f348a;

    /* JADX INFO: renamed from: b */
    public final AccelerateInterpolator f349b;

    /* JADX INFO: renamed from: c */
    public final ListView f350c;

    /* JADX INFO: renamed from: d */
    public RunnableC0097c f351d;

    /* JADX INFO: renamed from: e */
    public final float[] f352e;

    /* JADX INFO: renamed from: f */
    public final float[] f353f;

    /* JADX INFO: renamed from: g */
    public final int f354g;

    /* JADX INFO: renamed from: h */
    public final int f355h;

    /* JADX INFO: renamed from: i */
    public final float[] f356i;

    /* JADX INFO: renamed from: j */
    public final float[] f357j;

    /* JADX INFO: renamed from: k */
    public final float[] f358k;

    /* JADX INFO: renamed from: l */
    public boolean f359l;

    /* JADX INFO: renamed from: m */
    public boolean f360m;

    /* JADX INFO: renamed from: n */
    public boolean f361n;

    /* JADX INFO: renamed from: o */
    public boolean f362o;

    /* JADX INFO: renamed from: p */
    public boolean f363p;

    /* JADX INFO: renamed from: q */
    public final AbstractC1704z f364q;

    public ViewOnTouchListenerC0198f(AbstractC1704z abstractC1704z) {
        C0193a c0193a = new C0193a();
        c0193a.f341e = Long.MIN_VALUE;
        c0193a.f343g = -1L;
        c0193a.f342f = 0L;
        this.f348a = c0193a;
        this.f349b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f352e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f353f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f356i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f357j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f358k = fArr5;
        this.f350c = abstractC1704z;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f354g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f355h = f347r;
        c0193a.f337a = 500;
        c0193a.f338b = 500;
        this.f364q = abstractC1704z;
    }

    /* JADX INFO: renamed from: b */
    public static float m587b(float f2, float f3, float f4) {
        return f2 > f4 ? f4 : f2 < f3 ? f3 : f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float m588a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f352e
            r0 = r0[r4]
            float[] r1 = r3.f353f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = m587b(r0, r2, r1)
            float r1 = r3.m589c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.m589c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f349b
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
            float r5 = m587b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f356i
            r0 = r0[r4]
            float[] r1 = r3.f357j
            r1 = r1[r4]
            float[] r2 = r3.f358k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r4 = m587b(r5, r1, r4)
            return r4
        L51:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = m587b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p023G.ViewOnTouchListenerC0198f.m588a(int, float, float, float):float");
    }

    /* JADX INFO: renamed from: c */
    public final float m589c(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i3 = this.f354g;
        if (i3 == 0 || i3 == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (this.f362o && i3 == 1) {
                    return 1.0f;
                }
            }
        } else if (i3 == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m590d() {
        int i3 = 0;
        if (this.f360m) {
            this.f362o = false;
            return;
        }
        C0193a c0193a = this.f348a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i4 = (int) (jCurrentAnimationTimeMillis - c0193a.f341e);
        int i5 = c0193a.f338b;
        if (i4 > i5) {
            i3 = i5;
        } else if (i4 >= 0) {
            i3 = i4;
        }
        c0193a.f345i = i3;
        c0193a.f344h = c0193a.m578a(jCurrentAnimationTimeMillis);
        c0193a.f343g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m591e() {
        AbstractC1704z abstractC1704z;
        int count;
        C0193a c0193a = this.f348a;
        float f2 = c0193a.f340d;
        int iAbs = (int) (f2 / Math.abs(f2));
        Math.abs(c0193a.f339c);
        if (iAbs == 0 || (count = (abstractC1704z = this.f364q).getCount()) == 0) {
            return false;
        }
        int childCount = abstractC1704z.getChildCount();
        int firstVisiblePosition = abstractC1704z.getFirstVisiblePosition();
        int i3 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i3 >= count && abstractC1704z.getChildAt(childCount - 1).getBottom() <= abstractC1704z.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && abstractC1704z.getChildAt(0).getTop() >= 0) {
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
            boolean r0 = r7.f363p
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
            r7.m590d()
            goto L7c
        L1a:
            r7.f361n = r2
            r7.f359l = r1
        L1e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f350c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.m588a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.m588a(r2, r9, r8, r3)
            G.a r9 = r7.f348a
            r9.f339c = r0
            r9.f340d = r8
            boolean r8 = r7.f362o
            if (r8 != 0) goto L7c
            boolean r8 = r7.m591e()
            if (r8 == 0) goto L7c
            C0.c r8 = r7.f351d
            if (r8 != 0) goto L60
            C0.c r8 = new C0.c
            r9 = 4
            r8.<init>(r9, r7)
            r7.f351d = r8
        L60:
            r7.f362o = r2
            r7.f360m = r2
            boolean r8 = r7.f359l
            if (r8 != 0) goto L75
            int r8 = r7.f355h
            if (r8 <= 0) goto L75
            C0.c r9 = r7.f351d
            long r5 = (long) r8
            java.lang.reflect.Field r8 = p004B.AbstractC0024B.f28a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            C0.c r8 = r7.f351d
            r8.run()
        L7a:
            r7.f359l = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p023G.ViewOnTouchListenerC0198f.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
