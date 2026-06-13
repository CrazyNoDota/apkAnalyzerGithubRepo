package m2;

import android.net.http.SslError;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import java.util.List;

/* JADX INFO: renamed from: m2.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0557C implements b2.c, b2.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4882f;

    public /* synthetic */ C0557C(int i3, Object obj) {
        this.f4882f = i3;
    }

    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        List listX;
        List listX2;
        List listX3;
        List listX4;
        List listX5;
        List listX6;
        List listX7;
        List listX8;
        List listX9;
        switch (this.f4882f) {
            case 0:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj2).onCustomViewHidden();
                    listX = M0.a.v(null);
                } catch (Throwable th) {
                    listX = T2.a.X(th);
                }
                gVar.f(listX);
                break;
            case 2:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj3;
                Object obj4 = list.get(1);
                A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj4;
                Object obj5 = list.get(2);
                A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                Object obj6 = list.get(3);
                A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, zBooleanValue, ((Boolean) obj6).booleanValue());
                    listX2 = M0.a.v(null);
                } catch (Throwable th2) {
                    listX2 = T2.a.X(th2);
                }
                gVar.f(listX2);
                break;
            case 4:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj7 = list2.get(0);
                A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj7;
                Object obj8 = list2.get(1);
                A2.i.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj8).toArray(new String[0]));
                    listX3 = M0.a.v(null);
                } catch (Throwable th3) {
                    listX3 = T2.a.X(th3);
                }
                gVar.f(listX3);
                break;
            case 5:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj9 = ((List) obj).get(0);
                A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj9).deny();
                    listX4 = M0.a.v(null);
                } catch (Throwable th4) {
                    listX4 = T2.a.X(th4);
                }
                gVar.f(listX4);
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj10 = ((List) obj).get(0);
                A2.i.c(obj10, "null cannot be cast to non-null type android.net.http.SslError");
                try {
                    int primaryError = ((SslError) obj10).getPrimaryError();
                    listX5 = M0.a.v(primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? EnumC0570P.f4914m : EnumC0570P.f4911j : EnumC0570P.f4908g : EnumC0570P.f4913l : EnumC0570P.f4910i : EnumC0570P.f4909h : EnumC0570P.f4912k);
                } catch (Throwable th5) {
                    listX5 = T2.a.X(th5);
                }
                gVar.f(listX5);
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj11 = ((List) obj).get(0);
                A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj11).cancel();
                    listX6 = M0.a.v(null);
                } catch (Throwable th6) {
                    listX6 = T2.a.X(th6);
                }
                gVar.f(listX6);
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj12 = ((List) obj).get(0);
                A2.i.c(obj12, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj12).proceed();
                    listX7 = M0.a.v(null);
                } catch (Throwable th7) {
                    listX7 = T2.a.X(th7);
                }
                gVar.f(listX7);
                break;
            case 16:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj13 = list3.get(0);
                A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                WebSettings webSettings = (WebSettings) obj13;
                Object obj14 = list3.get(1);
                A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    y1.d.f(webSettings, ((Boolean) obj14).booleanValue());
                    listX8 = M0.a.v(null);
                } catch (Throwable th8) {
                    listX8 = T2.a.X(th8);
                }
                gVar.f(listX8);
                break;
            default:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj15 = ((List) obj).get(0);
                A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj15).deleteAllData();
                    listX9 = M0.a.v(null);
                } catch (Throwable th9) {
                    listX9 = T2.a.X(th9);
                }
                gVar.f(listX9);
                break;
        }
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f4882f) {
            case 1:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart'.", "");
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj2, (String) obj3, (String) list.get(2)));
                    }
                }
                break;
            case 2:
            case 4:
            case 5:
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
            case 16:
            case 17:
            default:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission'.", "");
                    int i3 = a0.f4953c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i4 = a0.f4953c;
                    } else {
                        Object obj4 = list2.get(0);
                        A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i5 = a0.f4953c;
                    }
                }
                break;
            case 3:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage'.", "");
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        A2.i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj6, (String) obj7, (String) list3.get(2)));
                    }
                }
                break;
            case 9:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView'.", "");
                    int i6 = V.f4926h;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i7 = V.f4926h;
                    } else {
                        Object obj8 = list4.get(0);
                        A2.i.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        A2.i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i8 = V.f4926h;
                    }
                }
                break;
            case 10:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged'.", "");
                    int i9 = V.f4926h;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i10 = V.f4926h;
                    } else {
                        Object obj10 = list5.get(0);
                        A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        A2.i.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i11 = V.f4926h;
                    }
                }
                break;
            case 11:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest'.", "");
                    int i12 = V.f4926h;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        int i13 = V.f4926h;
                    } else {
                        Object obj12 = list6.get(0);
                        A2.i.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        A2.i.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i14 = V.f4926h;
                    }
                }
                break;
            case 12:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView'.", "");
                    int i15 = V.f4926h;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        int i16 = V.f4926h;
                    } else {
                        Object obj14 = list7.get(0);
                        A2.i.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        A2.i.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i17 = V.f4926h;
                    }
                }
                break;
            case 13:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage'.", "");
                    int i18 = V.f4926h;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        int i19 = V.f4926h;
                    } else {
                        Object obj16 = list8.get(0);
                        A2.i.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        A2.i.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i20 = V.f4926h;
                    }
                }
                break;
            case 14:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt'.", "");
                    int i21 = V.f4926h;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        int i22 = V.f4926h;
                    } else {
                        Object obj18 = list9.get(0);
                        A2.i.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        A2.i.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i23 = V.f4926h;
                    }
                }
                break;
            case 15:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt'.", "");
                    int i24 = V.f4926h;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        int i25 = V.f4926h;
                    } else {
                        Object obj20 = list10.get(0);
                        A2.i.c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        A2.i.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj20, (String) obj21, (String) list10.get(2)));
                        int i26 = V.f4926h;
                    }
                }
                break;
            case 18:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged'.", "");
                    int i27 = e0.f4978i;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        int i28 = e0.f4978i;
                    } else {
                        Object obj22 = list11.get(0);
                        A2.i.c(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        A2.i.c(obj23, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj22, (String) obj23, (String) list11.get(2)));
                        int i29 = e0.f4978i;
                    }
                }
                break;
            case 19:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError'.", "");
                    int i30 = a0.f4953c;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        int i31 = a0.f4953c;
                    } else {
                        Object obj24 = list12.get(0);
                        A2.i.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        A2.i.c(obj25, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj24, (String) obj25, (String) list12.get(2)));
                        int i32 = a0.f4953c;
                    }
                }
                break;
            case 20:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource'.", "");
                    int i33 = a0.f4953c;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        int i34 = a0.f4953c;
                    } else {
                        Object obj26 = list13.get(0);
                        A2.i.c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        A2.i.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj26, (String) obj27, (String) list13.get(2)));
                        int i35 = a0.f4953c;
                    }
                }
                break;
            case 21:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest'.", "");
                    int i36 = a0.f4953c;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        int i37 = a0.f4953c;
                    } else {
                        Object obj28 = list14.get(0);
                        A2.i.c(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        A2.i.c(obj29, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i38 = a0.f4953c;
                    }
                }
                break;
            case 22:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted'.", "");
                    int i39 = a0.f4953c;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        int i40 = a0.f4953c;
                    } else {
                        Object obj30 = list15.get(0);
                        A2.i.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        A2.i.c(obj31, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i41 = a0.f4953c;
                    }
                }
                break;
            case 23:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest'.", "");
                    int i42 = a0.f4953c;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        int i43 = a0.f4953c;
                    } else {
                        Object obj32 = list16.get(0);
                        A2.i.c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        A2.i.c(obj33, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj32, (String) obj33, (String) list16.get(2)));
                        int i44 = a0.f4953c;
                    }
                }
                break;
            case 24:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading'.", "");
                    int i45 = a0.f4953c;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        int i46 = a0.f4953c;
                    } else {
                        Object obj34 = list17.get(0);
                        A2.i.c(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        A2.i.c(obj35, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj34, (String) obj35, (String) list17.get(2)));
                        int i47 = a0.f4953c;
                    }
                }
                break;
            case 25:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible'.", "");
                    int i48 = a0.f4953c;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        int i49 = a0.f4953c;
                    } else {
                        Object obj36 = list18.get(0);
                        A2.i.c(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        A2.i.c(obj37, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj36, (String) obj37, (String) list18.get(2)));
                        int i50 = a0.f4953c;
                    }
                }
                break;
            case 26:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError'.", "");
                    int i51 = a0.f4953c;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        int i52 = a0.f4953c;
                    } else {
                        Object obj38 = list19.get(0);
                        A2.i.c(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        A2.i.c(obj39, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj38, (String) obj39, (String) list19.get(2)));
                        int i53 = a0.f4953c;
                    }
                }
                break;
            case 27:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished'.", "");
                    int i54 = a0.f4953c;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        int i55 = a0.f4953c;
                    } else {
                        Object obj40 = list20.get(0);
                        A2.i.c(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        A2.i.c(obj41, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj40, (String) obj41, (String) list20.get(2)));
                        int i56 = a0.f4953c;
                    }
                }
                break;
            case 28:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest'.", "");
                    int i57 = a0.f4953c;
                } else {
                    List list21 = (List) obj;
                    if (list21.size() <= 1) {
                        int i58 = a0.f4953c;
                    } else {
                        Object obj42 = list21.get(0);
                        A2.i.c(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list21.get(1);
                        A2.i.c(obj43, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj42, (String) obj43, (String) list21.get(2)));
                        int i59 = a0.f4953c;
                    }
                }
                break;
        }
    }
}
