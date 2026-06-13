package p071T;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import p056P.AbstractC0602b;

/* JADX INFO: renamed from: T.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0748n extends AbstractC0602b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1864b;

    public C0748n(AbstractC0754t abstractC0754t, int i3) {
        this.f1864b = i3;
        new Rect();
        this.f1397a = abstractC0754t;
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: e */
    public final int mo1149e(View view) {
        switch (this.f1864b) {
            case 0:
                C0755u c0755u = (C0755u) view.getLayoutParams();
                ((AbstractC0754t) this.f1397a).getClass();
                return view.getRight() + ((C0755u) view.getLayoutParams()).f1876a.right + ((ViewGroup.MarginLayoutParams) c0755u).rightMargin;
            default:
                C0755u c0755u2 = (C0755u) view.getLayoutParams();
                ((AbstractC0754t) this.f1397a).getClass();
                return view.getBottom() + ((C0755u) view.getLayoutParams()).f1876a.bottom + ((ViewGroup.MarginLayoutParams) c0755u2).bottomMargin;
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: f */
    public final int mo1150f(View view) {
        switch (this.f1864b) {
            case 0:
                C0755u c0755u = (C0755u) view.getLayoutParams();
                ((AbstractC0754t) this.f1397a).getClass();
                return (view.getLeft() - ((C0755u) view.getLayoutParams()).f1876a.left) - ((ViewGroup.MarginLayoutParams) c0755u).leftMargin;
            default:
                C0755u c0755u2 = (C0755u) view.getLayoutParams();
                ((AbstractC0754t) this.f1397a).getClass();
                return (view.getTop() - ((C0755u) view.getLayoutParams()).f1876a.top) - ((ViewGroup.MarginLayoutParams) c0755u2).topMargin;
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: g */
    public final int mo1151g() {
        switch (this.f1864b) {
            case 0:
                AbstractC0754t abstractC0754t = (AbstractC0754t) this.f1397a;
                return abstractC0754t.f1874f - abstractC0754t.m1392t();
            default:
                AbstractC0754t abstractC0754t2 = (AbstractC0754t) this.f1397a;
                return abstractC0754t2.f1875g - abstractC0754t2.m1390r();
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: h */
    public final int mo1152h() {
        switch (this.f1864b) {
            case 0:
                return ((AbstractC0754t) this.f1397a).m1391s();
            default:
                return ((AbstractC0754t) this.f1397a).m1393u();
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: i */
    public final int mo1153i() {
        switch (this.f1864b) {
            case 0:
                AbstractC0754t abstractC0754t = (AbstractC0754t) this.f1397a;
                return (abstractC0754t.f1874f - abstractC0754t.m1391s()) - abstractC0754t.m1392t();
            default:
                AbstractC0754t abstractC0754t2 = (AbstractC0754t) this.f1397a;
                return (abstractC0754t2.f1875g - abstractC0754t2.m1393u()) - abstractC0754t2.m1390r();
        }
    }
}
