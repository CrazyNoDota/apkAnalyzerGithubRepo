package M0;

import A2.e;
import A2.i;
import B.A;
import B.B;
import F0.u;
import G0.f;
import G0.o;
import I1.C;
import I1.E;
import I2.AbstractC0045a;
import I2.AbstractC0062s;
import N2.AbstractC0095a;
import W0.d;
import W0.h;
import W0.j;
import W0.k;
import W0.m;
import W0.q;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.DownloadListener;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.datastore.preferences.protobuf.C0143g;
import b2.c;
import b2.g;
import b2.l;
import i2.C0372b;
import i2.C0382l;
import i2.C0396z;
import i2.EnumC0381k;
import i2.EnumC0390t;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k.d0;
import kz.oigroup.sapar.R;
import m0.C0540a;
import m0.C0547h;
import m0.n;
import m2.C0575b;
import m2.C0577d;
import m2.C0580g;
import m2.C0584k;
import m2.C0588o;
import n1.InterfaceC0604a;
import p2.C0636f;
import p2.C0638h;
import r2.C0671e;
import r2.InterfaceC0670d;
import r2.InterfaceC0672f;
import t.C0681c;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f1141a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f1142b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f1143c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f1144d;
    public static Context e;

    public a() {
        new ConcurrentHashMap();
    }

    public static void A(g gVar, final C0577d c0577d) {
        i.e(gVar, "binaryMessenger");
        C0636f c0636f = C0580g.f4983b;
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (l) c0636f.a(), (f) null);
        if (c0577d != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.e
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    switch (i3) {
                        case 0:
                            C0577d c0577d2 = c0577d;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c0577d2.f();
                                Object objE = c0577d2.e(jLongValue);
                                if (objE instanceof e0) {
                                    ((e0) objE).destroy();
                                }
                                c0577d2.f4964d.remove(l3);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        default:
                            C0577d c0577d3 = c0577d;
                            try {
                                c0577d3.f4962b.clear();
                                c0577d3.f4963c.clear();
                                c0577d3.f4964d.clear();
                                c0577d3.f4965f.clear();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", (l) c0636f.a(), (f) null);
        if (c0577d == null) {
            c4.p(null);
        } else {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.e
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    switch (i4) {
                        case 0:
                            C0577d c0577d2 = c0577d;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c0577d2.f();
                                Object objE = c0577d2.e(jLongValue);
                                if (objE instanceof e0) {
                                    ((e0) objE).destroy();
                                }
                                c0577d2.f4964d.remove(l3);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        default:
                            C0577d c0577d3 = c0577d;
                            try {
                                c0577d3.f4962b.clear();
                                c0577d3.f4963c.clear();
                                c0577d3.f4964d.clear();
                                c0577d3.f4965f.clear();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                    }
                }
            });
        }
    }

    public static void B(g gVar, final C0584k c0584k) {
        E e3;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0584k == null || (e3 = c0584k.f4989a) == null) ? new C0575b() : e3.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel", c0575b, (f) null);
        if (c0584k != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.z
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i3) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0584k2.getClass();
                                clientCertRequest.cancel();
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0584k3.getClass();
                                clientCertRequest2.ignore();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0584k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore", c0575b, (f) null);
        if (c0584k != null) {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.z
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i4) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0584k2.getClass();
                                clientCertRequest.cancel();
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0584k3.getClass();
                                clientCertRequest2.ignore();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0584k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed", c0575b, (f) null);
        if (c0584k == null) {
            c5.p(null);
        } else {
            final int i5 = 2;
            c5.p(new c() { // from class: m2.z
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i5) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c0584k2.getClass();
                                clientCertRequest.cancel();
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c0584k3.getClass();
                                clientCertRequest2.ignore();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c0584k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        }
    }

    public static void C(g gVar, final C0588o c0588o) {
        E e3;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0588o == null || (e3 = c0588o.f5001a) == null) ? new C0575b() : e3.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", c0575b, (f) null);
        if (c0588o != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i3) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", c0575b, (f) null);
        if (c0588o != null) {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i4) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", c0575b, (f) null);
        if (c0588o != null) {
            final int i5 = 2;
            c5.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i5) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled", c0575b, (f) null);
        if (c0588o != null) {
            final int i6 = 3;
            c6.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i6) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        C c7 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled", c0575b, (f) null);
        if (c0588o != null) {
            final int i7 = 4;
            c7.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i7) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        C c8 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode", c0575b, (f) null);
        if (c0588o == null) {
            c8.p(null);
        } else {
            final int i8 = 5;
            c8.p(new c() { // from class: m2.I
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i8) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0588o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            A2.i.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0588o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listX2 = M0.a.v(null);
                                break;
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(new c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listX4 = M0.a.v(null);
                                break;
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            return;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listX5 = M0.a.v(null);
                                break;
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            return;
                        default:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC0598y enumC0598y = (EnumC0598y) obj14;
                            try {
                                c0588o7.getClass();
                                int iOrdinal = enumC0598y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC0598y enumC0598y2 = EnumC0598y.f5025g;
                                    c0588o7.f5001a.getClass();
                                    throw new IllegalArgumentException(enumC0598y2 + " doesn't represent a native value.");
                                }
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            return;
                    }
                }
            });
        }
    }

    public static void D(g gVar, final C0584k c0584k) {
        E e3;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0584k == null || (e3 = c0584k.f4989a) == null) ? new C0575b() : e3.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword", c0575b, (f) null);
        if (c0584k != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.E
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i3) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0584k3.getClass();
                                httpAuthHandler2.cancel();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0584k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel", c0575b, (f) null);
        if (c0584k != null) {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.E
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i4) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0584k3.getClass();
                                httpAuthHandler2.cancel();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0584k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed", c0575b, (f) null);
        if (c0584k == null) {
            c5.p(null);
        } else {
            final int i5 = 2;
            c5.p(new c() { // from class: m2.E
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i5) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0584k3.getClass();
                                httpAuthHandler2.cancel();
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        default:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0584k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        }
    }

    public static void E(g gVar, final C0584k c0584k) {
        E e3;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0584k == null || (e3 = c0584k.f4989a) == null) ? new C0575b() : e3.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", c0575b, (f) null);
        if (c0584k != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i3) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", c0575b, (f) null);
        if (c0584k != null) {
            final int i4 = 2;
            c4.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i4) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", c0575b, (f) null);
        if (c0584k != null) {
            final int i5 = 6;
            c5.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i5) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", c0575b, (f) null);
        if (c0584k != null) {
            final int i6 = 7;
            c6.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i6) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        C c7 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", c0575b, (f) null);
        if (c0584k != null) {
            final int i7 = 8;
            c7.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i7) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        C c8 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", c0575b, (f) null);
        if (c0584k != null) {
            final int i8 = 9;
            c8.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i8) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c8.p(null);
        }
        C c9 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", c0575b, (f) null);
        if (c0584k != null) {
            final int i9 = 10;
            c9.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i9) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c9.p(null);
        }
        C c10 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", c0575b, (f) null);
        if (c0584k != null) {
            final int i10 = 12;
            c10.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i10) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c10.p(null);
        }
        C c11 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", c0575b, (f) null);
        if (c0584k != null) {
            final int i11 = 13;
            c11.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i11) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c11.p(null);
        }
        C c12 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", c0575b, (f) null);
        if (c0584k != null) {
            final int i12 = 14;
            c12.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i12) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c12.p(null);
        }
        C c13 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", c0575b, (f) null);
        if (c0584k != null) {
            final int i13 = 11;
            c13.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i13) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c13.p(null);
        }
        C c14 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", c0575b, (f) null);
        if (c0584k != null) {
            final int i14 = 15;
            c14.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i14) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c14.p(null);
        }
        C c15 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", c0575b, (f) null);
        if (c0584k != null) {
            final int i15 = 16;
            c15.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i15) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c15.p(null);
        }
        C c16 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", c0575b, (f) null);
        if (c0584k != null) {
            final int i16 = 17;
            c16.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i16) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c16.p(null);
        }
        C c17 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", c0575b, (f) null);
        if (c0584k != null) {
            final int i17 = 18;
            c17.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i17) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c17.p(null);
        }
        C c18 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", c0575b, (f) null);
        if (c0584k != null) {
            final int i18 = 19;
            c18.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i18) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c18.p(null);
        }
        C c19 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", c0575b, (f) null);
        if (c0584k != null) {
            final int i19 = 20;
            c19.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i19) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c19.p(null);
        }
        C c20 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", c0575b, (f) null);
        if (c0584k != null) {
            final int i20 = 21;
            c20.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i20) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c20.p(null);
        }
        C c21 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", c0575b, (f) null);
        if (c0584k != null) {
            final int i21 = 22;
            c21.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i21) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c21.p(null);
        }
        C c22 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", c0575b, (f) null);
        if (c0584k != null) {
            final int i22 = 1;
            c22.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i22) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c22.p(null);
        }
        C c23 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", c0575b, (f) null);
        if (c0584k != null) {
            final int i23 = 3;
            c23.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i23) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c23.p(null);
        }
        C c24 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", c0575b, (f) null);
        if (c0584k != null) {
            final int i24 = 4;
            c24.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i24) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        } else {
            c24.p(null);
        }
        C c25 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", c0575b, (f) null);
        if (c0584k == null) {
            c25.p(null);
        } else {
            final int i25 = 5;
            c25.p(new c() { // from class: m2.M
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    List listX18;
                    List listX19;
                    List listX20;
                    List listX21;
                    List listX22;
                    switch (i25) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), c0584k2.a());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0584k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k4.f4989a.f520h).a(((Long) obj5).longValue(), webView2.getSettings());
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            V v3 = (V) list3.get(1);
                            try {
                                c0584k5.getClass();
                                webView3.setWebChromeClient(v3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0584k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0584k7.getClass();
                                webView5.destroy();
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0584k c0584k8 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            A2.i.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0584k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0584k c0584k9 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0584k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0584k c0584k10 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            A2.i.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0584k10.getClass();
                                webView8.loadUrl(str9, map);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0584k c0584k11 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            A2.i.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0584k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0584k c0584k12 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            A2.i.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0584k12.getClass();
                                listX11 = M0.a.v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0584k c0584k13 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0584k13.getClass();
                                webView11.goForward();
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0584k c0584k14 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            A2.i.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0584k14.getClass();
                                listX13 = M0.a.v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0584k c0584k15 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0584k15.getClass();
                                listX14 = M0.a.v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0584k c0584k16 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            A2.i.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0584k16.getClass();
                                webView14.goBack();
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0584k c0584k17 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0584k17.getClass();
                                webView15.reload();
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        case 16:
                            C0584k c0584k18 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            A2.i.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            A2.i.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0584k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                        case 17:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0556B c0556b = new C0556B(gVar2, 1);
                            c0584k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0587n(c0556b, 1));
                            break;
                        case 18:
                            C0584k c0584k19 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0584k19.getClass();
                                listX18 = M0.a.v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listX18 = T2.a.X(th18);
                            }
                            gVar2.f(listX18);
                            break;
                        case 19:
                            C0584k c0584k20 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0584k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listX19 = M0.a.v(null);
                            } catch (Throwable th19) {
                                listX19 = T2.a.X(th19);
                            }
                            gVar2.f(listX19);
                            break;
                        case 20:
                            C0584k c0584k21 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0584k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listX20 = M0.a.v(null);
                            } catch (Throwable th20) {
                                listX20 = T2.a.X(th20);
                            }
                            gVar2.f(listX20);
                            break;
                        case 21:
                            C0584k c0584k22 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            A2.i.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            A2.i.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0596w c0596w = (C0596w) obj34;
                            try {
                                c0584k22.getClass();
                                webView19.addJavascriptInterface(c0596w, c0596w.f5021a);
                                listX21 = M0.a.v(null);
                            } catch (Throwable th21) {
                                listX21 = T2.a.X(th21);
                            }
                            gVar2.f(listX21);
                            break;
                        default:
                            C0584k c0584k23 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            A2.i.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0584k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listX22 = M0.a.v(null);
                            } catch (Throwable th22) {
                                listX22 = T2.a.X(th22);
                            }
                            gVar2.f(listX22);
                            break;
                    }
                }
            });
        }
    }

    public static boolean F(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void G(p pVar, AbstractC0045a abstractC0045a, AbstractC0045a abstractC0045a2) {
        try {
            AbstractC0095a.h(u(((t2.b) pVar).c(abstractC0045a, abstractC0045a2)), C0638h.f5170a, null);
        } catch (Throwable th) {
            abstractC0045a2.m(T2.a.l(th));
            throw th;
        }
    }

    public static EnumC0390t H(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3541555) {
            if (iHashCode == 100343516) {
                str.equals("inapp");
            }
        } else if (str.equals("subs")) {
            return EnumC0390t.f3693h;
        }
        return EnumC0390t.f3692g;
    }

    public static ArrayList I(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0396z c0396z = (C0396z) it.next();
            C0540a c0540a = new C0540a();
            c0540a.f4745a = c0396z.f3724a;
            String strJ = J(c0396z.f3725b);
            c0540a.f4746b = strJ;
            if ("first_party".equals(strJ)) {
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }
            if (c0540a.f4745a == null) {
                throw new IllegalArgumentException("Product id must be provided.");
            }
            if (c0540a.f4746b == null) {
                throw new IllegalArgumentException("Product type must be provided.");
            }
            arrayList.add(new n(c0540a));
        }
        return arrayList;
    }

    public static String J(EnumC0390t enumC0390t) {
        int iOrdinal = enumC0390t.ordinal();
        if (iOrdinal == 0) {
            return "inapp";
        }
        if (iOrdinal == 1) {
            return "subs";
        }
        throw new C0372b("UNKNOWN_TYPE", "Unknown product type: " + enumC0390t, null);
    }

    public static final boolean K(String str, z2.a aVar) {
        try {
            boolean zBooleanValue = ((Boolean) aVar.a()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static ArrayList L(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static Object M(h hVar) throws ExecutionException {
        if (hVar.f()) {
            return hVar.c();
        }
        if (((q) hVar).f1917d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(hVar.b());
    }

    public static void a(Throwable th, Throwable th2) {
        i.e(th, "<this>");
        i.e(th2, "exception");
        if (th != th2) {
            Integer num = v2.a.f5476a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = u2.a.f5460a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static Object b(h hVar) throws InterruptedException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        o.e();
        o.g(hVar, "Task must not be null");
        if (hVar.e()) {
            return M(hVar);
        }
        k kVar = new k();
        W0.o oVar = j.f1902b;
        hVar.a(oVar, kVar);
        q qVar = (q) hVar;
        m mVar = new m(oVar, (d) kVar);
        u uVar = qVar.f1915b;
        uVar.e(mVar);
        qVar.p();
        uVar.e(new m(oVar, (W0.b) kVar));
        qVar.p();
        kVar.f1903f.await();
        return M(hVar);
    }

    public static Object c(q qVar, long j3, TimeUnit timeUnit) throws TimeoutException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        o.e();
        o.g(qVar, "Task must not be null");
        o.g(timeUnit, "TimeUnit must not be null");
        if (qVar.e()) {
            return M(qVar);
        }
        k kVar = new k();
        W0.o oVar = j.f1902b;
        qVar.a(oVar, kVar);
        m mVar = new m(oVar, (d) kVar);
        u uVar = qVar.f1915b;
        uVar.e(mVar);
        qVar.p();
        uVar.e(new m(oVar, (W0.b) kVar));
        qVar.p();
        if (kVar.f1903f.await(j3, timeUnit)) {
            return M(qVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static q d(Executor executor, Callable callable) {
        o.g(executor, "Executor must not be null");
        q qVar = new q();
        executor.execute(new C0.j(qVar, 9, callable));
        return qVar;
    }

    public static void e(int i3) {
        if (new E2.c(2, 36, 1).g(i3)) {
            return;
        }
        StringBuilder sbD = d0.d(i3, "radix ", " was not in valid range ");
        sbD.append(new E2.c(2, 36, 1));
        throw new IllegalArgumentException(sbD.toString());
    }

    public static boolean k(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = B.f28a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = A.f24d;
        A a3 = (A) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (a3 == null) {
            a3 = new A();
            a3.f25a = null;
            a3.f26b = null;
            a3.f27c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, a3);
        }
        WeakReference weakReference2 = a3.f27c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        a3.f27c = new WeakReference(keyEvent);
        if (a3.f26b == null) {
            a3.f26b = new SparseArray();
        }
        SparseArray sparseArray = a3.f26b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static boolean l(Method method, e eVar) {
        Class clsA = eVar.a();
        i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(clsA);
    }

    public static R2.b n(String str) {
        byte[] bytes = str.getBytes(H2.a.f462a);
        i.d(bytes, "this as java.lang.String).getBytes(charset)");
        R2.b bVar = new R2.b(bytes);
        bVar.f1572h = str;
        return bVar;
    }

    public static String o(C0143g c0143g) {
        StringBuilder sb = new StringBuilder(c0143g.size());
        for (int i3 = 0; i3 < c0143g.size(); i3++) {
            byte bG = c0143g.g(i3);
            if (bG == 34) {
                sb.append("\\\"");
            } else if (bG == 39) {
                sb.append("\\'");
            } else if (bG != 92) {
                switch (bG) {
                    case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case M.k.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bG < 32 || bG > 126) {
                            sb.append('\\');
                            sb.append((char) (((bG >>> 6) & 3) + 48));
                            sb.append((char) (((bG >>> 3) & 7) + 48));
                            sb.append((char) ((bG & 7) + 48));
                        } else {
                            sb.append((char) bG);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static InvocationHandler p() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
                throw new RuntimeException(e3);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static q r(Object obj) {
        q qVar = new q();
        qVar.m(obj);
        return qVar;
    }

    public static C0382l s(C0547h c0547h) {
        EnumC0381k enumC0381k;
        int i3 = c0547h.f4788a;
        if (i3 != 12) {
            enumC0381k = EnumC0381k.f3663o;
            switch (i3) {
                case -2:
                    enumC0381k = EnumC0381k.f3655g;
                    break;
                case -1:
                    enumC0381k = EnumC0381k.f3656h;
                    break;
                case 0:
                    enumC0381k = EnumC0381k.f3657i;
                    break;
                case 1:
                    enumC0381k = EnumC0381k.f3658j;
                    break;
                case 2:
                    enumC0381k = EnumC0381k.f3659k;
                    break;
                case 3:
                    enumC0381k = EnumC0381k.f3660l;
                    break;
                case 4:
                    enumC0381k = EnumC0381k.f3661m;
                    break;
                case 5:
                    enumC0381k = EnumC0381k.f3662n;
                    break;
                case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                    enumC0381k = EnumC0381k.f3664p;
                    break;
                case M.k.BYTES_FIELD_NUMBER /* 8 */:
                    enumC0381k = EnumC0381k.f3665q;
                    break;
            }
        } else {
            enumC0381k = EnumC0381k.f3666r;
        }
        String str = c0547h.f4789b;
        C0382l c0382l = new C0382l();
        c0382l.f3669a = enumC0381k;
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"debugMessage\" is null.");
        }
        c0382l.f3670b = str;
        return c0382l;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ae A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List t(java.util.List r21) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.a.t(java.util.List):java.util.List");
    }

    public static InterfaceC0670d u(InterfaceC0670d interfaceC0670d) {
        i.e(interfaceC0670d, "<this>");
        t2.b bVar = interfaceC0670d instanceof t2.b ? (t2.b) interfaceC0670d : null;
        if (bVar == null) {
            return interfaceC0670d;
        }
        InterfaceC0670d interfaceC0670d2 = bVar.f5410h;
        if (interfaceC0670d2 != null) {
            return interfaceC0670d2;
        }
        InterfaceC0672f interfaceC0672f = (InterfaceC0672f) bVar.h().n(C0671e.f5372f);
        InterfaceC0670d hVar = interfaceC0672f != null ? new N2.h((AbstractC0062s) interfaceC0672f, bVar) : bVar;
        bVar.f5410h = hVar;
        return hVar;
    }

    public static List v(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static void w(String str, Bundle bundle) {
        try {
            m1.g.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e3) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e3);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e4) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e4);
                }
            }
            String str2 = C.k.z(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            m1.g gVarD = m1.g.d();
            gVarD.a();
            if (gVarD.f4866d.a(InterfaceC0604a.class) != null) {
                throw new ClassCastException();
            }
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static String x(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i3 = 0; i3 < str.length(); i3++) {
            sb.append(str.charAt(i3));
            if (str2.length() > i3) {
                sb.append(str2.charAt(i3));
            }
        }
        return sb.toString();
    }

    public static void z(S1.c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", S1.c.class).invoke(null, cVar);
        } catch (Exception e3) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e3);
        }
    }

    public abstract Typeface f(Context context, C0681c c0681c, Resources resources, int i3);

    public abstract Typeface g(Context context, y.g[] gVarArr, int i3);

    public Typeface h(Context context, InputStream inputStream) {
        File fileW = T2.a.w(context);
        if (fileW == null) {
            return null;
        }
        try {
            if (T2.a.j(fileW, inputStream)) {
                return Typeface.createFromFile(fileW.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileW.delete();
        }
    }

    public Typeface i(Context context, Resources resources, int i3, String str, int i4) {
        File fileW = T2.a.w(context);
        if (fileW == null) {
            return null;
        }
        try {
            if (T2.a.i(fileW, resources, i3)) {
                return Typeface.createFromFile(fileW.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileW.delete();
        }
    }

    public abstract String j(byte[] bArr, int i3, int i4);

    public abstract int m(String str, byte[] bArr, int i3, int i4);

    public y.g q(y.g[] gVarArr, int i3) {
        new f(21);
        int i4 = (i3 & 1) == 0 ? 400 : 700;
        boolean z3 = (i3 & 2) != 0;
        y.g gVar = null;
        int i5 = Integer.MAX_VALUE;
        for (y.g gVar2 : gVarArr) {
            int iAbs = (Math.abs(gVar2.f5554c - i4) * 2) + (gVar2.f5555d == z3 ? 0 : 1);
            if (gVar == null || i5 > iAbs) {
                gVar = gVar2;
                i5 = iAbs;
            }
        }
        return gVar;
    }

    public abstract int y(byte[] bArr, int i3, int i4);
}
