package p128k;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: k.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1688p0 implements InterfaceC1701w {

    /* JADX INFO: renamed from: a */
    public Toolbar f4637a;

    /* JADX INFO: renamed from: b */
    public int f4638b;

    /* JADX INFO: renamed from: c */
    public View f4639c;

    /* JADX INFO: renamed from: d */
    public Drawable f4640d;

    /* JADX INFO: renamed from: e */
    public Drawable f4641e;

    /* JADX INFO: renamed from: f */
    public Drawable f4642f;

    /* JADX INFO: renamed from: g */
    public boolean f4643g;

    /* JADX INFO: renamed from: h */
    public CharSequence f4644h;

    /* JADX INFO: renamed from: i */
    public CharSequence f4645i;

    /* JADX INFO: renamed from: j */
    public CharSequence f4646j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f4647k;

    /* JADX INFO: renamed from: l */
    public int f4648l;

    /* JADX INFO: renamed from: m */
    public Drawable f4649m;

    /* JADX INFO: renamed from: a */
    public final void m3580a(int i3) {
        View view;
        int i4 = this.f4638b ^ i3;
        this.f4638b = i3;
        if (i4 != 0) {
            if ((i4 & 4) != 0) {
                if ((i3 & 4) != 0) {
                    m3581b();
                }
                int i5 = this.f4638b & 4;
                Toolbar toolbar = this.f4637a;
                if (i5 != 0) {
                    Drawable drawable = this.f4642f;
                    if (drawable == null) {
                        drawable = this.f4649m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i4 & 3) != 0) {
                m3582c();
            }
            int i6 = i4 & 8;
            Toolbar toolbar2 = this.f4637a;
            if (i6 != 0) {
                if ((i3 & 8) != 0) {
                    toolbar2.setTitle(this.f4644h);
                    toolbar2.setSubtitle(this.f4645i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i4 & 16) == 0 || (view = this.f4639c) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3581b() {
        if ((this.f4638b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f4646j);
            Toolbar toolbar = this.f4637a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f4648l);
            } else {
                toolbar.setNavigationContentDescription(this.f4646j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3582c() {
        Drawable drawable;
        int i3 = this.f4638b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f4641e) == null) {
            drawable = this.f4640d;
        }
        this.f4637a.setLogo(drawable);
    }
}
