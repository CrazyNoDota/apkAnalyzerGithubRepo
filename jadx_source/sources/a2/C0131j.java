package a2;

import b2.s;
import java.util.HashMap;

/* JADX INFO: renamed from: a2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f2095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0.d f2096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public M1.c f2097d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2098f;

    public C0131j(T1.b bVar, boolean z3) {
        C0.d dVar = new C0.d(bVar, "flutter/restoration", s.f2781a, 19);
        this.e = false;
        this.f2098f = false;
        K1.c cVar = new K1.c(24, this);
        this.f2096c = dVar;
        this.f2094a = z3;
        dVar.P(cVar);
    }

    public static HashMap a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}
