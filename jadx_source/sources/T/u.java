package T;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class u extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f1790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1791b;

    public u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1790a = new Rect();
        this.f1791b = true;
    }

    public u(int i3, int i4) {
        super(i3, i4);
        this.f1790a = new Rect();
        this.f1791b = true;
    }

    public u(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1790a = new Rect();
        this.f1791b = true;
    }

    public u(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1790a = new Rect();
        this.f1791b = true;
    }

    public u(u uVar) {
        super((ViewGroup.LayoutParams) uVar);
        this.f1790a = new Rect();
        this.f1791b = true;
    }
}
