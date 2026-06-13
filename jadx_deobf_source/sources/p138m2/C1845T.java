package p138m2;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import java.util.Objects;
import p033I1.C0273E;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: m2.T */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1845T implements InterfaceC2199l {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5151f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1847V f5152g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ JsResult f5153h;

    public /* synthetic */ C1845T(C1847V c1847v, JsResult jsResult, int i3) {
        this.f5151f = i3;
        this.f5152g = c1847v;
        this.f5153h = jsResult;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        C1841O c1841o = (C1841O) obj;
        switch (this.f5151f) {
            case 0:
                C1847V c1847v = this.f5152g;
                c1847v.getClass();
                if (!c1841o.f5138d) {
                    boolean zEquals = Boolean.TRUE.equals(c1841o.f5136b);
                    JsResult jsResult = this.f5153h;
                    if (!zEquals) {
                        jsResult.cancel();
                    } else {
                        jsResult.confirm();
                    }
                } else {
                    C0273E c0273e = c1847v.f5158b.f5222a;
                    Throwable th = c1841o.f5137c;
                    Objects.requireNonNull(th);
                    c0273e.getClass();
                    C0273E.m702e(th);
                }
                break;
            case 1:
                C1847V c1847v2 = this.f5152g;
                c1847v2.getClass();
                if (!c1841o.f5138d) {
                    this.f5153h.confirm();
                } else {
                    C0273E c0273e2 = c1847v2.f5158b.f5222a;
                    Throwable th2 = c1841o.f5137c;
                    Objects.requireNonNull(th2);
                    c0273e2.getClass();
                    C0273E.m702e(th2);
                }
                break;
            default:
                C1847V c1847v3 = this.f5152g;
                c1847v3.getClass();
                if (!c1841o.f5138d) {
                    String str = (String) c1841o.f5136b;
                    JsPromptResult jsPromptResult = (JsPromptResult) this.f5153h;
                    if (str == null) {
                        jsPromptResult.cancel();
                    } else {
                        jsPromptResult.confirm(str);
                    }
                } else {
                    C0273E c0273e3 = c1847v3.f5158b.f5222a;
                    Throwable th3 = c1841o.f5137c;
                    Objects.requireNonNull(th3);
                    c0273e3.getClass();
                    C0273E.m702e(th3);
                }
                break;
        }
        return null;
    }
}
