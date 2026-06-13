package I1;

import a.AbstractC0119a;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.google.firebase.messaging.FirebaseMessaging;
import g2.C0336c;
import g2.C0340g;
import i2.C0376f;
import i2.C0379i;
import i2.C0382l;
import i2.C0392v;
import i2.C0393w;
import i2.C0395y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import k.d0;
import m0.C0547h;
import m2.C0574a;
import m2.C0577d;
import m2.C0581h;
import m2.C0583j;
import m2.C0584k;
import m2.C0591r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0042q implements W0.e, W0.a, W0.c, b2.d, b2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f627g;

    public /* synthetic */ C0042q(int i3, Object obj) {
        this.f626f = i3;
        this.f627g = obj;
    }

    public void a(C0547h c0547h) {
        ((C0340g) this.f627g).a(M0.a.s(c0547h));
    }

    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        List listX;
        C0584k c0584k = (C0584k) this.f627g;
        A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object obj2 = ((List) obj).get(0);
        A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
        try {
            ((C0577d) c0584k.f4989a.f520h).a(((Long) obj2).longValue(), new C0591r(c0584k));
            listX = M0.a.v(null);
        } catch (Throwable th) {
            listX = T2.a.X(th);
        }
        gVar.f(listX);
    }

    @Override // W0.c
    public void c(W0.h hVar) {
        Object obj = this.f627g;
        switch (this.f626f) {
            case 2:
                P.b((Intent) obj);
                break;
            case 3:
                ((S) obj).f570b.d(null);
                break;
            case 4:
                ((ScheduledFuture) obj).cancel(false);
                break;
            default:
                HashMap map = C0336c.f3474h;
                C0340g c0340g = (C0340g) obj;
                if (!hVar.f()) {
                    Exception excB = hVar.b();
                    switch (c0340g.f3484a) {
                        case 0:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                        case 1:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                        case 2:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                        case 3:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                        case 4:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                        default:
                            c0340g.f3486c.f(AbstractC0119a.y0(excB));
                            break;
                    }
                } else {
                    c0340g.a(hVar.c());
                    break;
                }
                break;
        }
    }

    public void d(C0547h c0547h) {
        C0382l c0382lS = M0.a.s(c0547h);
        C0376f c0376f = new C0376f();
        c0376f.f3641a = c0382lS;
        c0376f.f3642b = "";
        ((C0340g) this.f627g).a(c0376f);
    }

    public void e(C0547h c0547h) {
        C0382l c0382lS = M0.a.s(c0547h);
        C0379i c0379i = new C0379i();
        c0379i.f3647a = c0382lS;
        c0379i.f3648b = "";
        ((C0340g) this.f627g).a(c0379i);
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f626f) {
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z3 = false;
                if (obj != null) {
                    try {
                        z3 = ((JSONObject) obj).getBoolean("handled");
                    } catch (JSONException e) {
                        Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e);
                    }
                }
                ((G0.z) ((C0042q) this.f627g).f627g).a(z3);
                break;
            case 18:
                boolean z4 = obj instanceof List;
                long j3 = ((C0583j) this.f627g).f4988g;
                if (!z4) {
                    T2.a.l(new C0574a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference'.", ""));
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j3);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj2, (String) obj3, (String) list.get(2)));
                        Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j3);
                    }
                }
                break;
            case 19:
                boolean z5 = obj instanceof List;
                Object obj4 = ((C0581h) this.f627g).f4986h;
                if (!z5) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance'.", "", "AndroidMessage", obj4);
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj5 = list2.get(0);
                        A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list2.get(1);
                        A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj5, (String) obj6, (String) list2.get(2)), "AndroidMessage", obj4);
                    }
                }
                break;
            case 20:
                boolean z6 = obj instanceof List;
                Object obj7 = ((C0581h) this.f627g).f4986h;
                if (!z6) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance'.", "", "Certificate", obj7);
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj8 = list3.get(0);
                        A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list3.get(1);
                        A2.i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj8, (String) obj9, (String) list3.get(2)), "Certificate", obj7);
                    }
                }
                break;
            case 21:
                boolean z7 = obj instanceof List;
                Object obj10 = ((C0581h) this.f627g).f4986h;
                if (!z7) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance'.", "", "ClientCertRequest", obj10);
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj11 = list4.get(0);
                        A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        Object obj12 = list4.get(1);
                        A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj11, (String) obj12, (String) list4.get(2)), "ClientCertRequest", obj10);
                    }
                }
                break;
            case 22:
                boolean z8 = obj instanceof List;
                Object obj13 = ((C0581h) this.f627g).f4986h;
                if (!z8) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance'.", "", "ConsoleMessage", obj13);
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj14 = list5.get(0);
                        A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list5.get(1);
                        A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj14, (String) obj15, (String) list5.get(2)), "ConsoleMessage", obj13);
                    }
                }
                break;
            case 23:
                boolean z9 = obj instanceof List;
                Object obj16 = ((C0581h) this.f627g).f4986h;
                if (!z9) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance'.", "", "CookieManager", obj16);
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj17 = list6.get(0);
                        A2.i.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        Object obj18 = list6.get(1);
                        A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj17, (String) obj18, (String) list6.get(2)), "CookieManager", obj16);
                    }
                }
                break;
            case 24:
                boolean z10 = obj instanceof List;
                Object obj19 = ((C0581h) this.f627g).f4986h;
                if (!z10) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance'.", "", "CustomViewCallback", obj19);
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj20 = list7.get(0);
                        A2.i.c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list7.get(1);
                        A2.i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj20, (String) obj21, (String) list7.get(2)), "CustomViewCallback", obj19);
                    }
                }
                break;
            case 26:
                boolean z11 = obj instanceof List;
                Object obj22 = ((C0581h) this.f627g).f4986h;
                if (!z11) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance'.", "", "FileChooserParams", obj22);
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj23 = list8.get(0);
                        A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                        Object obj24 = list8.get(1);
                        A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj23, (String) obj24, (String) list8.get(2)), "FileChooserParams", obj22);
                    }
                }
                break;
            case 27:
                boolean z12 = obj instanceof List;
                Object obj25 = ((C0581h) this.f627g).f4986h;
                if (!z12) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance'.", "", "FlutterAssetManager", obj25);
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj26 = list9.get(0);
                        A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list9.get(1);
                        A2.i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj26, (String) obj27, (String) list9.get(2)), "FlutterAssetManager", obj25);
                    }
                }
                break;
            case 28:
                boolean z13 = obj instanceof List;
                Object obj28 = ((C0581h) this.f627g).f4986h;
                if (!z13) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance'.", "", "GeolocationPermissionsCallback", obj28);
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj29 = list10.get(0);
                        A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                        Object obj30 = list10.get(1);
                        A2.i.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj29, (String) obj30, (String) list10.get(2)), "GeolocationPermissionsCallback", obj28);
                    }
                }
                break;
            default:
                boolean z14 = obj instanceof List;
                Object obj31 = ((C0581h) this.f627g).f4986h;
                if (!z14) {
                    d0.h("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance'.", "", "HttpAuthHandler", obj31);
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj32 = list11.get(0);
                        A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list11.get(1);
                        A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                        d0.i(new C0574a((String) obj32, (String) obj33, (String) list11.get(2)), "HttpAuthHandler", obj31);
                    }
                }
                break;
        }
    }

    public void g(C0547h c0547h, ArrayList arrayList) {
        List listEmptyList;
        C0382l c0382lS = M0.a.s(c0547h);
        if (arrayList == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) it.next();
                Long lValueOf = Long.valueOf(purchaseHistoryRecord.f2818c.optLong("purchaseTime"));
                JSONObject jSONObject = purchaseHistoryRecord.f2818c;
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
                C0392v c0392v = new C0392v();
                c0392v.f3709a = lValueOf2;
                c0392v.f3710b = lValueOf;
                c0392v.f3711c = strOptString2;
                String str = purchaseHistoryRecord.f2816a;
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
                }
                c0392v.f3712d = str;
                if (strOptString == null) {
                    throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
                }
                c0392v.e = strOptString;
                String str2 = purchaseHistoryRecord.f2817b;
                if (str2 == null) {
                    throw new IllegalStateException("Nonnull field \"signature\" is null.");
                }
                c0392v.f3713f = str2;
                c0392v.f3714g = arrayList3;
                arrayList2.add(c0392v);
            }
            listEmptyList = arrayList2;
        }
        C0393w c0393w = new C0393w();
        c0393w.f3715a = c0382lS;
        if (listEmptyList == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c0393w.f3716b = listEmptyList;
        ((C0340g) this.f627g).a(c0393w);
    }

    public void h(C0547h c0547h, List list) {
        C0382l c0382lS = M0.a.s(c0547h);
        List listT = M0.a.t(list);
        C0395y c0395y = new C0395y();
        c0395y.f3722a = c0382lS;
        if (listT == null) {
            throw new IllegalStateException("Nonnull field \"purchases\" is null.");
        }
        c0395y.f3723b = listT;
        ((C0340g) this.f627g).a(c0395y);
    }

    @Override // W0.a
    public Object m(W0.h hVar) throws IOException {
        ((e1.n) this.f627g).getClass();
        Bundle bundle = (Bundle) hVar.d();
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

    @Override // W0.e
    public void p(Object obj) {
        M m3 = (M) obj;
        if (((FirebaseMessaging) this.f627g).f3276f.b()) {
            m3.f();
        }
    }
}
