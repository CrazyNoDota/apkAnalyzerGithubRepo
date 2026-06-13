package j0;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import g0.C0322c;
import g0.C0329j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4209a;

    public f() {
        A2.h.p("verificationMode", 3);
        this.f4209a = 3;
    }

    public static boolean a(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (A2.i.a(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        return (sidecarDeviceState == null || sidecarDeviceState2 == null || AbstractC0421a.b(sidecarDeviceState) != AbstractC0421a.b(sidecarDeviceState2)) ? false : true;
    }

    public static boolean b(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (A2.i.a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return A2.i.a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean c(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!b((SidecarDisplayFeature) list.get(i3), (SidecarDisplayFeature) list2.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (A2.i.a(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        return c(AbstractC0421a.c(sidecarWindowLayoutInfo), AbstractC0421a.c(sidecarWindowLayoutInfo2));
    }

    public final C0329j e(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        A2.i.e(sidecarDeviceState, "state");
        if (sidecarWindowLayoutInfo == null) {
            return new C0329j(l.f5286f);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        AbstractC0421a.d(sidecarDeviceState2, AbstractC0421a.b(sidecarDeviceState));
        return new C0329j(f(AbstractC0421a.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final ArrayList f(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0322c c0322cG = g((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (c0322cG != null) {
                arrayList.add(c0322cG);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        if (r6 == 4) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g0.C0322c g(androidx.window.sidecar.SidecarDisplayFeature r5, androidx.window.sidecar.SidecarDeviceState r6) {
        /*
            r4 = this;
            java.lang.String r0 = "feature"
            A2.i.e(r5, r0)
            int r0 = r4.f4209a
            d0.h r0 = d0.C0298a.a(r0, r5)
            j0.b r1 = j0.b.f4205g
            java.lang.String r2 = "Type must be either TYPE_FOLD or TYPE_HINGE"
            d0.g r0 = r0.d(r2, r1)
            j0.c r1 = j0.c.f4206g
            java.lang.String r2 = "Feature bounds must not be 0"
            d0.g r0 = r0.d(r2, r1)
            j0.d r1 = j0.d.f4207g
            java.lang.String r2 = "TYPE_FOLD must have 0 area"
            d0.g r0 = r0.d(r2, r1)
            j0.e r1 = j0.e.f4208g
            java.lang.String r2 = "Feature be pinned to either left or top"
            d0.g r0 = r0.d(r2, r1)
            java.lang.Object r0 = r0.a()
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
            g0.b r0 = g0.C0321b.f3442m
            goto L45
        L43:
            g0.b r0 = g0.C0321b.f3441l
        L45:
            int r6 = j0.AbstractC0421a.b(r6)
            if (r6 == 0) goto L6e
            if (r6 == r3) goto L6e
            if (r6 == r2) goto L58
            g0.b r2 = g0.C0321b.f3439j
            r3 = 3
            if (r6 == r3) goto L5a
            r3 = 4
            if (r6 == r3) goto L6e
            goto L5a
        L58:
            g0.b r2 = g0.C0321b.f3440k
        L5a:
            g0.c r6 = new g0.c
            d0.b r1 = new d0.b
            android.graphics.Rect r5 = r5.getRect()
            java.lang.String r3 = "feature.rect"
            A2.i.d(r5, r3)
            r1.<init>(r5)
            r6.<init>(r1, r0, r2)
            return r6
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.f.g(androidx.window.sidecar.SidecarDisplayFeature, androidx.window.sidecar.SidecarDeviceState):g0.c");
    }
}
