package k;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements InterfaceC0477w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f4429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f4431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f4432d;
    public Drawable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f4433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f4435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f4436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f4437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f4438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4440m;

    public final void a(int i3) {
        View view;
        int i4 = this.f4430b ^ i3;
        this.f4430b = i3;
        if (i4 != 0) {
            if ((i4 & 4) != 0) {
                if ((i3 & 4) != 0) {
                    b();
                }
                int i5 = this.f4430b & 4;
                Toolbar toolbar = this.f4429a;
                if (i5 != 0) {
                    Drawable drawable = this.f4433f;
                    if (drawable == null) {
                        drawable = this.f4440m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i4 & 3) != 0) {
                c();
            }
            int i6 = i4 & 8;
            Toolbar toolbar2 = this.f4429a;
            if (i6 != 0) {
                if ((i3 & 8) != 0) {
                    toolbar2.setTitle(this.f4435h);
                    toolbar2.setSubtitle(this.f4436i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i4 & 16) == 0 || (view = this.f4431c) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f4430b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f4437j);
            Toolbar toolbar = this.f4429a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f4439l);
            } else {
                toolbar.setNavigationContentDescription(this.f4437j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i3 = this.f4430b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.e) == null) {
            drawable = this.f4432d;
        }
        this.f4429a.setLogo(drawable);
    }
}
