package p131k2;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p024G0.C0214f;
import p033I1.C0271C;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p085X1.InterfaceC0833a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p183z1.C2186g;

/* JADX INFO: renamed from: k2.a */
/* JADX INFO: loaded from: classes.dex */
public class C1737a implements InterfaceC0833a {

    /* JADX INFO: renamed from: f */
    public SharedPreferences f4801f;

    /* JADX INFO: renamed from: g */
    public final C0214f f4802g = new C0214f(16);

    /* JADX INFO: renamed from: e */
    public static void m3650e(InterfaceC1030g interfaceC1030g, final C1737a c1737a) {
        C0214f c0214fM2237l = interfaceC1030g.m2237l();
        C1738b c1738b = C1738b.f4803e;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i3) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i4) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i5) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i6) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i7) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i8 = 5;
            c0271c6.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i8) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i9 = 6;
            c0271c7.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i9) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c7.m700p(null);
        }
        C0271C c0271c8 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a != null) {
            final int i10 = 7;
            c0271c8.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i10) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c0271c8.m700p(null);
        }
        C0271C c0271c9 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", (InterfaceC1035l) c1738b, c0214fM2237l);
        if (c1737a == null) {
            c0271c9.m700p(null);
        } else {
            final int i11 = 8;
            c0271c9.m700p(new InterfaceC1026c(c1737a) { // from class: k2.c

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1737a f4806g;

                {
                    this.f4806g = c1737a;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i11) {
                        case 0:
                            C1737a c1737a2 = this.f4806g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1737a2.f4801f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0511a.m1021L(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1737a c1737a3 = this.f4806g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1737a3.f4801f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0511a.m1021L(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1737a c1737a4 = this.f4806g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1737a4.m3653c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0511a.m1021L(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 3:
                            C1737a c1737a5 = this.f4806g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1737a5.f4801f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0511a.m1021L(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        case 4:
                            C1737a c1737a6 = this.f4806g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c1737a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1737a6.f4801f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0511a.m1021L(th5);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                        case 5:
                            C1737a c1737a7 = this.f4806g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1737a7.f4801f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0511a.m1021L(th6);
                            }
                            c2186g.mo747f(arrayList10);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1737a c1737a8 = this.f4806g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1737a8.f4801f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1737a8.f4802g.m618g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0511a.m1021L(th7);
                            }
                            c2186g.mo747f(arrayList12);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1737a c1737a9 = this.f4806g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1737a9.m3651a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0511a.m1021L(th8);
                            }
                            c2186g.mo747f(arrayList14);
                            break;
                        default:
                            C1737a c1737a10 = this.f4806g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1737a10.m3652b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0511a.m1021L(th9);
                            }
                            c2186g.mo747f(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m3651a(String str, List list) {
        SharedPreferences.Editor editorEdit = this.f4801f.edit();
        Map<String, ?> all = this.f4801f.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final HashMap m3652b(String str, List list) {
        Object bigInteger;
        Object objValueOf;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f4801f.getAll();
        HashMap map = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj = all.get(str2);
                Objects.requireNonNull(obj);
                boolean z3 = obj instanceof String;
                C0214f c0214f = this.f4802g;
                if (z3) {
                    String str3 = (String) obj;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        objValueOf = obj;
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String strSubstring = str3.substring(40);
                            c0214f.getClass();
                            try {
                                objValueOf = (List) new C1735N(new ByteArrayInputStream(Base64.decode(strSubstring, 0))).readObject();
                            } catch (IOException | ClassNotFoundException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        bigInteger = new BigInteger(str3.substring(44), 36);
                        objValueOf = bigInteger;
                    } else {
                        objValueOf = obj;
                        if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                            objValueOf = Double.valueOf(str3.substring(40));
                        }
                    }
                    map.put(str2, objValueOf);
                } else {
                    boolean z4 = obj instanceof Set;
                    objValueOf = obj;
                    if (z4) {
                        ArrayList arrayList = new ArrayList((Set) obj);
                        this.f4801f.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0214f.m618g(arrayList)).apply();
                        bigInteger = arrayList;
                        objValueOf = bigInteger;
                    }
                    map.put(str2, objValueOf);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final Boolean m3653c(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f4801f.edit().putString(str, str2).commit());
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        m3650e((InterfaceC1030g) c0271c.f547g, null);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        this.f4801f = ((Context) c0271c.f546f).getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            m3650e(interfaceC1030g, this);
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e);
        }
    }
}
