package p071T;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: T.u */
/* JADX INFO: loaded from: classes.dex */
public class C0755u extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public final Rect f1876a;

    /* JADX INFO: renamed from: b */
    public boolean f1877b;

    public C0755u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1876a = new Rect();
        this.f1877b = true;
    }

    public C0755u(int i3, int i4) {
        super(i3, i4);
        this.f1876a = new Rect();
        this.f1877b = true;
    }

    public C0755u(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1876a = new Rect();
        this.f1877b = true;
    }

    public C0755u(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1876a = new Rect();
        this.f1877b = true;
    }

    public C0755u(C0755u c0755u) {
        super((ViewGroup.LayoutParams) c0755u);
        this.f1876a = new Rect();
        this.f1877b = true;
    }
}
