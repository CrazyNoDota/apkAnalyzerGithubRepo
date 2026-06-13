package androidx.appcompat.view.menu;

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
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p009C0.C0098d;
import p110f.AbstractC1345a;
import p124j.InterfaceC1540q;
import p124j.MenuItemC1534k;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC1540q, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: f */
    public MenuItemC1534k f2240f;

    /* JADX INFO: renamed from: g */
    public ImageView f2241g;

    /* JADX INFO: renamed from: h */
    public RadioButton f2242h;

    /* JADX INFO: renamed from: i */
    public TextView f2243i;

    /* JADX INFO: renamed from: j */
    public CheckBox f2244j;

    /* JADX INFO: renamed from: k */
    public TextView f2245k;

    /* JADX INFO: renamed from: l */
    public ImageView f2246l;

    /* JADX INFO: renamed from: m */
    public ImageView f2247m;

    /* JADX INFO: renamed from: n */
    public LinearLayout f2248n;

    /* JADX INFO: renamed from: o */
    public final Drawable f2249o;

    /* JADX INFO: renamed from: p */
    public final int f2250p;

    /* JADX INFO: renamed from: q */
    public final Context f2251q;

    /* JADX INFO: renamed from: r */
    public boolean f2252r;

    /* JADX INFO: renamed from: s */
    public final Drawable f2253s;

    /* JADX INFO: renamed from: t */
    public final boolean f2254t;

    /* JADX INFO: renamed from: u */
    public LayoutInflater f2255u;

    /* JADX INFO: renamed from: v */
    public boolean f2256v;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0098d c0098dM408I = C0098d.m408I(getContext(), attributeSet, AbstractC1345a.f3535n, R.attr.listMenuViewStyle);
        this.f2249o = c0098dM408I.m444v(5);
        TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
        this.f2250p = typedArray.getResourceId(1, -1);
        this.f2252r = typedArray.getBoolean(7, false);
        this.f2251q = context;
        this.f2253s = c0098dM408I.m444v(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f2254t = typedArrayObtainStyledAttributes.hasValue(0);
        c0098dM408I.m420M();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f2255u == null) {
            this.f2255u = LayoutInflater.from(getContext());
        }
        return this.f2255u;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f2246l;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2247m;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2247m.getLayoutParams();
        rect.top = this.f2247m.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // p124j.InterfaceC1540q
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1721c(p124j.MenuItemC1534k r11) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.mo1721c(j.k):void");
    }

    @Override // p124j.InterfaceC1540q
    public MenuItemC1534k getItemData() {
        return this.f2240f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = AbstractC0024B.f28a;
        setBackground(this.f2249o);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f2243i = textView;
        int i3 = this.f2250p;
        if (i3 != -1) {
            textView.setTextAppearance(this.f2251q, i3);
        }
        this.f2245k = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f2246l = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2253s);
        }
        this.f2247m = (ImageView) findViewById(R.id.group_divider);
        this.f2248n = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        if (this.f2241g != null && this.f2252r) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2241g.getLayoutParams();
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
        if (!z3 && this.f2242h == null && this.f2244j == null) {
            return;
        }
        if ((this.f2240f.f4365x & 4) != 0) {
            if (this.f2242h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2242h = radioButton;
                LinearLayout linearLayout = this.f2248n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2242h;
            view = this.f2244j;
        } else {
            if (this.f2244j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2244j = checkBox;
                LinearLayout linearLayout2 = this.f2248n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2244j;
            view = this.f2242h;
        }
        if (z3) {
            compoundButton.setChecked(this.f2240f.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f2244j;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f2242h;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f2240f.f4365x & 4) != 0) {
            if (this.f2242h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2242h = radioButton;
                LinearLayout linearLayout = this.f2248n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2242h;
        } else {
            if (this.f2244j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2244j = checkBox;
                LinearLayout linearLayout2 = this.f2248n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2244j;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f2256v = z3;
        this.f2252r = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f2247m;
        if (imageView != null) {
            imageView.setVisibility((this.f2254t || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2240f.f4355n.getClass();
        boolean z3 = this.f2256v;
        if (z3 || this.f2252r) {
            ImageView imageView = this.f2241g;
            if (imageView == null && drawable == null && !this.f2252r) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f2241g = imageView2;
                LinearLayout linearLayout = this.f2248n;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f2252r) {
                this.f2241g.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f2241g;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f2241g.getVisibility() != 0) {
                this.f2241g.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2243i.getVisibility() != 8) {
                this.f2243i.setVisibility(8);
            }
        } else {
            this.f2243i.setText(charSequence);
            if (this.f2243i.getVisibility() != 0) {
                this.f2243i.setVisibility(0);
            }
        }
    }
}
