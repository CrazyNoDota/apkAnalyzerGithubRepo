package p124j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.lang.reflect.Field;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;

/* JADX INFO: renamed from: j.n */
/* JADX INFO: loaded from: classes.dex */
public class C1537n {

    /* JADX INFO: renamed from: a */
    public final Context f4370a;

    /* JADX INFO: renamed from: b */
    public final MenuC1533j f4371b;

    /* JADX INFO: renamed from: c */
    public final boolean f4372c;

    /* JADX INFO: renamed from: d */
    public final int f4373d;

    /* JADX INFO: renamed from: e */
    public View f4374e;

    /* JADX INFO: renamed from: g */
    public boolean f4376g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1538o f4377h;

    /* JADX INFO: renamed from: i */
    public AbstractC1535l f4378i;

    /* JADX INFO: renamed from: j */
    public C1536m f4379j;

    /* JADX INFO: renamed from: f */
    public int f4375f = 8388611;

    /* JADX INFO: renamed from: k */
    public final C1536m f4380k = new C1536m(this);

    public C1537n(int i3, Context context, View view, MenuC1533j menuC1533j, boolean z3) {
        this.f4370a = context;
        this.f4371b = menuC1533j;
        this.f4374e = view;
        this.f4372c = z3;
        this.f4373d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1535l m3294a() {
        AbstractC1535l viewOnKeyListenerC1542s;
        if (this.f4378i == null) {
            Context context = this.f4370a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC1542s = new ViewOnKeyListenerC1530g(context, this.f4374e, this.f4373d, this.f4372c);
            } else {
                View view = this.f4374e;
                Context context2 = this.f4370a;
                boolean z3 = this.f4372c;
                viewOnKeyListenerC1542s = new ViewOnKeyListenerC1542s(this.f4373d, context2, view, this.f4371b, z3);
            }
            viewOnKeyListenerC1542s.mo3252l(this.f4371b);
            viewOnKeyListenerC1542s.mo3257r(this.f4380k);
            viewOnKeyListenerC1542s.mo3253n(this.f4374e);
            viewOnKeyListenerC1542s.mo3250j(this.f4377h);
            viewOnKeyListenerC1542s.mo3254o(this.f4376g);
            viewOnKeyListenerC1542s.mo3255p(this.f4375f);
            this.f4378i = viewOnKeyListenerC1542s;
        }
        return this.f4378i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3295b() {
        AbstractC1535l abstractC1535l = this.f4378i;
        return abstractC1535l != null && abstractC1535l.mo3248g();
    }

    /* JADX INFO: renamed from: c */
    public void mo3296c() {
        this.f4378i = null;
        C1536m c1536m = this.f4379j;
        if (c1536m != null) {
            c1536m.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3297d(int i3, int i4, boolean z3, boolean z4) {
        AbstractC1535l abstractC1535lM3294a = m3294a();
        abstractC1535lM3294a.mo3258s(z4);
        if (z3) {
            int i5 = this.f4375f;
            View view = this.f4374e;
            Field field = AbstractC0024B.f28a;
            if ((Gravity.getAbsoluteGravity(i5, view.getLayoutDirection()) & 7) == 5) {
                i3 -= this.f4374e.getWidth();
            }
            abstractC1535lM3294a.mo3256q(i3);
            abstractC1535lM3294a.mo3259t(i4);
            int i6 = (int) ((this.f4370a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC1535lM3294a.f4368f = new Rect(i3 - i6, i4 - i6, i3 + i6, i4 + i6);
        }
        abstractC1535lM3294a.mo3245c();
    }
}
