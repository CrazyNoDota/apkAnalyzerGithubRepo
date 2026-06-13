package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kz.oigroup.sapar.R;
import p060Q.AbstractC0620b;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: m */
    public final int f2736m;

    /* JADX INFO: renamed from: n */
    public final int f2737n;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0620b.f1452i, R.attr.seekBarPreferenceStyle, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(1, 100);
        i4 = i4 < i3 ? i3 : i4;
        if (i4 != this.f2736m) {
            this.f2736m = i4;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i5 != this.f2737n) {
            this.f2737n = Math.min(this.f2736m - i3, Math.abs(i5));
        }
        typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: c */
    public final Object mo2139c(TypedArray typedArray, int i3) {
        return Integer.valueOf(typedArray.getInt(i3, 0));
    }
}
