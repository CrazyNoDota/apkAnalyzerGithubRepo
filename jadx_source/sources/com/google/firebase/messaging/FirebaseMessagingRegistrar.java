package com.google.firebase.messaging;

import A1.a;
import B.C0002c;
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
import x1.c;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(b bVar) {
        return new FirebaseMessaging((g) bVar.a(g.class), (a) bVar.a(a.class), bVar.c(K1.b.class), bVar.c(f.class), (e) bVar.a(e.class), (o0.f) bVar.a(o0.f.class), (c) bVar.a(c.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        C0125d c0125dA = C0630a.a(FirebaseMessaging.class);
        c0125dA.f2060c = LIBRARY_NAME;
        c0125dA.a(h.a(g.class));
        c0125dA.a(new h(a.class, 0, 0));
        c0125dA.a(new h(K1.b.class, 0, 1));
        c0125dA.a(new h(f.class, 0, 1));
        c0125dA.a(new h(o0.f.class, 0, 0));
        c0125dA.a(h.a(e.class));
        c0125dA.a(h.a(c.class));
        c0125dA.f2062f = new C0002c(5);
        if (c0125dA.f2058a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        c0125dA.f2058a = 1;
        return Arrays.asList(c0125dA.b(), AbstractC0119a.l(LIBRARY_NAME, "23.4.1"));
    }
}
