package p046M0;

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
import androidx.datastore.preferences.protobuf.C0930g;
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
import kz.oigroup.sapar.R;
import p003A2.AbstractC0011i;
import p003A2.C0007e;
import p004B.AbstractC0024B;
import p004B.C0023A;
import p008C.C0087k;
import p009C0.RunnableC0104j;
import p019E2.C0164c;
import p021F0.C0186u;
import p024G0.AbstractC0223o;
import p024G0.C0214f;
import p030H2.AbstractC0250a;
import p033I1.C0271C;
import p033I1.C0273E;
import p034I2.AbstractC0339a;
import p034I2.AbstractC0370s;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p052N2.C0560h;
import p067R2.C0681b;
import p069S1.C0704c;
import p074T2.AbstractC0776a;
import p081W0.AbstractC0804h;
import p081W0.AbstractC0806j;
import p081W0.C0807k;
import p081W0.C0809m;
import p081W0.C0813q;
import p081W0.ExecutorC0811o;
import p081W0.InterfaceC0798b;
import p081W0.InterfaceC0800d;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p123i2.C1427b;
import p123i2.C1437l;
import p123i2.C1451z;
import p123i2.EnumC1436k;
import p123i2.EnumC1445t;
import p128k.AbstractC1664d0;
import p136m0.C1793a;
import p136m0.C1800h;
import p136m0.C1806n;
import p137m1.C1825g;
import p138m2.C1854b;
import p138m2.C1858d;
import p138m2.C1863g;
import p138m2.C1867k;
import p138m2.C1871o;
import p141n1.InterfaceC1887a;
import p150p2.C1947f;
import p150p2.C1949h;
import p157r2.C2043e;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2044f;
import p161t.C2067c;
import p164t2.AbstractC2081b;
import p168u2.AbstractC2103a;
import p171v2.AbstractC2116a;
import p178y.C2153g;
import p183z1.C2186g;
import p184z2.InterfaceC2188a;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0511a {

    /* JADX INFO: renamed from: a */
    public static Context f1189a = null;

    /* JADX INFO: renamed from: b */
    public static Boolean f1190b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f1191c = false;

    /* JADX INFO: renamed from: d */
    public static Method f1192d;

    /* JADX INFO: renamed from: e */
    public static Context f1193e;

    public AbstractC0511a() {
        new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: A */
    public static void m1010A(InterfaceC1030g interfaceC1030g, final C1858d c1858d) {
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        C1947f c1947f = C1863g.f5216b;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (InterfaceC1035l) c1947f.m3808a(), (C0214f) null);
        if (c1858d != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.e
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    switch (i3) {
                        case 0:
                            C1858d c1858d2 = c1858d;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c1858d2.m3756f();
                                Object objM3755e = c1858d2.m3755e(jLongValue);
                                if (objM3755e instanceof C1861e0) {
                                    ((C1861e0) objM3755e).destroy();
                                }
                                c1858d2.f5196d.remove(l3);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        default:
                            C1858d c1858d3 = c1858d;
                            try {
                                c1858d3.f5194b.clear();
                                c1858d3.f5195c.clear();
                                c1858d3.f5196d.clear();
                                c1858d3.f5198f.clear();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", (InterfaceC1035l) c1947f.m3808a(), (C0214f) null);
        if (c1858d == null) {
            c0271c2.m700p(null);
        } else {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.e
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    switch (i4) {
                        case 0:
                            C1858d c1858d2 = c1858d;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l3 = (Long) obj2;
                            long jLongValue = l3.longValue();
                            try {
                                c1858d2.m3756f();
                                Object objM3755e = c1858d2.m3755e(jLongValue);
                                if (objM3755e instanceof C1861e0) {
                                    ((C1861e0) objM3755e).destroy();
                                }
                                c1858d2.f5196d.remove(l3);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        default:
                            C1858d c1858d3 = c1858d;
                            try {
                                c1858d3.f5194b.clear();
                                c1858d3.f5195c.clear();
                                c1858d3.f5196d.clear();
                                c1858d3.f5198f.clear();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m1011B(InterfaceC1030g interfaceC1030g, final C1867k c1867k) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1867k == null || (c0273e = c1867k.f5222a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.z
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i3) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c1867k2.getClass();
                                clientCertRequest.cancel();
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c1867k3.getClass();
                                clientCertRequest2.ignore();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c1867k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.z
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i4) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c1867k2.getClass();
                                clientCertRequest.cancel();
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c1867k3.getClass();
                                clientCertRequest2.ignore();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c1867k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed", c1854b, (C0214f) null);
        if (c1867k == null) {
            c0271c3.m700p(null);
        } else {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.z
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i5) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj2;
                            try {
                                c1867k2.getClass();
                                clientCertRequest.cancel();
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj3;
                            try {
                                c1867k3.getClass();
                                clientCertRequest2.ignore();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj6;
                            try {
                                c1867k4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m1012C(InterfaceC1030g interfaceC1030g, final C1871o c1871o) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1871o == null || (c0273e = c1871o.f5234a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i3) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i4) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i5) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i6) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i7) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode", c1854b, (C0214f) null);
        if (c1871o == null) {
            c0271c6.m700p(null);
        } else {
            final int i8 = 5;
            c0271c6.m700p(new InterfaceC1026c() { // from class: m2.I
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i8) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c1871o2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c1871o3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(new C1857c0(view3.getScrollX(), view3.getScrollY()));
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj9 = list3.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj9;
                            Object obj10 = list3.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o5.getClass();
                                view4.setVerticalScrollBarEnabled(zBooleanValue);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            return;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj11 = list4.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj11;
                            Object obj12 = list4.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o6.getClass();
                                view5.setHorizontalScrollBarEnabled(zBooleanValue2);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            return;
                        default:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj13 = list5.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj13;
                            Object obj14 = list5.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC1881y enumC1881y = (EnumC1881y) obj14;
                            try {
                                c1871o7.getClass();
                                int iOrdinal = enumC1881y.ordinal();
                                if (iOrdinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (iOrdinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (iOrdinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (iOrdinal == 3) {
                                    EnumC1881y enumC1881y2 = EnumC1881y.f5258g;
                                    c1871o7.f5234a.getClass();
                                    throw new IllegalArgumentException(enumC1881y2 + " doesn't represent a native value.");
                                }
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            return;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m1013D(InterfaceC1030g interfaceC1030g, final C1867k c1867k) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1867k == null || (c0273e = c1867k.f5222a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.E
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i3) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c1867k3.getClass();
                                httpAuthHandler2.cancel();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1867k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.E
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i4) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c1867k3.getClass();
                                httpAuthHandler2.cancel();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1867k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed", c1854b, (C0214f) null);
        if (c1867k == null) {
            c0271c3.m700p(null);
        } else {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.E
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i5) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c1867k3.getClass();
                                httpAuthHandler2.cancel();
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        default:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1867k4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m1014E(InterfaceC1030g interfaceC1030g, final C1867k c1867k) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1867k == null || (c0273e = c1867k.f5222a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i3) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i4 = 2;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i4) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i5 = 6;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i5) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i6 = 7;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i6) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i7 = 8;
            c0271c5.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i7) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i8 = 9;
            c0271c6.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i8) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i9 = 10;
            c0271c7.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i9) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c7.m700p(null);
        }
        C0271C c0271c8 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i10 = 12;
            c0271c8.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i10) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c8.m700p(null);
        }
        C0271C c0271c9 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i11 = 13;
            c0271c9.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i11) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c9.m700p(null);
        }
        C0271C c0271c10 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i12 = 14;
            c0271c10.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i12) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c10.m700p(null);
        }
        C0271C c0271c11 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i13 = 11;
            c0271c11.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i13) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c11.m700p(null);
        }
        C0271C c0271c12 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i14 = 15;
            c0271c12.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i14) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c12.m700p(null);
        }
        C0271C c0271c13 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i15 = 16;
            c0271c13.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i15) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c13.m700p(null);
        }
        C0271C c0271c14 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i16 = 17;
            c0271c14.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i16) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c14.m700p(null);
        }
        C0271C c0271c15 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i17 = 18;
            c0271c15.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i17) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c15.m700p(null);
        }
        C0271C c0271c16 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i18 = 19;
            c0271c16.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i18) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c16.m700p(null);
        }
        C0271C c0271c17 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i19 = 20;
            c0271c17.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i19) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c17.m700p(null);
        }
        C0271C c0271c18 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i20 = 21;
            c0271c18.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i20) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c18.m700p(null);
        }
        C0271C c0271c19 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i21 = 22;
            c0271c19.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i21) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c19.m700p(null);
        }
        C0271C c0271c20 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i22 = 1;
            c0271c20.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i22) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c20.m700p(null);
        }
        C0271C c0271c21 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i23 = 3;
            c0271c21.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i23) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c21.m700p(null);
        }
        C0271C c0271c22 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i24 = 4;
            c0271c22.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i24) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        } else {
            c0271c22.m700p(null);
        }
        C0271C c0271c23 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", c1854b, (C0214f) null);
        if (c1867k == null) {
            c0271c23.m700p(null);
        } else {
            final int i25 = 5;
            c0271c23.m700p(new InterfaceC1026c() { // from class: m2.M
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    List listM1428X18;
                    List listM1428X19;
                    List listM1428X20;
                    List listM1428X21;
                    List listM1428X22;
                    switch (i25) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), c1867k2.m3758a());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c1867k3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k4.f5222a.f554h).m3751a(((Long) obj5).longValue(), webView2.getSettings());
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            C1847V c1847v = (C1847V) list3.get(1);
                            try {
                                c1867k5.getClass();
                                webView3.setWebChromeClient(c1847v);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c1867k6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c1867k7.getClass();
                                webView5.destroy();
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1867k c1867k8 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c1867k8.getClass();
                                webView6.loadData(str, str2, str3);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1867k c1867k9 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c1867k9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1867k c1867k10 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c1867k10.getClass();
                                webView8.loadUrl(str9, map);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1867k c1867k11 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c1867k11.getClass();
                                webView9.postUrl(str10, bArr);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1867k c1867k12 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c1867k12.getClass();
                                listM1428X11 = AbstractC0511a.m1037v(webView10.getUrl());
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1867k c1867k13 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c1867k13.getClass();
                                webView11.goForward();
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1867k c1867k14 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c1867k14.getClass();
                                listM1428X13 = AbstractC0511a.m1037v(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1867k c1867k15 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c1867k15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1867k c1867k16 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c1867k16.getClass();
                                webView14.goBack();
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1867k c1867k17 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c1867k17.getClass();
                                webView15.reload();
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        case 16:
                            C1867k c1867k18 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c1867k18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                        case 17:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C1828B c1828b = new C1828B(c2186g, 1);
                            c1867k.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C1870n(c1828b, 1));
                            break;
                        case 18:
                            C1867k c1867k19 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c1867k19.getClass();
                                listM1428X18 = AbstractC0511a.m1037v(webView17.getTitle());
                            } catch (Throwable th18) {
                                listM1428X18 = AbstractC0776a.m1428X(th18);
                            }
                            c2186g.mo747f(listM1428X18);
                            break;
                        case 19:
                            C1867k c1867k20 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c1867k20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listM1428X19 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th19) {
                                listM1428X19 = AbstractC0776a.m1428X(th19);
                            }
                            c2186g.mo747f(listM1428X19);
                            break;
                        case 20:
                            C1867k c1867k21 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c1867k21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listM1428X20 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th20) {
                                listM1428X20 = AbstractC0776a.m1428X(th20);
                            }
                            c2186g.mo747f(listM1428X20);
                            break;
                        case 21:
                            C1867k c1867k22 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C1879w c1879w = (C1879w) obj34;
                            try {
                                c1867k22.getClass();
                                webView19.addJavascriptInterface(c1879w, c1879w.f5254a);
                                listM1428X21 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th21) {
                                listM1428X21 = AbstractC0776a.m1428X(th21);
                            }
                            c2186g.mo747f(listM1428X21);
                            break;
                        default:
                            C1867k c1867k23 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c1867k23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listM1428X22 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th22) {
                                listM1428X22 = AbstractC0776a.m1428X(th22);
                            }
                            c2186g.mo747f(listM1428X22);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m1015F(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    public static void m1016G(InterfaceC2203p interfaceC2203p, AbstractC0339a abstractC0339a, AbstractC0339a abstractC0339a2) {
        try {
            AbstractC0553a.m1087h(m1036u(((AbstractC2081b) interfaceC2203p).mo885c(abstractC0339a, abstractC0339a2)), C1949h.f5410a, null);
        } catch (Throwable th) {
            abstractC0339a2.mo811m(AbstractC0776a.m1445l(th));
            throw th;
        }
    }

    /* JADX INFO: renamed from: H */
    public static EnumC1445t m1017H(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3541555) {
            if (iHashCode == 100343516) {
                str.equals("inapp");
            }
        } else if (str.equals("subs")) {
            return EnumC1445t.f3858h;
        }
        return EnumC1445t.f3857g;
    }

    /* JADX INFO: renamed from: I */
    public static ArrayList m1018I(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1451z c1451z = (C1451z) it.next();
            C1793a c1793a = new C1793a();
            c1793a.f4965a = c1451z.f3891a;
            String strM1019J = m1019J(c1451z.f3892b);
            c1793a.f4966b = strM1019J;
            if ("first_party".equals(strM1019J)) {
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }
            if (c1793a.f4965a == null) {
                throw new IllegalArgumentException("Product id must be provided.");
            }
            if (c1793a.f4966b == null) {
                throw new IllegalArgumentException("Product type must be provided.");
            }
            arrayList.add(new C1806n(c1793a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public static String m1019J(EnumC1445t enumC1445t) {
        int iOrdinal = enumC1445t.ordinal();
        if (iOrdinal == 0) {
            return "inapp";
        }
        if (iOrdinal == 1) {
            return "subs";
        }
        throw new C1427b("UNKNOWN_TYPE", "Unknown product type: " + enumC1445t, null);
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m1020K(String str, InterfaceC2188a interfaceC2188a) {
        try {
            boolean zBooleanValue = ((Boolean) interfaceC2188a.mo901a()).booleanValue();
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

    /* JADX INFO: renamed from: L */
    public static ArrayList m1021L(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    public static Object m1022M(AbstractC0804h abstractC0804h) throws ExecutionException {
        if (abstractC0804h.mo1493f()) {
            return abstractC0804h.mo1490c();
        }
        if (((C0813q) abstractC0804h).f2007d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC0804h.mo1489b());
    }

    /* JADX INFO: renamed from: a */
    public static void m1023a(Throwable th, Throwable th2) {
        AbstractC0011i.m26e(th, "<this>");
        AbstractC0011i.m26e(th2, "exception");
        if (th != th2) {
            Integer num = AbstractC2116a.f5733a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC2103a.f5715a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m1024b(AbstractC0804h abstractC0804h) throws InterruptedException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        AbstractC0223o.m635e();
        AbstractC0223o.m637g(abstractC0804h, "Task must not be null");
        if (abstractC0804h.mo1492e()) {
            return m1022M(abstractC0804h);
        }
        C0807k c0807k = new C0807k();
        ExecutorC0811o executorC0811o = AbstractC0806j.f1992b;
        abstractC0804h.mo1488a(executorC0811o, c0807k);
        C0813q c0813q = (C0813q) abstractC0804h;
        C0809m c0809m = new C0809m(executorC0811o, (InterfaceC0800d) c0807k);
        C0186u c0186u = c0813q.f2005b;
        c0186u.m575e(c0809m);
        c0813q.m1509p();
        c0186u.m575e(new C0809m(executorC0811o, (InterfaceC0798b) c0807k));
        c0813q.m1509p();
        c0807k.f1993f.await();
        return m1022M(abstractC0804h);
    }

    /* JADX INFO: renamed from: c */
    public static Object m1025c(C0813q c0813q, long j3, TimeUnit timeUnit) throws TimeoutException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        AbstractC0223o.m635e();
        AbstractC0223o.m637g(c0813q, "Task must not be null");
        AbstractC0223o.m637g(timeUnit, "TimeUnit must not be null");
        if (c0813q.mo1492e()) {
            return m1022M(c0813q);
        }
        C0807k c0807k = new C0807k();
        ExecutorC0811o executorC0811o = AbstractC0806j.f1992b;
        c0813q.mo1488a(executorC0811o, c0807k);
        C0809m c0809m = new C0809m(executorC0811o, (InterfaceC0800d) c0807k);
        C0186u c0186u = c0813q.f2005b;
        c0186u.m575e(c0809m);
        c0813q.m1509p();
        c0186u.m575e(new C0809m(executorC0811o, (InterfaceC0798b) c0807k));
        c0813q.m1509p();
        if (c0807k.f1993f.await(j3, timeUnit)) {
            return m1022M(c0813q);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* JADX INFO: renamed from: d */
    public static C0813q m1026d(Executor executor, Callable callable) {
        AbstractC0223o.m637g(executor, "Executor must not be null");
        C0813q c0813q = new C0813q();
        executor.execute(new RunnableC0104j(c0813q, 9, callable));
        return c0813q;
    }

    /* JADX INFO: renamed from: e */
    public static void m1027e(int i3) {
        if (new C0164c(2, 36, 1).m534g(i3)) {
            return;
        }
        StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "radix ", " was not in valid range ");
        sbM3554d.append(new C0164c(2, 36, 1));
        throw new IllegalArgumentException(sbM3554d.toString());
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1028k(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = AbstractC0024B.f28a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C0023A.f24d;
        C0023A c0023a = (C0023A) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c0023a == null) {
            c0023a = new C0023A();
            c0023a.f25a = null;
            c0023a.f26b = null;
            c0023a.f27c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0023a);
        }
        WeakReference weakReference2 = c0023a.f27c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c0023a.f27c = new WeakReference(keyEvent);
        if (c0023a.f26b == null) {
            c0023a.f26b = new SparseArray();
        }
        SparseArray sparseArray = c0023a.f26b;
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

    /* JADX INFO: renamed from: l */
    public static boolean m1029l(Method method, C0007e c0007e) {
        Class clsMo3a = c0007e.mo3a();
        AbstractC0011i.m24c(clsMo3a, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(clsMo3a);
    }

    /* JADX INFO: renamed from: n */
    public static C0681b m1030n(String str) {
        byte[] bytes = str.getBytes(AbstractC0250a.f494a);
        AbstractC0011i.m25d(bytes, "this as java.lang.String).getBytes(charset)");
        C0681b c0681b = new C0681b(bytes);
        c0681b.f1639h = str;
        return c0681b;
    }

    /* JADX INFO: renamed from: o */
    public static String m1031o(C0930g c0930g) {
        StringBuilder sb = new StringBuilder(c0930g.size());
        for (int i3 = 0; i3 < c0930g.size(); i3++) {
            byte bMo1941g = c0930g.mo1941g(i3);
            if (bMo1941g == 34) {
                sb.append("\\\"");
            } else if (bMo1941g == 39) {
                sb.append("\\'");
            } else if (bMo1941g != 92) {
                switch (bMo1941g) {
                    case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case C0510k.BYTES_FIELD_NUMBER /* 8 */:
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
                        if (bMo1941g < 32 || bMo1941g > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo1941g >>> 6) & 3) + 48));
                            sb.append((char) (((bMo1941g >>> 3) & 7) + 48));
                            sb.append((char) ((bMo1941g & 7) + 48));
                        } else {
                            sb.append((char) bMo1941g);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public static InvocationHandler m1032p() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: r */
    public static C0813q m1033r(Object obj) {
        C0813q c0813q = new C0813q();
        c0813q.m1506m(obj);
        return c0813q;
    }

    /* JADX INFO: renamed from: s */
    public static C1437l m1034s(C1800h c1800h) {
        EnumC1436k enumC1436k;
        int i3 = c1800h.f5011a;
        if (i3 != 12) {
            enumC1436k = EnumC1436k.f3826o;
            switch (i3) {
                case -2:
                    enumC1436k = EnumC1436k.f3818g;
                    break;
                case -1:
                    enumC1436k = EnumC1436k.f3819h;
                    break;
                case 0:
                    enumC1436k = EnumC1436k.f3820i;
                    break;
                case 1:
                    enumC1436k = EnumC1436k.f3821j;
                    break;
                case 2:
                    enumC1436k = EnumC1436k.f3822k;
                    break;
                case 3:
                    enumC1436k = EnumC1436k.f3823l;
                    break;
                case 4:
                    enumC1436k = EnumC1436k.f3824m;
                    break;
                case 5:
                    enumC1436k = EnumC1436k.f3825n;
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    enumC1436k = EnumC1436k.f3827p;
                    break;
                case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                    enumC1436k = EnumC1436k.f3828q;
                    break;
            }
        } else {
            enumC1436k = EnumC1436k.f3829r;
        }
        String str = c1800h.f5012b;
        C1437l c1437l = new C1437l();
        c1437l.f3832a = enumC1436k;
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"debugMessage\" is null.");
        }
        c1437l.f3833b = str;
        return c1437l;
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
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List m1035t(java.util.List r21) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p046M0.AbstractC0511a.m1035t(java.util.List):java.util.List");
    }

    /* JADX INFO: renamed from: u */
    public static InterfaceC2042d m1036u(InterfaceC2042d interfaceC2042d) {
        AbstractC0011i.m26e(interfaceC2042d, "<this>");
        AbstractC2081b abstractC2081b = interfaceC2042d instanceof AbstractC2081b ? (AbstractC2081b) interfaceC2042d : null;
        if (abstractC2081b == null) {
            return interfaceC2042d;
        }
        InterfaceC2042d interfaceC2042d2 = abstractC2081b.f5663h;
        if (interfaceC2042d2 != null) {
            return interfaceC2042d2;
        }
        InterfaceC2044f interfaceC2044f = (InterfaceC2044f) abstractC2081b.mo809h().mo832n(C2043e.f5624f);
        InterfaceC2042d c0560h = interfaceC2044f != null ? new C0560h((AbstractC0370s) interfaceC2044f, abstractC2081b) : abstractC2081b;
        abstractC2081b.f5663h = c0560h;
        return c0560h;
    }

    /* JADX INFO: renamed from: v */
    public static List m1037v(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        AbstractC0011i.m25d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: w */
    public static void m1038w(String str, Bundle bundle) {
        try {
            C1825g.m3738d();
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
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e3) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e3);
                }
            }
            String str2 = C0087k.m376z(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            C1825g c1825gM3738d = C1825g.m3738d();
            c1825gM3738d.m3742a();
            if (c1825gM3738d.f5095d.mo3010a(InterfaceC1887a.class) != null) {
                throw new ClassCastException();
            }
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m1039x(String str, String str2) {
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

    /* JADX INFO: renamed from: z */
    public static void m1040z(C0704c c0704c) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", C0704c.class).invoke(null, c0704c);
        } catch (Exception e) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + c0704c + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract Typeface mo1041f(Context context, C2067c c2067c, Resources resources, int i3);

    /* JADX INFO: renamed from: g */
    public abstract Typeface mo1042g(Context context, C2153g[] c2153gArr, int i3);

    /* JADX INFO: renamed from: h */
    public Typeface mo1043h(Context context, InputStream inputStream) {
        File fileM1456w = AbstractC0776a.m1456w(context);
        if (fileM1456w == null) {
            return null;
        }
        try {
            if (AbstractC0776a.m1443j(fileM1456w, inputStream)) {
                return Typeface.createFromFile(fileM1456w.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM1456w.delete();
        }
    }

    /* JADX INFO: renamed from: i */
    public Typeface mo1044i(Context context, Resources resources, int i3, String str, int i4) {
        File fileM1456w = AbstractC0776a.m1456w(context);
        if (fileM1456w == null) {
            return null;
        }
        try {
            if (AbstractC0776a.m1442i(fileM1456w, resources, i3)) {
                return Typeface.createFromFile(fileM1456w.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM1456w.delete();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo1045j(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: m */
    public abstract int mo1046m(String str, byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: q */
    public C2153g mo1047q(C2153g[] c2153gArr, int i3) {
        new C0214f(21);
        int i4 = (i3 & 1) == 0 ? 400 : 700;
        boolean z3 = (i3 & 2) != 0;
        C2153g c2153g = null;
        int i5 = Integer.MAX_VALUE;
        for (C2153g c2153g2 : c2153gArr) {
            int iAbs = (Math.abs(c2153g2.f5815c - i4) * 2) + (c2153g2.f5816d == z3 ? 0 : 1);
            if (c2153g == null || i5 > iAbs) {
                c2153g = c2153g2;
                i5 = iAbs;
            }
        }
        return c2153g;
    }

    /* JADX INFO: renamed from: y */
    public abstract int mo1048y(byte[] bArr, int i3, int i4);
}
