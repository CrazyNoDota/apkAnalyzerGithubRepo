package k;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0480z extends ListView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f4495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Field f4501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0479y f4502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public G.f f4506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0.c f4507r;

    public AbstractC0480z(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f4495f = new Rect();
        this.f4496g = 0;
        this.f4497h = 0;
        this.f4498i = 0;
        this.f4499j = 0;
        this.f4504o = z3;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f4501l = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    public final int a(int i3, int i4) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i5 = 0;
        View view = null;
        for (int i6 = 0; i6 < count; i6++) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i7 = layoutParams.height;
            view.measure(i3, i7 > 0 ? View.MeasureSpec.makeMeasureSpec(i7, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return i4;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(int r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.AbstractC0480z.b(int, android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f4495f;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f4507r != null) {
            return;
        }
        super.drawableStateChanged();
        C0479y c0479y = this.f4502m;
        if (c0479y != null) {
            c0479y.f4494g = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f4505p && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f4504o || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f4504o || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f4504o || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f4504o && this.f4503n) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f4507r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f4507r == null) {
            C0.c cVar = new C0.c(12, this);
            this.f4507r = cVar;
            post(cVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                Drawable selector = getSelector();
                if (selector != null && this.f4505p && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f4500k = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        C0.c cVar = this.f4507r;
        if (cVar != null) {
            AbstractC0480z abstractC0480z = (AbstractC0480z) cVar.f112g;
            abstractC0480z.f4507r = null;
            abstractC0480z.removeCallbacks(cVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f4503n = z3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C0479y c0479y = null;
        if (drawable != null) {
            C0479y c0479y2 = new C0479y();
            Drawable drawable2 = c0479y2.f4493f;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c0479y2.f4493f = drawable;
            drawable.setCallback(c0479y2);
            c0479y2.f4494g = true;
            c0479y = c0479y2;
        }
        this.f4502m = c0479y;
        super.setSelector(c0479y);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f4496g = rect.left;
        this.f4497h = rect.top;
        this.f4498i = rect.right;
        this.f4499j = rect.bottom;
    }
}
