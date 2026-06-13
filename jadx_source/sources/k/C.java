package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import f.AbstractC0318a;

/* JADX INFO: loaded from: classes.dex */
public class C extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4265b;

    public C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4265b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3380j);
        this.f4264a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.f4265b = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C(int i3) {
        super(i3, -2);
        this.f4265b = -1;
        this.f4264a = 0.0f;
    }

    public C(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4265b = -1;
    }
}
