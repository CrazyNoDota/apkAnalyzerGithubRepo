package io.flutter.view;

import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.flutter.view.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1521p implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4255a;

    /* JADX INFO: renamed from: b */
    public final DisplayManager f4256b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4257c;

    public /* synthetic */ C1521p(Object obj, DisplayManager displayManager, int i3) {
        this.f4255a = i3;
        this.f4257c = obj;
        this.f4256b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
        switch (this.f4255a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f4257c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i3);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        switch (this.f4255a) {
            case 0:
                if (i3 == 0) {
                    float refreshRate = this.f4256b.getDisplay(0).getRefreshRate();
                    C1523r c1523r = (C1523r) this.f4257c;
                    c1523r.f4262a = (long) (1.0E9d / ((double) refreshRate));
                    c1523r.f4263b.setRefreshRateFPS(refreshRate);
                }
                break;
            default:
                if (this.f4256b.getDisplay(i3) != null) {
                    Iterator it = ((ArrayList) this.f4257c).iterator();
                    while (it.hasNext()) {
                        ((DisplayManager.DisplayListener) it.next()).onDisplayChanged(i3);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i3) {
        switch (this.f4255a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f4257c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i3);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m3236a(int i3) {
    }

    /* JADX INFO: renamed from: b */
    private final void m3237b(int i3) {
    }
}
