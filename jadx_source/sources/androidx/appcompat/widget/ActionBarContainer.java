package androidx.appcompat.widget;

import B.B;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import f.AbstractC0318a;
import java.lang.reflect.Field;
import k.C0456a;
import k.P;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f2153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f2154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f2155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f2157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2159m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2160n;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0456a c0456a = new C0456a(this);
        Field field = B.f28a;
        setBackground(c0456a);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3372a);
        boolean z3 = false;
        this.f2155i = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f2156j = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f2160n = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f2158l = true;
            this.f2157k = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f2158l ? !(this.f2155i != null || this.f2156j != null) : this.f2157k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2155i;
        if (drawable != null && drawable.isStateful()) {
            this.f2155i.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2156j;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2156j.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2157k;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2157k.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2155i;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2156j;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2157k;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2153g = findViewById(R.id.action_bar);
        this.f2154h = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2152f || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        boolean z4 = true;
        if (this.f2158l) {
            Drawable drawable = this.f2157k;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = false;
            }
        } else {
            if (this.f2155i == null) {
                z4 = false;
            } else if (this.f2153g.getVisibility() == 0) {
                this.f2155i.setBounds(this.f2153g.getLeft(), this.f2153g.getTop(), this.f2153g.getRight(), this.f2153g.getBottom());
            } else {
                View view = this.f2154h;
                if (view == null || view.getVisibility() != 0) {
                    this.f2155i.setBounds(0, 0, 0, 0);
                } else {
                    this.f2155i.setBounds(this.f2154h.getLeft(), this.f2154h.getTop(), this.f2154h.getRight(), this.f2154h.getBottom());
                }
            }
            this.f2159m = false;
        }
        if (z4) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        if (this.f2153g == null && View.MeasureSpec.getMode(i4) == Integer.MIN_VALUE && (i5 = this.f2160n) >= 0) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i5, View.MeasureSpec.getSize(i4)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i4);
        if (this.f2153g == null) {
            return;
        }
        View.MeasureSpec.getMode(i4);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2155i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2155i);
        }
        this.f2155i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2153g;
            if (view != null) {
                this.f2155i.setBounds(view.getLeft(), this.f2153g.getTop(), this.f2153g.getRight(), this.f2153g.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f2158l ? !(this.f2155i != null || this.f2156j != null) : this.f2157k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2157k;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2157k);
        }
        this.f2157k = drawable;
        boolean z3 = this.f2158l;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f2157k) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.f2155i != null || this.f2156j != null) : this.f2157k == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f2156j;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2156j);
        }
        this.f2156j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2159m && this.f2156j != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f2158l ? !(this.f2155i != null || this.f2156j != null) : this.f2157k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z3) {
        this.f2152f = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z3 = i3 == 0;
        Drawable drawable = this.f2155i;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f2156j;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f2157k;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2155i;
        boolean z3 = this.f2158l;
        return (drawable == drawable2 && !z3) || (drawable == this.f2156j && this.f2159m) || ((drawable == this.f2157k && z3) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    public void setTabContainer(P p3) {
    }
}
