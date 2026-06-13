package p128k;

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
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p004B.AbstractC0024B;
import p023G.AbstractC0203k;
import p027H.C0244b;
import p110f.AbstractC1345a;
import p112g.AbstractC1362a;
import p124j.AbstractC1535l;
import p124j.InterfaceC1541r;

/* JADX INFO: renamed from: k.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1640I implements InterfaceC1541r {

    /* JADX INFO: renamed from: B */
    public static final Method f4485B;

    /* JADX INFO: renamed from: C */
    public static final Method f4486C;

    /* JADX INFO: renamed from: A */
    public final C1691r f4487A;

    /* JADX INFO: renamed from: f */
    public final Context f4488f;

    /* JADX INFO: renamed from: g */
    public ListAdapter f4489g;

    /* JADX INFO: renamed from: h */
    public C1642K f4490h;

    /* JADX INFO: renamed from: j */
    public int f4492j;

    /* JADX INFO: renamed from: k */
    public int f4493k;

    /* JADX INFO: renamed from: l */
    public boolean f4494l;

    /* JADX INFO: renamed from: m */
    public boolean f4495m;

    /* JADX INFO: renamed from: n */
    public boolean f4496n;

    /* JADX INFO: renamed from: p */
    public C0244b f4498p;

    /* JADX INFO: renamed from: q */
    public View f4499q;

    /* JADX INFO: renamed from: r */
    public AbstractC1535l f4500r;

    /* JADX INFO: renamed from: w */
    public final Handler f4505w;

    /* JADX INFO: renamed from: y */
    public Rect f4507y;

    /* JADX INFO: renamed from: z */
    public boolean f4508z;

    /* JADX INFO: renamed from: i */
    public int f4491i = -2;

    /* JADX INFO: renamed from: o */
    public int f4497o = 0;

    /* JADX INFO: renamed from: s */
    public final RunnableC1637F f4501s = new RunnableC1637F(this, 1);

    /* JADX INFO: renamed from: t */
    public final ViewOnTouchListenerC1639H f4502t = new ViewOnTouchListenerC1639H(this);

    /* JADX INFO: renamed from: u */
    public final C1638G f4503u = new C1638G(this);

    /* JADX INFO: renamed from: v */
    public final RunnableC1637F f4504v = new RunnableC1637F(this, 0);

    /* JADX INFO: renamed from: x */
    public final Rect f4506x = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f4485B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f4486C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC1640I(Context context, int i3) {
        int resourceId;
        this.f4488f = context;
        this.f4505w = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1345a.f3532k, i3, 0);
        this.f4492j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f4493k = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f4494l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1691r c1691r = new C1691r(context, null, i3, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC1345a.f3536o, i3, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            AbstractC0203k.m595c(c1691r, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c1691r.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : AbstractC1362a.m3041a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f4487A = c1691r;
        c1691r.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m3542a(ListAdapter listAdapter) {
        C0244b c0244b = this.f4498p;
        if (c0244b == null) {
            this.f4498p = new C0244b(1, this);
        } else {
            ListAdapter listAdapter2 = this.f4489g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c0244b);
            }
        }
        this.f4489g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f4498p);
        }
        C1642K c1642k = this.f4490h;
        if (c1642k != null) {
            c1642k.setAdapter(this.f4489g);
        }
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: c */
    public final void mo3245c() {
        int i3;
        C1642K c1642k;
        C1642K c1642k2 = this.f4490h;
        C1691r c1691r = this.f4487A;
        Context context = this.f4488f;
        if (c1642k2 == null) {
            C1642K c1642k3 = new C1642K(context, !this.f4508z);
            c1642k3.setHoverListener((C1643L) this);
            this.f4490h = c1642k3;
            c1642k3.setAdapter(this.f4489g);
            this.f4490h.setOnItemClickListener(this.f4500r);
            this.f4490h.setFocusable(true);
            this.f4490h.setFocusableInTouchMode(true);
            this.f4490h.setOnItemSelectedListener(new C1636E(i, this));
            this.f4490h.setOnScrollListener(this.f4503u);
            c1691r.setContentView(this.f4490h);
        }
        Drawable background = c1691r.getBackground();
        Rect rect = this.f4506x;
        if (background != null) {
            background.getPadding(rect);
            int i4 = rect.top;
            i3 = rect.bottom + i4;
            if (!this.f4494l) {
                this.f4493k = -i4;
            }
        } else {
            rect.setEmpty();
            i3 = 0;
        }
        int maxAvailableHeight = c1691r.getMaxAvailableHeight(this.f4499q, this.f4493k, c1691r.getInputMethodMode() == 2);
        int i5 = this.f4491i;
        int iM3616a = this.f4490h.m3616a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), maxAvailableHeight);
        int paddingBottom = iM3616a + (iM3616a > 0 ? this.f4490h.getPaddingBottom() + this.f4490h.getPaddingTop() + i3 : 0);
        this.f4487A.getInputMethodMode();
        AbstractC0203k.m596d(c1691r, 1002);
        if (c1691r.isShowing()) {
            View view = this.f4499q;
            Field field = AbstractC0024B.f28a;
            if (view.isAttachedToWindow()) {
                int width = this.f4491i;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f4499q.getWidth();
                }
                c1691r.setOutsideTouchable(true);
                c1691r.update(this.f4499q, this.f4492j, this.f4493k, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f4491i;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f4499q.getWidth();
        }
        c1691r.setWidth(width2);
        c1691r.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f4485B;
            if (method != null) {
                try {
                    method.invoke(c1691r, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            c1691r.setIsClippedToScreen(true);
        }
        c1691r.setOutsideTouchable(true);
        c1691r.setTouchInterceptor(this.f4502t);
        if (this.f4496n) {
            AbstractC0203k.m595c(c1691r, this.f4495m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f4486C;
            if (method2 != null) {
                try {
                    method2.invoke(c1691r, this.f4507y);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            c1691r.setEpicenterBounds(this.f4507y);
        }
        c1691r.showAsDropDown(this.f4499q, this.f4492j, this.f4493k, this.f4497o);
        this.f4490h.setSelection(-1);
        if ((!this.f4508z || this.f4490h.isInTouchMode()) && (c1642k = this.f4490h) != null) {
            c1642k.setListSelectionHidden(true);
            c1642k.requestLayout();
        }
        if (this.f4508z) {
            return;
        }
        this.f4505w.post(this.f4504v);
    }

    @Override // p124j.InterfaceC1541r
    public final void dismiss() {
        C1691r c1691r = this.f4487A;
        c1691r.dismiss();
        c1691r.setContentView(null);
        this.f4490h = null;
        this.f4505w.removeCallbacks(this.f4501s);
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: g */
    public final boolean mo3248g() {
        return this.f4487A.isShowing();
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: h */
    public final ListView mo3249h() {
        return this.f4490h;
    }
}
