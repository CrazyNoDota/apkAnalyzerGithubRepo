package p124j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p128k.C1643L;

/* JADX INFO: renamed from: j.c */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1526c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4277f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC1535l f4278g;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1526c(AbstractC1535l abstractC1535l, int i3) {
        this.f4277f = i3;
        this.f4278g = abstractC1535l;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f4277f) {
            case 0:
                ViewOnKeyListenerC1530g viewOnKeyListenerC1530g = (ViewOnKeyListenerC1530g) this.f4278g;
                if (viewOnKeyListenerC1530g.mo3248g()) {
                    ArrayList arrayList = viewOnKeyListenerC1530g.f4299m;
                    if (arrayList.size() > 0 && !((C1529f) arrayList.get(0)).f4285a.f4508z) {
                        View view = viewOnKeyListenerC1530g.f4306t;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((C1529f) it.next()).f4285a.mo3245c();
                            }
                        } else {
                            viewOnKeyListenerC1530g.dismiss();
                        }
                        break;
                    }
                }
                break;
            default:
                ViewOnKeyListenerC1542s viewOnKeyListenerC1542s = (ViewOnKeyListenerC1542s) this.f4278g;
                if (viewOnKeyListenerC1542s.mo3248g()) {
                    C1643L c1643l = viewOnKeyListenerC1542s.f4387m;
                    if (!c1643l.f4508z) {
                        View view2 = viewOnKeyListenerC1542s.f4392r;
                        if (view2 != null && view2.isShown()) {
                            c1643l.mo3245c();
                        } else {
                            viewOnKeyListenerC1542s.dismiss();
                        }
                    }
                }
                break;
        }
    }
}
