package p307vb;

import p026bb.n;
import p251rb.w0;
import p251rb.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f44775c = new b();

    private b() {
        super("protected_and_package", true);
    }

    @Override // p251rb.x0
    public Integer a(x0 x0Var) {
        n.g(x0Var, "visibility");
        if (n.c(this, x0Var)) {
            return 0;
        }
        if (x0Var == w0.b.f42570c) {
            return null;
        }
        return w0.f42566a.b(x0Var) ? 1 : -1;
    }

    @Override // p251rb.x0
    public String b() {
        return "protected/*protected and package*/";
    }

    @Override // p251rb.x0
    public x0 d() {
        return w0.g.f42575c;
    }
}
