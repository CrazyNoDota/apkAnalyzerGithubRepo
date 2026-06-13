package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0470o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f4422b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0470o f4423c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N f4424a;

    public static synchronized void b() {
        if (f4423c == null) {
            C0470o c0470o = new C0470o();
            f4423c = c0470o;
            c0470o.f4424a = N.b();
            N n3 = f4423c.f4424a;
            e1.n nVar = new e1.n();
            nVar.f3353a = new int[]{2131165267, 2131165265, 2131165184};
            nVar.f3354b = new int[]{2131165208, R.drawable.abc_seekbar_tick_mark_material, 2131165215, 2131165210, 2131165211, 2131165214, 2131165213};
            nVar.f3355c = new int[]{2131165264, 2131165266, 2131165201, R.drawable.abc_text_cursor_material, 2131165258, 2131165260, 2131165262, 2131165259, 2131165261, 2131165263};
            nVar.f3356d = new int[]{2131165239, R.drawable.abc_cab_background_internal_bg, 2131165238};
            nVar.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            nVar.f3357f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (n3) {
                n3.e = nVar;
            }
        }
    }

    public static void c(Drawable drawable, U.e eVar, int[] iArr) {
        PorterDuff.Mode mode = N.f4316f;
        if (AbstractC0478x.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z3 = eVar.f1848b;
        if (!z3 && !eVar.f1847a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z3 ? (ColorStateList) eVar.f1849c : null;
        PorterDuff.Mode mode2 = eVar.f1847a ? (PorterDuff.Mode) eVar.f1850d : N.f4316f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = N.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable a(Context context, int i3) {
        return this.f4424a.c(context, i3);
    }
}
