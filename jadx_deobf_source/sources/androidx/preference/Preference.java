package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import kz.oigroup.sapar.R;
import p060Q.AbstractC0620b;
import p060Q.InterfaceC0619a;
import p091a.AbstractC0872a;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: f */
    public final Context f2729f;

    /* JADX INFO: renamed from: g */
    public final int f2730g;

    /* JADX INFO: renamed from: h */
    public final CharSequence f2731h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f2732i;

    /* JADX INFO: renamed from: j */
    public final String f2733j;

    /* JADX INFO: renamed from: k */
    public final Object f2734k;

    /* JADX INFO: renamed from: l */
    public InterfaceC0619a f2735l;

    public Preference(Context context, AttributeSet attributeSet, int i3) {
        this.f2730g = Integer.MAX_VALUE;
        this.f2729f = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0620b.f1449f, i3, 0);
        typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        String string = typedArrayObtainStyledAttributes.getString(26);
        this.f2733j = string == null ? typedArrayObtainStyledAttributes.getString(6) : string;
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.f2731h = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.f2732i = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.f2730g = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        if (typedArrayObtainStyledAttributes.getString(22) == null) {
            typedArrayObtainStyledAttributes.getString(13);
        }
        typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, R.layout.preference));
        typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        AbstractC0872a.m1649f0(typedArrayObtainStyledAttributes, 19, 10);
        typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, z3));
        typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, z3));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.f2734k = mo2139c(typedArrayObtainStyledAttributes, 18);
        } else if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f2734k = mo2139c(typedArrayObtainStyledAttributes, 11);
        }
        typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        if (typedArrayObtainStyledAttributes.hasValue(32)) {
            typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public CharSequence mo2140a() {
        InterfaceC0619a interfaceC0619a = this.f2735l;
        return interfaceC0619a != null ? interfaceC0619a.mo617d(this) : this.f2732i;
    }

    /* JADX INFO: renamed from: b */
    public void mo2138b() {
    }

    /* JADX INFO: renamed from: c */
    public Object mo2139c(TypedArray typedArray, int i3) {
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i3 = preference2.f2730g;
        int i4 = this.f2730g;
        if (i4 != i3) {
            return i4 - i3;
        }
        CharSequence charSequence = preference2.f2731h;
        CharSequence charSequence2 = this.f2731h;
        if (charSequence2 == charSequence) {
            return 0;
        }
        if (charSequence2 == null) {
            return 1;
        }
        if (charSequence == null) {
            return -1;
        }
        return charSequence2.toString().compareToIgnoreCase(charSequence.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f2731h;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceMo2140a = mo2140a();
        if (!TextUtils.isEmpty(charSequenceMo2140a)) {
            sb.append(charSequenceMo2140a);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0872a.m1645d0(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }
}
