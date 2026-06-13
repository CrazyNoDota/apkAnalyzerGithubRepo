package j;

import B.B;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: j.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0414n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MenuC0410j f4177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4179d;
    public View e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0415o f4182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC0412l f4183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0413m f4184j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4180f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0413m f4185k = new C0413m(this);

    public C0414n(int i3, Context context, View view, MenuC0410j menuC0410j, boolean z3) {
        this.f4176a = context;
        this.f4177b = menuC0410j;
        this.e = view;
        this.f4178c = z3;
        this.f4179d = i3;
    }

    public final AbstractC0412l a() {
        AbstractC0412l viewOnKeyListenerC0419s;
        if (this.f4183i == null) {
            Context context = this.f4176a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC0419s = new ViewOnKeyListenerC0407g(context, this.e, this.f4179d, this.f4178c);
            } else {
                View view = this.e;
                Context context2 = this.f4176a;
                boolean z3 = this.f4178c;
                viewOnKeyListenerC0419s = new ViewOnKeyListenerC0419s(this.f4179d, context2, view, this.f4177b, z3);
            }
            viewOnKeyListenerC0419s.l(this.f4177b);
            viewOnKeyListenerC0419s.r(this.f4185k);
            viewOnKeyListenerC0419s.n(this.e);
            viewOnKeyListenerC0419s.j(this.f4182h);
            viewOnKeyListenerC0419s.o(this.f4181g);
            viewOnKeyListenerC0419s.p(this.f4180f);
            this.f4183i = viewOnKeyListenerC0419s;
        }
        return this.f4183i;
    }

    public final boolean b() {
        AbstractC0412l abstractC0412l = this.f4183i;
        return abstractC0412l != null && abstractC0412l.g();
    }

    public void c() {
        this.f4183i = null;
        C0413m c0413m = this.f4184j;
        if (c0413m != null) {
            c0413m.onDismiss();
        }
    }

    public final void d(int i3, int i4, boolean z3, boolean z4) {
        AbstractC0412l abstractC0412lA = a();
        abstractC0412lA.s(z4);
        if (z3) {
            int i5 = this.f4180f;
            View view = this.e;
            Field field = B.f28a;
            if ((Gravity.getAbsoluteGravity(i5, view.getLayoutDirection()) & 7) == 5) {
                i3 -= this.e.getWidth();
            }
            abstractC0412lA.q(i3);
            abstractC0412lA.t(i4);
            int i6 = (int) ((this.f4176a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC0412lA.f4174f = new Rect(i3 - i6, i4 - i6, i3 + i6, i4 + i6);
        }
        abstractC0412lA.c();
    }
}
