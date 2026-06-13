package p125j0;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import p003A2.AbstractC0011i;
import p154q2.C1996l;

/* JADX INFO: renamed from: j0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1544a {
    /* JADX INFO: renamed from: a */
    public static int m3298a(SidecarDeviceState sidecarDeviceState) {
        AbstractC0011i.m26e(sidecarDeviceState, "sidecarDeviceState");
        try {
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                return ((Integer) objInvoke).intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m3299b(SidecarDeviceState sidecarDeviceState) {
        AbstractC0011i.m26e(sidecarDeviceState, "sidecarDeviceState");
        int iM3298a = m3298a(sidecarDeviceState);
        if (iM3298a < 0 || iM3298a > 4) {
            return 0;
        }
        return iM3298a;
    }

    /* JADX INFO: renamed from: c */
    public static List m3300c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        C1996l c1996l = C1996l.f5533f;
        AbstractC0011i.m26e(sidecarWindowLayoutInfo, "info");
        try {
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return list == null ? c1996l : list;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                return (List) objInvoke;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            return c1996l;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3301d(SidecarDeviceState sidecarDeviceState, int i3) {
        try {
            try {
                sidecarDeviceState.posture = i3;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } catch (NoSuchFieldError unused2) {
            SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i3));
        }
    }
}
