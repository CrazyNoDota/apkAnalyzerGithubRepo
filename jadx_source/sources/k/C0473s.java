package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.TextView;
import f.AbstractC0318a;

/* JADX INFO: renamed from: k.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0473s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public U.e f4456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U.e f4457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U.e f4458d;
    public U.e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public U.e f4459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public U.e f4460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public U.e f4461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0475u f4462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4463j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4464k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f4465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4466m;

    public C0473s(TextView textView) {
        this.f4455a = textView;
        this.f4462i = new C0475u(textView);
    }

    public static U.e c(Context context, C0470o c0470o, int i3) {
        ColorStateList colorStateListF;
        synchronized (c0470o) {
            colorStateListF = c0470o.f4424a.f(context, i3);
        }
        if (colorStateListF == null) {
            return null;
        }
        U.e eVar = new U.e();
        eVar.f1848b = true;
        eVar.f1849c = colorStateListF;
        return eVar;
    }

    public final void a(Drawable drawable, U.e eVar) {
        if (drawable == null || eVar == null) {
            return;
        }
        C0470o.c(drawable, eVar, this.f4455a.getDrawableState());
    }

    public final void b() {
        U.e eVar = this.f4456b;
        TextView textView = this.f4455a;
        if (eVar != null || this.f4457c != null || this.f4458d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f4456b);
            a(compoundDrawables[1], this.f4457c);
            a(compoundDrawables[2], this.f4458d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f4459f == null && this.f4460g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f4459f);
        a(compoundDrawablesRelative[2], this.f4460g);
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0334  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k.C0473s.d(android.util.AttributeSet, int):void");
    }

    public final void e(Context context, int i3) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, AbstractC0318a.f3389s);
        C0.d dVar = new C0.d(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f4455a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i4 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, dVar);
        if (i4 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            textView.setFontVariationSettings(string);
        }
        dVar.M();
        Typeface typeface = this.f4465l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f4463j);
        }
    }

    public final void f(Context context, C0.d dVar) {
        String string;
        int i3 = this.f4463j;
        TypedArray typedArray = (TypedArray) dVar.f115g;
        this.f4463j = typedArray.getInt(2, i3);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int i5 = typedArray.getInt(11, -1);
            this.f4464k = i5;
            if (i5 != -1) {
                this.f4463j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f4466m = false;
                int i6 = typedArray.getInt(1, 1);
                if (i6 == 1) {
                    this.f4465l = Typeface.SANS_SERIF;
                    return;
                } else if (i6 == 2) {
                    this.f4465l = Typeface.SERIF;
                    return;
                } else {
                    if (i6 != 3) {
                        return;
                    }
                    this.f4465l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f4465l = null;
        int i7 = typedArray.hasValue(12) ? 12 : 10;
        int i8 = this.f4464k;
        int i9 = this.f4463j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceW = dVar.w(i7, this.f4463j, new C0.q(this, i8, i9));
                if (typefaceW != null) {
                    if (i4 < 28 || this.f4464k == -1) {
                        this.f4465l = typefaceW;
                    } else {
                        this.f4465l = Typeface.create(Typeface.create(typefaceW, 0), this.f4464k, (this.f4463j & 2) != 0);
                    }
                }
                this.f4466m = this.f4465l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f4465l != null || (string = typedArray.getString(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f4464k == -1) {
            this.f4465l = Typeface.create(string, this.f4463j);
        } else {
            this.f4465l = Typeface.create(Typeface.create(string, 0), this.f4464k, (this.f4463j & 2) != 0);
        }
    }
}
