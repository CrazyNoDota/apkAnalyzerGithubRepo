package p138m2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import io.flutter.view.C1521p;
import java.util.ArrayList;
import java.util.Iterator;
import p003A2.AbstractC0011i;
import p033I1.C0273E;
import p045M.C0510k;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: m2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1867k {

    /* JADX INFO: renamed from: a */
    public final C0273E f5222a;

    public C1867k(C0273E c0273e, int i3) {
        switch (i3) {
            case 1:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case 2:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case 3:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case 4:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case 5:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
            default:
                AbstractC0011i.m26e(c0273e, "pigeonRegistrar");
                this.f5222a = c0273e;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public C1861e0 m3758a() {
        DisplayManager displayManager = (DisplayManager) ((Context) this.f5222a.f556j).getSystemService("display");
        ArrayList arrayListM1618F0 = AbstractC0872a.m1618F0(displayManager);
        C1861e0 c1861e0 = new C1861e0(this);
        ArrayList arrayListM1618F02 = AbstractC0872a.m1618F0(displayManager);
        arrayListM1618F02.removeAll(arrayListM1618F0);
        if (!arrayListM1618F02.isEmpty()) {
            Iterator it = arrayListM1618F02.iterator();
            while (it.hasNext()) {
                displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
                displayManager.registerDisplayListener(new C1521p(arrayListM1618F02, displayManager, 1), null);
            }
        }
        return c1861e0;
    }
}
