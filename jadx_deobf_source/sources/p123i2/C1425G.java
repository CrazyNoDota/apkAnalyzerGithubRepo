package p123i2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p009C0.RunnableC0104j;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0294g;
import p033I1.C0304q;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p052N2.C0575w;
import p066R1.AbstractActivityC0657d;
import p091a.AbstractC0872a;
import p096b0.C1021n;
import p096b0.C1022o;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p115g2.C1383g;
import p136m0.AbstractC1790H;
import p136m0.C1785C;
import p136m0.C1794b;
import p136m0.C1795c;
import p136m0.C1796d;
import p136m0.C1800h;
import p136m0.C1801i;
import p136m0.CallableC1808p;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: i2.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1425G implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: f */
    public C1796d f3789f;

    /* JADX INFO: renamed from: g */
    public final C2169d f3790g;

    /* JADX INFO: renamed from: i */
    public final Context f3792i;

    /* JADX INFO: renamed from: j */
    public final C1022o f3793j;

    /* JADX INFO: renamed from: k */
    public final HashMap f3794k = new HashMap();

    /* JADX INFO: renamed from: h */
    public AbstractActivityC0657d f3791h = null;

    public C1425G(Context context, C1022o c1022o, C2169d c2169d) {
        this.f3790g = c2169d;
        this.f3792i = context;
        this.f3793j = c1022o;
    }

    /* JADX INFO: renamed from: a */
    public static C1427b m3074a() {
        return new C1427b("UNAVAILABLE", "BillingClient is unset. Try reconnecting.", null);
    }

    /* JADX INFO: renamed from: d */
    public static void m3075d(InterfaceC1030g interfaceC1030g, final C1425G c1425g) {
        C1429d c1429d = C1429d.f3800d;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isReady", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i3) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.startConnection", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i4 = 9;
            c0271c2.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i4) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.endConnection", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i5 = 10;
            c0271c3.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i5) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.getBillingConfigAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i6 = 11;
            c0271c4.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i6) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.launchBillingFlow", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i7 = 12;
            c0271c5.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i7) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.acknowledgePurchase", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i8 = 13;
            c0271c6.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i8) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.consumeAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i9 = 1;
            c0271c7.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i9) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c7.m700p(null);
        }
        C0271C c0271c8 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchasesAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i10 = 2;
            c0271c8.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i10) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c8.m700p(null);
        }
        C0271C c0271c9 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchaseHistoryAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i11 = 3;
            c0271c9.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i11) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c9.m700p(null);
        }
        C0271C c0271c10 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryProductDetailsAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i12 = 4;
            c0271c10.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i12) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c10.m700p(null);
        }
        C0271C c0271c11 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isFeatureSupported", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i13 = 5;
            c0271c11.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i13) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c11.m700p(null);
        }
        C0271C c0271c12 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isAlternativeBillingOnlyAvailableAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i14 = 6;
            c0271c12.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i14) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c12.m700p(null);
        }
        C0271C c0271c13 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.showAlternativeBillingOnlyInformationDialog", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g != null) {
            final int i15 = 7;
            c0271c13.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i15) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        } else {
            c0271c13.m700p(null);
        }
        C0271C c0271c14 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.createAlternativeBillingOnlyReportingDetailsAsync", (InterfaceC1035l) c1429d, (C0214f) null);
        if (c1425g == null) {
            c0271c14.m700p(null);
        } else {
            final int i16 = 8;
            c0271c14.m700p(new InterfaceC1026c(c1425g) { // from class: i2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1425G f3799g;

                {
                    this.f3799g = c1425g;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    C1796d c1796d;
                    C1796d c1785c;
                    switch (i16) {
                        case 0:
                            C1425G c1425g2 = this.f3799g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c1796d = c1425g2.f3789f;
                            } catch (Throwable th) {
                                arrayList = AbstractC0872a.m1687z0(th);
                            }
                            if (c1796d == null) {
                                throw C1425G.m3074a();
                            }
                            arrayList.add(0, Boolean.valueOf(c1796d.m3711g()));
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g = new C1383g(arrayList2, c2186g, 10);
                            C1796d c1796d2 = this.f3799g.f3789f;
                            if (c1796d2 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C0304q c0304q = new C0304q(12, c1383g);
                                if (str == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C0575w c0575w = new C0575w();
                                c0575w.f1328b = str;
                                c1796d2.mo3681b(c0304q, c0575w);
                                return;
                            } catch (RuntimeException e) {
                                c1383g.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e.getMessage(), Log.getStackTraceString(e))));
                                return;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            EnumC1445t enumC1445t = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g2 = new C1383g(arrayList3, c2186g, 11);
                            C1425G c1425g3 = this.f3799g;
                            if (c1425g3.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1794b c1794b = new C1794b();
                                c1794b.f4967a = AbstractC0511a.m1019J(enumC1445t);
                                c1425g3.f3789f.m3712j(new C0304q(9, c1383g2), new C0575w(c1794b));
                                return;
                            } catch (RuntimeException e3) {
                                c1383g2.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e3.getMessage(), Log.getStackTraceString(e3))));
                                return;
                            }
                        case 3:
                            ArrayList arrayList4 = new ArrayList();
                            EnumC1445t enumC1445t2 = (EnumC1445t) ((ArrayList) obj).get(0);
                            C1383g c1383g3 = new C1383g(arrayList4, c2186g, 12);
                            C1796d c1796d3 = this.f3799g.f3789f;
                            if (c1796d3 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                String strM1019J = AbstractC0511a.m1019J(enumC1445t2);
                                C0304q c0304q2 = new C0304q(11, c1383g3);
                                if (!c1796d3.m3711g()) {
                                    C1800h c1800h = AbstractC1790H.f4942k;
                                    c1796d3.m3704H(2, 11, c1800h);
                                    c0304q2.m756g(c1800h, null);
                                } else if (C1796d.m3695m(new CallableC1808p(c1796d3, strM1019J, c0304q2, 3), 30000L, new RunnableC0104j(c1796d3, 16, c0304q2), c1796d3.m3700D(), c1796d3.m3716q()) == null) {
                                    C1800h c1800hM3714n = c1796d3.m3714n();
                                    c1796d3.m3704H(25, 11, c1800hM3714n);
                                    c0304q2.m756g(c1800hM3714n, null);
                                }
                                return;
                            } catch (RuntimeException e4) {
                                c1383g3.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e4.getMessage(), Log.getStackTraceString(e4))));
                                return;
                            }
                        case 4:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            C1383g c1383g4 = new C1383g(arrayList5, c2186g, 13);
                            C1425G c1425g4 = this.f3799g;
                            if (c1425g4.f3789f == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                C1021n c1021n = new C1021n();
                                c1021n.m2208l(AbstractC0511a.m1018I(list));
                                if (((AbstractC1064D) c1021n.f2895f) == null) {
                                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                                }
                                c1425g4.f3789f.mo3684i(new C1022o(c1021n), new C0294g(c1425g4, 10, c1383g4));
                                return;
                            } catch (RuntimeException e5) {
                                c1383g4.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e5.getMessage(), Log.getStackTraceString(e5))));
                                return;
                            }
                        case 5:
                            C1425G c1425g5 = this.f3799g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1425g5.m3076b((EnumC1433h) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th2) {
                                arrayList6 = AbstractC0872a.m1687z0(th2);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1383g c1383g5 = new C1383g(new ArrayList(), c2186g, 14);
                            C1796d c1796d4 = this.f3799g.f3789f;
                            if (c1796d4 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d4.m3710f(new C0304q(14, c1383g5));
                                return;
                            } catch (RuntimeException e6) {
                                c1383g5.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e6.getMessage(), Log.getStackTraceString(e6))));
                                return;
                            }
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1383g c1383g6 = new C1383g(new ArrayList(), c2186g, 15);
                            C1425G c1425g6 = this.f3799g;
                            C1796d c1796d5 = c1425g6.f3789f;
                            if (c1796d5 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            AbstractActivityC0657d abstractActivityC0657d = c1425g6.f3791h;
                            if (abstractActivityC0657d == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(new C1427b("ACTIVITY_UNAVAILABLE", "Not attempting to show dialog", null)));
                                return;
                            }
                            try {
                                c1796d5.m3713k(abstractActivityC0657d, new C0304q(15, c1383g6));
                                return;
                            } catch (RuntimeException e7) {
                                c1383g6.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e7.getMessage(), Log.getStackTraceString(e7))));
                                return;
                            }
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1383g c1383g7 = new C1383g(new ArrayList(), c2186g, 6);
                            C1796d c1796d6 = this.f3799g.f3789f;
                            if (c1796d6 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d6.m3708c(new C0304q(10, c1383g7));
                                return;
                            } catch (RuntimeException e8) {
                                c1383g7.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e8.getMessage(), Log.getStackTraceString(e8))));
                                return;
                            }
                        case 9:
                            C1425G c1425g7 = this.f3799g;
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            boolean z3 = false;
                            Long l3 = (Long) arrayList8.get(0);
                            EnumC1432g enumC1432g = (EnumC1432g) arrayList8.get(1);
                            C1441p c1441p = (C1441p) arrayList8.get(2);
                            C1383g c1383g8 = new C1383g(arrayList7, c2186g, 7);
                            if (c1425g7.f3789f == null) {
                                C2169d c2169d = c1425g7.f3790g;
                                Context context = c1425g7.f3792i;
                                C1022o c1022o = c1425g7.f3793j;
                                c2169d.getClass();
                                C1795c c1795c = new C1795c(context);
                                if (c1441p != null && c1441p.f3841a.booleanValue()) {
                                    z3 = true;
                                }
                                c1795c.f4968a = new C1801i(z3);
                                int iOrdinal = enumC1432g.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        c1795c.f4972e = true;
                                    } else if (iOrdinal != 2) {
                                        Log.e("BillingClientFactoryImpl", "Unknown BillingChoiceMode " + enumC1432g + ", Defaulting to PLAY_BILLING_ONLY");
                                    } else {
                                        c1795c.f4971d = new C0294g(c2169d, 6, c1022o);
                                    }
                                }
                                c1795c.f4970c = new C1021n(c1022o);
                                if (context == null) {
                                    throw new IllegalArgumentException("Please provide a valid Context.");
                                }
                                if (c1795c.f4970c == null) {
                                    if (c1795c.f4971d != null) {
                                        throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                                    }
                                    if (!c1795c.f4972e) {
                                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                                    }
                                    c1785c = c1795c.m3694a() ? new C1785C(context) : new C1796d(context);
                                } else {
                                    if (c1795c.f4968a == null) {
                                        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                                    }
                                    c1795c.f4968a.getClass();
                                    if (c1795c.f4970c == null) {
                                        C1801i c1801i = c1795c.f4968a;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i, context) : new C1796d(c1801i, context);
                                    } else if (c1795c.f4971d == null) {
                                        C1801i c1801i2 = c1795c.f4968a;
                                        C1021n c1021n2 = c1795c.f4970c;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i2, context, c1021n2) : new C1796d(c1801i2, context, c1021n2);
                                    } else {
                                        C1801i c1801i3 = c1795c.f4968a;
                                        C1021n c1021n3 = c1795c.f4970c;
                                        C0294g c0294g = c1795c.f4971d;
                                        c1785c = c1795c.m3694a() ? new C1785C(c1801i3, context, c1021n3, c0294g) : new C1796d(c1801i3, context, c1021n3, c0294g);
                                    }
                                }
                                c1425g7.f3789f = c1785c;
                            }
                            try {
                                c1425g7.f3789f.mo3685l(new C1424F(c1425g7, c1383g8, l3));
                                return;
                            } catch (RuntimeException e9) {
                                c1383g8.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e9.getMessage(), Log.getStackTraceString(e9))));
                                return;
                            }
                        case 10:
                            C1425G c1425g8 = this.f3799g;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C1796d c1796d7 = c1425g8.f3789f;
                                if (c1796d7 != null) {
                                    c1796d7.mo3682d();
                                    c1425g8.f3789f = null;
                                }
                                arrayList9.add(0, null);
                                break;
                            } catch (Throwable th3) {
                                arrayList9 = AbstractC0872a.m1687z0(th3);
                            }
                            c2186g.mo747f(arrayList9);
                            return;
                        case 11:
                            C1383g c1383g9 = new C1383g(new ArrayList(), c2186g, 8);
                            C1796d c1796d8 = this.f3799g.f3789f;
                            if (c1796d8 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                c1796d8.m3709e(new C0304q(16, c1383g9));
                                return;
                            } catch (RuntimeException e10) {
                                c1383g9.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e10.getMessage(), Log.getStackTraceString(e10))));
                                return;
                            }
                        case 12:
                            C1425G c1425g9 = this.f3799g;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                arrayList10.add(0, c1425g9.m3077c((C1435j) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th4) {
                                arrayList10 = AbstractC0872a.m1687z0(th4);
                            }
                            c2186g.mo747f(arrayList10);
                            return;
                        default:
                            ArrayList arrayList11 = new ArrayList();
                            String str2 = (String) ((ArrayList) obj).get(0);
                            C1383g c1383g10 = new C1383g(arrayList11, c2186g, 9);
                            C1796d c1796d9 = this.f3799g.f3789f;
                            if (c1796d9 == null) {
                                c2186g.mo747f(AbstractC0872a.m1687z0(C1425G.m3074a()));
                                return;
                            }
                            try {
                                if (str2 == null) {
                                    throw new IllegalArgumentException("Purchase token must be set");
                                }
                                C1794b c1794b2 = new C1794b();
                                c1794b2.f4967a = str2;
                                c1796d9.mo3680a(c1794b2, new C0304q(13, c1383g10));
                                return;
                            } catch (RuntimeException e11) {
                                c1383g10.f3640c.mo747f(AbstractC0872a.m1687z0(new C1427b("error", e11.getMessage(), Log.getStackTraceString(e11))));
                                return;
                            }
                    }
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean m3076b(p123i2.EnumC1433h r17) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p123i2.C1425G.m3076b(i2.h):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p123i2.C1437l m3077c(p123i2.C1435j r10) {
        /*
            Method dump skipped, instruction units count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p123i2.C1425G.m3077c(i2.j):i2.l");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Context context;
        if (this.f3791h != activity || (context = this.f3792i) == null) {
            return;
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(this);
        C1796d c1796d = this.f3789f;
        if (c1796d != null) {
            c1796d.mo3682d();
            this.f3789f = null;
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
