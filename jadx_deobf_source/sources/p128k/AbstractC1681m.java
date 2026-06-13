package p128k;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import p009C0.C0098d;
import p075U.C0781e;
import p091a.AbstractC0872a;
import p112g.AbstractC1362a;

/* JADX INFO: renamed from: k.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1681m extends AutoCompleteTextView {

    /* JADX INFO: renamed from: h */
    public static final int[] f4619h = {R.attr.popupBackground};

    /* JADX INFO: renamed from: f */
    public final C1683n f4620f;

    /* JADX INFO: renamed from: g */
    public final C1693s f4621g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1681m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        AbstractC1674i0.m3570a(context);
        C0098d c0098dM408I = C0098d.m408I(getContext(), attributeSet, f4619h, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) c0098dM408I.f124g).hasValue(0)) {
            setDropDownBackgroundDrawable(c0098dM408I.m444v(0));
        }
        c0098dM408I.m420M();
        C1683n c1683n = new C1683n(this);
        this.f4620f = c1683n;
        c1683n.m3572b(attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        C1693s c1693s = new C1693s(this);
        this.f4621g = c1693s;
        c1693s.m3589d(attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        c1693s.m3588b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1683n c1683n = this.f4620f;
        if (c1683n != null) {
            c1683n.m3571a();
        }
        C1693s c1693s = this.f4621g;
        if (c1693s != null) {
            c1693s.m3588b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0781e c0781e;
        C1683n c1683n = this.f4620f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (ColorStateList) c0781e.f1935c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0781e c0781e;
        C1683n c1683n = this.f4620f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0781e.f1936d;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1683n c1683n = this.f4620f;
        if (c1683n != null) {
            c1683n.f4626c = -1;
            c1683n.m3574d(null);
            c1683n.m3571a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C1683n c1683n = this.f4620f;
        if (c1683n != null) {
            c1683n.m3573c(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0872a.m1683x0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i3) {
        setDropDownBackgroundDrawable(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1683n c1683n = this.f4620f;
        if (c1683n != null) {
            c1683n.m3575e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1683n c1683n = this.f4620f;
        if (c1683n != null) {
            c1683n.m3576f(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        C1693s c1693s = this.f4621g;
        if (c1693s != null) {
            c1693s.m3590e(context, i3);
        }
    }
}
