package p128k;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import p110f.AbstractC1345a;

/* JADX INFO: renamed from: k.C */
/* JADX INFO: loaded from: classes.dex */
public class C1634C extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public final float f4462a;

    /* JADX INFO: renamed from: b */
    public int f4463b;

    public C1634C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4463b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1345a.f3531j);
        this.f4462a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.f4463b = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C1634C(int i3) {
        super(i3, -2);
        this.f4463b = -1;
        this.f4462a = 0.0f;
    }

    public C1634C(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4463b = -1;
    }
}
