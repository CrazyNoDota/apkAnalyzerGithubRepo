package j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import k.L;

/* JADX INFO: renamed from: j.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0403c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0412l f4088g;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0403c(AbstractC0412l abstractC0412l, int i3) {
        this.f4087f = i3;
        this.f4088g = abstractC0412l;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f4087f) {
            case 0:
                ViewOnKeyListenerC0407g viewOnKeyListenerC0407g = (ViewOnKeyListenerC0407g) this.f4088g;
                if (viewOnKeyListenerC0407g.g()) {
                    ArrayList arrayList = viewOnKeyListenerC0407g.f4109m;
                    if (arrayList.size() > 0 && !((C0406f) arrayList.get(0)).f4095a.f4309z) {
                        View view = viewOnKeyListenerC0407g.f4116t;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((C0406f) it.next()).f4095a.c();
                            }
                        } else {
                            viewOnKeyListenerC0407g.dismiss();
                        }
                        break;
                    }
                }
                break;
            default:
                ViewOnKeyListenerC0419s viewOnKeyListenerC0419s = (ViewOnKeyListenerC0419s) this.f4088g;
                if (viewOnKeyListenerC0419s.g()) {
                    L l3 = viewOnKeyListenerC0419s.f4192m;
                    if (!l3.f4309z) {
                        View view2 = viewOnKeyListenerC0419s.f4197r;
                        if (view2 != null && view2.isShown()) {
                            l3.c();
                        } else {
                            viewOnKeyListenerC0419s.dismiss();
                        }
                    }
                }
                break;
        }
    }
}
