package androidx.appcompat.view.menu;

import a.AbstractC0119a;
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
import f.AbstractC0318a;
import j.AbstractC0402b;
import j.InterfaceC0409i;
import j.InterfaceC0417q;
import j.MenuC0410j;
import j.MenuItemC0411k;
import j.ViewOnTouchListenerC0401a;
import k.C0474t;
import k.InterfaceC0465j;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C0474t implements InterfaceC0417q, View.OnClickListener, InterfaceC0465j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MenuItemC0411k f2123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f2125l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC0409i f2126m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewOnTouchListenerC0401a f2127n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AbstractC0402b f2128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2129p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2130q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2131r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2133t;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f2129p = e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3374c, 0, 0);
        this.f2131r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2133t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2132s = -1;
        setSaveEnabled(false);
    }

    @Override // k.InterfaceC0465j
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // k.InterfaceC0465j
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.f2123j.getIcon() == null;
    }

    @Override // j.InterfaceC0417q
    public final void c(MenuItemC0411k menuItemC0411k) {
        this.f2123j = menuItemC0411k;
        setIcon(menuItemC0411k.getIcon());
        setTitle(menuItemC0411k.getTitleCondensed());
        setId(menuItemC0411k.f4150a);
        setVisibility(menuItemC0411k.isVisible() ? 0 : 8);
        setEnabled(menuItemC0411k.isEnabled());
        if (menuItemC0411k.hasSubMenu() && this.f2127n == null) {
            this.f2127n = new ViewOnTouchListenerC0401a(this);
        }
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        return i3 >= 480 || (i3 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void f() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f2124k);
        if (this.f2125l != null && ((this.f2123j.f4172y & 4) != 4 || (!this.f2129p && !this.f2130q))) {
            z3 = false;
        }
        boolean z5 = z4 & z3;
        setText(z5 ? this.f2124k : null);
        CharSequence charSequence = this.f2123j.f4165q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z5 ? null : this.f2123j.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f2123j.f4166r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC0119a.r0(this, z5 ? null : this.f2123j.e);
        } else {
            AbstractC0119a.r0(this, charSequence2);
        }
    }

    @Override // j.InterfaceC0417q
    public MenuItemC0411k getItemData() {
        return this.f2123j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0409i interfaceC0409i = this.f2126m;
        if (interfaceC0409i != null) {
            interfaceC0409i.a(this.f2123j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2129p = e();
        f();
    }

    @Override // k.C0474t, android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i5 = this.f2132s) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int i6 = this.f2131r;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i6) : i6;
        if (mode != 1073741824 && i6 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i4);
        }
        if (!zIsEmpty || this.f2125l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f2125l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC0401a viewOnTouchListenerC0401a;
        if (this.f2123j.hasSubMenu() && (viewOnTouchListenerC0401a = this.f2127n) != null && viewOnTouchListenerC0401a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f2130q != z3) {
            this.f2130q = z3;
            MenuItemC0411k menuItemC0411k = this.f2123j;
            if (menuItemC0411k != null) {
                MenuC0410j menuC0410j = menuItemC0411k.f4162n;
                menuC0410j.f4138k = true;
                menuC0410j.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2125l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f2133t;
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
        f();
    }

    public void setItemInvoker(InterfaceC0409i interfaceC0409i) {
        this.f2126m = interfaceC0409i;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i3, int i4, int i5, int i6) {
        this.f2132s = i3;
        super.setPadding(i3, i4, i5, i6);
    }

    public void setPopupCallback(AbstractC0402b abstractC0402b) {
        this.f2128o = abstractC0402b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f2124k = charSequence;
        f();
    }
}
