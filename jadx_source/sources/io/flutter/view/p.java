package io.flutter.view;

import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayManager f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4069c;

    public /* synthetic */ p(Object obj, DisplayManager displayManager, int i3) {
        this.f4067a = i3;
        this.f4069c = obj;
        this.f4068b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
        switch (this.f4067a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f4069c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i3);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        switch (this.f4067a) {
            case 0:
                if (i3 == 0) {
                    float refreshRate = this.f4068b.getDisplay(0).getRefreshRate();
                    r rVar = (r) this.f4069c;
                    rVar.f4073a = (long) (1.0E9d / ((double) refreshRate));
                    rVar.f4074b.setRefreshRateFPS(refreshRate);
                }
                break;
            default:
                if (this.f4068b.getDisplay(i3) != null) {
                    Iterator it = ((ArrayList) this.f4069c).iterator();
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
        switch (this.f4067a) {
            case 0:
                break;
            default:
                Iterator it = ((ArrayList) this.f4069c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i3);
                }
                break;
        }
    }

    private final void a(int i3) {
    }

    private final void b(int i3) {
    }
}
