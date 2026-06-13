package com.google.firebase;

import B.C0002c;
import K1.a;
import K1.b;
import a.AbstractC0119a;
import a2.C0125d;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import m1.g;
import m2.C0560F;
import o1.InterfaceC0625a;
import p1.C0630a;
import p1.h;
import p1.p;
import p2.C0632b;
import y1.c;
import y1.d;
import y1.e;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        C0125d c0125dA = C0630a.a(b.class);
        c0125dA.a(new h(a.class, 2, 0));
        c0125dA.f2062f = new C0002c(7);
        arrayList.add(c0125dA.b());
        p pVar = new p(InterfaceC0625a.class, Executor.class);
        C0125d c0125d = new C0125d(c.class, new Class[]{e.class, f.class});
        c0125d.a(h.a(Context.class));
        c0125d.a(h.a(g.class));
        c0125d.a(new h(d.class, 2, 0));
        c0125d.a(new h(b.class, 1, 1));
        c0125d.a(new h(pVar, 1, 0));
        c0125d.f2062f = new C0560F(27, pVar);
        arrayList.add(c0125d.b());
        arrayList.add(AbstractC0119a.l("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC0119a.l("fire-core", "20.4.3"));
        arrayList.add(AbstractC0119a.l("device-name", a(Build.PRODUCT)));
        arrayList.add(AbstractC0119a.l("device-model", a(Build.DEVICE)));
        arrayList.add(AbstractC0119a.l("device-brand", a(Build.BRAND)));
        arrayList.add(AbstractC0119a.b0("android-target-sdk", new C0002c(24)));
        arrayList.add(AbstractC0119a.b0("android-min-sdk", new C0002c(25)));
        arrayList.add(AbstractC0119a.b0("android-platform", new C0002c(26)));
        arrayList.add(AbstractC0119a.b0("android-installer", new C0002c(27)));
        try {
            C0632b.f5161g.getClass();
            str = "1.9.24";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(AbstractC0119a.l("kotlin", str));
        }
        return arrayList;
    }
}
