package p094a2;

import org.json.JSONObject;

/* JADX INFO: renamed from: a2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0889o {

    /* JADX INFO: renamed from: a */
    public final String f2223a;

    /* JADX INFO: renamed from: b */
    public final int f2224b;

    /* JADX INFO: renamed from: c */
    public final int f2225c;

    /* JADX INFO: renamed from: d */
    public final int f2226d;

    /* JADX INFO: renamed from: e */
    public final int f2227e;

    public C0889o(String str, int i3, int i4, int i5, int i6) {
        if (!(i3 == -1 && i4 == -1) && (i3 < 0 || i4 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i3) + ", " + String.valueOf(i4) + ")");
        }
        if (!(i5 == -1 && i6 == -1) && (i5 < 0 || i5 > i6)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i5) + ", " + String.valueOf(i6) + ")");
        }
        if (i6 > str.length()) {
            throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i5));
        }
        if (i3 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i3));
        }
        if (i4 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i4));
        }
        this.f2223a = str;
        this.f2224b = i3;
        this.f2225c = i4;
        this.f2226d = i5;
        this.f2227e = i6;
    }

    /* JADX INFO: renamed from: a */
    public static C0889o m1718a(JSONObject jSONObject) {
        return new C0889o(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}
