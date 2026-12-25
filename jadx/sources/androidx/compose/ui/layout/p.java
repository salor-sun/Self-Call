package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
final class p implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y f22040c = new y();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f22041d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f22042e = new y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f22043f = new c();

    public p(String str) {
        this.f22039b = str;
    }

    @Override // androidx.compose.ui.layout.o
    public y a() {
        return this.f22040c;
    }

    @Override // androidx.compose.ui.layout.o
    public c b() {
        return this.f22041d;
    }

    @Override // androidx.compose.ui.layout.o
    public y c() {
        return this.f22042e;
    }

    @Override // androidx.compose.ui.layout.o
    public c d() {
        return this.f22043f;
    }

    public String toString() {
        if (this.f22039b == null) {
            return super.toString();
        }
        return "RectRulers(" + this.f22039b + ')';
    }
}
