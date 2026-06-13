package p128k;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import p169v.AbstractC2110g;
import p169v.InterfaceC2109f;

/* JADX INFO: renamed from: k.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1702x {

    /* JADX INFO: renamed from: a */
    public static final Rect f4703a = new Rect();

    /* JADX INFO: renamed from: b */
    public static final Class f4704b;

    static {
        try {
            f4704b = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static boolean m3609a(Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (drawable instanceof InterfaceC2109f) {
                ((AbstractC2110g) ((InterfaceC2109f) drawable)).getClass();
                return m3609a(null);
            }
            if (drawable instanceof C1703y) {
                return m3609a(((C1703y) drawable).f4705f);
            }
            if (drawable instanceof ScaleDrawable) {
                return m3609a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!m3609a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Rect m3610b(android.graphics.drawable.Drawable r11) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.AbstractC1702x.m3610b(android.graphics.drawable.Drawable):android.graphics.Rect");
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m3611c(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
