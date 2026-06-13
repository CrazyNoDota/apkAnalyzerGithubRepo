package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import f.AbstractC0318a;
import g.AbstractC0319a;
import j.AbstractC0412l;
import j.InterfaceC0418r;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class I implements InterfaceC0418r {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Method f4287B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Method f4288C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final r f4289A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f4290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ListAdapter f4291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K f4292h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4298n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public H.b f4300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f4301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AbstractC0412l f4302r;
    public final Handler w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f4308y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4309z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4293i = -2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4299o = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final F f4303s = new F(this, 1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final H f4304t = new H(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final G f4305u = new G(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final F f4306v = new F(this, 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f4307x = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f4287B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f4288C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public I(Context context, int i3) {
        int resourceId;
        this.f4290f = context;
        this.w = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0318a.f3381k, i3, 0);
        this.f4294j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f4295k = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f4296l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        r rVar = new r(context, null, i3, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC0318a.f3385o, i3, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            G.k.c(rVar, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        rVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC0319a.a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f4289A = rVar;
        rVar.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        H.b bVar = this.f4300p;
        if (bVar == null) {
            this.f4300p = new H.b(1, this);
        } else {
            ListAdapter listAdapter2 = this.f4291g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f4291g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f4300p);
        }
        K k3 = this.f4292h;
        if (k3 != null) {
            k3.setAdapter(this.f4291g);
        }
    }

    @Override // j.InterfaceC0418r
    public final void c() {
        int i3;
        K k3;
        K k4 = this.f4292h;
        r rVar = this.f4289A;
        Context context = this.f4290f;
        if (k4 == null) {
            K k5 = new K(context, !this.f4309z);
            k5.setHoverListener((L) this);
            this.f4292h = k5;
            k5.setAdapter(this.f4291g);
            this.f4292h.setOnItemClickListener(this.f4302r);
            this.f4292h.setFocusable(true);
            this.f4292h.setFocusableInTouchMode(true);
            this.f4292h.setOnItemSelectedListener(new E(i, this));
            this.f4292h.setOnScrollListener(this.f4305u);
            rVar.setContentView(this.f4292h);
        }
        Drawable background = rVar.getBackground();
        Rect rect = this.f4307x;
        if (background != null) {
            background.getPadding(rect);
            int i4 = rect.top;
            i3 = rect.bottom + i4;
            if (!this.f4296l) {
                this.f4295k = -i4;
            }
        } else {
            rect.setEmpty();
            i3 = 0;
        }
        int maxAvailableHeight = rVar.getMaxAvailableHeight(this.f4301q, this.f4295k, rVar.getInputMethodMode() == 2);
        int i5 = this.f4293i;
        int iA = this.f4292h.a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), maxAvailableHeight);
        int paddingBottom = iA + (iA > 0 ? this.f4292h.getPaddingBottom() + this.f4292h.getPaddingTop() + i3 : 0);
        this.f4289A.getInputMethodMode();
        G.k.d(rVar, 1002);
        if (rVar.isShowing()) {
            View view = this.f4301q;
            Field field = B.B.f28a;
            if (view.isAttachedToWindow()) {
                int width = this.f4293i;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f4301q.getWidth();
                }
                rVar.setOutsideTouchable(true);
                rVar.update(this.f4301q, this.f4294j, this.f4295k, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f4293i;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f4301q.getWidth();
        }
        rVar.setWidth(width2);
        rVar.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f4287B;
            if (method != null) {
                try {
                    method.invoke(rVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            rVar.setIsClippedToScreen(true);
        }
        rVar.setOutsideTouchable(true);
        rVar.setTouchInterceptor(this.f4304t);
        if (this.f4298n) {
            G.k.c(rVar, this.f4297m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f4288C;
            if (method2 != null) {
                try {
                    method2.invoke(rVar, this.f4308y);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            rVar.setEpicenterBounds(this.f4308y);
        }
        rVar.showAsDropDown(this.f4301q, this.f4294j, this.f4295k, this.f4299o);
        this.f4292h.setSelection(-1);
        if ((!this.f4309z || this.f4292h.isInTouchMode()) && (k3 = this.f4292h) != null) {
            k3.setListSelectionHidden(true);
            k3.requestLayout();
        }
        if (this.f4309z) {
            return;
        }
        this.w.post(this.f4306v);
    }

    @Override // j.InterfaceC0418r
    public final void dismiss() {
        r rVar = this.f4289A;
        rVar.dismiss();
        rVar.setContentView(null);
        this.f4292h = null;
        this.w.removeCallbacks(this.f4303s);
    }

    @Override // j.InterfaceC0418r
    public final boolean g() {
        return this.f4289A.isShowing();
    }

    @Override // j.InterfaceC0418r
    public final ListView h() {
        return this.f4292h;
    }
}
