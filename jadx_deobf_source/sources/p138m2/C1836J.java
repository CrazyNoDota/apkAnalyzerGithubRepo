package p138m2;

import java.util.List;
import p003A2.AbstractC0011i;
import p030H2.C0260k;
import p074T2.AbstractC0776a;
import p098b2.InterfaceC1027d;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: m2.J */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1836J implements InterfaceC1027d {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5126f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0260k f5127g;

    public /* synthetic */ C1836J(C0260k c0260k, int i3) {
        this.f5126f = i3;
        this.f5127g = c0260k;
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public final void mo747f(Object obj) {
        switch (this.f5126f) {
            case 0:
                boolean z3 = obj instanceof List;
                InterfaceC2199l interfaceC2199l = (InterfaceC2199l) this.f5127g.f508h;
                if (!z3) {
                    interfaceC2199l.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt'.", ""))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        interfaceC2199l.mo32j(new C1841O((String) list.get(0)));
                    } else {
                        Object obj2 = list.get(0);
                        AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.String");
                        interfaceC2199l.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                boolean z4 = obj instanceof List;
                InterfaceC2199l interfaceC2199l2 = (InterfaceC2199l) this.f5127g.f508h;
                if (!z4) {
                    interfaceC2199l2.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert'.", ""))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        interfaceC2199l2.mo32j(new C1841O(C1949h.f5410a));
                    } else {
                        Object obj4 = list2.get(0);
                        AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                        interfaceC2199l2.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            case 2:
                boolean z5 = obj instanceof List;
                InterfaceC2199l interfaceC2199l3 = (InterfaceC2199l) this.f5127g.f508h;
                if (!z5) {
                    interfaceC2199l3.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser'.", ""))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type kotlin.String");
                        interfaceC2199l3.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    } else if (list3.get(0) != null) {
                        Object obj8 = list3.get(0);
                        AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        interfaceC2199l3.mo32j(new C1841O((List) obj8));
                    } else {
                        interfaceC2199l3.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
            default:
                boolean z6 = obj instanceof List;
                InterfaceC2199l interfaceC2199l4 = (InterfaceC2199l) this.f5127g.f508h;
                if (!z6) {
                    interfaceC2199l4.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm'.", ""))));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj9 = list4.get(0);
                        AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list4.get(1);
                        AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.String");
                        interfaceC2199l4.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a((String) obj9, (String) obj10, (String) list4.get(2)))));
                    } else if (list4.get(0) != null) {
                        Object obj11 = list4.get(0);
                        AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                        interfaceC2199l4.mo32j(new C1841O((Boolean) obj11));
                    } else {
                        interfaceC2199l4.mo32j(new C1841O(AbstractC0776a.m1445l(new C1852a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
        }
    }
}
