package G;

import Na.AbstractC1199u;
import java.util.List;

/* JADX INFO: renamed from: G.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0865v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f6055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A1 f6056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0805b f6057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f6058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final R0 f6059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f6060g;

    public C0865v0(AbstractC0859t0 abstractC0859t0, Object obj, Q q10, A1 a10, C0805b c0805b, List list, R0 r10, List list2) {
        this.f6054a = obj;
        this.f6055b = q10;
        this.f6056c = a10;
        this.f6057d = c0805b;
        this.f6058e = list;
        this.f6059f = r10;
        this.f6060g = list2;
    }

    public final C0805b a() {
        return this.f6057d;
    }

    public final Q b() {
        return this.f6055b;
    }

    public final AbstractC0859t0 c() {
        return null;
    }

    public final List d() {
        return this.f6058e;
    }

    public final R0 e() {
        return this.f6059f;
    }

    public final Object f() {
        return this.f6054a;
    }

    public final A1 g() {
        return this.f6056c;
    }

    public final void h() {
        List list = this.f6058e;
        Q q10 = this.f6055b;
        p026bb.n.e(q10, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        this.f6058e = AbstractC1199u.F0(list, ((B) q10).N(this.f6057d));
    }
}
