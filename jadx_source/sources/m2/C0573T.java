package m2;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import java.util.Objects;

/* JADX INFO: renamed from: m2.T, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0573T implements z2.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V f4921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JsResult f4922h;

    public /* synthetic */ C0573T(V v3, JsResult jsResult, int i3) {
        this.f4920f = i3;
        this.f4921g = v3;
        this.f4922h = jsResult;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        C0569O c0569o = (C0569O) obj;
        switch (this.f4920f) {
            case 0:
                V v3 = this.f4921g;
                v3.getClass();
                if (!c0569o.f4907d) {
                    boolean zEquals = Boolean.TRUE.equals(c0569o.f4905b);
                    JsResult jsResult = this.f4922h;
                    if (!zEquals) {
                        jsResult.cancel();
                    } else {
                        jsResult.confirm();
                    }
                } else {
                    I1.E e = v3.f4927b.f4989a;
                    Throwable th = c0569o.f4906c;
                    Objects.requireNonNull(th);
                    e.getClass();
                    I1.E.e(th);
                }
                break;
            case 1:
                V v4 = this.f4921g;
                v4.getClass();
                if (!c0569o.f4907d) {
                    this.f4922h.confirm();
                } else {
                    I1.E e3 = v4.f4927b.f4989a;
                    Throwable th2 = c0569o.f4906c;
                    Objects.requireNonNull(th2);
                    e3.getClass();
                    I1.E.e(th2);
                }
                break;
            default:
                V v5 = this.f4921g;
                v5.getClass();
                if (!c0569o.f4907d) {
                    String str = (String) c0569o.f4905b;
                    JsPromptResult jsPromptResult = (JsPromptResult) this.f4922h;
                    if (str == null) {
                        jsPromptResult.cancel();
                    } else {
                        jsPromptResult.confirm(str);
                    }
                } else {
                    I1.E e4 = v5.f4927b.f4989a;
                    Throwable th3 = c0569o.f4906c;
                    Objects.requireNonNull(th3);
                    e4.getClass();
                    I1.E.e(th3);
                }
                break;
        }
        return null;
    }
}
