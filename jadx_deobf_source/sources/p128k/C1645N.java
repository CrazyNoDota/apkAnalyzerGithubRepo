package p128k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kz.oigroup.sapar.R;
import p086Y.AbstractC0834a;
import p108e1.C1338n;
import p143o.AbstractC1894d;
import p143o.C1895e;
import p143o.C1902l;
import p158s.AbstractC2049a;

/* JADX INFO: renamed from: k.N */
/* JADX INFO: loaded from: classes.dex */
public final class C1645N {

    /* JADX INFO: renamed from: g */
    public static C1645N f4516g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap f4518a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f4519b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f4520c;

    /* JADX INFO: renamed from: d */
    public boolean f4521d;

    /* JADX INFO: renamed from: e */
    public C1338n f4522e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f4515f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final C1644M f4517h = new C1644M(6);

    /* JADX INFO: renamed from: b */
    public static synchronized C1645N m3543b() {
        try {
            if (f4516g == null) {
                f4516g = new C1645N();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4516g;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m3544e(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C1644M c1644m = f4517h;
        c1644m.getClass();
        int i4 = (31 + i3) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c1644m.m3774a(Integer.valueOf(mode.hashCode() + i4));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i3, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m3545a(Context context, int i3) {
        Drawable drawableNewDrawable;
        Object obj;
        if (this.f4520c == null) {
            this.f4520c = new TypedValue();
        }
        TypedValue typedValue = this.f4520c;
        context.getResources().getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C1895e c1895e = (C1895e) this.f4519b.get(context);
            drawableNewDrawable = null;
            if (c1895e != null) {
                int iM3771b = AbstractC1894d.m3771b(c1895e.f5281g, c1895e.f5283i, j3);
                if (iM3771b < 0 || (obj = c1895e.f5282h[iM3771b]) == C1895e.f5279j) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iM3771b2 = AbstractC1894d.m3771b(c1895e.f5281g, c1895e.f5283i, j3);
                        if (iM3771b2 >= 0) {
                            Object[] objArr = c1895e.f5282h;
                            Object obj2 = objArr[iM3771b2];
                            Object obj3 = C1895e.f5279j;
                            if (obj2 != obj3) {
                                objArr[iM3771b2] = obj3;
                                c1895e.f5280f = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f4522e != null && i3 == R.drawable.abc_cab_background_top_material) {
            layerDrawable = new LayerDrawable(new Drawable[]{m3546c(context, R.drawable.abc_cab_background_internal_bg), m3546c(context, 2131165201)});
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        C1895e c1895e2 = (C1895e) this.f4519b.get(context);
                        if (c1895e2 == null) {
                            c1895e2 = new C1895e();
                            this.f4519b.put(context, c1895e2);
                        }
                        c1895e2.m3773b(j3, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawable;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Drawable m3546c(Context context, int i3) {
        return m3547d(context, i3);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m3547d(Context context, int i3) {
        Drawable drawableM3545a;
        try {
            if (!this.f4521d) {
                this.f4521d = true;
                Drawable drawableM3546c = m3546c(context, R.drawable.abc_vector_test);
                if (drawableM3546c == null || (!(drawableM3546c instanceof AbstractC0834a) && !"android.graphics.drawable.VectorDrawable".equals(drawableM3546c.getClass().getName()))) {
                    this.f4521d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM3545a = m3545a(context, i3);
            if (drawableM3545a == null) {
                drawableM3545a = AbstractC2049a.m3900b(context, i3);
            }
            if (drawableM3545a != null) {
                drawableM3545a = m3549g(context, i3, drawableM3545a);
            }
            if (drawableM3545a != null) {
                Rect rect = AbstractC1702x.f4703a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM3545a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ColorStateList m3548f(Context context, int i3) {
        ColorStateList colorStateList;
        int i4;
        C1902l c1902l;
        Object obj;
        WeakHashMap weakHashMap = this.f4518a;
        ColorStateList colorStateListM3019m = null;
        if (weakHashMap == null || (c1902l = (C1902l) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iM3770a = AbstractC1894d.m3770a(c1902l.f5311h, i3, c1902l.f5309f);
            if (iM3770a < 0 || (obj = c1902l.f5310g[iM3770a]) == C1902l.f5308i) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            C1338n c1338n = this.f4522e;
            if (c1338n != null) {
                colorStateListM3019m = c1338n.m3019m(context, i3);
            }
            if (colorStateListM3019m != null) {
                if (this.f4518a == null) {
                    this.f4518a = new WeakHashMap();
                }
                C1902l c1902l2 = (C1902l) this.f4518a.get(context);
                if (c1902l2 == null) {
                    c1902l2 = new C1902l();
                    int i5 = 4;
                    while (true) {
                        i4 = 40;
                        if (i5 >= 32) {
                            break;
                        }
                        int i6 = (1 << i5) - 12;
                        if (40 <= i6) {
                            i4 = i6;
                            break;
                        }
                        i5++;
                    }
                    int i7 = i4 / 4;
                    c1902l2.f5309f = new int[i7];
                    c1902l2.f5310g = new Object[i7];
                    this.f4518a.put(context, c1902l2);
                }
                c1902l2.m3785a(i3, colorStateListM3019m);
            }
            colorStateList = colorStateListM3019m;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable m3549g(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.C1645N.m3549g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
