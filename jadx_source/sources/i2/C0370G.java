package i2;

import I1.C0032g;
import I1.C0042q;
import R1.AbstractActivityC0099d;
import a.AbstractC0119a;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import g2.C0340g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import m0.C0541b;
import m0.C0542c;
import m0.C0543d;
import m0.C0547h;
import m0.C0548i;
import m0.H;

/* JADX INFO: renamed from: i2.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0370G implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0543d f3627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y1.d f3628g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f3630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0.o f3631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f3632k = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AbstractActivityC0099d f3629h = null;

    public C0370G(Context context, b0.o oVar, y1.d dVar) {
        this.f3628g = dVar;
        this.f3630i = context;
        this.f3631j = oVar;
    }

    public static C0372b a() {
        return new C0372b("UNAVAILABLE", "BillingClient is unset. Try reconnecting.", null);
    }

    public static void d(b2.g gVar, final C0370G c0370g) {
        C0374d c0374d = C0374d.f3638d;
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isReady", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i3 = 0;
            c3.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c4;
                    switch (i3) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c4 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c4 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c4 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c4 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c4;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.startConnection", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i4 = 9;
            c4.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i4) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.endConnection", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i5 = 10;
            c5.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i5) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.getBillingConfigAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i6 = 11;
            c6.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i6) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c6.p(null);
        }
        I1.C c7 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.launchBillingFlow", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i7 = 12;
            c7.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i7) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c7.p(null);
        }
        I1.C c8 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.acknowledgePurchase", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i8 = 13;
            c8.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i8) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c8.p(null);
        }
        I1.C c9 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.consumeAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i9 = 1;
            c9.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i9) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c9.p(null);
        }
        I1.C c10 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchasesAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i10 = 2;
            c10.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i10) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c10.p(null);
        }
        I1.C c11 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchaseHistoryAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i11 = 3;
            c11.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i11) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c11.p(null);
        }
        I1.C c12 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryProductDetailsAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i12 = 4;
            c12.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i12) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c12.p(null);
        }
        I1.C c13 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isFeatureSupported", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i13 = 5;
            c13.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i13) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c13.p(null);
        }
        I1.C c14 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isAlternativeBillingOnlyAvailableAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i14 = 6;
            c14.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i14) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c14.p(null);
        }
        I1.C c15 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.showAlternativeBillingOnlyInformationDialog", (b2.l) c0374d, (G0.f) null);
        if (c0370g != null) {
            final int i15 = 7;
            c15.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i15) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c15.p(null);
        }
        I1.C c16 = new I1.C(gVar, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.createAlternativeBillingOnlyReportingDetailsAsync", (b2.l) c0374d, (G0.f) null);
        if (c0370g == null) {
            c16.p(null);
        } else {
            final int i16 = 8;
            c16.p(new b2.c(c0370g) { // from class: i2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0370G f3637g;

                {
                    this.f3637g = c0370g;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    C0543d c0543d;
                    C0543d c42;
                    switch (i16) {
                        case 0:
                            C0370G c0370g2 = this.f3637g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0543d = c0370g2.f3627f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0119a.z0(th);
                            }
                            if (c0543d == null) {
                                throw C0370G.a();
                            }
                            arrayList.add(0, Boolean.valueOf(c0543d.g()));
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g = new C0340g(arrayList2, gVar2, 10);
                            C0543d c0543d2 = this.f3637g.f3627f;
                            if (c0543d2 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0042q c0042q = new C0042q(12, c0340g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                N2.w wVar = new N2.w();
                                wVar.f1276b = str;
                                c0543d2.b(c0042q, wVar);
                                return;
                            } catch (RuntimeException e) {
                                c0340g.f3486c.f(AbstractC0119a.z0(new C0372b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC0390t enumC0390t = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g2 = new C0340g(arrayList3, gVar2, 11);
                            C0370G c0370g3 = this.f3637g;
                            if (c0370g3.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                C0541b c0541b = new C0541b();
                                c0541b.f4747a = M0.a.J(enumC0390t);
                                c0370g3.f3627f.j(new C0042q(9, c0340g2), new N2.w(c0541b));
                                return;
                            } catch (RuntimeException e3) {
                                c0340g2.f3486c.f(AbstractC0119a.z0(new C0372b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC0390t enumC0390t2 = (EnumC0390t) ((ArrayList) obj).get(0);
                            C0340g c0340g3 = new C0340g(arrayList4, gVar2, 12);
                            C0543d c0543d3 = this.f3637g.f3627f;
                            if (c0543d3 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                String strJ = M0.a.J(enumC0390t2);
                                C0042q c0042q2 = new C0042q(11, c0340g3);
                                if (!c0543d3.g()) {
                                    C0547h c0547h = H.f4723k;
                                    c0543d3.H(2, 11, c0547h);
                                    c0042q2.g(c0547h, null);
                                } else if (C0543d.m(new m0.p(c0543d3, strJ, c0042q2, 3), 30000L, new C0.j(c0543d3, 16, c0042q2), c0543d3.D(), c0543d3.q()) == null) {
                                    C0547h c0547hN = c0543d3.n();
                                    c0543d3.H(25, 11, c0547hN);
                                    c0042q2.g(c0547hN, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c0340g3.f3486c.f(AbstractC0119a.z0(new C0372b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C0340g c0340g4 = new C0340g(arrayList5, gVar2, 13);
                            C0370G c0370g4 = this.f3637g;
                            if (c0370g4.f3627f == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                b0.n nVar = new b0.n();
                                nVar.l(M0.a.I(list));
                                if (((com.google.android.gms.internal.play_billing.D) nVar.f2760f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c0370g4.f3627f.i(new b0.o(nVar), new C0032g(c0370g4, 10, c0340g4));
                                return;
                            } catch (RuntimeException e5) {
                                c0340g4.f3486c.f(AbstractC0119a.z0(new C0372b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C0370G c0370g5 = this.f3637g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0370g5.b((EnumC0378h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0119a.z0(th2);
                            }
                            gVar2.f(arrayList6);
                            return;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0340g c0340g5 = new C0340g(new ArrayList(), gVar2, 14);
                            C0543d c0543d4 = this.f3637g.f3627f;
                            if (c0543d4 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d4.f(new C0042q(14, c0340g5));
                                return;
                            } catch (RuntimeException e6) {
                                c0340g5.f3486c.f(AbstractC0119a.z0(new C0372b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0340g c0340g6 = new C0340g(new ArrayList(), gVar2, 15);
                            C0370G c0370g6 = this.f3637g;
                            C0543d c0543d5 = c0370g6.f3627f;
                            if (c0543d5 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            AbstractActivityC0099d abstractActivityC0099d = c0370g6.f3629h;
                            if (abstractActivityC0099d == null) {
                                gVar2.f(AbstractC0119a.z0(new C0372b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c0543d5.k(abstractActivityC0099d, new C0042q(15, c0340g6));
                                return;
                            } catch (RuntimeException e7) {
                                c0340g6.f3486c.f(AbstractC0119a.z0(new C0372b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0340g c0340g7 = new C0340g(new ArrayList(), gVar2, 6);
                            C0543d c0543d6 = this.f3637g.f3627f;
                            if (c0543d6 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d6.c(new C0042q(10, c0340g7));
                                return;
                            } catch (RuntimeException e8) {
                                c0340g7.f3486c.f(AbstractC0119a.z0(new C0372b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C0370G c0370g7 = this.f3637g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC0377g enumC0377g = (EnumC0377g) arrayList8.get(1);
                            C0386p c0386p = (C0386p) arrayList8.get(2);
                            C0340g c0340g8 = new C0340g(arrayList7, gVar2, 7);
                            if (c0370g7.f3627f == null) {
                                y1.d dVar = c0370g7.f3628g;
                                Context context = c0370g7.f3630i;
                                b0.o oVar = c0370g7.f3631j;
                                dVar.getClass();
                                C0542c c0542c = new C0542c(context);
                                if (c0386p != null && c0386p.f3678a.booleanValue()) {
                                    z3 = true;
                                }
                                c0542c.f4748a = new C0548i(z3);
                                int iOrdinal = enumC0377g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c0542c.e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC0377g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c0542c.f4751d = new C0032g(dVar, 6, oVar);
                                    }
                                }
                                c0542c.f4750c = new b0.n(oVar);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c0542c.f4750c == null) {
                                    if (c0542c.f4751d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c0542c.e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c42 = c0542c.a() ? new m0.C(context) : new C0543d(context);
                                } else {
                                    if (c0542c.f4748a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c0542c.f4748a.getClass();
                                    if (c0542c.f4750c == null) {
                                        C0548i c0548i = c0542c.f4748a;
                                        c42 = c0542c.a() ? new m0.C(c0548i, context) : new C0543d(c0548i, context);
                                    } else if (c0542c.f4751d == null) {
                                        C0548i c0548i2 = c0542c.f4748a;
                                        b0.n nVar2 = c0542c.f4750c;
                                        c42 = c0542c.a() ? new m0.C(c0548i2, context, nVar2) : new C0543d(c0548i2, context, nVar2);
                                    } else {
                                        C0548i c0548i3 = c0542c.f4748a;
                                        b0.n nVar3 = c0542c.f4750c;
                                        C0032g c0032g = c0542c.f4751d;
                                        c42 = c0542c.a() ? new m0.C(c0548i3, context, nVar3, c0032g) : new C0543d(c0548i3, context, nVar3, c0032g);
                                    }
                                }
                                c0370g7.f3627f = c42;
                            }
                            try {
                                c0370g7.f3627f.l(new C0369F(c0370g7, c0340g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c0340g8.f3486c.f(AbstractC0119a.z0(new C0372b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C0370G c0370g8 = this.f3637g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0543d c0543d7 = c0370g8.f3627f;
                                if (c0543d7 != null) {
                                    c0543d7.d();
                                    c0370g8.f3627f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0119a.z0(th3);
                            }
                            gVar2.f(arrayList9);
                            return;
                        case 11:
                            C0340g c0340g9 = new C0340g(new ArrayList(), gVar2, 8);
                            C0543d c0543d8 = this.f3637g.f3627f;
                            if (c0543d8 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                c0543d8.e(new C0042q(16, c0340g9));
                                return;
                            } catch (RuntimeException e10) {
                                c0340g9.f3486c.f(AbstractC0119a.z0(new C0372b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C0370G c0370g9 = this.f3637g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c0370g9.c((C0380j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0119a.z0(th4);
                            }
                            gVar2.f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C0340g c0340g10 = new C0340g(arrayList11, gVar2, 9);
                            C0543d c0543d9 = this.f3637g.f3627f;
                            if (c0543d9 == null) {
                                gVar2.f(AbstractC0119a.z0(C0370G.a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0541b c0541b2 = new C0541b();
                                c0541b2.f4747a = str2;
                                c0543d9.a(c0541b2, new C0042q(13, c0340g10));
                                return;
                            } catch (RuntimeException e11) {
                                c0340g10.f3486c.f(AbstractC0119a.z0(new C0372b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean b(i2.EnumC0378h r17) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.C0370G.b(i2.h):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final i2.C0382l c(i2.C0380j r10) {
        /*
            Method dump skipped, instruction units count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.C0370G.c(i2.j):i2.l");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Context context;
        if (this.f3629h != activity || (context = this.f3630i) == null) {
            return;
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(this);
        C0543d c0543d = this.f3627f;
        if (c0543d != null) {
            c0543d.d();
            this.f3627f = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
