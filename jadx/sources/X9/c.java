package X9;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p012ab.a f18629b;

    public c(String str) {
        p026bb.n.g(str, "name");
        this.f18628a = str;
    }

    public final b a() {
        String str = this.f18628a;
        p012ab.a aVar = this.f18629b;
        if (aVar != null) {
            return new b(str, aVar);
        }
        throw new IllegalArgumentException(("The constant '" + str + "' doesn't have getter.").toString());
    }

    public final void b(p012ab.a aVar) {
        this.f18629b = aVar;
    }
}
