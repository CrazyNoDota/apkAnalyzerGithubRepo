package p131k2;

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
import p003A2.AbstractC0011i;
import p013D0.C0136g;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.C0304q;
import p044L2.C0491l;
import p044L2.InterfaceC0483d;
import p044L2.InterfaceC0484e;
import p049N.C0542e;
import p066R1.AbstractActivityC0657d;
import p074T2.AbstractC0776a;
import p096b0.C1022o;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p128k.C1694s0;
import p131k2.C1744h;
import p134l2.C1768a;
import p134l2.C1769b;
import p134l2.C1770c;
import p134l2.C1772e;
import p139n.AbstractC1883a;
import p139n.AbstractC1884b;
import p139n.AbstractC1885c;
import p144o0.EnumC1906d;
import p146o2.InterfaceC1913a;
import p150p2.C1949h;
import p154q2.AbstractC1988d;
import p156r0.C2032i;
import p156r0.C2038o;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p162t0.InterfaceC2072b;
import p163t1.C2074b;
import p163t1.InterfaceC2076d;
import p170v1.C2111a;
import p172w0.InterfaceC2118b;
import p173w1.C2124f;
import p176x0.C2134b;
import p176x0.C2136d;
import p176x0.C2142j;
import p176x0.C2143k;
import p179y0.InterfaceC2159d;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: k2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1744h implements InterfaceC1743g, InterfaceC0483d, InterfaceC2072b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4813f;

    /* JADX INFO: renamed from: g */
    public Object f4814g;

    /* JADX INFO: renamed from: h */
    public Object f4815h;

    /* JADX INFO: renamed from: i */
    public Object f4816i;

    public /* synthetic */ C1744h() {
        this.f4813f = 3;
    }

    /* JADX INFO: renamed from: v */
    public static Bundle m3656v(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: y */
    public static void m3657y(InterfaceC1030g interfaceC1030g, final C1744h c1744h) {
        C1770c c1770c = C1770c.f4892d;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", (InterfaceC1035l) c1770c, (C0214f) null);
        if (c1744h != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c(c1744h) { // from class: l2.d

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1744h f4894g;

                {
                    this.f4894g = c1744h;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    Boolean bool;
                    switch (i3) {
                        case 0:
                            C1744h c1744h2 = this.f4894g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1744h2.m3659s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1429Y(th);
                            }
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            C1744h c1744h3 = this.f4894g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0657d) c1744h3.f4816i) == null) {
                                    throw new C1769b();
                                }
                                try {
                                    ((AbstractActivityC0657d) c1744h3.f4816i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C1744h.m3656v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1429Y(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            return;
                        case 2:
                            C1744h c1744h4 = this.f4894g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1744h4.m3662w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1772e) arrayList5.get(2), (C1768a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0776a.m1429Y(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            return;
                        case 3:
                            C1744h c1744h5 = this.f4894g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1744h5.m3664z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0776a.m1429Y(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        default:
                            C1744h c1744h6 = this.f4894g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1744h6.getClass();
                                ((Context) c1744h6.f4815h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0776a.m1429Y(th5);
                            }
                            c2186g.mo747f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", (InterfaceC1035l) c1770c, (C0214f) null);
        if (c1744h != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c(c1744h) { // from class: l2.d

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1744h f4894g;

                {
                    this.f4894g = c1744h;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    Boolean bool;
                    switch (i4) {
                        case 0:
                            C1744h c1744h2 = this.f4894g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1744h2.m3659s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1429Y(th);
                            }
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            C1744h c1744h3 = this.f4894g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0657d) c1744h3.f4816i) == null) {
                                    throw new C1769b();
                                }
                                try {
                                    ((AbstractActivityC0657d) c1744h3.f4816i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C1744h.m3656v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1429Y(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            return;
                        case 2:
                            C1744h c1744h4 = this.f4894g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1744h4.m3662w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1772e) arrayList5.get(2), (C1768a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0776a.m1429Y(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            return;
                        case 3:
                            C1744h c1744h5 = this.f4894g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1744h5.m3664z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0776a.m1429Y(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        default:
                            C1744h c1744h6 = this.f4894g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1744h6.getClass();
                                ((Context) c1744h6.f4815h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0776a.m1429Y(th5);
                            }
                            c2186g.mo747f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", (InterfaceC1035l) c1770c, (C0214f) null);
        if (c1744h != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c(c1744h) { // from class: l2.d

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1744h f4894g;

                {
                    this.f4894g = c1744h;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    Boolean bool;
                    switch (i5) {
                        case 0:
                            C1744h c1744h2 = this.f4894g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1744h2.m3659s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1429Y(th);
                            }
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            C1744h c1744h3 = this.f4894g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0657d) c1744h3.f4816i) == null) {
                                    throw new C1769b();
                                }
                                try {
                                    ((AbstractActivityC0657d) c1744h3.f4816i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C1744h.m3656v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1429Y(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            return;
                        case 2:
                            C1744h c1744h4 = this.f4894g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1744h4.m3662w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1772e) arrayList5.get(2), (C1768a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0776a.m1429Y(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            return;
                        case 3:
                            C1744h c1744h5 = this.f4894g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1744h5.m3664z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0776a.m1429Y(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        default:
                            C1744h c1744h6 = this.f4894g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1744h6.getClass();
                                ((Context) c1744h6.f4815h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0776a.m1429Y(th5);
                            }
                            c2186g.mo747f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", (InterfaceC1035l) c1770c, (C0214f) null);
        if (c1744h != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c(c1744h) { // from class: l2.d

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1744h f4894g;

                {
                    this.f4894g = c1744h;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    Boolean bool;
                    switch (i6) {
                        case 0:
                            C1744h c1744h2 = this.f4894g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1744h2.m3659s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1429Y(th);
                            }
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            C1744h c1744h3 = this.f4894g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0657d) c1744h3.f4816i) == null) {
                                    throw new C1769b();
                                }
                                try {
                                    ((AbstractActivityC0657d) c1744h3.f4816i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C1744h.m3656v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1429Y(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            return;
                        case 2:
                            C1744h c1744h4 = this.f4894g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1744h4.m3662w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1772e) arrayList5.get(2), (C1768a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0776a.m1429Y(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            return;
                        case 3:
                            C1744h c1744h5 = this.f4894g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1744h5.m3664z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0776a.m1429Y(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        default:
                            C1744h c1744h6 = this.f4894g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1744h6.getClass();
                                ((Context) c1744h6.f4815h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0776a.m1429Y(th5);
                            }
                            c2186g.mo747f(arrayList7);
                            return;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", (InterfaceC1035l) c1770c, (C0214f) null);
        if (c1744h == null) {
            c0271c5.m700p(null);
        } else {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c(c1744h) { // from class: l2.d

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1744h f4894g;

                {
                    this.f4894g = c1744h;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    Boolean bool;
                    switch (i7) {
                        case 0:
                            C1744h c1744h2 = this.f4894g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1744h2.m3659s((String) ((ArrayList) obj).get(0)));
                                break;
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1429Y(th);
                            }
                            c2186g.mo747f(arrayList);
                            return;
                        case 1:
                            C1744h c1744h3 = this.f4894g;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            String str = (String) arrayList3.get(0);
                            Map map = (Map) arrayList3.get(1);
                            try {
                                if (((AbstractActivityC0657d) c1744h3.f4816i) == null) {
                                    throw new C1769b();
                                }
                                try {
                                    ((AbstractActivityC0657d) c1744h3.f4816i).startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", C1744h.m3656v(map)));
                                    bool = Boolean.TRUE;
                                } catch (ActivityNotFoundException unused) {
                                    bool = Boolean.FALSE;
                                }
                                arrayList2.add(0, bool);
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1429Y(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            return;
                        case 2:
                            C1744h c1744h4 = this.f4894g;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1744h4.m3662w((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1772e) arrayList5.get(2), (C1768a) arrayList5.get(3)));
                                break;
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0776a.m1429Y(th3);
                            }
                            c2186g.mo747f(arrayList4);
                            return;
                        case 3:
                            C1744h c1744h5 = this.f4894g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, c1744h5.m3664z());
                                break;
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0776a.m1429Y(th4);
                            }
                            c2186g.mo747f(arrayList6);
                            return;
                        default:
                            C1744h c1744h6 = this.f4894g;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                c1744h6.getClass();
                                ((Context) c1744h6.f4815h).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                                break;
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0776a.m1429Y(th5);
                            }
                            c2186g.mo747f(arrayList7);
                            return;
                    }
                }
            });
        }
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: a */
    public void mo3632a(String str, String str2, C1745i c1745i) {
        m3660t(c1745i).edit().putString(str, str2).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: b */
    public C1736O mo3633b(String str, C1745i c1745i) {
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        if (!sharedPreferencesM3660t.contains(str)) {
            return null;
        }
        String string = sharedPreferencesM3660t.getString(str, "");
        AbstractC0011i.m23b(string);
        return string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") ? new C1736O(string, EnumC1734M.f4795h) : string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C1736O(null, EnumC1734M.f4794g) : new C1736O(null, EnumC1734M.f4796i);
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: c */
    public void mo3634c(String str, long j3, C1745i c1745i) {
        m3660t(c1745i).edit().putLong(str, j3).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: e */
    public void mo3635e(String str, List list, C1745i c1745i) {
        m3660t(c1745i).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((C2169d) this.f4816i).m4002c(list))).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: f */
    public List mo3636f(List list, C1745i c1745i) {
        Map<String, ?> all = m3660t(c1745i).getAll();
        AbstractC0011i.m25d(all, "preferences.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            AbstractC0011i.m25d(key, "it.key");
            if (AbstractC1733L.m3648b(key, entry.getValue(), list != null ? AbstractC1988d.m3822U(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC1988d.m3820S(linkedHashMap.keySet());
    }

    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    public Object mo384g(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) {
        Object objMo384g = ((InterfaceC0483d) this.f4814g).mo384g(new C0491l(interfaceC0484e, (C0542e) this.f4815h, (C1732K) this.f4816i), interfaceC2042d);
        return objMo384g == EnumC2064a.f5641f ? objMo384g : C1949h.f5410a;
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        switch (this.f4813f) {
            case 4:
                return new C2038o(new C0214f(1), new C0136g(1), (InterfaceC2118b) ((C0273E) this.f4814g).get(), (C2142j) ((C1694s0) this.f4815h).get(), (C2143k) ((C0271C) this.f4816i).get());
            default:
                return new C2136d((Context) ((C1022o) this.f4814g).f2897g, (InterfaceC2159d) ((InterfaceC1913a) this.f4815h).get(), (C2134b) ((C2169d) this.f4816i).get());
        }
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: h */
    public String mo3637h(String str, C1745i c1745i) {
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        if (sharedPreferencesM3660t.contains(str)) {
            return sharedPreferencesM3660t.getString(str, "");
        }
        return null;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: i */
    public Boolean mo3638i(String str, C1745i c1745i) {
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        if (sharedPreferencesM3660t.contains(str)) {
            return Boolean.valueOf(sharedPreferencesM3660t.getBoolean(str, true));
        }
        return null;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: j */
    public Map mo3639j(List list, C1745i c1745i) {
        Object value;
        Map<String, ?> all = m3660t(c1745i).getAll();
        AbstractC0011i.m25d(all, "preferences.all");
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (AbstractC1733L.m3648b(entry.getKey(), entry.getValue(), list != null ? AbstractC1988d.m3822U(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object objM3649c = AbstractC1733L.m3649c(value, (C2169d) this.f4816i);
                AbstractC0011i.m24c(objM3649c, "null cannot be cast to non-null type kotlin.Any");
                map.put(key, objM3649c);
            }
        }
        return map;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: k */
    public Double mo3640k(String str, C1745i c1745i) {
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        if (!sharedPreferencesM3660t.contains(str)) {
            return null;
        }
        Object objM3649c = AbstractC1733L.m3649c(sharedPreferencesM3660t.getString(str, ""), (C2169d) this.f4816i);
        AbstractC0011i.m24c(objM3649c, "null cannot be cast to non-null type kotlin.Double");
        return (Double) objM3649c;
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: l */
    public Long mo3641l(String str, C1745i c1745i) {
        long j3;
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        if (!sharedPreferencesM3660t.contains(str)) {
            return null;
        }
        try {
            j3 = sharedPreferencesM3660t.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j3 = sharedPreferencesM3660t.getInt(str, 0);
        }
        return Long.valueOf(j3);
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: m */
    public ArrayList mo3642m(String str, C1745i c1745i) {
        List list;
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        ArrayList arrayList = null;
        if (sharedPreferencesM3660t.contains(str)) {
            String string = sharedPreferencesM3660t.getString(str, "");
            AbstractC0011i.m23b(string);
            if (string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !string.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && (list = (List) AbstractC1733L.m3649c(sharedPreferencesM3660t.getString(str, ""), (C2169d) this.f4816i)) != null) {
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

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: n */
    public void mo3643n(String str, boolean z3, C1745i c1745i) {
        m3660t(c1745i).edit().putBoolean(str, z3).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: o */
    public void mo3644o(String str, double d3, C1745i c1745i) {
        m3660t(c1745i).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d3).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: p */
    public void mo3645p(String str, String str2, C1745i c1745i) {
        m3660t(c1745i).edit().putString(str, str2).apply();
    }

    @Override // p131k2.InterfaceC1743g
    /* JADX INFO: renamed from: q */
    public void mo3646q(List list, C1745i c1745i) {
        SharedPreferences sharedPreferencesM3660t = m3660t(c1745i);
        SharedPreferences.Editor editorEdit = sharedPreferencesM3660t.edit();
        AbstractC0011i.m25d(editorEdit, "preferences.edit()");
        Map<String, ?> all = sharedPreferencesM3660t.getAll();
        AbstractC0011i.m25d(all, "preferences.all");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (AbstractC1733L.m3648b(str, all.get(str), list != null ? AbstractC1988d.m3822U(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: r */
    public C2032i m3658r() {
        String strConcat = ((String) this.f4814g) == null ? " backendName" : "";
        if (((EnumC1906d) this.f4816i) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C2032i((String) this.f4814g, (byte[]) this.f4815h, (EnumC1906d) this.f4816i);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    /* JADX INFO: renamed from: s */
    public Boolean m3659s(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName componentNameResolveActivity = intent.resolveActivity(((Context) ((C0304q) this.f4814g).f665g).getPackageManager());
        return (componentNameResolveActivity == null ? null : componentNameResolveActivity.toShortString()) == null ? Boolean.FALSE : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(r3));
    }

    /* JADX INFO: renamed from: t */
    public SharedPreferences m3660t(C1745i c1745i) {
        String str = c1745i.f4817a;
        Context context = (Context) this.f4815h;
        if (str != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            AbstractC0011i.m25d(sharedPreferences, "{\n      context.getShare…ntext.MODE_PRIVATE)\n    }");
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        AbstractC0011i.m25d(sharedPreferences2, "{\n      PreferenceManage…references(context)\n    }");
        return sharedPreferences2;
    }

    /* JADX INFO: renamed from: u */
    public void m3661u(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f4815h;
        HashMap map2 = (HashMap) this.f4814g;
        C2124f c2124f = new C2124f(byteArrayOutputStream, map2, map, (C2111a) this.f4816i);
        InterfaceC2076d interfaceC2076d = (InterfaceC2076d) map2.get(obj.getClass());
        if (interfaceC2076d != null) {
            interfaceC2076d.mo742a(obj, c2124f);
        } else {
            throw new C2074b("No encoder for " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: w */
    public Boolean m3662w(String str, Boolean bool, C1772e c1772e, C1768a c1768a) {
        ActivityOptions activityOptionsM3760a;
        if (((AbstractActivityC0657d) this.f4816i) == null) {
            throw new C1769b();
        }
        Bundle bundleM3656v = m3656v(c1772e.f4897c);
        if (bool.booleanValue()) {
            Iterator it = c1772e.f4897c.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                    lowerCase.getClass();
                    switch (lowerCase) {
                    }
                } else {
                    Uri uri = Uri.parse(str);
                    AbstractActivityC0657d abstractActivityC0657d = (AbstractActivityC0657d) this.f4816i;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", c1768a.f4890a.booleanValue() ? 1 : 0);
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.putExtras(new Bundle());
                    intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                    int i3 = Build.VERSION.SDK_INT;
                    String strM3761a = AbstractC1884b.m3761a();
                    if (!TextUtils.isEmpty(strM3761a)) {
                        Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                        if (!bundleExtra.containsKey("Accept-Language")) {
                            bundleExtra.putString("Accept-Language", strM3761a);
                            intent.putExtra("com.android.browser.headers", bundleExtra);
                        }
                    }
                    if (i3 >= 34) {
                        activityOptionsM3760a = AbstractC1883a.m3760a();
                        AbstractC1885c.m3762a(activityOptionsM3760a, false);
                    } else {
                        activityOptionsM3760a = null;
                    }
                    Bundle bundle2 = activityOptionsM3760a != null ? activityOptionsM3760a.toBundle() : null;
                    intent.putExtra("com.android.browser.headers", bundleM3656v);
                    try {
                        intent.setData(uri);
                        abstractActivityC0657d.startActivity(intent, bundle2);
                        return Boolean.TRUE;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
            }
        }
        AbstractActivityC0657d abstractActivityC0657d2 = (AbstractActivityC0657d) this.f4816i;
        boolean zBooleanValue = c1772e.f4895a.booleanValue();
        boolean zBooleanValue2 = c1772e.f4896b.booleanValue();
        int i4 = WebViewActivity.f4123j;
        try {
            ((AbstractActivityC0657d) this.f4816i).startActivity(new Intent(abstractActivityC0657d2, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", zBooleanValue).putExtra("enableDomStorage", zBooleanValue2).putExtra("com.android.browser.headers", bundleM3656v));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m3663x(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f4814g = str;
    }

    /* JADX INFO: renamed from: z */
    public Boolean m3664z() {
        String str;
        List listEmptyList = Collections.emptyList();
        PackageManager packageManager = ((Context) this.f4815h).getPackageManager();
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

    public /* synthetic */ C1744h(Object obj, Object obj2, Object obj3, int i3) {
        this.f4813f = i3;
        this.f4814g = obj;
        this.f4815h = obj2;
        this.f4816i = obj3;
    }

    public C1744h(Context context) {
        this.f4813f = 2;
        C0304q c0304q = new C0304q(17, context);
        this.f4815h = context;
        this.f4814g = c0304q;
    }

    public C1744h(InterfaceC1030g interfaceC1030g, Context context, C2169d c2169d) {
        this.f4813f = 0;
        AbstractC0011i.m26e(interfaceC1030g, "messenger");
        AbstractC0011i.m26e(context, "context");
        this.f4814g = interfaceC1030g;
        this.f4815h = context;
        this.f4816i = c2169d;
        try {
            InterfaceC1743g.f4812d.getClass();
            C1742f.m3655b(interfaceC1030g, this, "shared_preferences");
        } catch (Exception e) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e);
        }
    }
}
