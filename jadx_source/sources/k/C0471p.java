package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import b2.C0184a;
import g.AbstractC0319a;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0471p extends ImageButton {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0469n f4427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0184a f4428g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0471p(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        i0.a(context);
        C0469n c0469n = new C0469n(this);
        this.f4427f = c0469n;
        c0469n.b(null, R.attr.toolbarNavigationButtonStyle);
        C0184a c0184a = new C0184a(this);
        this.f4428g = c0184a;
        c0184a.v(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0469n c0469n = this.f4427f;
        if (c0469n != null) {
            c0469n.a();
        }
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            c0184a.q();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        U.e eVar;
        C0469n c0469n = this.f4427f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (ColorStateList) eVar.f1849c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U.e eVar;
        C0469n c0469n = this.f4427f;
        if (c0469n == null || (eVar = c0469n.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) eVar.f1850d;
    }

    public ColorStateList getSupportImageTintList() {
        U.e eVar;
        C0184a c0184a = this.f4428g;
        if (c0184a == null || (eVar = (U.e) c0184a.f2768h) == null) {
            return null;
        }
        return (ColorStateList) eVar.f1849c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        U.e eVar;
        C0184a c0184a = this.f4428g;
        if (c0184a == null || (eVar = (U.e) c0184a.f2768h) == null) {
            return null;
        }
        return (PorterDuff.Mode) eVar.f1850d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f4428g.f2767g).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0469n c0469n = this.f4427f;
        if (c0469n != null) {
            c0469n.f4419c = -1;
            c0469n.d(null);
            c0469n.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C0469n c0469n = this.f4427f;
        if (c0469n != null) {
            c0469n.c(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            c0184a.q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            c0184a.q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        C0184a c0184a = this.f4428g;
        ImageView imageView = (ImageView) c0184a.f2767g;
        if (i3 != 0) {
            Drawable drawableA = AbstractC0319a.a(imageView.getContext(), i3);
            if (drawableA != null) {
                Rect rect = AbstractC0478x.f4491a;
            }
            imageView.setImageDrawable(drawableA);
        } else {
            imageView.setImageDrawable(null);
        }
        c0184a.q();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            c0184a.q();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0469n c0469n = this.f4427f;
        if (c0469n != null) {
            c0469n.e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0469n c0469n = this.f4427f;
        if (c0469n != null) {
            c0469n.f(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            if (((U.e) c0184a.f2768h) == null) {
                c0184a.f2768h = new U.e();
            }
            U.e eVar = (U.e) c0184a.f2768h;
            eVar.f1849c = colorStateList;
            eVar.f1848b = true;
            c0184a.q();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0184a c0184a = this.f4428g;
        if (c0184a != null) {
            if (((U.e) c0184a.f2768h) == null) {
                c0184a.f2768h = new U.e();
            }
            U.e eVar = (U.e) c0184a.f2768h;
            eVar.f1850d = mode;
            eVar.f1847a = true;
            c0184a.q();
        }
    }
}
