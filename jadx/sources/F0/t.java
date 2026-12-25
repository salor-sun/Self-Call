package F0;

import G.c2;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c2 f4984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f4985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4986c;

    public t(c2 c2Var, t tVar) {
        this.f4984a = c2Var;
        this.f4985b = tVar;
        this.f4986c = c2Var.getValue();
    }

    public final Typeface a() {
        Object obj = this.f4986c;
        p026bb.n.e(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean b() {
        if (this.f4984a.getValue() != this.f4986c) {
            return true;
        }
        t tVar = this.f4985b;
        return tVar != null && tVar.b();
    }
}
