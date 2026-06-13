package p125j0;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p113g0.C1365c;
import p113g0.C1372j;
import p154q2.C1996l;

/* JADX INFO: renamed from: j0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1549f {

    /* JADX INFO: renamed from: a */
    public final int f4406a;

    public C1549f() {
        AbstractC0010h.m21p("verificationMode", 3);
        this.f4406a = 3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3306a(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (AbstractC0011i.m22a(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        return (sidecarDeviceState == null || sidecarDeviceState2 == null || AbstractC1544a.m3299b(sidecarDeviceState) != AbstractC1544a.m3299b(sidecarDeviceState2)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3307b(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (AbstractC0011i.m22a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return AbstractC0011i.m22a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3308c(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!m3307b((SidecarDisplayFeature) list.get(i3), (SidecarDisplayFeature) list2.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3309d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (AbstractC0011i.m22a(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        return m3308c(AbstractC1544a.m3300c(sidecarWindowLayoutInfo), AbstractC1544a.m3300c(sidecarWindowLayoutInfo2));
    }

    /* JADX INFO: renamed from: e */
    public final C1372j m3310e(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        AbstractC0011i.m26e(sidecarDeviceState, "state");
        if (sidecarWindowLayoutInfo == null) {
            return new C1372j(C1996l.f5533f);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC1544a.m3301d(sidecarDeviceState2, AbstractC1544a.m3299b(sidecarDeviceState));
        return new C1372j(m3311f(AbstractC1544a.m3300c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m3311f(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1365c c1365cM3312g = m3312g((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (c1365cM3312g != null) {
                arrayList.add(c1365cM3312g);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        if (r6 == 4) goto L23;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p113g0.C1365c m3312g(androidx.window.sidecar.SidecarDisplayFeature r5, androidx.window.sidecar.SidecarDeviceState r6) {
        /*
            r4 = this;
            java.lang.String r0 = "feature"
            p003A2.AbstractC0011i.m26e(r5, r0)
            int r0 = r4.f4406a
            d0.h r0 = p104d0.C1311a.m2972a(r0, r5)
            j0.b r1 = p125j0.C1545b.f4402g
            java.lang.String r2 = "Type must be either TYPE_FOLD or TYPE_HINGE"
            d0.g r0 = r0.mo2978d(r2, r1)
            j0.c r1 = p125j0.C1546c.f4403g
            java.lang.String r2 = "Feature bounds must not be 0"
            d0.g r0 = r0.mo2978d(r2, r1)
            j0.d r1 = p125j0.C1547d.f4404g
            java.lang.String r2 = "TYPE_FOLD must have 0 area"
            d0.g r0 = r0.mo2978d(r2, r1)
            j0.e r1 = p125j0.C1548e.f4405g
            java.lang.String r2 = "Feature be pinned to either left or top"
            d0.g r0 = r0.mo2978d(r2, r1)
            java.lang.Object r0 = r0.mo2977a()
            androidx.window.sidecar.SidecarDisplayFeature r0 = (androidx.window.sidecar.SidecarDisplayFeature) r0
            r1 = 0
            if (r0 != 0) goto L35
            return r1
        L35:
            int r0 = r0.getType()
            r2 = 2
            r3 = 1
            if (r0 == r3) goto L43
            if (r0 == r2) goto L40
            return r1
        L40:
            g0.b r0 = p113g0.C1364b.f3596m
            goto L45
        L43:
            g0.b r0 = p113g0.C1364b.f3595l
        L45:
            int r6 = p125j0.AbstractC1544a.m3299b(r6)
            if (r6 == 0) goto L6e
            if (r6 == r3) goto L6e
            if (r6 == r2) goto L58
            g0.b r2 = p113g0.C1364b.f3593j
            r3 = 3
            if (r6 == r3) goto L5a
            r3 = 4
            if (r6 == r3) goto L6e
            goto L5a
        L58:
            g0.b r2 = p113g0.C1364b.f3594k
        L5a:
            g0.c r6 = new g0.c
            d0.b r1 = new d0.b
            android.graphics.Rect r5 = r5.getRect()
            java.lang.String r3 = "feature.rect"
            p003A2.AbstractC0011i.m25d(r5, r3)
            r1.<init>(r5)
            r6.<init>(r1, r0, r2)
            return r6
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p125j0.C1549f.m3312g(androidx.window.sidecar.SidecarDisplayFeature, androidx.window.sidecar.SidecarDeviceState):g0.c");
    }
}
