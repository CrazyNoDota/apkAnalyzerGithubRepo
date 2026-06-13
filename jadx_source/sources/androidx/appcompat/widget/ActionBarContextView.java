package androidx.appcompat.widget;

import B.B;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import f.AbstractC0318a;
import g.AbstractC0319a;
import java.lang.reflect.Field;
import k.v0;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f2164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f2165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f2166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f2167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f2168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f2169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2172q;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3375d, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : AbstractC0319a.a(context, resourceId);
        Field field = B.f28a;
        setBackground(drawable);
        this.f2170o = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f2171p = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f2161f = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int b(View view, int i3, int i4, int i5, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = ((i5 - measuredHeight) / 2) + i4;
        if (z3) {
            view.layout(i3 - measuredWidth, i6, i3, measuredHeight + i6);
        } else {
            view.layout(i3, i6, i3 + measuredWidth, measuredHeight + i6);
        }
        return z3 ? -measuredWidth : measuredWidth;
    }

    public final void a() {
        if (this.f2167l == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2167l = linearLayout;
            this.f2168m = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f2169n = (TextView) this.f2167l.findViewById(R.id.action_bar_subtitle);
            int i3 = this.f2170o;
            if (i3 != 0) {
                this.f2168m.setTextAppearance(getContext(), i3);
            }
            int i4 = this.f2171p;
            if (i4 != 0) {
                this.f2169n.setTextAppearance(getContext(), i4);
            }
        }
        this.f2168m.setText(this.f2164i);
        this.f2169n.setText(this.f2165j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f2164i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f2165j);
        this.f2169n.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f2167l.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f2167l.getParent() == null) {
            addView(this.f2167l);
        }
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            super.setVisibility(i3);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f2161f;
    }

    public CharSequence getSubtitle() {
        return this.f2165j;
    }

    public CharSequence getTitle() {
        return this.f2164i;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC0318a.f3372a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2163h = false;
        }
        if (!this.f2163h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2163h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2163h = false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f2164i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        boolean zA = v0.a(this);
        int paddingRight = zA ? (i5 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
        LinearLayout linearLayout = this.f2167l;
        if (linearLayout != null && this.f2166k == null && linearLayout.getVisibility() != 8) {
            paddingRight += b(this.f2167l, paddingRight, paddingTop, paddingTop2, zA);
        }
        View view = this.f2166k;
        if (view != null) {
            b(view, paddingRight, paddingTop, paddingTop2, zA);
        }
        if (zA) {
            getPaddingLeft();
        } else {
            getPaddingRight();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i4) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f2161f;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i4);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.f2167l;
        if (linearLayout != null && this.f2166k == null) {
            if (this.f2172q) {
                this.f2167l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f2167l.getMeasuredWidth();
                boolean z3 = measuredWidth <= paddingLeft;
                if (z3) {
                    paddingLeft -= measuredWidth;
                }
                this.f2167l.setVisibility(z3 ? 0 : 8);
            } else {
                linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), iMakeMeasureSpec);
                paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
            }
        }
        View view = this.f2166k;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i5 = layoutParams.width;
            int i6 = i5 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i5 >= 0) {
                paddingLeft = Math.min(i5, paddingLeft);
            }
            int i7 = layoutParams.height;
            int i8 = i7 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i7 >= 0) {
                iMin = Math.min(i7, iMin);
            }
            this.f2166k.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(iMin, i8));
        }
        if (this.f2161f > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i9) {
                i9 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i9);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2162g = false;
        }
        if (!this.f2162g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2162g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2162g = false;
        }
        return true;
    }

    public void setContentHeight(int i3) {
        this.f2161f = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2166k;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2166k = view;
        if (view != null && (linearLayout = this.f2167l) != null) {
            removeView(linearLayout);
            this.f2167l = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2165j = charSequence;
        a();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2164i = charSequence;
        a();
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.f2172q) {
            requestLayout();
        }
        this.f2172q = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
