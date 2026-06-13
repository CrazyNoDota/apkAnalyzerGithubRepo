package p128k;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p003A2.AbstractC0010h;
import p023G.AbstractC0204l;
import p023G.InterfaceC0194b;
import p046M0.AbstractC0511a;
import p075U.C0781e;
import p091a.AbstractC0872a;
import p098b2.C1024a;
import p112g.AbstractC1362a;
import p165u.AbstractC2089d;
import p181z.AbstractC2176c;
import p181z.C2175b;

/* JADX INFO: renamed from: k.t */
/* JADX INFO: loaded from: classes.dex */
public class C1695t extends TextView implements InterfaceC0194b {

    /* JADX INFO: renamed from: f */
    public final C1683n f4685f;

    /* JADX INFO: renamed from: g */
    public final C1693s f4686g;

    /* JADX INFO: renamed from: h */
    public final C1024a f4687h;

    /* JADX INFO: renamed from: i */
    public Future f4688i;

    public C1695t(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX INFO: renamed from: d */
    public final void m3598d() {
        Future future = this.f4688i;
        if (future == null) {
            return;
        }
        try {
            this.f4688i = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            AbstractC0872a.m1653h0(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1683n c1683n = this.f4685f;
        if (c1683n != null) {
            c1683n.m3571a();
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (InterfaceC0194b.f346a) {
            return super.getAutoSizeMaxTextSize();
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            return Math.round(c1693s.f4673i.f4696e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (InterfaceC0194b.f346a) {
            return super.getAutoSizeMinTextSize();
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            return Math.round(c1693s.f4673i.f4695d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (InterfaceC0194b.f346a) {
            return super.getAutoSizeStepGranularity();
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            return Math.round(c1693s.f4673i.f4694c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (InterfaceC0194b.f346a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1693s c1693s = this.f4686g;
        return c1693s != null ? c1693s.f4673i.f4697f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (InterfaceC0194b.f346a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            return c1693s.f4673i.f4692a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0781e c0781e;
        C1683n c1683n = this.f4685f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (ColorStateList) c0781e.f1935c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0781e c0781e;
        C1683n c1683n = this.f4685f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0781e.f1936d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        C0781e c0781e = this.f4686g.f4672h;
        if (c0781e != null) {
            return (ColorStateList) c0781e.f1935c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C0781e c0781e = this.f4686g.f4672h;
        if (c0781e != null) {
            return (PorterDuff.Mode) c0781e.f1936d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m3598d();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1024a c1024a;
        if (Build.VERSION.SDK_INT >= 28 || (c1024a = this.f4687h) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1024a.f2903h;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((C1695t) c1024a.f2902g).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public C2175b getTextMetricsParamsCompat() {
        return AbstractC0872a.m1653h0(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        C1693s c1693s = this.f4686g;
        if (c1693s == null || InterfaceC0194b.f346a) {
            return;
        }
        c1693s.f4673i.m3602a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        m3598d();
        super.onMeasure(i3, i4);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        C1693s c1693s = this.f4686g;
        if (c1693s == null || InterfaceC0194b.f346a) {
            return;
        }
        C1697u c1697u = c1693s.f4673i;
        if (c1697u.f4692a != 0) {
            c1697u.m3602a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (InterfaceC0194b.f346a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
            return;
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            C1697u c1697u = c1693s.f4673i;
            DisplayMetrics displayMetrics = c1697u.f4701j.getResources().getDisplayMetrics();
            c1697u.m3607i(TypedValue.applyDimension(i6, i3, displayMetrics), TypedValue.applyDimension(i6, i4, displayMetrics), TypedValue.applyDimension(i6, i5, displayMetrics));
            if (c1697u.m3605g()) {
                c1697u.m3602a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (InterfaceC0194b.f346a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            C1697u c1697u = c1693s.f4673i;
            c1697u.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1697u.f4701j.getResources().getDisplayMetrics();
                    for (int i4 = 0; i4 < length; i4++) {
                        iArrCopyOf[i4] = Math.round(TypedValue.applyDimension(i3, iArr[i4], displayMetrics));
                    }
                }
                c1697u.f4697f = C1697u.m3599b(iArrCopyOf);
                if (!c1697u.m3606h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1697u.f4698g = false;
            }
            if (c1697u.m3605g()) {
                c1697u.m3602a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (InterfaceC0194b.f346a) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            C1697u c1697u = c1693s.f4673i;
            if (i3 == 0) {
                c1697u.f4692a = 0;
                c1697u.f4695d = -1.0f;
                c1697u.f4696e = -1.0f;
                c1697u.f4694c = -1.0f;
                c1697u.f4697f = new int[0];
                c1697u.f4693b = false;
                return;
            }
            if (i3 != 1) {
                c1697u.getClass();
                throw new IllegalArgumentException(AbstractC0010h.m15j("Unknown auto-size text type: ", i3));
            }
            DisplayMetrics displayMetrics = c1697u.f4701j.getResources().getDisplayMetrics();
            c1697u.m3607i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1697u.m3605g()) {
                c1697u.m3602a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1683n c1683n = this.f4685f;
        if (c1683n != null) {
            c1683n.f4626c = -1;
            c1683n.m3574d(null);
            c1683n.m3571a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C1683n c1683n = this.f4685f;
        if (c1683n != null) {
            c1683n.m3573c(i3);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0872a.m1683x0(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i3);
        } else {
            AbstractC0872a.m1667p0(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i3);
        } else {
            AbstractC0872a.m1669q0(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i3 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(AbstractC2176c abstractC2176c) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC0872a.m1653h0(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1683n c1683n = this.f4685f;
        if (c1683n != null) {
            c1683n.m3575e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1683n c1683n = this.f4685f;
        if (c1683n != null) {
            c1683n.m3576f(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1693s c1693s = this.f4686g;
        if (c1693s.f4672h == null) {
            c1693s.f4672h = new C0781e();
        }
        C0781e c0781e = c1693s.f4672h;
        c0781e.f1935c = colorStateList;
        c0781e.f1934b = colorStateList != null;
        c1693s.f4666b = c0781e;
        c1693s.f4667c = c0781e;
        c1693s.f4668d = c0781e;
        c1693s.f4669e = c0781e;
        c1693s.f4670f = c0781e;
        c1693s.f4671g = c0781e;
        c1693s.m3588b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1693s c1693s = this.f4686g;
        if (c1693s.f4672h == null) {
            c1693s.f4672h = new C0781e();
        }
        C0781e c0781e = c1693s.f4672h;
        c0781e.f1936d = mode;
        c0781e.f1933a = mode != null;
        c1693s.f4666b = c0781e;
        c1693s.f4667c = c0781e;
        c1693s.f4668d = c0781e;
        c1693s.f4669e = c0781e;
        c1693s.f4670f = c0781e;
        c1693s.f4671g = c0781e;
        c1693s.m3588b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3590e(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1024a c1024a;
        if (Build.VERSION.SDK_INT >= 28 || (c1024a = this.f4687h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1024a.f2903h = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC2176c> future) {
        this.f4688i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C2175b c2175b) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c2175b.f5857b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i3 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i3 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i3 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i3 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i3 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i3 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i3 = 7;
            }
        }
        setTextDirection(i3);
        getPaint().set(c2175b.f5856a);
        AbstractC0204l.m601e(this, c2175b.f5858c);
        AbstractC0204l.m604h(this, c2175b.f5859d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i3, float f2) {
        boolean z3 = InterfaceC0194b.f346a;
        if (z3) {
            super.setTextSize(i3, f2);
            return;
        }
        C1693s c1693s = this.f4686g;
        if (c1693s == null || z3) {
            return;
        }
        C1697u c1697u = c1693s.f4673i;
        if (c1697u.f4692a != 0) {
            return;
        }
        c1697u.m3604f(i3, f2);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i3) {
        Typeface typefaceCreate;
        if (typeface == null || i3 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            AbstractC0511a abstractC0511a = AbstractC2089d.f5673a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i3);
        }
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        super.setTypeface(typeface, i3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1695t(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        AbstractC1674i0.m3570a(context);
        C1683n c1683n = new C1683n(this);
        this.f4685f = c1683n;
        c1683n.m3572b(attributeSet, i3);
        C1693s c1693s = new C1693s(this);
        this.f4686g = c1693s;
        c1693s.m3589d(attributeSet, i3);
        c1693s.m3588b();
        C1024a c1024a = new C1024a(10, false);
        c1024a.f2902g = this;
        this.f4687h = c1024a;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? AbstractC1362a.m3041a(context, i3) : null, i4 != 0 ? AbstractC1362a.m3041a(context, i4) : null, i5 != 0 ? AbstractC1362a.m3041a(context, i5) : null, i6 != 0 ? AbstractC1362a.m3041a(context, i6) : null);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? AbstractC1362a.m3041a(context, i3) : null, i4 != 0 ? AbstractC1362a.m3041a(context, i4) : null, i5 != 0 ? AbstractC1362a.m3041a(context, i5) : null, i6 != 0 ? AbstractC1362a.m3041a(context, i6) : null);
        C1693s c1693s = this.f4686g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }
}
