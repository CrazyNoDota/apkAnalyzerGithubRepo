package p131k2;

import java.util.List;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p033I1.C0271C;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p150p2.C1947f;
import p183z1.C2186g;

/* JADX INFO: renamed from: k2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1742f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C1742f f4810a = new C1742f();

    /* JADX INFO: renamed from: b */
    public static final C1947f f4811b = new C1947f(C1741e.f4809g);

    /* JADX INFO: renamed from: a */
    public static InterfaceC1035l m3654a() {
        return (InterfaceC1035l) f4811b.m3808a();
    }

    /* JADX INFO: renamed from: b */
    public static void m3655b(InterfaceC1030g interfaceC1030g, final InterfaceC1743g interfaceC1743g, String str) {
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        String strConcat = str.length() > 0 ? ".".concat(str) : "";
        C0214f c0214fM2237l = interfaceC1030g.m2237l();
        C0271C c0271c = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i3) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i4 = 11;
            c0271c2.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i4) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i5 = 12;
            c0271c3.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i5) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i6 = 13;
            c0271c4.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i6) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i7 = 14;
            c0271c5.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i7) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i8 = 1;
            c0271c6.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i8) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i9 = 2;
            c0271c7.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i9) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c7.m700p(null);
        }
        C0271C c0271c8 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i10 = 3;
            c0271c8.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i10) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c8.m700p(null);
        }
        C0271C c0271c9 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i11 = 4;
            c0271c9.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i11) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c9.m700p(null);
        }
        C0271C c0271c10 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i12 = 5;
            c0271c10.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i12) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c10.m700p(null);
        }
        C0271C c0271c11 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i13 = 6;
            c0271c11.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i13) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c11.m700p(null);
        }
        C0271C c0271c12 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i14 = 7;
            c0271c12.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i14) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c12.m700p(null);
        }
        C0271C c0271c13 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i15 = 8;
            c0271c13.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i15) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c13.m700p(null);
        }
        C0271C c0271c14 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g != null) {
            final int i16 = 9;
            c0271c14.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i16) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        } else {
            c0271c14.m700p(null);
        }
        C0271C c0271c15 = new C0271C(interfaceC1030g, AbstractC0010h.m17l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", strConcat), m3654a(), c0214fM2237l);
        if (interfaceC1743g == null) {
            c0271c15.m700p(null);
        } else {
            final int i17 = 10;
            c0271c15.m700p(new InterfaceC1026c() { // from class: k2.d
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1433b;
                    List listM1433b2;
                    List listM1433b3;
                    List listM1433b4;
                    List listM1433b5;
                    List listM1433b6;
                    List listM1433b7;
                    List listM1433b8;
                    List listM1433b9;
                    List listM1433b10;
                    List listM1433b11;
                    List listM1433b12;
                    List listM1433b13;
                    List listM1433b14;
                    List listM1433b15;
                    switch (i17) {
                        case 0:
                            InterfaceC1743g interfaceC1743g2 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g2.mo3643n(str2, zBooleanValue, (C1745i) obj4);
                                listM1433b = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1433b = AbstractC0776a.m1433b(th);
                            }
                            c2186g.mo747f(listM1433b);
                            break;
                        case 1:
                            InterfaceC1743g interfaceC1743g3 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g3.mo3635e(str3, list3, (C1745i) obj7);
                                listM1433b2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1433b2 = AbstractC0776a.m1433b(th2);
                            }
                            c2186g.mo747f(listM1433b2);
                            break;
                        case 2:
                            InterfaceC1743g interfaceC1743g4 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b3 = AbstractC0511a.m1037v(interfaceC1743g4.mo3637h(str4, (C1745i) obj9));
                            } catch (Throwable th3) {
                                listM1433b3 = AbstractC0776a.m1433b(th3);
                            }
                            c2186g.mo747f(listM1433b3);
                            break;
                        case 3:
                            InterfaceC1743g interfaceC1743g5 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b4 = AbstractC0511a.m1037v(interfaceC1743g5.mo3638i(str5, (C1745i) obj11));
                            } catch (Throwable th4) {
                                listM1433b4 = AbstractC0776a.m1433b(th4);
                            }
                            c2186g.mo747f(listM1433b4);
                            break;
                        case 4:
                            InterfaceC1743g interfaceC1743g6 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b5 = AbstractC0511a.m1037v(interfaceC1743g6.mo3640k(str6, (C1745i) obj13));
                            } catch (Throwable th5) {
                                listM1433b5 = AbstractC0776a.m1433b(th5);
                            }
                            c2186g.mo747f(listM1433b5);
                            break;
                        case 5:
                            InterfaceC1743g interfaceC1743g7 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b6 = AbstractC0511a.m1037v(interfaceC1743g7.mo3641l(str7, (C1745i) obj15));
                            } catch (Throwable th6) {
                                listM1433b6 = AbstractC0776a.m1433b(th6);
                            }
                            c2186g.mo747f(listM1433b6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1743g interfaceC1743g8 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b7 = AbstractC0511a.m1037v(interfaceC1743g8.mo3642m(str8, (C1745i) obj17));
                            } catch (Throwable th7) {
                                listM1433b7 = AbstractC0776a.m1433b(th7);
                            }
                            c2186g.mo747f(listM1433b7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1743g interfaceC1743g9 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b8 = AbstractC0511a.m1037v(interfaceC1743g9.mo3633b(str9, (C1745i) obj19));
                            } catch (Throwable th8) {
                                listM1433b8 = AbstractC0776a.m1433b(th8);
                            }
                            c2186g.mo747f(listM1433b8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC1743g interfaceC1743g10 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g10.mo3646q(list11, (C1745i) obj20);
                                listM1433b9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1433b9 = AbstractC0776a.m1433b(th9);
                            }
                            c2186g.mo747f(listM1433b9);
                            break;
                        case 9:
                            InterfaceC1743g interfaceC1743g11 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b10 = AbstractC0511a.m1037v(interfaceC1743g11.mo3639j(list13, (C1745i) obj21));
                            } catch (Throwable th10) {
                                listM1433b10 = AbstractC0776a.m1433b(th10);
                            }
                            c2186g.mo747f(listM1433b10);
                            break;
                        case 10:
                            InterfaceC1743g interfaceC1743g12 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listM1433b11 = AbstractC0511a.m1037v(interfaceC1743g12.mo3636f(list15, (C1745i) obj22));
                            } catch (Throwable th11) {
                                listM1433b11 = AbstractC0776a.m1433b(th11);
                            }
                            c2186g.mo747f(listM1433b11);
                            break;
                        case 11:
                            InterfaceC1743g interfaceC1743g13 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g13.mo3632a(str10, str11, (C1745i) obj25);
                                listM1433b12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1433b12 = AbstractC0776a.m1433b(th12);
                            }
                            c2186g.mo747f(listM1433b12);
                            break;
                        case 12:
                            InterfaceC1743g interfaceC1743g14 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g14.mo3634c(str12, jLongValue, (C1745i) obj28);
                                listM1433b13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1433b13 = AbstractC0776a.m1433b(th13);
                            }
                            c2186g.mo747f(listM1433b13);
                            break;
                        case 13:
                            InterfaceC1743g interfaceC1743g15 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g15.mo3644o(str13, dDoubleValue, (C1745i) obj31);
                                listM1433b14 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th14) {
                                listM1433b14 = AbstractC0776a.m1433b(th14);
                            }
                            c2186g.mo747f(listM1433b14);
                            break;
                        default:
                            InterfaceC1743g interfaceC1743g16 = interfaceC1743g;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1743g16.mo3645p(str14, str15, (C1745i) obj34);
                                listM1433b15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1433b15 = AbstractC0776a.m1433b(th15);
                            }
                            c2186g.mo747f(listM1433b15);
                            break;
                    }
                }
            });
        }
    }
}
