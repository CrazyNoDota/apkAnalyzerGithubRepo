package p138m2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.view.View;
import android.webkit.WebViewClient;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p003A2.AbstractC0011i;
import p005B0.AbstractC0074a;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1027d;
import p108e1.C1338n;
import p128k.AbstractC1664d0;
import p131k2.C1744h;
import p142n2.InterfaceC1890c;
import p149p1.C1936l;
import p149p1.InterfaceC1927c;
import p153q1.EnumC1984k;
import p156r0.C2032i;
import p179y0.InterfaceC2161f;
import p183z1.C2186g;

/* JADX INFO: renamed from: m2.N */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1840N implements InterfaceC1027d, InterfaceC1026c, InterfaceC1890c, InterfaceC1927c, InterfaceC2161f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5134f;

    public /* synthetic */ C1840N(int i3) {
        this.f5134f = i3;
    }

    @Override // p142n2.InterfaceC1890c
    /* JADX INFO: renamed from: a */
    public boolean mo3749a(View view) {
        return view.hasFocus();
    }

    @Override // p179y0.InterfaceC2161f
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                C1744h c1744hM3894a = C2032i.m3894a();
                c1744hM3894a.m3663x(cursorRawQuery.getString(1));
                c1744hM3894a.f4816i = AbstractC0074a.m294b(cursorRawQuery.getInt(2));
                String string = cursorRawQuery.getString(3);
                c1744hM3894a.f4815h = string == null ? null : Base64.decode(string, 0);
                arrayList.add(c1744hM3894a.m3658r());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        List listM1428X;
        List listM1428X2;
        switch (this.f5134f) {
            case 3:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebViewClient");
                WebViewClient webViewClient = (WebViewClient) obj2;
                Object obj3 = list.get(1);
                AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                try {
                } catch (Throwable th) {
                    listM1428X = AbstractC0776a.m1428X(th);
                }
                if (!(webViewClient instanceof C1853a0)) {
                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                }
                ((C1853a0) webViewClient).f5187b = zBooleanValue;
                listM1428X = AbstractC0511a.m1037v(null);
                c2186g.mo747f(listM1428X);
                return;
            default:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    listM1428X2 = AbstractC0511a.m1037v(Boolean.valueOf(AbstractC0776a.m1459z((String) obj4)));
                    break;
                } catch (Throwable th2) {
                    listM1428X2 = AbstractC0776a.m1428X(th2);
                }
                c2186g.mo747f(listM1428X2);
                return;
        }
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        switch (this.f5134f) {
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3399a.get();
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3401c.get();
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3400b.get();
            case 10:
                C1936l c1936l = ExecutorsRegistrar.f3399a;
                return EnumC1984k.f5523f;
            default:
                return TransportRegistrar.lambda$getComponents$0(c1338n);
        }
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f5134f) {
            case 0:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError'.", "");
                    int i3 = C1853a0.f5185c;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        int i4 = C1853a0.f5185c;
                    } else {
                        Object obj2 = list.get(0);
                        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj2, (String) obj3, (String) list.get(2)));
                        int i5 = C1853a0.f5185c;
                    }
                }
                break;
            case 1:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged'.", "");
                    int i6 = C1853a0.f5185c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i7 = C1853a0.f5185c;
                    } else {
                        Object obj4 = list2.get(0);
                        AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i8 = C1853a0.f5185c;
                    }
                }
                break;
            default:
                if (!(obj instanceof List)) {
                    AbstractC1664d0.m3557g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory'.", "");
                    int i9 = C1853a0.f5185c;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        int i10 = C1853a0.f5185c;
                    } else {
                        Object obj6 = list3.get(0);
                        AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.String");
                        AbstractC0776a.m1445l(new C1852a((String) obj6, (String) obj7, (String) list3.get(2)));
                        int i11 = C1853a0.f5185c;
                    }
                }
                break;
        }
    }

    public /* synthetic */ C1840N(int i3, Object obj) {
        this.f5134f = i3;
    }
}
