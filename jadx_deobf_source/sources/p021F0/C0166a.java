package p021F0;

import java.util.Arrays;
import p024G0.AbstractC0223o;
import p024G0.C0217i;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0166a {

    /* JADX INFO: renamed from: a */
    public final int f274a;

    /* JADX INFO: renamed from: b */
    public final C2186g f275b;

    /* JADX INFO: renamed from: c */
    public final String f276c;

    public C0166a(C2186g c2186g, String str) {
        C0217i c0217i = C0217i.f416a;
        this.f275b = c2186g;
        this.f276c = str;
        this.f274a = Arrays.hashCode(new Object[]{c2186g, c0217i, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0166a)) {
            return false;
        }
        C0166a c0166a = (C0166a) obj;
        if (AbstractC0223o.m638h(this.f275b, c0166a.f275b)) {
            C0217i c0217i = C0217i.f416a;
            if (AbstractC0223o.m638h(c0217i, c0217i) && AbstractC0223o.m638h(this.f276c, c0166a.f276c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f274a;
    }
}
