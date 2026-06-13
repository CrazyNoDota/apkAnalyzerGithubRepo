package p094a2;

import java.util.HashMap;
import p009C0.C0098d;
import p040K1.C0448c;
import p047M1.C0515c;
import p073T1.C0765b;
import p098b2.C1042s;

/* JADX INFO: renamed from: a2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0884j {

    /* JADX INFO: renamed from: a */
    public final boolean f2196a;

    /* JADX INFO: renamed from: b */
    public byte[] f2197b;

    /* JADX INFO: renamed from: c */
    public final C0098d f2198c;

    /* JADX INFO: renamed from: d */
    public C0515c f2199d;

    /* JADX INFO: renamed from: e */
    public boolean f2200e;

    /* JADX INFO: renamed from: f */
    public boolean f2201f;

    public C0884j(C0765b c0765b, boolean z3) {
        C0098d c0098d = new C0098d(c0765b, "flutter/restoration", C1042s.f2916a, 19);
        this.f2200e = false;
        this.f2201f = false;
        C0448c c0448c = new C0448c(24, this);
        this.f2198c = c0098d;
        this.f2196a = z3;
        c0098d.m423P(c0448c);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m1716a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}
