package p128k;

import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import p096b0.C1021n;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;

/* JADX INFO: renamed from: k.L */
/* JADX INFO: loaded from: classes.dex */
public final class C1643L extends AbstractC1640I implements InterfaceC1641J {

    /* JADX INFO: renamed from: E */
    public static final Method f4513E;

    /* JADX INFO: renamed from: D */
    public C1021n f4514D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f4513E = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p128k.InterfaceC1641J
    /* JADX INFO: renamed from: b */
    public final void mo2201b(MenuC1533j menuC1533j, MenuItemC1534k menuItemC1534k) {
        C1021n c1021n = this.f4514D;
        if (c1021n != null) {
            c1021n.mo2201b(menuC1533j, menuItemC1534k);
        }
    }

    @Override // p128k.InterfaceC1641J
    /* JADX INFO: renamed from: i */
    public final void mo2205i(MenuC1533j menuC1533j, MenuItemC1534k menuItemC1534k) {
        C1021n c1021n = this.f4514D;
        if (c1021n != null) {
            c1021n.mo2205i(menuC1533j, menuItemC1534k);
        }
    }
}
