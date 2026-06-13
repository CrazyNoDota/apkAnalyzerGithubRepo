package k;

import a.AbstractC0119a;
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
import g.AbstractC0319a;

/* JADX INFO: renamed from: k.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0468m extends AutoCompleteTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4412h = {R.attr.popupBackground};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0469n f4413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0473s f4414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0468m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        i0.a(context);
        C0.d dVarI = C0.d.I(getContext(), attributeSet, f4412h, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) dVarI.f115g).hasValue(0)) {
            setDropDownBackgroundDrawable(dVarI.v(0));
        }
        dVarI.M();
        C0469n c0469n = new C0469n(this);
        this.f4413f = c0469n;
        c0469n.b(attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        C0473s c0473s = new C0473s(this);
        this.f4414g = c0473s;
        c0473s.d(attributeSet, kz.oigroup.sapar.R.attr.autoCompleteTextViewStyle);
        c0473s.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0469n c0469n = this.f4413f;
        if (c0469n != null) {
            c0469n.a();
        }
        C0473s c0473s = this.f4414g;
        if (c0473s != null) {
            c0473s.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        U.e eVar;
        C0469n c0469n = this.f4413f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (ColorStateList) eVar.f1849c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U.e eVar;
        C0469n c0469n = this.f4413f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) eVar.f1850d;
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
        C0469n c0469n = this.f4413f;
        if (c0469n != null) {
            c0469n.f4419c = -1;
            c0469n.d(null);
            c0469n.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C0469n c0469n = this.f4413f;
        if (c0469n != null) {
            c0469n.c(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0119a.x0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i3) {
        setDropDownBackgroundDrawable(AbstractC0319a.a(getContext(), i3));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0469n c0469n = this.f4413f;
        if (c0469n != null) {
            c0469n.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0469n c0469n = this.f4413f;
        if (c0469n != null) {
            c0469n.f(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        C0473s c0473s = this.f4414g;
        if (c0473s != null) {
            c0473s.e(context, i3);
        }
    }
}
