package p138m2;

import android.net.http.SslError;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import java.util.List;
import p003A2.AbstractC0011i;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1027d;
import p128k.AbstractC1664d0;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: m2.C */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1829C implements InterfaceC1026c, InterfaceC1027d {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5113f;

    public /* synthetic */ C1829C(int i3, Object obj) {
        this.f5113f = i3;
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        List listM1428X;
        List listM1428X2;
        List listM1428X3;
        List listM1428X4;
        List listM1428X5;
        List listM1428X6;
        List listM1428X7;
        List listM1428X8;
        List listM1428X9;
        switch (this.f5113f) {
            case 0:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj2).onCustomViewHidden();
                    listM1428X = AbstractC0511a.m1037v(null);
                } catch (Throwable th) {
                    listM1428X = AbstractC0776a.m1428X(th);
                }
                c2186g.mo747f(listM1428X);
                break;
            case 2:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj3;
                Object obj4 = list.get(1);
                AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj4;
                Object obj5 = list.get(2);
                AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                Object obj6 = list.get(3);
                AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, zBooleanValue, ((Boolean) obj6).booleanValue());
                    listM1428X2 = AbstractC0511a.m1037v(null);
                } catch (Throwable th2) {
                    listM1428X2 = AbstractC0776a.m1428X(th2);
                }
                c2186g.mo747f(listM1428X2);
                break;
            case 4:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj7 = list2.get(0);
                AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj7;
                Object obj8 = list2.get(1);
                AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj8).toArray(new String[0]));
                    listM1428X3 = AbstractC0511a.m1037v(null);
                } catch (Throwable th3) {
                    listM1428X3 = AbstractC0776a.m1428X(th3);
                }
                c2186g.mo747f(listM1428X3);
                break;
            case 5:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj9 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj9).deny();
                    listM1428X4 = AbstractC0511a.m1037v(null);
                } catch (Throwable th4) {
                    listM1428X4 = AbstractC0776a.m1428X(th4);
                }
                c2186g.mo747f(listM1428X4);
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj10 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type android.net.http.SslError");
                try {
                    int primaryError = ((SslError) obj10).getPrimaryError();
                    listM1428X5 = AbstractC0511a.m1037v(primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? EnumC1842P.f5145m : EnumC1842P.f5142j : EnumC1842P.f5139g : EnumC1842P.f5144l : EnumC1842P.f5141i : EnumC1842P.f5140h : EnumC1842P.f5143k);
                } catch (Throwable th5) {
                    listM1428X5 = AbstractC0776a.m1428X(th5);
                }
                c2186g.mo747f(listM1428X5);
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj11 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj11).cancel();
                    listM1428X6 = AbstractC0511a.m1037v(null);
                } catch (Throwable th6) {
                    listM1428X6 = AbstractC0776a.m1428X(th6);
                }
                c2186g.mo747f(listM1428X6);
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj12 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj12).proceed();
                    listM1428X7 = AbstractC0511a.m1037v(null);
                } catch (Throwable th7) {
                    listM1428X7 = AbstractC0776a.m1428X(th7);
                }
                c2186g.mo747f(listM1428X7);
                break;
            case 16:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj13 = list3.get(0);
                AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                WebSettings webSettings = (WebSettings) obj13;
                Object obj14 = list3.get(1);
                AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    C2169d.m4001f(webSettings, ((Boolean) obj14).booleanValue());
                    listM1428X8 = AbstractC0511a.m1037v(null);
                } catch (Throwable th8) {
                    listM1428X8 = AbstractC0776a.m1428X(th8);
                }
                c2186g.mo747f(listM1428X8);
                break;
            default:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj15 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj15).deleteAllData();
                    listM1428X9 = AbstractC0511a.m1037v(null);
                } catch (Throwable th9) {
                    listM1428X9 = AbstractC0776a.m1428X(th9);
                }
                c2186g.mo747f(listM1428X9);
                break;
        }
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f5113f) {
            case 1:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart'.", "");
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj2, (String) obj3, (String) list.get(2)));
                    }
                }
                break;
            case 2:
            case 4:
            case 5:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
            case 16:
            case 17:
            default:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission'.", "");
                    int i3 = C1853a0.f5185c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i4 = C1853a0.f5185c;
                    } else {
                        Object obj4 = list2.get(0);
                        AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i5 = C1853a0.f5185c;
                    }
                }
                break;
            case 3:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage'.", "");
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj6, (String) obj7, (String) list3.get(2)));
                    }
                }
                break;
            case 9:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView'.", "");
                    int i6 = C1847V.f5157h;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i7 = C1847V.f5157h;
                    } else {
                        Object obj8 = list4.get(0);
                        AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i8 = C1847V.f5157h;
                    }
                }
                break;
            case 10:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged'.", "");
                    int i9 = C1847V.f5157h;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i10 = C1847V.f5157h;
                    } else {
                        Object obj10 = list5.get(0);
                        AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i11 = C1847V.f5157h;
                    }
                }
                break;
            case 11:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest'.", "");
                    int i12 = C1847V.f5157h;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        int i13 = C1847V.f5157h;
                    } else {
                        Object obj12 = list6.get(0);
                        AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i14 = C1847V.f5157h;
                    }
                }
                break;
            case 12:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView'.", "");
                    int i15 = C1847V.f5157h;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        int i16 = C1847V.f5157h;
                    } else {
                        Object obj14 = list7.get(0);
                        AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i17 = C1847V.f5157h;
                    }
                }
                break;
            case 13:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage'.", "");
                    int i18 = C1847V.f5157h;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        int i19 = C1847V.f5157h;
                    } else {
                        Object obj16 = list8.get(0);
                        AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i20 = C1847V.f5157h;
                    }
                }
                break;
            case 14:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt'.", "");
                    int i21 = C1847V.f5157h;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        int i22 = C1847V.f5157h;
                    } else {
                        Object obj18 = list9.get(0);
                        AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i23 = C1847V.f5157h;
                    }
                }
                break;
            case 15:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt'.", "");
                    int i24 = C1847V.f5157h;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        int i25 = C1847V.f5157h;
                    } else {
                        Object obj20 = list10.get(0);
                        AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj20, (String) obj21, (String) list10.get(2)));
                        int i26 = C1847V.f5157h;
                    }
                }
                break;
            case 18:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged'.", "");
                    int i27 = C1861e0.f5211i;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        int i28 = C1861e0.f5211i;
                    } else {
                        Object obj22 = list11.get(0);
                        AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj22, (String) obj23, (String) list11.get(2)));
                        int i29 = C1861e0.f5211i;
                    }
                }
                break;
            case 19:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError'.", "");
                    int i30 = C1853a0.f5185c;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        int i31 = C1853a0.f5185c;
                    } else {
                        Object obj24 = list12.get(0);
                        AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj24, (String) obj25, (String) list12.get(2)));
                        int i32 = C1853a0.f5185c;
                    }
                }
                break;
            case 20:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource'.", "");
                    int i33 = C1853a0.f5185c;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        int i34 = C1853a0.f5185c;
                    } else {
                        Object obj26 = list13.get(0);
                        AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj26, (String) obj27, (String) list13.get(2)));
                        int i35 = C1853a0.f5185c;
                    }
                }
                break;
            case 21:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest'.", "");
                    int i36 = C1853a0.f5185c;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        int i37 = C1853a0.f5185c;
                    } else {
                        Object obj28 = list14.get(0);
                        AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i38 = C1853a0.f5185c;
                    }
                }
                break;
            case 22:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted'.", "");
                    int i39 = C1853a0.f5185c;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        int i40 = C1853a0.f5185c;
                    } else {
                        Object obj30 = list15.get(0);
                        AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i41 = C1853a0.f5185c;
                    }
                }
                break;
            case 23:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest'.", "");
                    int i42 = C1853a0.f5185c;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        int i43 = C1853a0.f5185c;
                    } else {
                        Object obj32 = list16.get(0);
                        AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj32, (String) obj33, (String) list16.get(2)));
                        int i44 = C1853a0.f5185c;
                    }
                }
                break;
            case 24:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading'.", "");
                    int i45 = C1853a0.f5185c;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        int i46 = C1853a0.f5185c;
                    } else {
                        Object obj34 = list17.get(0);
                        AbstractC0011i.m24c(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        AbstractC0011i.m24c(obj35, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj34, (String) obj35, (String) list17.get(2)));
                        int i47 = C1853a0.f5185c;
                    }
                }
                break;
            case 25:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible'.", "");
                    int i48 = C1853a0.f5185c;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        int i49 = C1853a0.f5185c;
                    } else {
                        Object obj36 = list18.get(0);
                        AbstractC0011i.m24c(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        AbstractC0011i.m24c(obj37, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj36, (String) obj37, (String) list18.get(2)));
                        int i50 = C1853a0.f5185c;
                    }
                }
                break;
            case 26:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError'.", "");
                    int i51 = C1853a0.f5185c;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        int i52 = C1853a0.f5185c;
                    } else {
                        Object obj38 = list19.get(0);
                        AbstractC0011i.m24c(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        AbstractC0011i.m24c(obj39, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj38, (String) obj39, (String) list19.get(2)));
                        int i53 = C1853a0.f5185c;
                    }
                }
                break;
            case 27:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished'.", "");
                    int i54 = C1853a0.f5185c;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        int i55 = C1853a0.f5185c;
                    } else {
                        Object obj40 = list20.get(0);
                        AbstractC0011i.m24c(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        AbstractC0011i.m24c(obj41, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj40, (String) obj41, (String) list20.get(2)));
                        int i56 = C1853a0.f5185c;
                    }
                }
                break;
            case 28:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest'.", "");
                    int i57 = C1853a0.f5185c;
                } else {
                    List list21 = (List) obj;
                    if (list21.size() <= 1) {
                        int i58 = C1853a0.f5185c;
                    } else {
                        Object obj42 = list21.get(0);
                        AbstractC0011i.m24c(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list21.get(1);
                        AbstractC0011i.m24c(obj43, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj42, (String) obj43, (String) list21.get(2)));
                        int i59 = C1853a0.f5185c;
                    }
                }
                break;
        }
    }
}
