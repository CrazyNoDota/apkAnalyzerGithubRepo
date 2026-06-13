package com.google.firebase.datatransport;

import a.AbstractC0119a;
import a2.C0125d;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import m2.C0568N;
import o0.f;
import p0.C0629a;
import p1.C0630a;
import p1.b;
import p1.h;
import r0.o;

/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f lambda$getComponents$0(b bVar) {
        o.b((Context) bVar.a(Context.class));
        return o.a().c(C0629a.f5111f);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        C0125d c0125dA = C0630a.a(f.class);
        c0125dA.f2060c = LIBRARY_NAME;
        c0125dA.a(h.a(Context.class));
        c0125dA.f2062f = new C0568N(12);
        return Arrays.asList(c0125dA.b(), AbstractC0119a.l(LIBRARY_NAME, "18.1.7"));
    }
}
