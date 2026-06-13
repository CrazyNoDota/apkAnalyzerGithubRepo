package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import p091a.AbstractC0872a;
import p110f.AbstractC1345a;
import p124j.AbstractC1525b;
import p124j.InterfaceC1532i;
import p124j.InterfaceC1540q;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p124j.ViewOnTouchListenerC1524a;
import p128k.C1695t;
import p128k.InterfaceC1675j;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C1695t implements InterfaceC1540q, View.OnClickListener, InterfaceC1675j {

    /* JADX INFO: renamed from: j */
    public MenuItemC1534k f2228j;

    /* JADX INFO: renamed from: k */
    public CharSequence f2229k;

    /* JADX INFO: renamed from: l */
    public Drawable f2230l;

    /* JADX INFO: renamed from: m */
    public InterfaceC1532i f2231m;

    /* JADX INFO: renamed from: n */
    public ViewOnTouchListenerC1524a f2232n;

    /* JADX INFO: renamed from: o */
    public AbstractC1525b f2233o;

    /* JADX INFO: renamed from: p */
    public boolean f2234p;

    /* JADX INFO: renamed from: q */
    public boolean f2235q;

    /* JADX INFO: renamed from: r */
    public final int f2236r;

    /* JADX INFO: renamed from: s */
    public int f2237s;

    /* JADX INFO: renamed from: t */
    public final int f2238t;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f2234p = m1722e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1345a.f3524c, 0, 0);
        this.f2236r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2238t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2237s = -1;
        setSaveEnabled(false);
    }

    @Override // p128k.InterfaceC1675j
    /* JADX INFO: renamed from: a */
    public final boolean mo1719a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p128k.InterfaceC1675j
    /* JADX INFO: renamed from: b */
    public final boolean mo1720b() {
        return !TextUtils.isEmpty(getText()) && this.f2228j.getIcon() == null;
    }

    @Override // p124j.InterfaceC1540q
    /* JADX INFO: renamed from: c */
    public final void mo1721c(MenuItemC1534k menuItemC1534k) {
        this.f2228j = menuItemC1534k;
        setIcon(menuItemC1534k.getIcon());
        setTitle(menuItemC1534k.getTitleCondensed());
        setId(menuItemC1534k.f4342a);
        setVisibility(menuItemC1534k.isVisible() ? 0 : 8);
        setEnabled(menuItemC1534k.isEnabled());
        if (menuItemC1534k.hasSubMenu() && this.f2232n == null) {
            this.f2232n = new ViewOnTouchListenerC1524a(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1722e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        return i3 >= 480 || (i3 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* JADX INFO: renamed from: f */
    public final void m1723f() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f2229k);
        if (this.f2230l != null && ((this.f2228j.f4366y & 4) != 4 || (!this.f2234p && !this.f2235q))) {
            z3 = false;
        }
        boolean z5 = z4 & z3;
        setText(z5 ? this.f2229k : null);
        CharSequence charSequence = this.f2228j.f4358q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z5 ? null : this.f2228j.f4346e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f2228j.f4359r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC0872a.m1671r0(this, z5 ? null : this.f2228j.f4346e);
        } else {
            AbstractC0872a.m1671r0(this, charSequence2);
        }
    }

    @Override // p124j.InterfaceC1540q
    public MenuItemC1534k getItemData() {
        return this.f2228j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1532i interfaceC1532i = this.f2231m;
        if (interfaceC1532i != null) {
            interfaceC1532i.mo1724a(this.f2228j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2234p = m1722e();
        m1723f();
    }

    @Override // p128k.C1695t, android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i5 = this.f2237s) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int i6 = this.f2236r;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i6) : i6;
        if (mode != 1073741824 && i6 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i4);
        }
        if (!zIsEmpty || this.f2230l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f2230l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC1524a viewOnTouchListenerC1524a;
        if (this.f2228j.hasSubMenu() && (viewOnTouchListenerC1524a = this.f2232n) != null && viewOnTouchListenerC1524a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f2235q != z3) {
            this.f2235q = z3;
            MenuItemC1534k menuItemC1534k = this.f2228j;
            if (menuItemC1534k != null) {
                MenuC1533j menuC1533j = menuItemC1534k.f4355n;
                menuC1533j.f4330k = true;
                menuC1533j.m3277o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2230l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f2238t;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        m1723f();
    }

    public void setItemInvoker(InterfaceC1532i interfaceC1532i) {
        this.f2231m = interfaceC1532i;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i3, int i4, int i5, int i6) {
        this.f2237s = i3;
        super.setPadding(i3, i4, i5, i6);
    }

    public void setPopupCallback(AbstractC1525b abstractC1525b) {
        this.f2233o = abstractC1525b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f2229k = charSequence;
        m1723f();
    }
}
