package p159s0;

import android.content.Context;
import p001A0.InterfaceC0001a;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: s0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2058b extends AbstractC2059c {

    /* JADX INFO: renamed from: a */
    public final Context f5629a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0001a f5630b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0001a f5631c;

    /* JADX INFO: renamed from: d */
    public final String f5632d;

    public C2058b(Context context, InterfaceC0001a interfaceC0001a, InterfaceC0001a interfaceC0001a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f5629a = context;
        if (interfaceC0001a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f5630b = interfaceC0001a;
        if (interfaceC0001a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f5631c = interfaceC0001a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f5632d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2059c)) {
            return false;
        }
        AbstractC2059c abstractC2059c = (AbstractC2059c) obj;
        if (this.f5629a.equals(((C2058b) abstractC2059c).f5629a)) {
            C2058b c2058b = (C2058b) abstractC2059c;
            if (this.f5630b.equals(c2058b.f5630b) && this.f5631c.equals(c2058b.f5631c) && this.f5632d.equals(c2058b.f5632d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f5629a.hashCode() ^ 1000003) * 1000003) ^ this.f5630b.hashCode()) * 1000003) ^ this.f5631c.hashCode()) * 1000003) ^ this.f5632d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f5629a);
        sb.append(", wallClock=");
        sb.append(this.f5630b);
        sb.append(", monotonicClock=");
        sb.append(this.f5631c);
        sb.append(", backendName=");
        return AbstractC1664d0.m3553c(sb, this.f5632d, "}");
    }
}
