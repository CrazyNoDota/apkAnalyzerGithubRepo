package T;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: T.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0115n extends P.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1779b;

    public C0115n(t tVar, int i3) {
        this.f1779b = i3;
        new Rect();
        this.f1343a = tVar;
    }

    @Override // P.b
    public final int e(View view) {
        switch (this.f1779b) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f1343a).getClass();
                return view.getRight() + ((u) view.getLayoutParams()).f1790a.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f1343a).getClass();
                return view.getBottom() + ((u) view.getLayoutParams()).f1790a.bottom + ((ViewGroup.MarginLayoutParams) uVar2).bottomMargin;
        }
    }

    @Override // P.b
    public final int f(View view) {
        switch (this.f1779b) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f1343a).getClass();
                return (view.getLeft() - ((u) view.getLayoutParams()).f1790a.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f1343a).getClass();
                return (view.getTop() - ((u) view.getLayoutParams()).f1790a.top) - ((ViewGroup.MarginLayoutParams) uVar2).topMargin;
        }
    }

    @Override // P.b
    public final int g() {
        switch (this.f1779b) {
            case 0:
                t tVar = (t) this.f1343a;
                return tVar.f1788f - tVar.t();
            default:
                t tVar2 = (t) this.f1343a;
                return tVar2.f1789g - tVar2.r();
        }
    }

    @Override // P.b
    public final int h() {
        switch (this.f1779b) {
            case 0:
                return ((t) this.f1343a).s();
            default:
                return ((t) this.f1343a).u();
        }
    }

    @Override // P.b
    public final int i() {
        switch (this.f1779b) {
            case 0:
                t tVar = (t) this.f1343a;
                return (tVar.f1788f - tVar.s()) - tVar.t();
            default:
                t tVar2 = (t) this.f1343a;
                return (tVar2.f1789g - tVar2.u()) - tVar2.r();
        }
    }
}
