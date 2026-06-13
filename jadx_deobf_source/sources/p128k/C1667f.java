package p128k;

import android.content.Context;
import android.view.View;
import kz.oigroup.sapar.R;
import p096b0.C1021n;
import p124j.AbstractC1535l;
import p124j.C1537n;
import p124j.MenuC1533j;
import p124j.SubMenuC1543t;

/* JADX INFO: renamed from: k.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1667f extends C1537n {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f4557l = 1;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1673i f4558m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1667f(C1673i c1673i, Context context, MenuC1533j menuC1533j, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC1533j, true);
        this.f4558m = c1673i;
        this.f4375f = 8388613;
        C1021n c1021n = c1673i.f4585A;
        this.f4377h = c1021n;
        AbstractC1535l abstractC1535l = this.f4378i;
        if (abstractC1535l != null) {
            abstractC1535l.mo3250j(c1021n);
        }
    }

    @Override // p124j.C1537n
    /* JADX INFO: renamed from: c */
    public final void mo3296c() {
        switch (this.f4557l) {
            case 0:
                C1673i c1673i = this.f4558m;
                c1673i.f4604x = null;
                c1673i.getClass();
                super.mo3296c();
                break;
            default:
                C1673i c1673i2 = this.f4558m;
                MenuC1533j menuC1533j = c1673i2.f4588h;
                if (menuC1533j != null) {
                    menuC1533j.m3265c(true);
                }
                c1673i2.f4603w = null;
                super.mo3296c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1667f(C1673i c1673i, Context context, SubMenuC1543t subMenuC1543t, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC1543t, false);
        this.f4558m = c1673i;
        if (!subMenuC1543t.f4401w.m3285d()) {
            View view2 = c1673i.f4593m;
            this.f4374e = view2 == null ? c1673i.f4592l : view2;
        }
        C1021n c1021n = c1673i.f4585A;
        this.f4377h = c1021n;
        AbstractC1535l abstractC1535l = this.f4378i;
        if (abstractC1535l != null) {
            abstractC1535l.mo3250j(c1021n);
        }
    }
}
