package p004B;

import org.json.JSONObject;

/* JADX INFO: renamed from: B.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0059l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f82a;

    /* JADX INFO: renamed from: b */
    public int f83b;

    /* JADX INFO: renamed from: c */
    public int f84c;

    public String toString() {
        switch (this.f82a) {
            case 1:
                return "LayoutState{mAvailable=0, mCurrentPosition=0, mItemDirection=0, mLayoutDirection=0, mStartLine=" + this.f83b + ", mEndLine=" + this.f84c + '}';
            default:
                return super.toString();
        }
    }

    public C0059l(JSONObject jSONObject) {
        this.f82a = 3;
        this.f83b = jSONObject.getInt("commitmentPaymentsCount");
        this.f84c = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }

    public C0059l(int i3, int i4) {
        this.f82a = 2;
        this.f83b = i3;
        this.f84c = i4;
    }
}
