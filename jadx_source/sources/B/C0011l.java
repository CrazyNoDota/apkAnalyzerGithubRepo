package B;

import org.json.JSONObject;

/* JADX INFO: renamed from: B.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0011l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f78c;

    public String toString() {
        switch (this.f76a) {
            case 1:
                return "LayoutState{mAvailable=0, mCurrentPosition=0, mItemDirection=0, mLayoutDirection=0, mStartLine=" + this.f77b + ", mEndLine=" + this.f78c + '}';
            default:
                return super.toString();
        }
    }

    public C0011l(JSONObject jSONObject) {
        this.f76a = 3;
        this.f77b = jSONObject.getInt("commitmentPaymentsCount");
        this.f78c = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }

    public C0011l(int i3, int i4) {
        this.f76a = 2;
        this.f77b = i3;
        this.f78c = i4;
    }
}
