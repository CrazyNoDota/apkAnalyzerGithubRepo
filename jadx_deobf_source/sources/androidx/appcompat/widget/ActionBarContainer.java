package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p110f.AbstractC1345a;
import p128k.AbstractC1647P;
import p128k.C1657a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public boolean f2257f;

    /* JADX INFO: renamed from: g */
    public View f2258g;

    /* JADX INFO: renamed from: h */
    public View f2259h;

    /* JADX INFO: renamed from: i */
    public Drawable f2260i;

    /* JADX INFO: renamed from: j */
    public Drawable f2261j;

    /* JADX INFO: renamed from: k */
    public Drawable f2262k;

    /* JADX INFO: renamed from: l */
    public final boolean f2263l;

    /* JADX INFO: renamed from: m */
    public boolean f2264m;

    /* JADX INFO: renamed from: n */
    public final int f2265n;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1657a c1657a = new C1657a(this);
        Field field = AbstractC0024B.f28a;
        setBackground(c1657a);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1345a.f3522a);
        boolean z3 = false;
        this.f2260i = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f2261j = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f2265n = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f2263l = true;
            this.f2262k = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f2263l ? !(this.f2260i != null || this.f2261j != null) : this.f2262k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2260i;
        if (drawable != null && drawable.isStateful()) {
            this.f2260i.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2261j;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2261j.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2262k;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2262k.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2260i;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2261j;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2262k;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2258g = findViewById(R.id.action_bar);
        this.f2259h = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2257f || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        boolean z4 = true;
        if (this.f2263l) {
            Drawable drawable = this.f2262k;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = false;
            }
        } else {
            if (this.f2260i == null) {
                z4 = false;
            } else if (this.f2258g.getVisibility() == 0) {
                this.f2260i.setBounds(this.f2258g.getLeft(), this.f2258g.getTop(), this.f2258g.getRight(), this.f2258g.getBottom());
            } else {
                View view = this.f2259h;
                if (view == null || view.getVisibility() != 0) {
                    this.f2260i.setBounds(0, 0, 0, 0);
                } else {
                    this.f2260i.setBounds(this.f2259h.getLeft(), this.f2259h.getTop(), this.f2259h.getRight(), this.f2259h.getBottom());
                }
            }
            this.f2264m = false;
        }
        if (z4) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        if (this.f2258g == null && View.MeasureSpec.getMode(i4) == Integer.MIN_VALUE && (i5 = this.f2265n) >= 0) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i5, View.MeasureSpec.getSize(i4)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i4);
        if (this.f2258g == null) {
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
        Drawable drawable2 = this.f2260i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2260i);
        }
        this.f2260i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2258g;
            if (view != null) {
                this.f2260i.setBounds(view.getLeft(), this.f2258g.getTop(), this.f2258g.getRight(), this.f2258g.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f2263l ? !(this.f2260i != null || this.f2261j != null) : this.f2262k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2262k;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2262k);
        }
        this.f2262k = drawable;
        boolean z3 = this.f2263l;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f2262k) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.f2260i != null || this.f2261j != null) : this.f2262k == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f2261j;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2261j);
        }
        this.f2261j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2264m && this.f2261j != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f2263l ? !(this.f2260i != null || this.f2261j != null) : this.f2262k == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z3) {
        this.f2257f = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z3 = i3 == 0;
        Drawable drawable = this.f2260i;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f2261j;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f2262k;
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
        Drawable drawable2 = this.f2260i;
        boolean z3 = this.f2263l;
        return (drawable == drawable2 && !z3) || (drawable == this.f2261j && this.f2264m) || ((drawable == this.f2262k && z3) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    public void setTabContainer(AbstractC1647P abstractC1647P) {
    }
}
