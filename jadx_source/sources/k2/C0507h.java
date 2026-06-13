package k2;

import I1.C0042q;
import R1.AbstractActivityC0099d;
import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k.s0;
import k2.C0507h;
import l2.C0523a;
import l2.C0524b;
import l2.C0525c;
import l2.C0527e;
import n.AbstractC0600a;
import n.AbstractC0601b;
import n.AbstractC0602c;
import o0.EnumC0623d;
import p2.C0638h;
import q2.AbstractC0645d;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import t0.InterfaceC0686b;
import t1.C0688b;
import t1.InterfaceC0690d;
import v1.C0706a;
import w0.InterfaceC0712b;
import x0.C0717b;
import x0.C0719d;
import x0.C0725j;
import x0.C0726k;
import y0.InterfaceC0732d;

/* JADX INFO: renamed from: k2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0507h implements InterfaceC0506g, L2.d, InterfaceC0686b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f4601i;

    public /* synthetic */ C0507h() {
        this.f4598f = 3;
    }

    public static Bundle v(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    public static void y(b2.g gVar, final C0507h c0507h) {
        C0525c c0525c = C0525c.f4675d;
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", (b2.l) c0525c, (G0.f) null);
        if (c0507h != null) {
            final int i3 = 0;
            c3.p(new b2.c(c0507h) { // from class: l2.d

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0507h f4677g;

                {
                    this.f4677g = c0507h;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    Boolean bool;
                    switch (i3) {
                        case 0:
                            C0507h c0507h2 = this.f4677g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0507h2.s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = T2.a.Y(th);
                            }
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            C0507h c0507h3 = this.f4677g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0099d) c0507h3.f4601i) == null) {
                                    throw new C0524b();
                                }
                                try {
                                    ((AbstractActivityC0099d) c0507h3.f4601i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C0507h.v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.Y(th2);
                            }
                            gVar2.f(arrayList2);
                            return;
                        case 2:
                            C0507h c0507h4 = this.f4677g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0507h4.w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C0527e) arrayList5.get(2), (C0523a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = T2.a.Y(th3);
                            }
                            gVar2.f(arrayList4);
                            return;
                        case 3:
                            C0507h c0507h5 = this.f4677g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0507h5.z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = T2.a.Y(th4);
                            }
                            gVar2.f(arrayList6);
                            return;
                        default:
                            C0507h c0507h6 = this.f4677g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c0507h6.getClass();
                                ((Context) c0507h6.f4600h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = T2.a.Y(th5);
                            }
                            gVar2.f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", (b2.l) c0525c, (G0.f) null);
        if (c0507h != null) {
            final int i4 = 1;
            c4.p(new b2.c(c0507h) { // from class: l2.d

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0507h f4677g;

                {
                    this.f4677g = c0507h;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    Boolean bool;
                    switch (i4) {
                        case 0:
                            C0507h c0507h2 = this.f4677g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0507h2.s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = T2.a.Y(th);
                            }
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            C0507h c0507h3 = this.f4677g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0099d) c0507h3.f4601i) == null) {
                                    throw new C0524b();
                                }
                                try {
                                    ((AbstractActivityC0099d) c0507h3.f4601i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C0507h.v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.Y(th2);
                            }
                            gVar2.f(arrayList2);
                            return;
                        case 2:
                            C0507h c0507h4 = this.f4677g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0507h4.w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C0527e) arrayList5.get(2), (C0523a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = T2.a.Y(th3);
                            }
                            gVar2.f(arrayList4);
                            return;
                        case 3:
                            C0507h c0507h5 = this.f4677g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0507h5.z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = T2.a.Y(th4);
                            }
                            gVar2.f(arrayList6);
                            return;
                        default:
                            C0507h c0507h6 = this.f4677g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c0507h6.getClass();
                                ((Context) c0507h6.f4600h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = T2.a.Y(th5);
                            }
                            gVar2.f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", (b2.l) c0525c, (G0.f) null);
        if (c0507h != null) {
            final int i5 = 2;
            c5.p(new b2.c(c0507h) { // from class: l2.d

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0507h f4677g;

                {
                    this.f4677g = c0507h;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    Boolean bool;
                    switch (i5) {
                        case 0:
                            C0507h c0507h2 = this.f4677g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0507h2.s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = T2.a.Y(th);
                            }
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            C0507h c0507h3 = this.f4677g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0099d) c0507h3.f4601i) == null) {
                                    throw new C0524b();
                                }
                                try {
                                    ((AbstractActivityC0099d) c0507h3.f4601i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C0507h.v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.Y(th2);
                            }
                            gVar2.f(arrayList2);
                            return;
                        case 2:
                            C0507h c0507h4 = this.f4677g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0507h4.w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C0527e) arrayList5.get(2), (C0523a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = T2.a.Y(th3);
                            }
                            gVar2.f(arrayList4);
                            return;
                        case 3:
                            C0507h c0507h5 = this.f4677g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0507h5.z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = T2.a.Y(th4);
                            }
                            gVar2.f(arrayList6);
                            return;
                        default:
                            C0507h c0507h6 = this.f4677g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c0507h6.getClass();
                                ((Context) c0507h6.f4600h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = T2.a.Y(th5);
                            }
                            gVar2.f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", (b2.l) c0525c, (G0.f) null);
        if (c0507h != null) {
            final int i6 = 3;
            c6.p(new b2.c(c0507h) { // from class: l2.d

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0507h f4677g;

                {
                    this.f4677g = c0507h;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    Boolean bool;
                    switch (i6) {
                        case 0:
                            C0507h c0507h2 = this.f4677g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0507h2.s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = T2.a.Y(th);
                            }
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            C0507h c0507h3 = this.f4677g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0099d) c0507h3.f4601i) == null) {
                                    throw new C0524b();
                                }
                                try {
                                    ((AbstractActivityC0099d) c0507h3.f4601i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C0507h.v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.Y(th2);
                            }
                            gVar2.f(arrayList2);
                            return;
                        case 2:
                            C0507h c0507h4 = this.f4677g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0507h4.w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C0527e) arrayList5.get(2), (C0523a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = T2.a.Y(th3);
                            }
                            gVar2.f(arrayList4);
                            return;
                        case 3:
                            C0507h c0507h5 = this.f4677g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0507h5.z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = T2.a.Y(th4);
                            }
                            gVar2.f(arrayList6);
                            return;
                        default:
                            C0507h c0507h6 = this.f4677g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c0507h6.getClass();
                                ((Context) c0507h6.f4600h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = T2.a.Y(th5);
                            }
                            gVar2.f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        I1.C c7 = new I1.C(gVar, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", (b2.l) c0525c, (G0.f) null);
        if (c0507h == null) {
            c7.p(null);
        } else {
            final int i7 = 4;
            c7.p(new b2.c(c0507h) { // from class: l2.d

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0507h f4677g;

                {
                    this.f4677g = c0507h;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    Boolean bool;
                    switch (i7) {
                        case 0:
                            C0507h c0507h2 = this.f4677g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0507h2.s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = T2.a.Y(th);
                            }
                            gVar2.f(arrayList);
                            return;
                        case 1:
                            C0507h c0507h3 = this.f4677g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0099d) c0507h3.f4601i) == null) {
                                    throw new C0524b();
                                }
                                try {
                                    ((AbstractActivityC0099d) c0507h3.f4601i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C0507h.v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.Y(th2);
                            }
                            gVar2.f(arrayList2);
                            return;
                        case 2:
                            C0507h c0507h4 = this.f4677g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0507h4.w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C0527e) arrayList5.get(2), (C0523a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = T2.a.Y(th3);
                            }
                            gVar2.f(arrayList4);
                            return;
                        case 3:
                            C0507h c0507h5 = this.f4677g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c0507h5.z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = T2.a.Y(th4);
                            }
                            gVar2.f(arrayList6);
                            return;
                        default:
                            C0507h c0507h6 = this.f4677g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c0507h6.getClass();
                                ((Context) c0507h6.f4600h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = T2.a.Y(th5);
                            }
                            gVar2.f(arrayList7);
                            return;
                    }
                }
            });
        }
    }

    @Override // k2.InterfaceC0506g
    public void a(String str, String str2, C0508i c0508i) {
        t(c0508i).edit().putString(str, str2).apply();
    }

    @Override // k2.InterfaceC0506g
    public C0499O b(String str, C0508i c0508i) {
        SharedPreferences sharedPreferencesT = t(c0508i);
        if (!sharedPreferencesT.contains(str)) {
            return null;
        }
        String string = sharedPreferencesT.getString(str, "");
        A2.i.b(string);
        return string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") ? new C0499O(string, EnumC0497M.f4581h) : string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C0499O(null, EnumC0497M.f4580g) : new C0499O(null, EnumC0497M.f4582i);
    }

    @Override // k2.InterfaceC0506g
    public void c(String str, long j3, C0508i c0508i) {
        t(c0508i).edit().putLong(str, j3).apply();
    }

    @Override // k2.InterfaceC0506g
    public void e(String str, List list, C0508i c0508i) {
        t(c0508i).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((y1.d) this.f4601i).c(list))).apply();
    }

    @Override // k2.InterfaceC0506g
    public List f(List list, C0508i c0508i) {
        Map<String, ?> all = t(c0508i).getAll();
        A2.i.d(all, "preferences.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            A2.i.d(key, "it.key");
            if (AbstractC0496L.b(key, entry.getValue(), list != null ? AbstractC0645d.U(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC0645d.S(linkedHashMap.keySet());
    }

    @Override // L2.d
    public Object g(L2.e eVar, InterfaceC0670d interfaceC0670d) {
        Object objG = ((L2.d) this.f4599g).g(new L2.l(eVar, (N.e) this.f4600h, (C0495K) this.f4601i), interfaceC0670d);
        return objG == EnumC0678a.f5389f ? objG : C0638h.f5170a;
    }

    @Override // o2.a
    public Object get() {
        switch (this.f4598f) {
            case 4:
                return new r0.o(new G0.f(1), new D0.g(1), (InterfaceC0712b) ((I1.E) this.f4599g).get(), (C0725j) ((s0) this.f4600h).get(), (C0726k) ((I1.C) this.f4601i).get());
            default:
                return new C0719d((Context) ((b0.o) this.f4599g).f2762g, (InterfaceC0732d) ((o2.a) this.f4600h).get(), (C0717b) ((y1.d) this.f4601i).get());
        }
    }

    @Override // k2.InterfaceC0506g
    public String h(String str, C0508i c0508i) {
        SharedPreferences sharedPreferencesT = t(c0508i);
        if (sharedPreferencesT.contains(str)) {
            return sharedPreferencesT.getString(str, "");
        }
        return null;
    }

    @Override // k2.InterfaceC0506g
    public Boolean i(String str, C0508i c0508i) {
        SharedPreferences sharedPreferencesT = t(c0508i);
        if (sharedPreferencesT.contains(str)) {
            return Boolean.valueOf(sharedPreferencesT.getBoolean(str, true));
        }
        return null;
    }

    @Override // k2.InterfaceC0506g
    public Map j(List list, C0508i c0508i) {
        Object value;
        Map<String, ?> all = t(c0508i).getAll();
        A2.i.d(all, "preferences.all");
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (AbstractC0496L.b(entry.getKey(), entry.getValue(), list != null ? AbstractC0645d.U(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object objC = AbstractC0496L.c(value, (y1.d) this.f4601i);
                A2.i.c(objC, "null cannot be cast to non-null type kotlin.Any");
                map.put(key, objC);
            }
        }
        return map;
    }

    @Override // k2.InterfaceC0506g
    public Double k(String str, C0508i c0508i) {
        SharedPreferences sharedPreferencesT = t(c0508i);
        if (!sharedPreferencesT.contains(str)) {
            return null;
        }
        Object objC = AbstractC0496L.c(sharedPreferencesT.getString(str, ""), (y1.d) this.f4601i);
        A2.i.c(objC, "null cannot be cast to non-null type kotlin.Double");
        return (Double) objC;
    }

    @Override // k2.InterfaceC0506g
    public Long l(String str, C0508i c0508i) {
        long j3;
        SharedPreferences sharedPreferencesT = t(c0508i);
        if (!sharedPreferencesT.contains(str)) {
            return null;
        }
        try {
            j3 = sharedPreferencesT.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j3 = sharedPreferencesT.getInt(str, 0);
        }
        return Long.valueOf(j3);
    }

    @Override // k2.InterfaceC0506g
    public ArrayList m(String str, C0508i c0508i) {
        List list;
        SharedPreferences sharedPreferencesT = t(c0508i);
        ArrayList arrayList = null;
        if (sharedPreferencesT.contains(str)) {
            String string = sharedPreferencesT.getString(str, "");
            A2.i.b(string);
            if (string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && (list = (List) AbstractC0496L.c(sharedPreferencesT.getString(str, ""), (y1.d) this.f4601i)) != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // k2.InterfaceC0506g
    public void n(String str, boolean z3, C0508i c0508i) {
        t(c0508i).edit().putBoolean(str, z3).apply();
    }

    @Override // k2.InterfaceC0506g
    public void o(String str, double d3, C0508i c0508i) {
        t(c0508i).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d3).apply();
    }

    @Override // k2.InterfaceC0506g
    public void p(String str, String str2, C0508i c0508i) {
        t(c0508i).edit().putString(str, str2).apply();
    }

    @Override // k2.InterfaceC0506g
    public void q(List list, C0508i c0508i) {
        SharedPreferences sharedPreferencesT = t(c0508i);
        SharedPreferences.Editor editorEdit = sharedPreferencesT.edit();
        A2.i.d(editorEdit, "preferences.edit()");
        Map<String, ?> all = sharedPreferencesT.getAll();
        A2.i.d(all, "preferences.all");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (AbstractC0496L.b(str, all.get(str), list != null ? AbstractC0645d.U(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    public r0.i r() {
        String strConcat = ((String) this.f4599g) == null ? " backendName" : "";
        if (((EnumC0623d) this.f4601i) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new r0.i((String) this.f4599g, (byte[]) this.f4600h, (EnumC0623d) this.f4601i);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public Boolean s(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName componentNameResolveActivity = intent.resolveActivity(((Context) ((C0042q) this.f4599g).f627g).getPackageManager());
        return (componentNameResolveActivity == null ? null : componentNameResolveActivity.toShortString()) == null ? Boolean.FALSE : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(r3));
    }

    public SharedPreferences t(C0508i c0508i) {
        String str = c0508i.f4602a;
        Context context = (Context) this.f4600h;
        if (str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            A2.i.d(sharedPreferences, "{\n      context.getShare…ntext.MODE_PRIVATE)\n    }");
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        A2.i.d(sharedPreferences2, "{\n      PreferenceManage…references(context)\n    }");
        return sharedPreferences2;
    }

    public void u(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f4600h;
        HashMap map2 = (HashMap) this.f4599g;
        w1.f fVar = new w1.f(byteArrayOutputStream, map2, map, (C0706a) this.f4601i);
        InterfaceC0690d interfaceC0690d = (InterfaceC0690d) map2.get(obj.getClass());
        if (interfaceC0690d != null) {
            interfaceC0690d.a(obj, fVar);
        } else {
            throw new C0688b("No encoder for " + obj.getClass());
        }
    }

    public Boolean w(String str, Boolean bool, C0527e c0527e, C0523a c0523a) {
        ActivityOptions activityOptionsA;
        if (((AbstractActivityC0099d) this.f4601i) == null) {
            throw new C0524b();
        }
        Bundle bundleV = v(c0527e.f4680c);
        if (bool.booleanValue()) {
            Iterator it = c0527e.f4680c.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                    lowerCase.getClass();
                    switch (lowerCase) {
                    }
                } else {
                    Uri uri = Uri.parse(str);
                    AbstractActivityC0099d abstractActivityC0099d = (AbstractActivityC0099d) this.f4601i;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", c0523a.f4673a.booleanValue() ? 1 : 0);
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.putExtras(new Bundle());
                    intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                    int i3 = Build.VERSION.SDK_INT;
                    String strA = AbstractC0601b.a();
                    if (!TextUtils.isEmpty(strA)) {
                        Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                        if (!bundleExtra.containsKey("Accept-Language")) {
                            bundleExtra.putString("Accept-Language", strA);
                            intent.putExtra("com.android.browser.headers", bundleExtra);
                        }
                    }
                    if (i3 >= 34) {
                        activityOptionsA = AbstractC0600a.a();
                        AbstractC0602c.a(activityOptionsA, false);
                    } else {
                        activityOptionsA = null;
                    }
                    Bundle bundle2 = activityOptionsA != null ? activityOptionsA.toBundle() : null;
                    intent.putExtra("com.android.browser.headers", bundleV);
                    try {
                        intent.setData(uri);
                        abstractActivityC0099d.startActivity(intent, bundle2);
                        return Boolean.TRUE;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
            }
        }
        AbstractActivityC0099d abstractActivityC0099d2 = (AbstractActivityC0099d) this.f4601i;
        boolean zBooleanValue = c0527e.f4678a.booleanValue();
        boolean zBooleanValue2 = c0527e.f4679b.booleanValue();
        int i4 = WebViewActivity.f3943j;
        try {
            ((AbstractActivityC0099d) this.f4601i).startActivity(new Intent(abstractActivityC0099d2, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", zBooleanValue).putExtra("enableDomStorage", zBooleanValue2).putExtra("com.android.browser.headers", bundleV));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused2) {
            return Boolean.FALSE;
        }
    }

    public void x(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f4599g = str;
    }

    public Boolean z() {
        String str;
        List listEmptyList = Collections.emptyList();
        PackageManager packageManager = ((Context) this.f4600h).getPackageManager();
        List arrayList = listEmptyList == null ? new ArrayList() : listEmptyList;
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str2 = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str2);
            if (listEmptyList != null) {
                arrayList2.addAll(listEmptyList);
            }
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                str = (String) it.next();
                intent.setPackage(str);
                if (packageManager.resolveService(intent, 0) != null) {
                    break;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 30) {
                    Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
                }
                str = null;
            }
        }
        return Boolean.valueOf(str != null);
    }

    public /* synthetic */ C0507h(Object obj, Object obj2, Object obj3, int i3) {
        this.f4598f = i3;
        this.f4599g = obj;
        this.f4600h = obj2;
        this.f4601i = obj3;
    }

    public C0507h(Context context) {
        this.f4598f = 2;
        C0042q c0042q = new C0042q(17, context);
        this.f4600h = context;
        this.f4599g = c0042q;
    }

    public C0507h(b2.g gVar, Context context, y1.d dVar) {
        this.f4598f = 0;
        A2.i.e(gVar, "messenger");
        A2.i.e(context, "context");
        this.f4599g = gVar;
        this.f4600h = context;
        this.f4601i = dVar;
        try {
            InterfaceC0506g.f4597d.getClass();
            C0505f.b(gVar, this, "shared_preferences");
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e);
        }
    }
}
