package H2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements G2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f472d;

    public c(String str, int i3, int i4, j jVar) {
        this.f469a = str;
        this.f470b = i3;
        this.f471c = i4;
        this.f472d = jVar;
    }

    @Override // G2.b
    public final Iterator iterator() {
        return new b(this);
    }
}
