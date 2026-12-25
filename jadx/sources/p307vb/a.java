package p307vb;

import p026bb.n;
import p251rb.w0;
import p251rb.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f44774c = new a();

    private a() {
        super("package", false);
    }

    @Override // p251rb.x0
    public Integer a(x0 x0Var) {
        n.g(x0Var, "visibility");
        if (this == x0Var) {
            return 0;
        }
        return w0.f42566a.b(x0Var) ? 1 : -1;
    }

    @Override // p251rb.x0
    public String b() {
        return "public/*package*/";
    }

    @Override // p251rb.x0
    public x0 d() {
        return w0.g.f42575c;
    }
}
