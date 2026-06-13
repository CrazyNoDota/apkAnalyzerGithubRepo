package k;

import a.AbstractC0119a;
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
import b2.C0184a;
import g.AbstractC0319a;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import u.AbstractC0698d;
import z.AbstractC0742c;
import z.C0741b;

/* JADX INFO: renamed from: k.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0474t extends TextView implements G.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0469n f4474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0473s f4475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0184a f4476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Future f4477i;

    public C0474t(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public final void d() {
        Future future = this.f4477i;
        if (future == null) {
            return;
        }
        try {
            this.f4477i = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            AbstractC0119a.h0(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0469n c0469n = this.f4474f;
        if (c0469n != null) {
            c0469n.a();
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (G.b.f323a) {
            return super.getAutoSizeMaxTextSize();
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            return Math.round(c0473s.f4462i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (G.b.f323a) {
            return super.getAutoSizeMinTextSize();
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            return Math.round(c0473s.f4462i.f4484d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (G.b.f323a) {
            return super.getAutoSizeStepGranularity();
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            return Math.round(c0473s.f4462i.f4483c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (G.b.f323a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0473s c0473s = this.f4475g;
        return c0473s != null ? c0473s.f4462i.f4485f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (G.b.f323a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            return c0473s.f4462i.f4481a;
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
        U.e eVar;
        C0469n c0469n = this.f4474f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (ColorStateList) eVar.f1849c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U.e eVar;
        C0469n c0469n = this.f4474f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) eVar.f1850d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        U.e eVar = this.f4475g.f4461h;
        if (eVar != null) {
            return (ColorStateList) eVar.f1849c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        U.e eVar = this.f4475g.f4461h;
        if (eVar != null) {
            return (PorterDuff.Mode) eVar.f1850d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        d();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0184a c0184a;
        if (Build.VERSION.SDK_INT >= 28 || (c0184a = this.f4476h) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c0184a.f2768h;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((C0474t) c0184a.f2767g).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public C0741b getTextMetricsParamsCompat() {
        return AbstractC0119a.h0(this);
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
        C0473s c0473s = this.f4475g;
        if (c0473s == null || G.b.f323a) {
            return;
        }
        c0473s.f4462i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        d();
        super.onMeasure(i3, i4);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        super.onTextChanged(charSequence, i3, i4, i5);
        C0473s c0473s = this.f4475g;
        if (c0473s == null || G.b.f323a) {
            return;
        }
        C0475u c0475u = c0473s.f4462i;
        if (c0475u.f4481a != 0) {
            c0475u.a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i4, int i5, int i6) {
        if (G.b.f323a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i4, i5, i6);
            return;
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            C0475u c0475u = c0473s.f4462i;
            DisplayMetrics displayMetrics = c0475u.f4489j.getResources().getDisplayMetrics();
            c0475u.i(TypedValue.applyDimension(i6, i3, displayMetrics), TypedValue.applyDimension(i6, i4, displayMetrics), TypedValue.applyDimension(i6, i5, displayMetrics));
            if (c0475u.g()) {
                c0475u.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (G.b.f323a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            C0475u c0475u = c0473s.f4462i;
            c0475u.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0475u.f4489j.getResources().getDisplayMetrics();
                    for (int i4 = 0; i4 < length; i4++) {
                        iArrCopyOf[i4] = Math.round(TypedValue.applyDimension(i3, iArr[i4], displayMetrics));
                    }
                }
                c0475u.f4485f = C0475u.b(iArrCopyOf);
                if (!c0475u.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c0475u.f4486g = false;
            }
            if (c0475u.g()) {
                c0475u.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (G.b.f323a) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            C0475u c0475u = c0473s.f4462i;
            if (i3 == 0) {
                c0475u.f4481a = 0;
                c0475u.f4484d = -1.0f;
                c0475u.e = -1.0f;
                c0475u.f4483c = -1.0f;
                c0475u.f4485f = new int[0];
                c0475u.f4482b = false;
                return;
            }
            if (i3 != 1) {
                c0475u.getClass();
                throw new IllegalArgumentException(A2.h.j("Unknown auto-size text type: ", i3));
            }
            DisplayMetrics displayMetrics = c0475u.f4489j.getResources().getDisplayMetrics();
            c0475u.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0475u.g()) {
                c0475u.a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0469n c0469n = this.f4474f;
        if (c0469n != null) {
            c0469n.f4419c = -1;
            c0469n.d(null);
            c0469n.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C0469n c0469n = this.f4474f;
        if (c0469n != null) {
            c0469n.c(i3);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0119a.x0(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i3);
        } else {
            AbstractC0119a.p0(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i3);
        } else {
            AbstractC0119a.q0(this, i3);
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

    public void setPrecomputedText(AbstractC0742c abstractC0742c) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC0119a.h0(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0469n c0469n = this.f4474f;
        if (c0469n != null) {
            c0469n.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0469n c0469n = this.f4474f;
        if (c0469n != null) {
            c0469n.f(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0473s c0473s = this.f4475g;
        if (c0473s.f4461h == null) {
            c0473s.f4461h = new U.e();
        }
        U.e eVar = c0473s.f4461h;
        eVar.f1849c = colorStateList;
        eVar.f1848b = colorStateList != null;
        c0473s.f4456b = eVar;
        c0473s.f4457c = eVar;
        c0473s.f4458d = eVar;
        c0473s.e = eVar;
        c0473s.f4459f = eVar;
        c0473s.f4460g = eVar;
        c0473s.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0473s c0473s = this.f4475g;
        if (c0473s.f4461h == null) {
            c0473s.f4461h = new U.e();
        }
        U.e eVar = c0473s.f4461h;
        eVar.f1850d = mode;
        eVar.f1847a = mode != null;
        c0473s.f4456b = eVar;
        c0473s.f4457c = eVar;
        c0473s.f4458d = eVar;
        c0473s.e = eVar;
        c0473s.f4459f = eVar;
        c0473s.f4460g = eVar;
        c0473s.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.e(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0184a c0184a;
        if (Build.VERSION.SDK_INT >= 28 || (c0184a = this.f4476h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0184a.f2768h = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC0742c> future) {
        this.f4477i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C0741b c0741b) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c0741b.f5593b;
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
        getPaint().set(c0741b.f5592a);
        G.l.e(this, c0741b.f5594c);
        G.l.h(this, c0741b.f5595d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i3, float f2) {
        boolean z3 = G.b.f323a;
        if (z3) {
            super.setTextSize(i3, f2);
            return;
        }
        C0473s c0473s = this.f4475g;
        if (c0473s == null || z3) {
            return;
        }
        C0475u c0475u = c0473s.f4462i;
        if (c0475u.f4481a != 0) {
            return;
        }
        c0475u.f(i3, f2);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i3) {
        Typeface typefaceCreate;
        if (typeface == null || i3 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            M0.a aVar = AbstractC0698d.f5419a;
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
    public C0474t(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        i0.a(context);
        C0469n c0469n = new C0469n(this);
        this.f4474f = c0469n;
        c0469n.b(attributeSet, i3);
        C0473s c0473s = new C0473s(this);
        this.f4475g = c0473s;
        c0473s.d(attributeSet, i3);
        c0473s.b();
        C0184a c0184a = new C0184a(10, false);
        c0184a.f2767g = this;
        this.f4476h = c0184a;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? AbstractC0319a.a(context, i3) : null, i4 != 0 ? AbstractC0319a.a(context, i4) : null, i5 != 0 ? AbstractC0319a.a(context, i5) : null, i6 != 0 ? AbstractC0319a.a(context, i6) : null);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i3, int i4, int i5, int i6) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? AbstractC0319a.a(context, i3) : null, i4 != 0 ? AbstractC0319a.a(context, i4) : null, i5 != 0 ? AbstractC0319a.a(context, i5) : null, i6 != 0 ? AbstractC0319a.a(context, i6) : null);
        C0473s c0473s = this.f4475g;
        if (c0473s != null) {
            c0473s.b();
        }
    }
}
