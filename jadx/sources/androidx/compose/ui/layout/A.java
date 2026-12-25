package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
final class A implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f21938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f21939d;

    public A(String str) {
        this.f21937b = str;
        this.f21938c = q.a(str);
        this.f21939d = q.a(str + " maximum");
    }

    @Override // androidx.compose.ui.layout.z
    public o a() {
        return this.f21938c;
    }

    @Override // androidx.compose.ui.layout.z
    public o b() {
        return this.f21939d;
    }

    public String toString() {
        return this.f21937b;
    }
}
