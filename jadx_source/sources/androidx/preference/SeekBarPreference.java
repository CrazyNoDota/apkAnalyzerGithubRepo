package androidx.preference;

import Q.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2609m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2610n;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f1395i, R.attr.seekBarPreferenceStyle, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(1, 100);
        i4 = i4 < i3 ? i3 : i4;
        if (i4 != this.f2609m) {
            this.f2609m = i4;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i5 != this.f2610n) {
            this.f2610n = Math.min(this.f2609m - i3, Math.abs(i5));
        }
        typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i3) {
        return Integer.valueOf(typedArray.getInt(i3, 0));
    }
}
