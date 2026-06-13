package p128k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kz.oigroup.sapar.R;
import p091a.AbstractC0872a;
import p124j.ViewOnTouchListenerC1524a;
import p169v.AbstractC2104a;

/* JADX INFO: renamed from: k.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1671h extends C1689q implements InterfaceC1675j {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1673i f4577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1671h(C1673i c1673i, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.f4577h = c1673i;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC0872a.m1671r0(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC1524a(this, this));
    }

    @Override // p128k.InterfaceC1675j
    /* JADX INFO: renamed from: a */
    public final boolean mo1719a() {
        return false;
    }

    @Override // p128k.InterfaceC1675j
    /* JADX INFO: renamed from: b */
    public final boolean mo1720b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f4577h.m3569h();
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
            AbstractC2104a.m3954f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
