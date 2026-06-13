package k;

import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import j.MenuC0410j;
import j.MenuItemC0411k;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class L extends I implements J {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Method f4314E;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public b0.n f4315D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f4314E = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // k.J
    public final void b(MenuC0410j menuC0410j, MenuItemC0411k menuItemC0411k) {
        b0.n nVar = this.f4315D;
        if (nVar != null) {
            nVar.b(menuC0410j, menuItemC0411k);
        }
    }

    @Override // k.J
    public final void i(MenuC0410j menuC0410j, MenuItemC0411k menuItemC0411k) {
        b0.n nVar = this.f4315D;
        if (nVar != null) {
            nVar.i(menuC0410j, menuItemC0411k);
        }
    }
}
