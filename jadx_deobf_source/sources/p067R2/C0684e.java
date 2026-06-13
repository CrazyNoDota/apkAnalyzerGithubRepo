package p067R2;

import java.util.ArrayList;
import java.util.Map;
import p154q2.AbstractC1988d;
import p154q2.C1997m;

/* JADX INFO: renamed from: R2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0684e {

    /* JADX INFO: renamed from: a */
    public final boolean f1646a;

    /* JADX INFO: renamed from: b */
    public final boolean f1647b;

    /* JADX INFO: renamed from: c */
    public final Long f1648c;

    /* JADX INFO: renamed from: d */
    public final Long f1649d;

    /* JADX INFO: renamed from: e */
    public final Long f1650e;

    /* JADX INFO: renamed from: f */
    public final Long f1651f;

    /* JADX INFO: renamed from: g */
    public final Map f1652g;

    public C0684e(boolean z3, boolean z4, Long l3, Long l4, Long l5, Long l6) {
        C1997m c1997m = C1997m.f5534f;
        this.f1646a = z3;
        this.f1647b = z4;
        this.f1648c = l3;
        this.f1649d = l4;
        this.f1650e = l5;
        this.f1651f = l6;
        this.f1652g = c1997m;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f1646a) {
            arrayList.add("isRegularFile");
        }
        if (this.f1647b) {
            arrayList.add("isDirectory");
        }
        Long l3 = this.f1648c;
        if (l3 != null) {
            arrayList.add("byteCount=" + l3);
        }
        Long l4 = this.f1649d;
        if (l4 != null) {
            arrayList.add("createdAt=" + l4);
        }
        Long l5 = this.f1650e;
        if (l5 != null) {
            arrayList.add("lastModifiedAt=" + l5);
        }
        Long l6 = this.f1651f;
        if (l6 != null) {
            arrayList.add("lastAccessedAt=" + l6);
        }
        Map map = this.f1652g;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return AbstractC1988d.m3818Q(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }
}
