package r0;

import I1.D;
import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import k2.C0507h;
import o0.C0622c;
import p0.C0629a;
import w0.InterfaceC0712b;
import x0.C0725j;
import x0.C0726k;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static volatile j e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0.a f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.a f5363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0712b f5364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0725j f5365d;

    public o(A0.a aVar, A0.a aVar2, InterfaceC0712b interfaceC0712b, C0725j c0725j, C0726k c0726k) {
        this.f5362a = aVar;
        this.f5363b = aVar2;
        this.f5364c = interfaceC0712b;
        this.f5365d = c0725j;
        c0726k.getClass();
        c0726k.f5534a.execute(new D(11, c0726k));
    }

    public static o a() {
        j jVar = e;
        if (jVar != null) {
            return (o) jVar.f5354k.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (o.class) {
                try {
                    if (e == null) {
                        b0.o oVar = new b0.o();
                        context.getClass();
                        oVar.f2762g = context;
                        e = oVar.b();
                    }
                } finally {
                }
            }
        }
    }

    public final n c(C0629a c0629a) {
        byte[] bytes;
        Set setUnmodifiableSet = c0629a != null ? Collections.unmodifiableSet(C0629a.f5110d) : Collections.singleton(new C0622c("proto"));
        C0507h c0507hA = i.a();
        c0629a.getClass();
        c0507hA.f4599g = "cct";
        String str = c0629a.f5112a;
        String str2 = c0629a.f5113b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        c0507hA.f4600h = bytes;
        return new n(setUnmodifiableSet, c0507hA.r(), this);
    }
}
