package k2;

import java.util.List;
import p2.C0636f;

/* JADX INFO: renamed from: k2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0505f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0505f f4595a = new C0505f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0636f f4596b = new C0636f(C0504e.f4594g);

    public static b2.l a() {
        return (b2.l) f4596b.a();
    }

    public static void b(b2.g gVar, final InterfaceC0506g interfaceC0506g, String str) {
        A2.i.e(gVar, "binaryMessenger");
        String strConcat = str.length() > 0 ? ".".concat(str) : "";
        G0.f fVarL = gVar.l();
        I1.C c3 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i3 = 0;
            c3.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i3) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i4 = 11;
            c4.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i4) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i5 = 12;
            c5.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i5) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i6 = 13;
            c6.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i6) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        I1.C c7 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i7 = 14;
            c7.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i7) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        I1.C c8 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i8 = 1;
            c8.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i8) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c8.p(null);
        }
        I1.C c9 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i9 = 2;
            c9.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i9) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c9.p(null);
        }
        I1.C c10 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i10 = 3;
            c10.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i10) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c10.p(null);
        }
        I1.C c11 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i11 = 4;
            c11.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i11) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c11.p(null);
        }
        I1.C c12 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i12 = 5;
            c12.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i12) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c12.p(null);
        }
        I1.C c13 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i13 = 6;
            c13.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i13) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c13.p(null);
        }
        I1.C c14 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i14 = 7;
            c14.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i14) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c14.p(null);
        }
        I1.C c15 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i15 = 8;
            c15.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i15) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c15.p(null);
        }
        I1.C c16 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", strConcat), a(), fVarL);
        if (interfaceC0506g != null) {
            final int i16 = 9;
            c16.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i16) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        } else {
            c16.p(null);
        }
        I1.C c17 = new I1.C(gVar, A2.h.l("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", strConcat), a(), fVarL);
        if (interfaceC0506g == null) {
            c17.p(null);
        } else {
            final int i17 = 10;
            c17.p(new b2.c() { // from class: k2.d
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    switch (i17) {
                        case 0:
                            InterfaceC0506g interfaceC0506g2 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g2.n(str2, zBooleanValue, (C0508i) obj4);
                                listB = M0.a.v(null);
                            } catch (Throwable th) {
                                listB = T2.a.b(th);
                            }
                            gVar2.f(listB);
                            break;
                        case 1:
                            InterfaceC0506g interfaceC0506g3 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g3.e(str3, list3, (C0508i) obj7);
                                listB2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listB2 = T2.a.b(th2);
                            }
                            gVar2.f(listB2);
                            break;
                        case 2:
                            InterfaceC0506g interfaceC0506g4 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj8;
                            Object obj9 = list4.get(1);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB3 = M0.a.v(interfaceC0506g4.h(str4, (C0508i) obj9));
                            } catch (Throwable th3) {
                                listB3 = T2.a.b(th3);
                            }
                            gVar2.f(listB3);
                            break;
                        case 3:
                            InterfaceC0506g interfaceC0506g5 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB4 = M0.a.v(interfaceC0506g5.i(str5, (C0508i) obj11));
                            } catch (Throwable th4) {
                                listB4 = T2.a.b(th4);
                            }
                            gVar2.f(listB4);
                            break;
                        case 4:
                            InterfaceC0506g interfaceC0506g6 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj12;
                            Object obj13 = list6.get(1);
                            A2.i.c(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB5 = M0.a.v(interfaceC0506g6.k(str6, (C0508i) obj13));
                            } catch (Throwable th5) {
                                listB5 = T2.a.b(th5);
                            }
                            gVar2.f(listB5);
                            break;
                        case 5:
                            InterfaceC0506g interfaceC0506g7 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB6 = M0.a.v(interfaceC0506g7.l(str7, (C0508i) obj15));
                            } catch (Throwable th6) {
                                listB6 = T2.a.b(th6);
                            }
                            gVar2.f(listB6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC0506g interfaceC0506g8 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj16;
                            Object obj17 = list8.get(1);
                            A2.i.c(obj17, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB7 = M0.a.v(interfaceC0506g8.m(str8, (C0508i) obj17));
                            } catch (Throwable th7) {
                                listB7 = T2.a.b(th7);
                            }
                            gVar2.f(listB7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC0506g interfaceC0506g9 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj18 = list9.get(0);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj18;
                            Object obj19 = list9.get(1);
                            A2.i.c(obj19, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB8 = M0.a.v(interfaceC0506g9.b(str9, (C0508i) obj19));
                            } catch (Throwable th8) {
                                listB8 = T2.a.b(th8);
                            }
                            gVar2.f(listB8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            InterfaceC0506g interfaceC0506g10 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            List list11 = (List) list10.get(0);
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g10.q(list11, (C0508i) obj20);
                                listB9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listB9 = T2.a.b(th9);
                            }
                            gVar2.f(listB9);
                            break;
                        case 9:
                            InterfaceC0506g interfaceC0506g11 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            List list13 = (List) list12.get(0);
                            Object obj21 = list12.get(1);
                            A2.i.c(obj21, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB10 = M0.a.v(interfaceC0506g11.j(list13, (C0508i) obj21));
                            } catch (Throwable th10) {
                                listB10 = T2.a.b(th10);
                            }
                            gVar2.f(listB10);
                            break;
                        case 10:
                            InterfaceC0506g interfaceC0506g12 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            List list15 = (List) list14.get(0);
                            Object obj22 = list14.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                listB11 = M0.a.v(interfaceC0506g12.f(list15, (C0508i) obj22));
                            } catch (Throwable th11) {
                                listB11 = T2.a.b(th11);
                            }
                            gVar2.f(listB11);
                            break;
                        case 11:
                            InterfaceC0506g interfaceC0506g13 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj23 = list16.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj23;
                            Object obj24 = list16.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj24;
                            Object obj25 = list16.get(2);
                            A2.i.c(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g13.a(str10, str11, (C0508i) obj25);
                                listB12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listB12 = T2.a.b(th12);
                            }
                            gVar2.f(listB12);
                            break;
                        case 12:
                            InterfaceC0506g interfaceC0506g14 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj27).longValue();
                            Object obj28 = list17.get(2);
                            A2.i.c(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g14.c(str12, jLongValue, (C0508i) obj28);
                                listB13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listB13 = T2.a.b(th13);
                            }
                            gVar2.f(listB13);
                            break;
                        case 13:
                            InterfaceC0506g interfaceC0506g15 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj29;
                            Object obj30 = list18.get(1);
                            A2.i.c(obj30, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj30).doubleValue();
                            Object obj31 = list18.get(2);
                            A2.i.c(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g15.o(str13, dDoubleValue, (C0508i) obj31);
                                listB14 = M0.a.v(null);
                            } catch (Throwable th14) {
                                listB14 = T2.a.b(th14);
                            }
                            gVar2.f(listB14);
                            break;
                        default:
                            InterfaceC0506g interfaceC0506g16 = interfaceC0506g;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj32;
                            Object obj33 = list19.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj33;
                            Object obj34 = list19.get(2);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC0506g16.p(str14, str15, (C0508i) obj34);
                                listB15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listB15 = T2.a.b(th15);
                            }
                            gVar2.f(listB15);
                            break;
                    }
                }
            });
        }
    }
}
