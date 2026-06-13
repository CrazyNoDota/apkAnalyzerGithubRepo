package o0;

import k.d0;

/* JADX INFO: renamed from: o0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0622c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5080a;

    public C0622c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f5080a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0622c)) {
            return false;
        }
        return this.f5080a.equals(((C0622c) obj).f5080a);
    }

    public final int hashCode() {
        return this.f5080a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return d0.c(new StringBuilder("Encoding{name=\""), this.f5080a, "\"}");
    }
}
