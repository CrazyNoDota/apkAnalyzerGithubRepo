package m2;

import a.AbstractC0119a;
import android.content.Context;
import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: m2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I1.E f4989a;

    public C0584k(I1.E e, int i3) {
        switch (i3) {
            case 1:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case 2:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case 3:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case 4:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case 5:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
            default:
                A2.i.e(e, "pigeonRegistrar");
                this.f4989a = e;
                break;
        }
    }

    public e0 a() {
        DisplayManager displayManager = (DisplayManager) ((Context) this.f4989a.f522j).getSystemService("display");
        ArrayList arrayListF0 = AbstractC0119a.F0(displayManager);
        e0 e0Var = new e0(this);
        ArrayList arrayListF02 = AbstractC0119a.F0(displayManager);
        arrayListF02.removeAll(arrayListF0);
        if (!arrayListF02.isEmpty()) {
            Iterator it = arrayListF02.iterator();
            while (it.hasNext()) {
                displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
                displayManager.registerDisplayListener(new io.flutter.view.p(arrayListF02, displayManager, 1), null);
            }
        }
        return e0Var;
    }
}
