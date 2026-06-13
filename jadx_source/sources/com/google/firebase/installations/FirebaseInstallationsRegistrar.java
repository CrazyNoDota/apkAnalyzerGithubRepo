package com.google.firebase.installations;

import B.C0002c;
import C1.d;
import C1.e;
import a.AbstractC0119a;
import a2.C0125d;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import m1.g;
import m2.C0560F;
import o1.InterfaceC0625a;
import p1.C0630a;
import p1.b;
import p1.h;
import p1.p;
import q1.j;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static e lambda$getComponents$0(b bVar) {
        return new d((g) bVar.a(g.class), bVar.c(y1.e.class), (ExecutorService) bVar.e(new p(InterfaceC0625a.class, ExecutorService.class)), new j((Executor) bVar.e(new p(o1.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        C0125d c0125dA = C0630a.a(e.class);
        c0125dA.f2060c = LIBRARY_NAME;
        c0125dA.a(h.a(g.class));
        c0125dA.a(new h(y1.e.class, 0, 1));
        c0125dA.a(new h(new p(InterfaceC0625a.class, ExecutorService.class), 1, 0));
        c0125dA.a(new h(new p(o1.b.class, Executor.class), 1, 0));
        c0125dA.f2062f = new C0002c(2);
        C0630a c0630aB = c0125dA.b();
        y1.d dVar = new y1.d(0);
        C0125d c0125dA2 = C0630a.a(y1.d.class);
        c0125dA2.f2059b = 1;
        c0125dA2.f2062f = new C0560F(22, dVar);
        return Arrays.asList(c0630aB, c0125dA2.b(), AbstractC0119a.l(LIBRARY_NAME, "17.2.0"));
    }
}
