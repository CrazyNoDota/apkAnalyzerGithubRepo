package w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f5484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f5485g;

    static {
        d dVar = new d("DEFAULT", 0);
        f5484f = dVar;
        f5485g = new d[]{dVar, new d("SIGNED", 1), new d("FIXED", 2)};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f5485g.clone();
    }
}
