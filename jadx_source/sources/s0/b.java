package s0;

import android.content.Context;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.a f5378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.a f5379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5380d;

    public b(Context context, A0.a aVar, A0.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f5377a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f5378b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f5379c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f5380d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f5377a.equals(((b) cVar).f5377a)) {
            b bVar = (b) cVar;
            if (this.f5378b.equals(bVar.f5378b) && this.f5379c.equals(bVar.f5379c) && this.f5380d.equals(bVar.f5380d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f5377a.hashCode() ^ 1000003) * 1000003) ^ this.f5378b.hashCode()) * 1000003) ^ this.f5379c.hashCode()) * 1000003) ^ this.f5380d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f5377a);
        sb.append(", wallClock=");
        sb.append(this.f5378b);
        sb.append(", monotonicClock=");
        sb.append(this.f5379c);
        sb.append(", backendName=");
        return d0.c(sb, this.f5380d, "}");
    }
}
