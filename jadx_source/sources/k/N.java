package k;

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
import o.AbstractC0611d;
import o.C0612e;
import o.C0619l;
import s.AbstractC0677a;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static N f4317g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f4319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f4320b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f4321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4322d;
    public e1.n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f4316f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M f4318h = new M(6);

    public static synchronized N b() {
        try {
            if (f4317g == null) {
                f4317g = new N();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4317g;
    }

    public static synchronized PorterDuffColorFilter e(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        M m3 = f4318h;
        m3.getClass();
        int i4 = (31 + i3) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) m3.a(Integer.valueOf(mode.hashCode() + i4));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i3, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i3) {
        Drawable drawableNewDrawable;
        Object obj;
        if (this.f4321c == null) {
            this.f4321c = new TypedValue();
        }
        TypedValue typedValue = this.f4321c;
        context.getResources().getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C0612e c0612e = (C0612e) this.f4320b.get(context);
            drawableNewDrawable = null;
            if (c0612e != null) {
                int iB = AbstractC0611d.b(c0612e.f5047g, c0612e.f5049i, j3);
                if (iB < 0 || (obj = c0612e.f5048h[iB]) == C0612e.f5045j) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iB2 = AbstractC0611d.b(c0612e.f5047g, c0612e.f5049i, j3);
                        if (iB2 >= 0) {
                            Object[] objArr = c0612e.f5048h;
                            Object obj2 = objArr[iB2];
                            Object obj3 = C0612e.f5045j;
                            if (obj2 != obj3) {
                                objArr[iB2] = obj3;
                                c0612e.f5046f = true;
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
        if (this.e != null && i3 == R.drawable.abc_cab_background_top_material) {
            layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131165201)});
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        C0612e c0612e2 = (C0612e) this.f4320b.get(context);
                        if (c0612e2 == null) {
                            c0612e2 = new C0612e();
                            this.f4320b.put(context, c0612e2);
                        }
                        c0612e2.b(j3, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i3) {
        return d(context, i3);
    }

    public final synchronized Drawable d(Context context, int i3) {
        Drawable drawableA;
        try {
            if (!this.f4322d) {
                this.f4322d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof Y.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f4322d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i3);
            if (drawableA == null) {
                drawableA = AbstractC0677a.b(context, i3);
            }
            if (drawableA != null) {
                drawableA = g(context, i3, drawableA);
            }
            if (drawableA != null) {
                Rect rect = AbstractC0478x.f4491a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i3) {
        ColorStateList colorStateList;
        int i4;
        C0619l c0619l;
        Object obj;
        WeakHashMap weakHashMap = this.f4319a;
        ColorStateList colorStateListM = null;
        if (weakHashMap == null || (c0619l = (C0619l) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iA = AbstractC0611d.a(c0619l.f5076h, i3, c0619l.f5074f);
            if (iA < 0 || (obj = c0619l.f5075g[iA]) == C0619l.f5073i) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            e1.n nVar = this.e;
            if (nVar != null) {
                colorStateListM = nVar.m(context, i3);
            }
            if (colorStateListM != null) {
                if (this.f4319a == null) {
                    this.f4319a = new WeakHashMap();
                }
                C0619l c0619l2 = (C0619l) this.f4319a.get(context);
                if (c0619l2 == null) {
                    c0619l2 = new C0619l();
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
                    c0619l2.f5074f = new int[i7];
                    c0619l2.f5075g = new Object[i7];
                    this.f4319a.put(context, c0619l2);
                }
                c0619l2.a(i3, colorStateListM);
            }
            colorStateList = colorStateListM;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.N.g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
