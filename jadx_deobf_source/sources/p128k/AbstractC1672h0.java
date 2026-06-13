package p128k;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import p165u.AbstractC2086a;

/* JADX INFO: renamed from: k.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1672h0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f4578a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final int[] f4579b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f4580c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f4581d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f4582e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f4583f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f4584g = new int[1];

    /* JADX INFO: renamed from: a */
    public static int m3564a(Context context, int i3) {
        ColorStateList colorStateListM3566c = m3566c(context, i3);
        if (colorStateListM3566c != null && colorStateListM3566c.isStateful()) {
            return colorStateListM3566c.getColorForState(f4579b, colorStateListM3566c.getDefaultColor());
        }
        ThreadLocal threadLocal = f4578a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f2 = typedValue.getFloat();
        int iM3565b = m3565b(context, i3);
        int iRound = Math.round(Color.alpha(iM3565b) * f2);
        int i4 = AbstractC2086a.f5667a;
        if (iRound < 0 || iRound > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (iM3565b & 16777215) | (iRound << 24);
    }

    /* JADX INFO: renamed from: b */
    public static int m3565b(Context context, int i3) {
        int[] iArr = f4584g;
        iArr[0] = i3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x000a, B:5:0x0010, B:7:0x0016, B:10:0x001f), top: B:16:0x000a }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList m3566c(android.content.Context r3, int r4) {
        /*
            int[] r0 = p128k.AbstractC1672h0.f4584g
            r1 = 0
            r0[r1] = r4
            r4 = 0
            android.content.res.TypedArray r4 = r3.obtainStyledAttributes(r4, r0)
            boolean r0 = r4.hasValue(r1)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L1f
            int r0 = r4.getResourceId(r1, r1)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L1f
            java.lang.Object r2 = p112g.AbstractC1362a.f3588a     // Catch: java.lang.Throwable -> L27
            android.content.res.ColorStateList r3 = r3.getColorStateList(r0)     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L1f
            goto L23
        L1f:
            android.content.res.ColorStateList r3 = r4.getColorStateList(r1)     // Catch: java.lang.Throwable -> L27
        L23:
            r4.recycle()
            return r3
        L27:
            r3 = move-exception
            r4.recycle()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.AbstractC1672h0.m3566c(android.content.Context, int):android.content.res.ColorStateList");
    }
}
