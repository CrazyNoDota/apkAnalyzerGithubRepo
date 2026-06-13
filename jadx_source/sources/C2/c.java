package C2;

import A2.i;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f179h = new b(0);

    @Override // C2.a
    public final Random a() {
        Object obj = this.f179h.get();
        i.d(obj, "get(...)");
        return (Random) obj;
    }
}
