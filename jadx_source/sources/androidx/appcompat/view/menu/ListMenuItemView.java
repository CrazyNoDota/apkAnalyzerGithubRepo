package androidx.appcompat.view.menu;

import B.B;
import C0.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import f.AbstractC0318a;
import j.InterfaceC0417q;
import j.MenuItemC0411k;
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0417q, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MenuItemC0411k f2135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f2136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RadioButton f2137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f2138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CheckBox f2139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f2140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f2141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f2142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f2143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f2144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Context f2146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Drawable f2148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LayoutInflater f2150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2151v;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d dVarI = d.I(getContext(), attributeSet, AbstractC0318a.f3384n, R.attr.listMenuViewStyle);
        this.f2144o = dVarI.v(5);
        TypedArray typedArray = (TypedArray) dVarI.f115g;
        this.f2145p = typedArray.getResourceId(1, -1);
        this.f2147r = typedArray.getBoolean(7, false);
        this.f2146q = context;
        this.f2148s = dVarI.v(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f2149t = typedArrayObtainStyledAttributes.hasValue(0);
        dVarI.M();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f2150u == null) {
            this.f2150u = LayoutInflater.from(getContext());
        }
        return this.f2150u;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f2141l;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2142m;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2142m.getLayoutParams();
        rect.top = this.f2142m.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // j.InterfaceC0417q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(j.MenuItemC0411k r11) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.c(j.k):void");
    }

    @Override // j.InterfaceC0417q
    public MenuItemC0411k getItemData() {
        return this.f2135f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = B.f28a;
        setBackground(this.f2144o);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f2138i = textView;
        int i3 = this.f2145p;
        if (i3 != -1) {
            textView.setTextAppearance(this.f2146q, i3);
        }
        this.f2140k = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f2141l = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2148s);
        }
        this.f2142m = (ImageView) findViewById(R.id.group_divider);
        this.f2143n = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        if (this.f2136g != null && this.f2147r) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2136g.getLayoutParams();
            int i5 = layoutParams.height;
            if (i5 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i5;
            }
        }
        super.onMeasure(i3, i4);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (!z3 && this.f2137h == null && this.f2139j == null) {
            return;
        }
        if ((this.f2135f.f4171x & 4) != 0) {
            if (this.f2137h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2137h = radioButton;
                LinearLayout linearLayout = this.f2143n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2137h;
            view = this.f2139j;
        } else {
            if (this.f2139j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2139j = checkBox;
                LinearLayout linearLayout2 = this.f2143n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2139j;
            view = this.f2137h;
        }
        if (z3) {
            compoundButton.setChecked(this.f2135f.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f2139j;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f2137h;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f2135f.f4171x & 4) != 0) {
            if (this.f2137h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2137h = radioButton;
                LinearLayout linearLayout = this.f2143n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2137h;
        } else {
            if (this.f2139j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2139j = checkBox;
                LinearLayout linearLayout2 = this.f2143n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2139j;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f2151v = z3;
        this.f2147r = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f2142m;
        if (imageView != null) {
            imageView.setVisibility((this.f2149t || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2135f.f4162n.getClass();
        boolean z3 = this.f2151v;
        if (z3 || this.f2147r) {
            ImageView imageView = this.f2136g;
            if (imageView == null && drawable == null && !this.f2147r) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f2136g = imageView2;
                LinearLayout linearLayout = this.f2143n;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f2147r) {
                this.f2136g.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f2136g;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f2136g.getVisibility() != 0) {
                this.f2136g.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2138i.getVisibility() != 8) {
                this.f2138i.setVisibility(8);
            }
        } else {
            this.f2138i.setText(charSequence);
            if (this.f2138i.getVisibility() != 0) {
                this.f2138i.setVisibility(0);
            }
        }
    }
}
