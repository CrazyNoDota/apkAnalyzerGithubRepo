package p115g2;

import android.content.Context;
import java.util.HashMap;
import p033I1.C0271C;
import p033I1.C0304q;
import p081W0.C0805i;
import p085X1.InterfaceC0833a;
import p098b2.InterfaceC1030g;
import p137m1.C1826h;

/* JADX INFO: renamed from: g2.c */
/* JADX INFO: loaded from: classes.dex */
public class C1379c implements InterfaceC0833a, InterfaceC1385i, InterfaceC1384h {

    /* JADX INFO: renamed from: h */
    public static final HashMap f3628h = new HashMap();

    /* JADX INFO: renamed from: f */
    public Context f3629f;

    /* JADX INFO: renamed from: g */
    public boolean f3630g = false;

    /* JADX INFO: renamed from: c */
    public static C1387k m3047c(C1826h c1826h) {
        String str = c1826h.f5102a;
        String str2 = c1826h.f5106e;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = c1826h.f5108g;
        if (str3 == null) {
            str3 = null;
        }
        C1387k c1387k = new C1387k();
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        c1387k.f3642a = str;
        String str4 = c1826h.f5103b;
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        c1387k.f3643b = str4;
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        c1387k.f3644c = str2;
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        c1387k.f3645d = str3;
        c1387k.f3646e = null;
        c1387k.f3647f = c1826h.f5104c;
        c1387k.f3648g = c1826h.f5107f;
        c1387k.f3649h = null;
        c1387k.f3650i = c1826h.f5105d;
        c1387k.f3651j = null;
        c1387k.f3652k = null;
        c1387k.f3653l = null;
        c1387k.f3654m = null;
        c1387k.f3655n = null;
        return c1387k;
    }

    /* JADX INFO: renamed from: e */
    public static void m3048e(C0805i c0805i, C1383g c1383g) {
        c0805i.f1990a.m1500g(new C0304q(8, c1383g));
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        this.f3629f = null;
        InterfaceC1385i.m3051b((InterfaceC1030g) c0271c.f547g, null);
        InterfaceC1384h.m3050a((InterfaceC1030g) c0271c.f547g, null);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        InterfaceC1385i.m3051b((InterfaceC1030g) c0271c.f547g, this);
        InterfaceC1384h.m3050a((InterfaceC1030g) c0271c.f547g, this);
        this.f3629f = (Context) c0271c.f546f;
    }
}
