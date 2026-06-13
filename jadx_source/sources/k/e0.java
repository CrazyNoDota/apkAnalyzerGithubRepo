package k;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f4352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f4353d;
    public final ImageView e;

    public e0(View view) {
        this.f4350a = (TextView) view.findViewById(R.id.text1);
        this.f4351b = (TextView) view.findViewById(R.id.text2);
        this.f4352c = (ImageView) view.findViewById(R.id.icon1);
        this.f4353d = (ImageView) view.findViewById(R.id.icon2);
        this.e = (ImageView) view.findViewById(kz.oigroup.sapar.R.id.edit_query);
    }
}
