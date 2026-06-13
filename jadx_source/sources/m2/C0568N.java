package m2;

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
import k2.C0507h;
import n2.InterfaceC0607c;
import y0.InterfaceC0734f;

/* JADX INFO: renamed from: m2.N, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0568N implements b2.d, b2.c, InterfaceC0607c, p1.c, InterfaceC0734f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4903f;

    public /* synthetic */ C0568N(int i3) {
        this.f4903f = i3;
    }

    @Override // n2.InterfaceC0607c
    public boolean a(View view) {
        return view.hasFocus();
    }

    @Override // y0.InterfaceC0734f
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                C0507h c0507hA = r0.i.a();
                c0507hA.x(cursorRawQuery.getString(1));
                c0507hA.f4601i = B0.a.b(cursorRawQuery.getInt(2));
                String string = cursorRawQuery.getString(3);
                c0507hA.f4600h = string == null ? null : Base64.decode(string, 0);
                arrayList.add(c0507hA.r());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        List listX;
        List listX2;
        switch (this.f4903f) {
            case 3:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebViewClient");
                WebViewClient webViewClient = (WebViewClient) obj2;
                Object obj3 = list.get(1);
                A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                try {
                } catch (Throwable th) {
                    listX = T2.a.X(th);
                }
                if (!(webViewClient instanceof a0)) {
                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                }
                ((a0) webViewClient).f4955b = zBooleanValue;
                listX = M0.a.v(null);
                gVar.f(listX);
                return;
            default:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    listX2 = M0.a.v(Boolean.valueOf(T2.a.z((String) obj4)));
                    break;
                } catch (Throwable th2) {
                    listX2 = T2.a.X(th2);
                }
                gVar.f(listX2);
                return;
        }
    }

    @Override // p1.c
    public Object d(e1.n nVar) {
        switch (this.f4903f) {
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3252a.get();
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3254c.get();
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3253b.get();
            case 10:
                p1.l lVar = ExecutorsRegistrar.f3252a;
                return q1.k.f5276f;
            default:
                return TransportRegistrar.lambda$getComponents$0(nVar);
        }
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f4903f) {
            case 0:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError'.", "");
                    int i3 = a0.f4953c;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        int i4 = a0.f4953c;
                    } else {
                        Object obj2 = list.get(0);
                        A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj2, (String) obj3, (String) list.get(2)));
                        int i5 = a0.f4953c;
                    }
                }
                break;
            case 1:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged'.", "");
                    int i6 = a0.f4953c;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i7 = a0.f4953c;
                    } else {
                        Object obj4 = list2.get(0);
                        A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i8 = a0.f4953c;
                    }
                }
                break;
            default:
                if (!(obj instanceof List)) {
                    k.d0.g("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory'.", "");
                    int i9 = a0.f4953c;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        int i10 = a0.f4953c;
                    } else {
                        Object obj6 = list3.get(0);
                        A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        A2.i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        T2.a.l(new C0574a((String) obj6, (String) obj7, (String) list3.get(2)));
                        int i11 = a0.f4953c;
                    }
                }
                break;
        }
    }

    public /* synthetic */ C0568N(int i3, Object obj) {
        this.f4903f = i3;
    }
}
