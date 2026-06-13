package p128k;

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
import kz.oigroup.sapar.R;
import p075U.C0781e;
import p098b2.C1024a;
import p112g.AbstractC1362a;

/* JADX INFO: renamed from: k.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1687p extends ImageButton {

    /* JADX INFO: renamed from: f */
    public final C1683n f4635f;

    /* JADX INFO: renamed from: g */
    public final C1024a f4636g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687p(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        AbstractC1674i0.m3570a(context);
        C1683n c1683n = new C1683n(this);
        this.f4635f = c1683n;
        c1683n.m3572b(null, R.attr.toolbarNavigationButtonStyle);
        C1024a c1024a = new C1024a(this);
        this.f4636g = c1024a;
        c1024a.m2232v(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1683n c1683n = this.f4635f;
        if (c1683n != null) {
            c1683n.m3571a();
        }
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            c1024a.m2229q();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0781e c0781e;
        C1683n c1683n = this.f4635f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (ColorStateList) c0781e.f1935c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0781e c0781e;
        C1683n c1683n = this.f4635f;
        if (c1683n == null || (c0781e = c1683n.f4628e) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0781e.f1936d;
    }

    public ColorStateList getSupportImageTintList() {
        C0781e c0781e;
        C1024a c1024a = this.f4636g;
        if (c1024a == null || (c0781e = (C0781e) c1024a.f2903h) == null) {
            return null;
        }
        return (ColorStateList) c0781e.f1935c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0781e c0781e;
        C1024a c1024a = this.f4636g;
        if (c1024a == null || (c0781e = (C0781e) c1024a.f2903h) == null) {
            return null;
        }
        return (PorterDuff.Mode) c0781e.f1936d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f4636g.f2902g).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1683n c1683n = this.f4635f;
        if (c1683n != null) {
            c1683n.f4626c = -1;
            c1683n.m3574d(null);
            c1683n.m3571a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        C1683n c1683n = this.f4635f;
        if (c1683n != null) {
            c1683n.m3573c(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            c1024a.m2229q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            c1024a.m2229q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        C1024a c1024a = this.f4636g;
        ImageView imageView = (ImageView) c1024a.f2902g;
        if (i3 != 0) {
            Drawable drawableM3041a = AbstractC1362a.m3041a(imageView.getContext(), i3);
            if (drawableM3041a != null) {
                Rect rect = AbstractC1702x.f4703a;
            }
            imageView.setImageDrawable(drawableM3041a);
        } else {
            imageView.setImageDrawable(null);
        }
        c1024a.m2229q();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            c1024a.m2229q();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1683n c1683n = this.f4635f;
        if (c1683n != null) {
            c1683n.m3575e(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1683n c1683n = this.f4635f;
        if (c1683n != null) {
            c1683n.m3576f(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            if (((C0781e) c1024a.f2903h) == null) {
                c1024a.f2903h = new C0781e();
            }
            C0781e c0781e = (C0781e) c1024a.f2903h;
            c0781e.f1935c = colorStateList;
            c0781e.f1934b = true;
            c1024a.m2229q();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1024a c1024a = this.f4636g;
        if (c1024a != null) {
            if (((C0781e) c1024a.f2903h) == null) {
                c1024a.f2903h = new C0781e();
            }
            C0781e c0781e = (C0781e) c1024a.f2903h;
            c0781e.f1936d = mode;
            c0781e.f1933a = true;
            c1024a.m2229q();
        }
    }
}
