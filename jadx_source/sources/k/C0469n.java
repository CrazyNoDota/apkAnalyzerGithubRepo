package k;

import B.AbstractC0017s;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import f.AbstractC0318a;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: k.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0469n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0470o f4418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4419c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U.e f4420d;
    public U.e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public U.e f4421f;

    public C0469n(View view) {
        C0470o c0470o;
        this.f4417a = view;
        PorterDuff.Mode mode = C0470o.f4422b;
        synchronized (C0470o.class) {
            try {
                if (C0470o.f4423c == null) {
                    C0470o.b();
                }
                c0470o = C0470o.f4423c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4418b = c0470o;
    }

    public final void a() {
        View view = this.f4417a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f4420d != null) {
                if (this.f4421f == null) {
                    this.f4421f = new U.e();
                }
                U.e eVar = this.f4421f;
                eVar.f1849c = null;
                eVar.f1848b = false;
                eVar.f1850d = null;
                eVar.f1847a = false;
                Field field = B.B.f28a;
                ColorStateList colorStateListG = AbstractC0017s.g(view);
                if (colorStateListG != null) {
                    eVar.f1848b = true;
                    eVar.f1849c = colorStateListG;
                }
                PorterDuff.Mode modeH = AbstractC0017s.h(view);
                if (modeH != null) {
                    eVar.f1847a = true;
                    eVar.f1850d = modeH;
                }
                if (eVar.f1848b || eVar.f1847a) {
                    C0470o.c(background, eVar, view.getDrawableState());
                    return;
                }
            }
            U.e eVar2 = this.e;
            if (eVar2 != null) {
                C0470o.c(background, eVar2, view.getDrawableState());
                return;
            }
            U.e eVar3 = this.f4420d;
            if (eVar3 != null) {
                C0470o.c(background, eVar3, view.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListF;
        View view = this.f4417a;
        C0.d dVarI = C0.d.I(view.getContext(), attributeSet, AbstractC0318a.f3391u, i3);
        TypedArray typedArray = (TypedArray) dVarI.f115g;
        try {
            if (typedArray.hasValue(0)) {
                this.f4419c = typedArray.getResourceId(0, -1);
                C0470o c0470o = this.f4418b;
                Context context = view.getContext();
                int i4 = this.f4419c;
                synchronized (c0470o) {
                    colorStateListF = c0470o.f4424a.f(context, i4);
                }
                if (colorStateListF != null) {
                    d(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                ColorStateList colorStateListU = dVarI.u(1);
                Field field = B.B.f28a;
                AbstractC0017s.q(view, colorStateListU);
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode modeC = AbstractC0478x.c(typedArray.getInt(2, -1), null);
                Field field2 = B.B.f28a;
                AbstractC0017s.r(view, modeC);
            }
        } finally {
            dVarI.M();
        }
    }

    public final void c(int i3) {
        ColorStateList colorStateListF;
        this.f4419c = i3;
        C0470o c0470o = this.f4418b;
        if (c0470o != null) {
            Context context = this.f4417a.getContext();
            synchronized (c0470o) {
                colorStateListF = c0470o.f4424a.f(context, i3);
            }
        } else {
            colorStateListF = null;
        }
        d(colorStateListF);
        a();
    }

    public final void d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f4420d == null) {
                this.f4420d = new U.e();
            }
            U.e eVar = this.f4420d;
            eVar.f1849c = colorStateList;
            eVar.f1848b = true;
        } else {
            this.f4420d = null;
        }
        a();
    }

    public final void e(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new U.e();
        }
        U.e eVar = this.e;
        eVar.f1849c = colorStateList;
        eVar.f1848b = true;
        a();
    }

    public final void f(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new U.e();
        }
        U.e eVar = this.e;
        eVar.f1850d = mode;
        eVar.f1847a = true;
        a();
    }
}
