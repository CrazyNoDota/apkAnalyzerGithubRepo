package p128k;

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
import p009C0.RunnableC0097c;
import p023G.ViewOnTouchListenerC0198f;

/* JADX INFO: renamed from: k.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1704z extends ListView {

    /* JADX INFO: renamed from: f */
    public final Rect f4707f;

    /* JADX INFO: renamed from: g */
    public int f4708g;

    /* JADX INFO: renamed from: h */
    public int f4709h;

    /* JADX INFO: renamed from: i */
    public int f4710i;

    /* JADX INFO: renamed from: j */
    public int f4711j;

    /* JADX INFO: renamed from: k */
    public int f4712k;

    /* JADX INFO: renamed from: l */
    public final Field f4713l;

    /* JADX INFO: renamed from: m */
    public C1703y f4714m;

    /* JADX INFO: renamed from: n */
    public boolean f4715n;

    /* JADX INFO: renamed from: o */
    public final boolean f4716o;

    /* JADX INFO: renamed from: p */
    public boolean f4717p;

    /* JADX INFO: renamed from: q */
    public ViewOnTouchListenerC0198f f4718q;

    /* JADX INFO: renamed from: r */
    public RunnableC0097c f4719r;

    public AbstractC1704z(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f4707f = new Rect();
        this.f4708g = 0;
        this.f4709h = 0;
        this.f4710i = 0;
        this.f4711j = 0;
        this.f4716o = z3;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f4713l = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3616a(int i3, int i4) {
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m3617b(int r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.AbstractC1704z.m3617b(int, android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f4707f;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f4719r != null) {
            return;
        }
        super.drawableStateChanged();
        C1703y c1703y = this.f4714m;
        if (c1703y != null) {
            c1703y.f4706g = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f4717p && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f4716o || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f4716o || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f4716o || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f4716o && this.f4715n) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f4719r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f4719r == null) {
            RunnableC0097c runnableC0097c = new RunnableC0097c(12, this);
            this.f4719r = runnableC0097c;
            post(runnableC0097c);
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
                if (selector != null && this.f4717p && isPressed()) {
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
            this.f4712k = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0097c runnableC0097c = this.f4719r;
        if (runnableC0097c != null) {
            AbstractC1704z abstractC1704z = (AbstractC1704z) runnableC0097c.f121g;
            abstractC1704z.f4719r = null;
            abstractC1704z.removeCallbacks(runnableC0097c);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f4715n = z3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C1703y c1703y = null;
        if (drawable != null) {
            C1703y c1703y2 = new C1703y();
            Drawable drawable2 = c1703y2.f4705f;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            c1703y2.f4705f = drawable;
            drawable.setCallback(c1703y2);
            c1703y2.f4706g = true;
            c1703y = c1703y2;
        }
        this.f4714m = c1703y;
        super.setSelector(c1703y);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f4708g = rect.left;
        this.f4709h = rect.top;
        this.f4710i = rect.right;
        this.f4711j = rect.bottom;
    }
}
