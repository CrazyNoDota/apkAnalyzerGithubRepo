package p033I1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.AbstractC0011i;
import p024G0.C0234z;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0799c;
import p081W0.InterfaceC0801e;
import p091a.AbstractC0872a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1027d;
import p108e1.C1338n;
import p115g2.C1379c;
import p115g2.C1383g;
import p123i2.C1431f;
import p123i2.C1434i;
import p123i2.C1437l;
import p123i2.C1447v;
import p123i2.C1448w;
import p123i2.C1450y;
import p128k.AbstractC1664d0;
import p136m0.C1800h;
import p138m2.C1852a;
import p138m2.C1858d;
import p138m2.C1864h;
import p138m2.C1866j;
import p138m2.C1867k;
import p138m2.C1874r;
import p183z1.C2186g;

/* JADX INFO: renamed from: I1.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0304q implements InterfaceC0801e, InterfaceC0797a, InterfaceC0799c, InterfaceC1027d, InterfaceC1026c {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f664f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f665g;

    public /* synthetic */ C0304q(int i3, Object obj) {
        this.f664f = i3;
        this.f665g = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m753a(C1800h c1800h) {
        ((C1383g) this.f665g).m3049a(AbstractC0511a.m1034s(c1800h));
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        List listM1428X;
        C1867k c1867k = (C1867k) this.f665g;
        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object obj2 = ((List) obj).get(0);
        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
        try {
            ((C1858d) c1867k.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1874r(c1867k));
            listM1428X = AbstractC0511a.m1037v(null);
        } catch (Throwable th) {
            listM1428X = AbstractC0776a.m1428X(th);
        }
        c2186g.mo747f(listM1428X);
    }

    @Override // p081W0.InterfaceC0799c
    /* JADX INFO: renamed from: c */
    public void mo428c(AbstractC0804h abstractC0804h) {
        Object obj = this.f665g;
        switch (this.f664f) {
            case 2:
                AbstractC0284P.m736b((Intent) obj);
                break;
            case 3:
                ((C0286S) obj).f606b.m1497d(null);
                break;
            case 4:
                ((ScheduledFuture) obj).cancel(false);
                break;
            default:
                HashMap map = C1379c.f3628h;
                C1383g c1383g = (C1383g) obj;
                if (!abstractC0804h.mo1493f()) {
                    Exception excMo1489b = abstractC0804h.mo1489b();
                    switch (c1383g.f3638a) {
                        case 0:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                        case 1:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                        case 2:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                        case 3:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                        case 4:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                        default:
                            c1383g.f3640c.mo747f(AbstractC0872a.m1685y0(excMo1489b));
                            break;
                    }
                } else {
                    c1383g.m3049a(abstractC0804h.mo1490c());
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m754d(C1800h c1800h) {
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        C1431f c1431f = new C1431f();
        c1431f.f3803a = c1437lM1034s;
        c1431f.f3804b = "";
        ((C1383g) this.f665g).m3049a(c1431f);
    }

    /* JADX INFO: renamed from: e */
    public void m755e(C1800h c1800h) {
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        C1434i c1434i = new C1434i();
        c1434i.f3809a = c1437lM1034s;
        c1434i.f3810b = "";
        ((C1383g) this.f665g).m3049a(c1434i);
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f664f) {
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z3 = false;
                if (obj != null) {
                    try {
                        z3 = ((JSONObject) obj).getBoolean("handled");
                    } catch (JSONException e) {
                        Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e);
                    }
                }
                ((C0234z) ((C0304q) this.f665g).f665g).m654a(z3);
                break;
            case 18:
                boolean z4 = obj instanceof List;
                long j3 = ((C1866j) this.f665g).f5221g;
                if (!z4) {
                    AbstractC0776a.m1445l(new C1852a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference'.", ""));
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j3);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj2, (String) obj3, (String) list.get(2)));
                        Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j3);
                    }
                }
                break;
            case 19:
                boolean z5 = obj instanceof List;
                Object obj4 = ((C1864h) this.f665g).f5219h;
                if (!z5) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance'.", "", "AndroidMessage", obj4);
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj5 = list2.get(0);
                        AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list2.get(1);
                        AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj5, (String) obj6, (String) list2.get(2)), "AndroidMessage", obj4);
                    }
                }
                break;
            case 20:
                boolean z6 = obj instanceof List;
                Object obj7 = ((C1864h) this.f665g).f5219h;
                if (!z6) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance'.", "", "Certificate", obj7);
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj8 = list3.get(0);
                        AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list3.get(1);
                        AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj8, (String) obj9, (String) list3.get(2)), "Certificate", obj7);
                    }
                }
                break;
            case 21:
                boolean z7 = obj instanceof List;
                Object obj10 = ((C1864h) this.f665g).f5219h;
                if (!z7) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance'.", "", "ClientCertRequest", obj10);
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj11 = list4.get(0);
                        AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                        Object obj12 = list4.get(1);
                        AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj11, (String) obj12, (String) list4.get(2)), "ClientCertRequest", obj10);
                    }
                }
                break;
            case 22:
                boolean z8 = obj instanceof List;
                Object obj13 = ((C1864h) this.f665g).f5219h;
                if (!z8) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance'.", "", "ConsoleMessage", obj13);
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj14 = list5.get(0);
                        AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list5.get(1);
                        AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj14, (String) obj15, (String) list5.get(2)), "ConsoleMessage", obj13);
                    }
                }
                break;
            case 23:
                boolean z9 = obj instanceof List;
                Object obj16 = ((C1864h) this.f665g).f5219h;
                if (!z9) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance'.", "", "CookieManager", obj16);
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj17 = list6.get(0);
                        AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type kotlin.String");
                        Object obj18 = list6.get(1);
                        AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj17, (String) obj18, (String) list6.get(2)), "CookieManager", obj16);
                    }
                }
                break;
            case 24:
                boolean z10 = obj instanceof List;
                Object obj19 = ((C1864h) this.f665g).f5219h;
                if (!z10) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance'.", "", "CustomViewCallback", obj19);
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj20 = list7.get(0);
                        AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list7.get(1);
                        AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj20, (String) obj21, (String) list7.get(2)), "CustomViewCallback", obj19);
                    }
                }
                break;
            case 26:
                boolean z11 = obj instanceof List;
                Object obj22 = ((C1864h) this.f665g).f5219h;
                if (!z11) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance'.", "", "FileChooserParams", obj22);
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj23 = list8.get(0);
                        AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                        Object obj24 = list8.get(1);
                        AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj23, (String) obj24, (String) list8.get(2)), "FileChooserParams", obj22);
                    }
                }
                break;
            case 27:
                boolean z12 = obj instanceof List;
                Object obj25 = ((C1864h) this.f665g).f5219h;
                if (!z12) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance'.", "", "FlutterAssetManager", obj25);
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj26 = list9.get(0);
                        AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list9.get(1);
                        AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj26, (String) obj27, (String) list9.get(2)), "FlutterAssetManager", obj25);
                    }
                }
                break;
            case 28:
                boolean z13 = obj instanceof List;
                Object obj28 = ((C1864h) this.f665g).f5219h;
                if (!z13) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance'.", "", "GeolocationPermissionsCallback", obj28);
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj29 = list10.get(0);
                        AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                        Object obj30 = list10.get(1);
                        AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj29, (String) obj30, (String) list10.get(2)), "GeolocationPermissionsCallback", obj28);
                    }
                }
                break;
            default:
                boolean z14 = obj instanceof List;
                Object obj31 = ((C1864h) this.f665g).f5219h;
                if (!z14) {
                    AbstractC1664d0.m3558h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance'.", "", "HttpAuthHandler", obj31);
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj32 = list11.get(0);
                        AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list11.get(1);
                        AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                        AbstractC1664d0.m3559i(new C1852a((String) obj32, (String) obj33, (String) list11.get(2)), "HttpAuthHandler", obj31);
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m756g(C1800h c1800h, ArrayList arrayList) {
        List listEmptyList;
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        if (arrayList == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) it.next();
                Long lValueOf = Long.valueOf(purchaseHistoryRecord.f2954c.optLong("purchaseTime"));
                JSONObject jSONObject = purchaseHistoryRecord.f2954c;
                String strOptString = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
                ArrayList arrayList3 = new ArrayList();
                if (jSONObject.has("productIds")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            arrayList3.add(jSONArrayOptJSONArray.optString(i3));
                        }
                    }
                } else if (jSONObject.has("productId")) {
                    arrayList3.add(jSONObject.optString("productId"));
                }
                String strOptString2 = jSONObject.optString("developerPayload");
                Long lValueOf2 = Long.valueOf(jSONObject.optInt("quantity", 1));
                C1447v c1447v = new C1447v();
                c1447v.f3875a = lValueOf2;
                c1447v.f3876b = lValueOf;
                c1447v.f3877c = strOptString2;
                String str = purchaseHistoryRecord.f2952a;
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c1447v.f3878d = str;
                if (strOptString == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c1447v.f3879e = strOptString;
                String str2 = purchaseHistoryRecord.f2953b;
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c1447v.f3880f = str2;
                c1447v.f3881g = arrayList3;
                arrayList2.add(c1447v);
            }
            listEmptyList = arrayList2;
        }
        C1448w c1448w = new C1448w();
        c1448w.f3882a = c1437lM1034s;
        if (listEmptyList == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c1448w.f3883b = listEmptyList;
        ((C1383g) this.f665g).m3049a(c1448w);
    }

    /* JADX INFO: renamed from: h */
    public void m757h(C1800h c1800h, List list) {
        C1437l c1437lM1034s = AbstractC0511a.m1034s(c1800h);
        List listM1035t = AbstractC0511a.m1035t(list);
        C1450y c1450y = new C1450y();
        c1450y.f3889a = c1437lM1034s;
        if (listM1035t == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c1450y.f3890b = listM1035t;
        ((C1383g) this.f665g).m3049a(c1450y);
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) throws IOException {
        ((C1338n) this.f665g).getClass();
        Bundle bundle = (Bundle) abstractC0804h.mo1491d();
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null || (string = bundle.getString("unregistered")) != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if ("RST".equals(string2)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string2 != null) {
            throw new IOException(string2);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    @Override // p081W0.InterfaceC0801e
    /* JADX INFO: renamed from: p */
    public void mo758p(Object obj) {
        C0281M c0281m = (C0281M) obj;
        if (((FirebaseMessaging) this.f665g).f3425f.m760b()) {
            c0281m.m727f();
        }
    }
}
