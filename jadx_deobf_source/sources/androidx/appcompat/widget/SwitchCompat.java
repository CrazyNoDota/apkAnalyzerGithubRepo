package androidx.appcompat.widget;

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
import java.lang.reflect.Field;
import p004B.AbstractC0024B;
import p091a.AbstractC0872a;
import p112g.AbstractC1362a;
import p116h.C1389a;
import p128k.AbstractC1700v0;
import p128k.AbstractC1702x;
import p128k.C1670g0;
import p169v.AbstractC2104a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: R */
    public static final C1670g0 f2367R = new C1670g0(Float.class, "thumbPos");

    /* JADX INFO: renamed from: S */
    public static final int[] f2368S = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public final VelocityTracker f2369A;

    /* JADX INFO: renamed from: B */
    public final int f2370B;

    /* JADX INFO: renamed from: C */
    public float f2371C;

    /* JADX INFO: renamed from: D */
    public int f2372D;

    /* JADX INFO: renamed from: E */
    public int f2373E;

    /* JADX INFO: renamed from: F */
    public int f2374F;

    /* JADX INFO: renamed from: G */
    public int f2375G;

    /* JADX INFO: renamed from: H */
    public int f2376H;

    /* JADX INFO: renamed from: I */
    public int f2377I;

    /* JADX INFO: renamed from: J */
    public int f2378J;

    /* JADX INFO: renamed from: K */
    public final TextPaint f2379K;

    /* JADX INFO: renamed from: L */
    public final ColorStateList f2380L;

    /* JADX INFO: renamed from: M */
    public StaticLayout f2381M;

    /* JADX INFO: renamed from: N */
    public StaticLayout f2382N;

    /* JADX INFO: renamed from: O */
    public final C1389a f2383O;

    /* JADX INFO: renamed from: P */
    public ObjectAnimator f2384P;

    /* JADX INFO: renamed from: Q */
    public final Rect f2385Q;

    /* JADX INFO: renamed from: f */
    public Drawable f2386f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f2387g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f2388h;

    /* JADX INFO: renamed from: i */
    public boolean f2389i;

    /* JADX INFO: renamed from: j */
    public boolean f2390j;

    /* JADX INFO: renamed from: k */
    public Drawable f2391k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f2392l;

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode f2393m;

    /* JADX INFO: renamed from: n */
    public boolean f2394n;

    /* JADX INFO: renamed from: o */
    public boolean f2395o;

    /* JADX INFO: renamed from: p */
    public int f2396p;

    /* JADX INFO: renamed from: q */
    public int f2397q;

    /* JADX INFO: renamed from: r */
    public int f2398r;

    /* JADX INFO: renamed from: s */
    public boolean f2399s;

    /* JADX INFO: renamed from: t */
    public CharSequence f2400t;

    /* JADX INFO: renamed from: u */
    public CharSequence f2401u;

    /* JADX INFO: renamed from: v */
    public boolean f2402v;

    /* JADX INFO: renamed from: w */
    public int f2403w;

    /* JADX INFO: renamed from: x */
    public final int f2404x;

    /* JADX INFO: renamed from: y */
    public float f2405y;

    /* JADX INFO: renamed from: z */
    public float f2406z;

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
        return this.f2371C > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC1700v0.m3608a(this) ? 1.0f - this.f2371C : this.f2371C) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f2391k;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f2385Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2386f;
        Rect rectM3610b = drawable2 != null ? AbstractC1702x.m3610b(drawable2) : AbstractC1702x.f4703a;
        return ((((this.f2372D - this.f2374F) - rect.left) - rect.right) - rectM3610b.left) - rectM3610b.right;
    }

    /* JADX INFO: renamed from: a */
    public final void m1754a() {
        Drawable drawable = this.f2386f;
        if (drawable != null) {
            if (this.f2389i || this.f2390j) {
                Drawable drawableMutate = drawable.mutate();
                this.f2386f = drawableMutate;
                if (this.f2389i) {
                    AbstractC2104a.m3956h(drawableMutate, this.f2387g);
                }
                if (this.f2390j) {
                    AbstractC2104a.m3957i(this.f2386f, this.f2388h);
                }
                if (this.f2386f.isStateful()) {
                    this.f2386f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1755b() {
        Drawable drawable = this.f2391k;
        if (drawable != null) {
            if (this.f2394n || this.f2395o) {
                Drawable drawableMutate = drawable.mutate();
                this.f2391k = drawableMutate;
                if (this.f2394n) {
                    AbstractC2104a.m3956h(drawableMutate, this.f2392l);
                }
                if (this.f2395o) {
                    AbstractC2104a.m3957i(this.f2391k, this.f2393m);
                }
                if (this.f2391k.isStateful()) {
                    this.f2391k.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final StaticLayout m1756c(CharSequence charSequence) {
        C1389a c1389a = this.f2383O;
        if (c1389a != null) {
            charSequence = c1389a.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        return new StaticLayout(charSequence2, this.f2379K, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i3;
        int i4;
        int i5 = this.f2375G;
        int i6 = this.f2376H;
        int i7 = this.f2377I;
        int i8 = this.f2378J;
        int thumbOffset = getThumbOffset() + i5;
        Drawable drawable = this.f2386f;
        Rect rectM3610b = drawable != null ? AbstractC1702x.m3610b(drawable) : AbstractC1702x.f4703a;
        Drawable drawable2 = this.f2391k;
        Rect rect = this.f2385Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i9 = rect.left;
            thumbOffset += i9;
            if (rectM3610b != null) {
                int i10 = rectM3610b.left;
                if (i10 > i9) {
                    i5 += i10 - i9;
                }
                int i11 = rectM3610b.top;
                int i12 = rect.top;
                i3 = i11 > i12 ? (i11 - i12) + i6 : i6;
                int i13 = rectM3610b.right;
                int i14 = rect.right;
                if (i13 > i14) {
                    i7 -= i13 - i14;
                }
                int i15 = rectM3610b.bottom;
                int i16 = rect.bottom;
                if (i15 > i16) {
                    i4 = i8 - (i15 - i16);
                }
                this.f2391k.setBounds(i5, i3, i7, i4);
            } else {
                i3 = i6;
            }
            i4 = i8;
            this.f2391k.setBounds(i5, i3, i7, i4);
        }
        Drawable drawable3 = this.f2386f;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i17 = thumbOffset - rect.left;
            int i18 = thumbOffset + this.f2374F + rect.right;
            this.f2386f.setBounds(i17, i6, i18, i8);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC2104a.m3954f(background, i17, i6, i18, i8);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f2, float f3) {
        super.drawableHotspotChanged(f2, f3);
        Drawable drawable = this.f2386f;
        if (drawable != null) {
            AbstractC2104a.m3953e(drawable, f2, f3);
        }
        Drawable drawable2 = this.f2391k;
        if (drawable2 != null) {
            AbstractC2104a.m3953e(drawable2, f2, f3);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2386f;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f2391k;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC1700v0.m3608a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f2372D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2398r : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC1700v0.m3608a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f2372D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2398r : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f2402v;
    }

    public boolean getSplitTrack() {
        return this.f2399s;
    }

    public int getSwitchMinWidth() {
        return this.f2397q;
    }

    public int getSwitchPadding() {
        return this.f2398r;
    }

    public CharSequence getTextOff() {
        return this.f2401u;
    }

    public CharSequence getTextOn() {
        return this.f2400t;
    }

    public Drawable getThumbDrawable() {
        return this.f2386f;
    }

    public int getThumbTextPadding() {
        return this.f2396p;
    }

    public ColorStateList getThumbTintList() {
        return this.f2387g;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2388h;
    }

    public Drawable getTrackDrawable() {
        return this.f2391k;
    }

    public ColorStateList getTrackTintList() {
        return this.f2392l;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f2393m;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2386f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2391k;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f2384P;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f2384P.end();
        this.f2384P = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2368S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f2391k;
        Rect rect = this.f2385Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i3 = this.f2376H;
        int i4 = this.f2378J;
        int i5 = i3 + rect.top;
        int i6 = i4 - rect.bottom;
        Drawable drawable2 = this.f2386f;
        if (drawable != null) {
            if (!this.f2399s || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM3610b = AbstractC1702x.m3610b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM3610b.left;
                rect.right -= rectM3610b.right;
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
        StaticLayout staticLayout = getTargetCheckedState() ? this.f2381M : this.f2382N;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f2380L;
            TextPaint textPaint = this.f2379K;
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
        CharSequence charSequence = isChecked() ? this.f2400t : this.f2401u;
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
        if (this.f2386f != null) {
            Drawable drawable = this.f2391k;
            Rect rect = this.f2385Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM3610b = AbstractC1702x.m3610b(this.f2386f);
            iMax = Math.max(0, rectM3610b.left - rect.left);
            iMax2 = Math.max(0, rectM3610b.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC1700v0.m3608a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f2372D + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f2372D) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i7 = this.f2373E;
            int i8 = height2 - (i7 / 2);
            height = i7 + i8;
            paddingTop = i8;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f2373E + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f2373E;
        }
        this.f2375G = paddingLeft;
        this.f2376H = paddingTop;
        this.f2378J = height;
        this.f2377I = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        if (this.f2402v) {
            if (this.f2381M == null) {
                this.f2381M = m1756c(this.f2400t);
            }
            if (this.f2382N == null) {
                this.f2382N = m1756c(this.f2401u);
            }
        }
        Drawable drawable = this.f2386f;
        int intrinsicHeight2 = 0;
        Rect rect = this.f2385Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f2386f.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f2386f.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f2402v) {
            iMax = (this.f2396p * 2) + Math.max(this.f2381M.getWidth(), this.f2382N.getWidth());
        } else {
            iMax = 0;
        }
        this.f2374F = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f2391k;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f2391k.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f2386f;
        if (drawable3 != null) {
            Rect rectM3610b = AbstractC1702x.m3610b(drawable3);
            iMax2 = Math.max(iMax2, rectM3610b.left);
            iMax3 = Math.max(iMax3, rectM3610b.right);
        }
        int iMax4 = Math.max(this.f2397q, (this.f2374F * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f2372D = iMax4;
        this.f2373E = iMax5;
        super.onMeasure(i3, i4);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2400t : this.f2401u;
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
            Field field = AbstractC0024B.f28a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f2367R, zIsChecked ? 1.0f : 0.0f);
                this.f2384P = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                this.f2384P.setAutoCancel(true);
                this.f2384P.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f2384P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0872a.m1683x0(callback, this));
    }

    public void setShowText(boolean z3) {
        if (this.f2402v != z3) {
            this.f2402v = z3;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z3) {
        this.f2399s = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i3) {
        this.f2397q = i3;
        requestLayout();
    }

    public void setSwitchPadding(int i3) {
        this.f2398r = i3;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f2379K;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        this.f2401u = charSequence;
        requestLayout();
    }

    public void setTextOn(CharSequence charSequence) {
        this.f2400t = charSequence;
        requestLayout();
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2386f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2386f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.f2371C = f2;
        invalidate();
    }

    public void setThumbResource(int i3) {
        setThumbDrawable(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setThumbTextPadding(int i3) {
        this.f2396p = i3;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2387g = colorStateList;
        this.f2389i = true;
        m1754a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2388h = mode;
        this.f2390j = true;
        m1754a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2391k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2391k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i3) {
        setTrackDrawable(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2392l = colorStateList;
        this.f2394n = true;
        m1755b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f2393m = mode;
        this.f2395o = true;
        m1755b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2386f || drawable == this.f2391k;
    }
}
