package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import kz.oigroup.sapar.R;
import p060Q.AbstractC0620b;
import p060Q.InterfaceC0619a;
import p091a.AbstractC0872a;
import p180y1.C2169d;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: m */
    public final CharSequence[] f2727m;

    /* JADX INFO: renamed from: n */
    public final String f2728n;

    public ListPreference(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0620b.f1447d, i3, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f2727m = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        if (typedArrayObtainStyledAttributes.getTextArray(3) == null) {
            typedArrayObtainStyledAttributes.getTextArray(1);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (C2169d.f5853g == null) {
                C2169d.f5853g = new C2169d(4);
            }
            this.f2735l = C2169d.f5853g;
            mo2138b();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0620b.f1449f, i3, 0);
        this.f2728n = AbstractC0872a.m1649f0(typedArrayObtainStyledAttributes2, 33, 7);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a */
    public final CharSequence mo2140a() {
        InterfaceC0619a interfaceC0619a = this.f2735l;
        if (interfaceC0619a != null) {
            return interfaceC0619a.mo617d(this);
        }
        CharSequence charSequenceMo2140a = super.mo2140a();
        String str = this.f2728n;
        if (str == null) {
            return charSequenceMo2140a;
        }
        String str2 = String.format(str, "");
        if (TextUtils.equals(str2, charSequenceMo2140a)) {
            return charSequenceMo2140a;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return str2;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: c */
    public final Object mo2139c(TypedArray typedArray, int i3) {
        return typedArray.getString(i3);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0872a.m1645d0(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
