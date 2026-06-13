package com.google.firebase.iid;

import A1.a;
import C1.e;
import a.AbstractC0119a;
import a2.C0125d;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import m1.g;
import p1.C0630a;
import p1.b;
import p1.h;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class Registrar implements ComponentRegistrar {
    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(b bVar) {
        return new FirebaseInstanceId((g) bVar.a(g.class), bVar.c(K1.b.class), bVar.c(f.class), (e) bVar.a(e.class));
    }

    public static final /* synthetic */ a lambda$getComponents$1$Registrar(b bVar) {
        return new z1.f((FirebaseInstanceId) bVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        C0125d c0125dA = C0630a.a(FirebaseInstanceId.class);
        c0125dA.a(h.a(g.class));
        c0125dA.a(new h(K1.b.class, 0, 1));
        c0125dA.a(new h(f.class, 0, 1));
        c0125dA.a(h.a(e.class));
        c0125dA.f2062f = z1.e.f5604g;
        if (c0125dA.f2058a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        c0125dA.f2058a = 1;
        C0630a c0630aB = c0125dA.b();
        C0125d c0125dA2 = C0630a.a(a.class);
        c0125dA2.a(h.a(FirebaseInstanceId.class));
        c0125dA2.f2062f = z1.e.f5605h;
        return Arrays.asList(c0630aB, c0125dA2.b(), AbstractC0119a.l("fire-iid", "21.1.0"));
    }
}
