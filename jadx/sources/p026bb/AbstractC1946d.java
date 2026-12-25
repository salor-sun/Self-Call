package p026bb;

import Za.b;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import p125ib.c;
import p125ib.f;
import p125ib.n;

/* JADX INFO: renamed from: bb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1946d implements c, Serializable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Object f27340w = a.f27347q;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient c f27341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Object f27342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Class f27343s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f27344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f27345u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f27346v;

    /* JADX INFO: renamed from: bb.d$a */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final a f27347q = new a();

        private a() {
        }
    }

    protected AbstractC1946d(Object obj, Class cls, String str, String str2, boolean z10) {
        this.f27342r = obj;
        this.f27343s = cls;
        this.f27344t = str;
        this.f27345u = str2;
        this.f27346v = z10;
    }

    protected abstract c D();

    public Object E() {
        return this.f27342r;
    }

    public f F() {
        Class cls = this.f27343s;
        if (cls == null) {
            return null;
        }
        return this.f27346v ? E.c(cls) : E.b(cls);
    }

    protected c G() {
        c cVarO = o();
        if (cVarO != this) {
            return cVarO;
        }
        throw new b();
    }

    public String H() {
        return this.f27345u;
    }

    @Override // p125ib.c
    public List b() {
        return G().b();
    }

    @Override // p125ib.c
    public n e() {
        return G().e();
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return G().getAnnotations();
    }

    @Override // p125ib.c
    public String getName() {
        return this.f27344t;
    }

    public c o() {
        c cVar = this.f27341q;
        if (cVar != null) {
            return cVar;
        }
        c cVarD = D();
        this.f27341q = cVarD;
        return cVarD;
    }

    @Override // p125ib.c
    public Object u(Map map) {
        return G().u(map);
    }
}
