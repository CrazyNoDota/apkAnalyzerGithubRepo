package k;

import android.content.Context;
import android.view.View;
import j.AbstractC0412l;
import j.C0414n;
import j.MenuC0410j;
import j.SubMenuC0420t;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0461f extends C0414n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f4354l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0464i f4355m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0461f(C0464i c0464i, Context context, MenuC0410j menuC0410j, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC0410j, true);
        this.f4355m = c0464i;
        this.f4180f = 8388613;
        b0.n nVar = c0464i.f4380A;
        this.f4182h = nVar;
        AbstractC0412l abstractC0412l = this.f4183i;
        if (abstractC0412l != null) {
            abstractC0412l.j(nVar);
        }
    }

    @Override // j.C0414n
    public final void c() {
        switch (this.f4354l) {
            case 0:
                C0464i c0464i = this.f4355m;
                c0464i.f4398x = null;
                c0464i.getClass();
                super.c();
                break;
            default:
                C0464i c0464i2 = this.f4355m;
                MenuC0410j menuC0410j = c0464i2.f4383h;
                if (menuC0410j != null) {
                    menuC0410j.c(true);
                }
                c0464i2.w = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0461f(C0464i c0464i, Context context, SubMenuC0420t subMenuC0420t, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC0420t, false);
        this.f4355m = c0464i;
        if (!subMenuC0420t.w.d()) {
            View view2 = c0464i.f4388m;
            this.e = view2 == null ? c0464i.f4387l : view2;
        }
        b0.n nVar = c0464i.f4380A;
        this.f4182h = nVar;
        AbstractC0412l abstractC0412l = this.f4183i;
        if (abstractC0412l != null) {
            abstractC0412l.j(nVar);
        }
    }
}
