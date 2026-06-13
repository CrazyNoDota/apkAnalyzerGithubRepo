package k;

import a.AbstractC0119a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import j.ViewOnTouchListenerC0401a;
import kz.oigroup.sapar.R;
import v.AbstractC0702a;

/* JADX INFO: renamed from: k.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0463h extends C0472q implements InterfaceC0465j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0464i f4373h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0463h(C0464i c0464i, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.f4373h = c0464i;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC0119a.r0(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC0401a(this, this));
    }

    @Override // k.InterfaceC0465j
    public final boolean a() {
        return false;
    }

    @Override // k.InterfaceC0465j
    public final boolean b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f4373h.h();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i3, int i4, int i5, int i6) {
        boolean frame = super.setFrame(i3, i4, i5, i6);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC0702a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
