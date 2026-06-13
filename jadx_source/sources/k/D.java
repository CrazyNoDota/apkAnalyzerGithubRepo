package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import f.AbstractC0318a;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f4274n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f4275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f4276p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4277q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4278r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4279s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4280t;

    public D(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f4266f = true;
        this.f4267g = -1;
        this.f4268h = 0;
        this.f4270j = 8388659;
        C0.d dVarI = C0.d.I(context, attributeSet, AbstractC0318a.f3379i, i3);
        TypedArray typedArray = (TypedArray) dVarI.f115g;
        int i4 = typedArray.getInt(1, -1);
        if (i4 >= 0) {
            setOrientation(i4);
        }
        int i5 = typedArray.getInt(0, -1);
        if (i5 >= 0) {
            setGravity(i5);
        }
        boolean z3 = typedArray.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.f4272l = typedArray.getFloat(4, -1.0f);
        this.f4267g = typedArray.getInt(3, -1);
        this.f4273m = typedArray.getBoolean(7, false);
        setDividerDrawable(dVarI.v(5));
        this.f4279s = typedArray.getInt(8, 0);
        this.f4280t = typedArray.getDimensionPixelSize(6, 0);
        dVarI.M();
    }

    public final void b(Canvas canvas, int i3) {
        this.f4276p.setBounds(getPaddingLeft() + this.f4280t, i3, (getWidth() - getPaddingRight()) - this.f4280t, this.f4278r + i3);
        this.f4276p.draw(canvas);
    }

    public final void c(Canvas canvas, int i3) {
        this.f4276p.setBounds(i3, getPaddingTop() + this.f4280t, this.f4277q + i3, (getHeight() - getPaddingBottom()) - this.f4280t);
        this.f4276p.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C generateDefaultLayoutParams() {
        int i3 = this.f4269i;
        if (i3 == 0) {
            return new C(-2);
        }
        if (i3 == 1) {
            return new C(-1);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C generateLayoutParams(AttributeSet attributeSet) {
        return new C(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C(layoutParams);
    }

    public final boolean g(int i3) {
        if (i3 == 0) {
            return (this.f4279s & 1) != 0;
        }
        if (i3 == getChildCount()) {
            return (this.f4279s & 4) != 0;
        }
        if ((this.f4279s & 2) == 0) {
            return false;
        }
        for (int i4 = i3 - 1; i4 >= 0; i4--) {
            if (getChildAt(i4).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i3;
        if (this.f4267g < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i4 = this.f4267g;
        if (childCount <= i4) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i4);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f4267g == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f4268h;
        if (this.f4269i == 1 && (i3 = this.f4270j & 112) != 48) {
            if (i3 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f4271k) / 2;
            } else if (i3 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f4271k;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((C) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f4267g;
    }

    public Drawable getDividerDrawable() {
        return this.f4276p;
    }

    public int getDividerPadding() {
        return this.f4280t;
    }

    public int getDividerWidth() {
        return this.f4277q;
    }

    public int getGravity() {
        return this.f4270j;
    }

    public int getOrientation() {
        return this.f4269i;
    }

    public int getShowDividers() {
        return this.f4279s;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f4272l;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i3;
        if (this.f4276p == null) {
            return;
        }
        int i4 = 0;
        if (this.f4269i == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i4 < virtualChildCount) {
                View childAt = getChildAt(i4);
                if (childAt != null && childAt.getVisibility() != 8 && g(i4)) {
                    b(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((C) childAt.getLayoutParams())).topMargin) - this.f4278r);
                }
                i4++;
            }
            if (g(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                b(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f4278r : childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((C) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = v0.a(this);
        while (i4 < virtualChildCount2) {
            View childAt3 = getChildAt(i4);
            if (childAt3 != null && childAt3.getVisibility() != 8 && g(i4)) {
                C c3 = (C) childAt3.getLayoutParams();
                c(canvas, zA ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) c3).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) c3).leftMargin) - this.f4277q);
            }
            i4++;
        }
        if (g(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C c4 = (C) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft() - ((ViewGroup.MarginLayoutParams) c4).leftMargin;
                    i3 = this.f4277q;
                    right = left - i3;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) c4).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i3 = this.f4277q;
                right = left - i3;
            }
            c(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.D.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:444:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 2205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.D.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z3) {
        this.f4266f = z3;
    }

    public void setBaselineAlignedChildIndex(int i3) {
        if (i3 >= 0 && i3 < getChildCount()) {
            this.f4267g = i3;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f4276p) {
            return;
        }
        this.f4276p = drawable;
        if (drawable != null) {
            this.f4277q = drawable.getIntrinsicWidth();
            this.f4278r = drawable.getIntrinsicHeight();
        } else {
            this.f4277q = 0;
            this.f4278r = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i3) {
        this.f4280t = i3;
    }

    public void setGravity(int i3) {
        if (this.f4270j != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            this.f4270j = i3;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i3) {
        int i4 = i3 & 8388615;
        int i5 = this.f4270j;
        if ((8388615 & i5) != i4) {
            this.f4270j = i4 | ((-8388616) & i5);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.f4273m = z3;
    }

    public void setOrientation(int i3) {
        if (this.f4269i != i3) {
            this.f4269i = i3;
            requestLayout();
        }
    }

    public void setShowDividers(int i3) {
        if (i3 != this.f4279s) {
            requestLayout();
        }
        this.f4279s = i3;
    }

    public void setVerticalGravity(int i3) {
        int i4 = i3 & 112;
        int i5 = this.f4270j;
        if ((i5 & 112) != i4) {
            this.f4270j = i4 | (i5 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f2) {
        this.f4272l = Math.max(0.0f, f2);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
