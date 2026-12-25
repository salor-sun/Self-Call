package p020b5;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f27058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC0364b f27059g;

    public enum a {
        BLEND_WITH_PREVIOUS,
        NO_BLEND
    }

    /* JADX INFO: renamed from: b5.b$b, reason: collision with other inner class name */
    public enum EnumC0364b {
        DISPOSE_DO_NOT,
        DISPOSE_TO_BACKGROUND,
        DISPOSE_TO_PREVIOUS
    }

    public b(int i10, int i11, int i12, int i13, int i14, a aVar, EnumC0364b enumC0364b) {
        this.f27053a = i10;
        this.f27054b = i11;
        this.f27055c = i12;
        this.f27056d = i13;
        this.f27057e = i14;
        this.f27058f = aVar;
        this.f27059g = enumC0364b;
    }
}
