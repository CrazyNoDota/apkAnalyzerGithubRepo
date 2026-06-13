package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f2544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f2545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f2546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f2547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f2548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ f[] f2549k;

    static {
        f fVar = new f("DESTROYED", 0);
        f2544f = fVar;
        f fVar2 = new f("INITIALIZED", 1);
        f2545g = fVar2;
        f fVar3 = new f("CREATED", 2);
        f2546h = fVar3;
        f fVar4 = new f("STARTED", 3);
        f2547i = fVar4;
        f fVar5 = new f("RESUMED", 4);
        f2548j = fVar5;
        f2549k = new f[]{fVar, fVar2, fVar3, fVar4, fVar5};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2549k.clone();
    }
}
