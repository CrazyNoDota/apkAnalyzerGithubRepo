package p128k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Field;
import p004B.AbstractC0024B;
import p004B.AbstractC0066s;
import p009C0.C0098d;
import p075U.C0781e;
import p110f.AbstractC1345a;

/* JADX INFO: renamed from: k.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1683n {

    /* JADX INFO: renamed from: a */
    public final View f4624a;

    /* JADX INFO: renamed from: b */
    public final C1685o f4625b;

    /* JADX INFO: renamed from: c */
    public int f4626c = -1;

    /* JADX INFO: renamed from: d */
    public C0781e f4627d;

    /* JADX INFO: renamed from: e */
    public C0781e f4628e;

    /* JADX INFO: renamed from: f */
    public C0781e f4629f;

    public C1683n(View view) {
        C1685o c1685o;
        this.f4624a = view;
        PorterDuff.Mode mode = C1685o.f4630b;
        synchronized (C1685o.class) {
            try {
                if (C1685o.f4631c == null) {
                    C1685o.m3577b();
                }
                c1685o = C1685o.f4631c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4625b = c1685o;
    }

    /* JADX INFO: renamed from: a */
    public final void m3571a() {
        View view = this.f4624a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f4627d != null) {
                if (this.f4629f == null) {
                    this.f4629f = new C0781e();
                }
                C0781e c0781e = this.f4629f;
                c0781e.f1935c = null;
                c0781e.f1934b = false;
                c0781e.f1936d = null;
                c0781e.f1933a = false;
                Field field = AbstractC0024B.f28a;
                ColorStateList colorStateListM232g = AbstractC0066s.m232g(view);
                if (colorStateListM232g != null) {
                    c0781e.f1934b = true;
                    c0781e.f1935c = colorStateListM232g;
                }
                PorterDuff.Mode modeM233h = AbstractC0066s.m233h(view);
                if (modeM233h != null) {
                    c0781e.f1933a = true;
                    c0781e.f1936d = modeM233h;
                }
                if (c0781e.f1934b || c0781e.f1933a) {
                    C1685o.m3578c(background, c0781e, view.getDrawableState());
                    return;
                }
            }
            C0781e c0781e2 = this.f4628e;
            if (c0781e2 != null) {
                C1685o.m3578c(background, c0781e2, view.getDrawableState());
                return;
            }
            C0781e c0781e3 = this.f4627d;
            if (c0781e3 != null) {
                C1685o.m3578c(background, c0781e3, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3572b(AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListM3548f;
        View view = this.f4624a;
        C0098d c0098dM408I = C0098d.m408I(view.getContext(), attributeSet, AbstractC1345a.f3542u, i3);
        TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
        try {
            if (typedArray.hasValue(0)) {
                this.f4626c = typedArray.getResourceId(0, -1);
                C1685o c1685o = this.f4625b;
                Context context = view.getContext();
                int i4 = this.f4626c;
                synchronized (c1685o) {
                    colorStateListM3548f = c1685o.f4632a.m3548f(context, i4);
                }
                if (colorStateListM3548f != null) {
                    m3574d(colorStateListM3548f);
                }
            }
            if (typedArray.hasValue(1)) {
                ColorStateList colorStateListM443u = c0098dM408I.m443u(1);
                Field field = AbstractC0024B.f28a;
                AbstractC0066s.m242q(view, colorStateListM443u);
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode modeM3611c = AbstractC1702x.m3611c(typedArray.getInt(2, -1), null);
                Field field2 = AbstractC0024B.f28a;
                AbstractC0066s.m243r(view, modeM3611c);
            }
        } finally {
            c0098dM408I.m420M();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3573c(int i3) {
        ColorStateList colorStateListM3548f;
        this.f4626c = i3;
        C1685o c1685o = this.f4625b;
        if (c1685o != null) {
            Context context = this.f4624a.getContext();
            synchronized (c1685o) {
                colorStateListM3548f = c1685o.f4632a.m3548f(context, i3);
            }
        } else {
            colorStateListM3548f = null;
        }
        m3574d(colorStateListM3548f);
        m3571a();
    }

    /* JADX INFO: renamed from: d */
    public final void m3574d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f4627d == null) {
                this.f4627d = new C0781e();
            }
            C0781e c0781e = this.f4627d;
            c0781e.f1935c = colorStateList;
            c0781e.f1934b = true;
        } else {
            this.f4627d = null;
        }
        m3571a();
    }

    /* JADX INFO: renamed from: e */
    public final void m3575e(ColorStateList colorStateList) {
        if (this.f4628e == null) {
            this.f4628e = new C0781e();
        }
        C0781e c0781e = this.f4628e;
        c0781e.f1935c = colorStateList;
        c0781e.f1934b = true;
        m3571a();
    }

    /* JADX INFO: renamed from: f */
    public final void m3576f(PorterDuff.Mode mode) {
        if (this.f4628e == null) {
            this.f4628e = new C0781e();
        }
        C0781e c0781e = this.f4628e;
        c0781e.f1936d = mode;
        c0781e.f1933a = true;
        m3571a();
    }
}
