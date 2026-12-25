package p251rb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42580b;

    protected x0(String str, boolean z10) {
        n.g(str, "name");
        this.f42579a = str;
        this.f42580b = z10;
    }

    public Integer a(x0 x0Var) {
        n.g(x0Var, "visibility");
        return w0.f42566a.a(this, x0Var);
    }

    public String b() {
        return this.f42579a;
    }

    public final boolean c() {
        return this.f42580b;
    }

    public final String toString() {
        return b();
    }

    public x0 d() {
        return this;
    }
}
