package p128k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import kz.oigroup.sapar.R;
import p075U.C0781e;
import p108e1.C1338n;

/* JADX INFO: renamed from: k.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1685o {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f4630b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C1685o f4631c;

    /* JADX INFO: renamed from: a */
    public C1645N f4632a;

    /* JADX INFO: renamed from: b */
    public static synchronized void m3577b() {
        if (f4631c == null) {
            C1685o c1685o = new C1685o();
            f4631c = c1685o;
            c1685o.f4632a = C1645N.m3543b();
            C1645N c1645n = f4631c.f4632a;
            C1338n c1338n = new C1338n();
            c1338n.f3502a = new int[]{2131165267, 2131165265, 2131165184};
            c1338n.f3503b = new int[]{2131165208, R.drawable.abc_seekbar_tick_mark_material, 2131165215, 2131165210, 2131165211, 2131165214, 2131165213};
            c1338n.f3504c = new int[]{2131165264, 2131165266, 2131165201, R.drawable.abc_text_cursor_material, 2131165258, 2131165260, 2131165262, 2131165259, 2131165261, 2131165263};
            c1338n.f3505d = new int[]{2131165239, R.drawable.abc_cab_background_internal_bg, 2131165238};
            c1338n.f3506e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            c1338n.f3507f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (c1645n) {
                c1645n.f4522e = c1338n;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3578c(Drawable drawable, C0781e c0781e, int[] iArr) {
        PorterDuff.Mode mode = C1645N.f4515f;
        if (AbstractC1702x.m3609a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z3 = c0781e.f1934b;
        if (!z3 && !c0781e.f1933a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterM3544e = null;
        ColorStateList colorStateList = z3 ? (ColorStateList) c0781e.f1935c : null;
        PorterDuff.Mode mode2 = c0781e.f1933a ? (PorterDuff.Mode) c0781e.f1936d : C1645N.f4515f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterM3544e = C1645N.m3544e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterM3544e);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Drawable m3579a(Context context, int i3) {
        return this.f4632a.m3546c(context, i3);
    }
}
