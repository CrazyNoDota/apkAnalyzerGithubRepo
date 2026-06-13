package k2;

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

/* JADX INFO: renamed from: k2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0500a implements X1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f4587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G0.f f4588g = new G0.f(16);

    public static void e(b2.g gVar, final C0500a c0500a) {
        G0.f fVarL = gVar.l();
        C0501b c0501b = C0501b.e;
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i3 = 0;
            c3.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i3) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i4 = 1;
            c4.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i4) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i5 = 2;
            c5.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i5) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i6 = 3;
            c6.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i6) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        I1.C c7 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i7 = 4;
            c7.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i7) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        I1.C c8 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i8 = 5;
            c8.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i8) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c8.p(null);
        }
        I1.C c9 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i9 = 6;
            c9.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i9) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c9.p(null);
        }
        I1.C c10 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", (b2.l) c0501b, fVarL);
        if (c0500a != null) {
            final int i10 = 7;
            c10.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i10) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        } else {
            c10.p(null);
        }
        I1.C c11 = new I1.C(gVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", (b2.l) c0501b, fVarL);
        if (c0500a == null) {
            c11.p(null);
        } else {
            final int i11 = 8;
            c11.p(new b2.c(c0500a) { // from class: k2.c

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0500a f4591g;

                {
                    this.f4591g = c0500a;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i11) {
                        case 0:
                            C0500a c0500a2 = this.f4591g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0500a2.f4587f.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = M0.a.L(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0500a c0500a3 = this.f4591g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0500a3.f4587f.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = M0.a.L(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0500a c0500a4 = this.f4591g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0500a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = M0.a.L(th3);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 3:
                            C0500a c0500a5 = this.f4591g;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0500a5.f4587f.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = M0.a.L(th4);
                            }
                            gVar2.f(arrayList6);
                            break;
                        case 4:
                            C0500a c0500a6 = this.f4591g;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d3 = (Double) arrayList9.get(1);
                            try {
                                c0500a6.getClass();
                                String string = Double.toString(d3.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0500a6.f4587f.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = M0.a.L(th5);
                            }
                            gVar2.f(arrayList8);
                            break;
                        case 5:
                            C0500a c0500a7 = this.f4591g;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0500a7.f4587f.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = M0.a.L(th6);
                            }
                            gVar2.f(arrayList10);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0500a c0500a8 = this.f4591g;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0500a8.f4587f.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0500a8.f4588g.g(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = M0.a.L(th7);
                            }
                            gVar2.f(arrayList12);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0500a c0500a9 = this.f4591g;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0500a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = M0.a.L(th8);
                            }
                            gVar2.f(arrayList14);
                            break;
                        default:
                            C0500a c0500a10 = this.f4591g;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0500a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = M0.a.L(th9);
                            }
                            gVar2.f(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    public final Boolean a(String str, List list) {
        SharedPreferences.Editor editorEdit = this.f4587f.edit();
        Map<String, ?> all = this.f4587f.getAll();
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
    public final HashMap b(String str, List list) {
        Object bigInteger;
        Object objValueOf;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f4587f.getAll();
        HashMap map = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj = all.get(str2);
                Objects.requireNonNull(obj);
                boolean z3 = obj instanceof String;
                G0.f fVar = this.f4588g;
                if (z3) {
                    String str3 = (String) obj;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        objValueOf = obj;
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String strSubstring = str3.substring(40);
                            fVar.getClass();
                            try {
                                objValueOf = (List) new C0498N(new ByteArrayInputStream(Base64.decode(strSubstring, 0))).readObject();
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
                        this.f4587f.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + fVar.g(arrayList)).apply();
                        bigInteger = arrayList;
                        objValueOf = bigInteger;
                    }
                    map.put(str2, objValueOf);
                }
            }
        }
        return map;
    }

    public final Boolean c(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f4587f.edit().putString(str, str2).commit());
    }

    @Override // X1.a
    public final void d(I1.C c3) {
        e((b2.g) c3.f513g, null);
    }

    @Override // X1.a
    public final void g(I1.C c3) {
        b2.g gVar = (b2.g) c3.f513g;
        this.f4587f = ((Context) c3.f512f).getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            e(gVar, this);
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e);
        }
    }
}
