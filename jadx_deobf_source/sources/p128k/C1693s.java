package p128k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.TextView;
import p009C0.C0098d;
import p009C0.C0111q;
import p075U.C0781e;
import p110f.AbstractC1345a;

/* JADX INFO: renamed from: k.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1693s {

    /* JADX INFO: renamed from: a */
    public final TextView f4665a;

    /* JADX INFO: renamed from: b */
    public C0781e f4666b;

    /* JADX INFO: renamed from: c */
    public C0781e f4667c;

    /* JADX INFO: renamed from: d */
    public C0781e f4668d;

    /* JADX INFO: renamed from: e */
    public C0781e f4669e;

    /* JADX INFO: renamed from: f */
    public C0781e f4670f;

    /* JADX INFO: renamed from: g */
    public C0781e f4671g;

    /* JADX INFO: renamed from: h */
    public C0781e f4672h;

    /* JADX INFO: renamed from: i */
    public final C1697u f4673i;

    /* JADX INFO: renamed from: j */
    public int f4674j = 0;

    /* JADX INFO: renamed from: k */
    public int f4675k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f4676l;

    /* JADX INFO: renamed from: m */
    public boolean f4677m;

    public C1693s(TextView textView) {
        this.f4665a = textView;
        this.f4673i = new C1697u(textView);
    }

    /* JADX INFO: renamed from: c */
    public static C0781e m3586c(Context context, C1685o c1685o, int i3) {
        ColorStateList colorStateListM3548f;
        synchronized (c1685o) {
            colorStateListM3548f = c1685o.f4632a.m3548f(context, i3);
        }
        if (colorStateListM3548f == null) {
            return null;
        }
        C0781e c0781e = new C0781e();
        c0781e.f1934b = true;
        c0781e.f1935c = colorStateListM3548f;
        return c0781e;
    }

    /* JADX INFO: renamed from: a */
    public final void m3587a(Drawable drawable, C0781e c0781e) {
        if (drawable == null || c0781e == null) {
            return;
        }
        C1685o.m3578c(drawable, c0781e, this.f4665a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m3588b() {
        C0781e c0781e = this.f4666b;
        TextView textView = this.f4665a;
        if (c0781e != null || this.f4667c != null || this.f4668d != null || this.f4669e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m3587a(compoundDrawables[0], this.f4666b);
            m3587a(compoundDrawables[1], this.f4667c);
            m3587a(compoundDrawables[2], this.f4668d);
            m3587a(compoundDrawables[3], this.f4669e);
        }
        if (this.f4670f == null && this.f4671g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m3587a(compoundDrawablesRelative[0], this.f4670f);
        m3587a(compoundDrawablesRelative[2], this.f4671g);
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0334  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3589d(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.C1693s.m3589d(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: renamed from: e */
    public final void m3590e(Context context, int i3) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, AbstractC1345a.f3540s);
        C0098d c0098d = new C0098d(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f4665a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i4 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m3591f(context, c0098d);
        if (i4 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            textView.setFontVariationSettings(string);
        }
        c0098d.m420M();
        Typeface typeface = this.f4676l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f4674j);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3591f(Context context, C0098d c0098d) {
        String string;
        int i3 = this.f4674j;
        TypedArray typedArray = (TypedArray) c0098d.f124g;
        this.f4674j = typedArray.getInt(2, i3);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int i5 = typedArray.getInt(11, -1);
            this.f4675k = i5;
            if (i5 != -1) {
                this.f4674j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f4677m = false;
                int i6 = typedArray.getInt(1, 1);
                if (i6 == 1) {
                    this.f4676l = Typeface.SANS_SERIF;
                    return;
                } else if (i6 == 2) {
                    this.f4676l = Typeface.SERIF;
                    return;
                } else {
                    if (i6 != 3) {
                        return;
                    }
                    this.f4676l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f4676l = null;
        int i7 = typedArray.hasValue(12) ? 12 : 10;
        int i8 = this.f4675k;
        int i9 = this.f4674j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM445w = c0098d.m445w(i7, this.f4674j, new C0111q(this, i8, i9));
                if (typefaceM445w != null) {
                    if (i4 < 28 || this.f4675k == -1) {
                        this.f4676l = typefaceM445w;
                    } else {
                        this.f4676l = Typeface.create(Typeface.create(typefaceM445w, 0), this.f4675k, (this.f4674j & 2) != 0);
                    }
                }
                this.f4677m = this.f4676l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f4676l != null || (string = typedArray.getString(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f4675k == -1) {
            this.f4676l = Typeface.create(string, this.f4674j);
        } else {
            this.f4676l = Typeface.create(Typeface.create(string, 0), this.f4675k, (this.f4674j & 2) != 0);
        }
    }
}
