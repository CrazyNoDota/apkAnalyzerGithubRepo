package R2;

import java.util.ArrayList;
import java.util.Map;
import q2.AbstractC0645d;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f1581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f1582d;
    public final Long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f1583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f1584g;

    public e(boolean z3, boolean z4, Long l3, Long l4, Long l5, Long l6) {
        q2.m mVar = q2.m.f5287f;
        this.f1579a = z3;
        this.f1580b = z4;
        this.f1581c = l3;
        this.f1582d = l4;
        this.e = l5;
        this.f1583f = l6;
        this.f1584g = mVar;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f1579a) {
            arrayList.add("isRegularFile");
        }
        if (this.f1580b) {
            arrayList.add("isDirectory");
        }
        Long l3 = this.f1581c;
        if (l3 != null) {
            arrayList.add("byteCount=" + l3);
        }
        Long l4 = this.f1582d;
        if (l4 != null) {
            arrayList.add("createdAt=" + l4);
        }
        Long l5 = this.e;
        if (l5 != null) {
            arrayList.add("lastModifiedAt=" + l5);
        }
        Long l6 = this.f1583f;
        if (l6 != null) {
            arrayList.add("lastAccessedAt=" + l6);
        }
        Map map = this.f1584g;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return AbstractC0645d.Q(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }
}
