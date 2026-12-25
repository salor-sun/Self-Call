package p046d2;

import G1.AbstractC0879a;
import G1.Y;
import I1.A;
import I1.f;
import I1.l;
import I1.n;
import Z1.C1614y;
import android.net.Uri;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o implements m.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f34179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f34181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f34182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f34183f;

    public interface a {
        Object a(Uri uri, InputStream inputStream);
    }

    public o(f fVar, Uri uri, int i10, a aVar) {
        this(fVar, new n.b().i(uri).b(1).a(), i10, aVar);
    }

    public long a() {
        return this.f34181d.p();
    }

    @Override // d2.m.e
    public final void b() {
        this.f34181d.s();
        l lVar = new l(this.f34181d, this.f34179b);
        try {
            lVar.b();
            this.f34183f = this.f34182e.a((Uri) AbstractC0879a.e(this.f34181d.f()), lVar);
        } finally {
            Y.p(lVar);
        }
    }

    public Map d() {
        return this.f34181d.r();
    }

    public final Object e() {
        return this.f34183f;
    }

    public Uri f() {
        return this.f34181d.q();
    }

    public o(f fVar, n nVar, int i10, a aVar) {
        this.f34181d = new A(fVar);
        this.f34179b = nVar;
        this.f34180c = i10;
        this.f34182e = aVar;
        this.f34178a = C1614y.a();
    }

    @Override // d2.m.e
    public final void c() {
    }
}
