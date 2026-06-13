package androidx.appcompat.widget;

import B.B;
import a.AbstractC0119a;
import android.R;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import g.AbstractC0319a;
import h.C0341a;
import java.lang.reflect.Field;
import k.AbstractC0478x;
import k.g0;
import k.v0;
import v.AbstractC0702a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final g0 f2256R = new g0(Float.class, "thumbPos");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final int[] f2257S = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final VelocityTracker f2258A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f2259B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f2260C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f2261D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f2262E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f2263F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f2264G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f2265H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f2266I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f2267J;
    public final TextPaint K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ColorStateList f2268L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public StaticLayout f2269M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public StaticLayout f2270N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final C0341a f2271O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public ObjectAnimator f2272P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Rect f2273Q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f2274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f2279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f2280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f2281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2282n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2283o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2284p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2285q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2286r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2287s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f2288t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f2289u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2290v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f2291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f2292y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f2293z;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SwitchCompat(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private boolean getTargetCheckedState() {
        return this.f2260C > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((v0.a(this) ? 1.0f - this.f2260C : this.f2260C) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f2279k;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f2273Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2274f;
        Rect rectB = drawable2 != null ? AbstractC0478x.b(drawable2) : AbstractC0478x.f4491a;
        return ((((this.f2261D - this.f2263F) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    public final void a() {
        Drawable drawable = this.f2274f;
        if (drawable != null) {
            if (this.f2277i || this.f2278j) {
                Drawable drawableMutate = drawable.mutate();
                this.f2274f = drawableMutate;
                if (this.f2277i) {
                    AbstractC0702a.h(drawableMutate, this.f2275g);
                }
                if (this.f2278j) {
                    AbstractC0702a.i(this.f2274f, this.f2276h);
                }
                if (this.f2274f.isStateful()) {
                    this.f2274f.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f2279k;
        if (drawable != null) {
            if (this.f2282n || this.f2283o) {
                Drawable drawableMutate = drawable.mutate();
                this.f2279k = drawableMutate;
                if (this.f2282n) {
                    AbstractC0702a.h(drawableMutate, this.f2280l);
                }
                if (this.f2283o) {
                    AbstractC0702a.i(this.f2279k, this.f2281m);
                }
                if (this.f2279k.isStateful()) {
                    this.f2279k.setState(getDrawableState());
                }
            }
        }
    }

    public final StaticLayout c(CharSequence charSequence) {
        C0341a c0341a = this.f2271O;
        if (c0341a != null) {
            charSequence = c0341a.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        return new StaticLayout(charSequence2, this.K, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i3;
        int i4;
        int i5 = this.f2264G;
        int i6 = this.f2265H;
        int i7 = this.f2266I;
        int i8 = this.f2267J;
        int thumbOffset = getThumbOffset() + i5;
        Drawable drawable = this.f2274f;
        Rect rectB = drawable != null ? AbstractC0478x.b(drawable) : AbstractC0478x.f4491a;
        Drawable drawable2 = this.f2279k;
        Rect rect = this.f2273Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i9 = rect.left;
            thumbOffset += i9;
            if (rectB != null) {
                int i10 = rectB.left;
                if (i10 > i9) {
                    i5 += i10 - i9;
                }
                int i11 = rectB.top;
                int i12 = rect.top;
                i3 = i11 > i12 ? (i11 - i12) + i6 : i6;
                int i13 = rectB.right;
                int i14 = rect.right;
                if (i13 > i14) {
                    i7 -= i13 - i14;
                }
                int i15 = rectB.bottom;
                int i16 = rect.bottom;
                if (i15 > i16) {
                    i4 = i8 - (i15 - i16);
                }
                this.f2279k.setBounds(i5, i3, i7, i4);
            } else {
                i3 = i6;
            }
            i4 = i8;
            this.f2279k.setBounds(i5, i3, i7, i4);
        }
        Drawable drawable3 = this.f2274f;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i17 = thumbOffset - rect.left;
            int i18 = thumbOffset + this.f2263F + rect.right;
            this.f2274f.setBounds(i17, i6, i18, i8);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC0702a.f(background, i17, i6, i18, i8);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f2, float f3) {
        super.drawableHotspotChanged(f2, f3);
        Drawable drawable = this.f2274f;
        if (drawable != null) {
            AbstractC0702a.e(drawable, f2, f3);
        }
        Drawable drawable2 = this.f2279k;
        if (drawable2 != null) {
            AbstractC0702a.e(drawable2, f2, f3);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2274f;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f2279k;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!v0.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f2261D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2286r : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (v0.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f2261D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2286r : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f2290v;
    }

    public boolean getSplitTrack() {
        return this.f2287s;
    }

    public int getSwitchMinWidth() {
        return this.f2285q;
    }

    public int getSwitchPadding() {
        return this.f2286r;
    }

    public CharSequence getTextOff() {
        return this.f2289u;
    }

    public CharSequence getTextOn() {
        return this.f2288t;
    }

    public Drawable getThumbDrawable() {
        return this.f2274f;
    }

    public int getThumbTextPadding() {
        return this.f2284p;
    }

    public ColorStateList getThumbTintList() {
        return this.f2275g;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2276h;
    }

    public Drawable getTrackDrawable() {
        return this.f2279k;
    }

    public ColorStateList getTrackTintList() {
        return this.f2280l;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f2281m;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2274f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2279k;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f2272P;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f2272P.end();
        this.f2272P = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2257S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f2279k;
        Rect rect = this.f2273Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i3 = this.f2265H;
        int i4 = this.f2267J;
        int i5 = i3 + rect.top;
        int i6 = i4 - rect.bottom;
        Drawable drawable2 = this.f2274f;
        if (drawable != null) {
            if (!this.f2287s || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = AbstractC0478x.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f2269M : this.f2270N;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f2268L;
            TextPaint textPaint = this.K;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i5 + i6) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        CharSequence charSequence = isChecked() ? this.f2288t : this.f2289u;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        sb.append(' ');
        sb.append(charSequence);
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z3, i3, i4, i5, i6);
        int iMax2 = 0;
        if (this.f2274f != null) {
            Drawable drawable = this.f2279k;
            Rect rect = this.f2273Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = AbstractC0478x.b(this.f2274f);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (v0.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f2261D + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f2261D) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i7 = this.f2262E;
            int i8 = height2 - (i7 / 2);
            height = i7 + i8;
            paddingTop = i8;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f2262E + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f2262E;
        }
        this.f2264G = paddingLeft;
        this.f2265H = paddingTop;
        this.f2267J = height;
        this.f2266I = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f2290v) {
            if (this.f2269M == null) {
                this.f2269M = c(this.f2288t);
            }
            if (this.f2270N == null) {
                this.f2270N = c(this.f2289u);
            }
        }
        Drawable drawable = this.f2274f;
        int intrinsicHeight2 = 0;
        Rect rect = this.f2273Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f2274f.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f2274f.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f2290v) {
            iMax = (this.f2284p * 2) + Math.max(this.f2269M.getWidth(), this.f2270N.getWidth());
        } else {
            iMax = 0;
        }
        this.f2263F = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f2279k;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f2279k.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f2274f;
        if (drawable3 != null) {
            Rect rectB = AbstractC0478x.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = Math.max(this.f2285q, (this.f2263F * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f2261D = iMax4;
        this.f2262E = iMax5;
        super.onMeasure(i3, i4);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2288t : this.f2289u;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        super.setChecked(z3);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            Field field = B.f28a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f2256R, zIsChecked ? 1.0f : 0.0f);
                this.f2272P = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.f2272P.setAutoCancel(true);
                this.f2272P.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f2272P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0119a.x0(callback, this));
    }

    public void setShowText(boolean z3) {
        if (this.f2290v != z3) {
            this.f2290v = z3;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z3) {
        this.f2287s = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i3) {
        this.f2285q = i3;
        requestLayout();
    }

    public void setSwitchPadding(int i3) {
        this.f2286r = i3;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.K;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f2289u = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f2288t = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2274f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2274f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.f2260C = f2;
        invalidate();
    }

    public void setThumbResource(int i3) {
        setThumbDrawable(AbstractC0319a.a(getContext(), i3));
    }

    public void setThumbTextPadding(int i3) {
        this.f2284p = i3;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2275g = colorStateList;
        this.f2277i = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2276h = mode;
        this.f2278j = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2279k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2279k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i3) {
        setTrackDrawable(AbstractC0319a.a(getContext(), i3));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2280l = colorStateList;
        this.f2282n = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f2281m = mode;
        this.f2283o = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2274f || drawable == this.f2279k;
    }
}
