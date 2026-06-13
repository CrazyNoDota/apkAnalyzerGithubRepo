package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import p125j0.C1549f;

/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: b */
    public SidecarDeviceState f2824b;

    /* JADX INFO: renamed from: d */
    public final C1549f f2826d;

    /* JADX INFO: renamed from: e */
    public final SidecarInterface.SidecarCallback f2827e;

    /* JADX INFO: renamed from: a */
    public final Object f2823a = new Object();

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f2825c = new WeakHashMap();

    public DistinctElementSidecarCallback(C1549f c1549f, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f2826d = c1549f;
        this.f2827e = sidecarCallback;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f2823a) {
            try {
                C1549f c1549f = this.f2826d;
                SidecarDeviceState sidecarDeviceState2 = this.f2824b;
                c1549f.getClass();
                if (C1549f.m3306a(sidecarDeviceState2, sidecarDeviceState)) {
                    return;
                }
                this.f2824b = sidecarDeviceState;
                this.f2827e.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.f2823a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f2825c.get(iBinder);
                this.f2826d.getClass();
                if (C1549f.m3309d(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    return;
                }
                this.f2825c.put(iBinder, sidecarWindowLayoutInfo);
                this.f2827e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
