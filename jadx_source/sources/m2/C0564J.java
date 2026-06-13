package m2;

import java.util.List;
import p2.C0638h;

/* JADX INFO: renamed from: m2.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0564J implements b2.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H2.k f4896g;

    public /* synthetic */ C0564J(H2.k kVar, int i3) {
        this.f4895f = i3;
        this.f4896g = kVar;
    }

    @Override // b2.d
    public final void f(Object obj) {
        switch (this.f4895f) {
            case 0:
                boolean z3 = obj instanceof List;
                z2.l lVar = (z2.l) this.f4896g.f476h;
                if (!z3) {
                    lVar.j(new C0569O(T2.a.l(new C0574a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt'.", ""))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        lVar.j(new C0569O((String) list.get(0)));
                    } else {
                        Object obj2 = list.get(0);
                        A2.i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        A2.i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        lVar.j(new C0569O(T2.a.l(new C0574a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                boolean z4 = obj instanceof List;
                z2.l lVar2 = (z2.l) this.f4896g.f476h;
                if (!z4) {
                    lVar2.j(new C0569O(T2.a.l(new C0574a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert'.", ""))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        lVar2.j(new C0569O(C0638h.f5170a));
                    } else {
                        Object obj4 = list2.get(0);
                        A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        lVar2.j(new C0569O(T2.a.l(new C0574a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            case 2:
                boolean z5 = obj instanceof List;
                z2.l lVar3 = (z2.l) this.f4896g.f476h;
                if (!z5) {
                    lVar3.j(new C0569O(T2.a.l(new C0574a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser'.", ""))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        A2.i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        lVar3.j(new C0569O(T2.a.l(new C0574a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    } else if (list3.get(0) != null) {
                        Object obj8 = list3.get(0);
                        A2.i.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        lVar3.j(new C0569O((List) obj8));
                    } else {
                        lVar3.j(new C0569O(T2.a.l(new C0574a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
            default:
                boolean z6 = obj instanceof List;
                z2.l lVar4 = (z2.l) this.f4896g.f476h;
                if (!z6) {
                    lVar4.j(new C0569O(T2.a.l(new C0574a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm'.", ""))));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj9 = list4.get(0);
                        A2.i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list4.get(1);
                        A2.i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        lVar4.j(new C0569O(T2.a.l(new C0574a((String) obj9, (String) obj10, (String) list4.get(2)))));
                    } else if (list4.get(0) != null) {
                        Object obj11 = list4.get(0);
                        A2.i.c(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                        lVar4.j(new C0569O((Boolean) obj11));
                    } else {
                        lVar4.j(new C0569O(T2.a.l(new C0574a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
        }
    }
}
