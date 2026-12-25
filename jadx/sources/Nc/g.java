package Nc;

import Hc.B;
import Hc.D;
import Hc.InterfaceC0921e;
import Hc.v;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mc.e f11755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Mc.c f11758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f11759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f11762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11763i;

    public g(Mc.e eVar, List list, int i10, Mc.c cVar, B b10, int i11, int i12, int i13) {
        n.g(eVar, "call");
        n.g(list, "interceptors");
        n.g(b10, "request");
        this.f11755a = eVar;
        this.f11756b = list;
        this.f11757c = i10;
        this.f11758d = cVar;
        this.f11759e = b10;
        this.f11760f = i11;
        this.f11761g = i12;
        this.f11762h = i13;
    }

    public static /* synthetic */ g d(g gVar, int i10, Mc.c cVar, B b10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f11757c;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f11758d;
        }
        if ((i14 & 4) != 0) {
            b10 = gVar.f11759e;
        }
        if ((i14 & 8) != 0) {
            i11 = gVar.f11760f;
        }
        if ((i14 & 16) != 0) {
            i12 = gVar.f11761g;
        }
        if ((i14 & 32) != 0) {
            i13 = gVar.f11762h;
        }
        int i15 = i12;
        int i16 = i13;
        return gVar.c(i10, cVar, b10, i11, i15, i16);
    }

    @Override // Hc.v.a
    public D a(B b10) {
        n.g(b10, "request");
        if (this.f11757c >= this.f11756b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f11763i++;
        Mc.c cVar = this.f11758d;
        if (cVar != null) {
            if (!cVar.j().g(b10.n())) {
                throw new IllegalStateException(("network interceptor " + this.f11756b.get(this.f11757c - 1) + " must retain the same host and port").toString());
            }
            if (this.f11763i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f11756b.get(this.f11757c - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarD = d(this, this.f11757c + 1, null, b10, 0, 0, 0, 58, null);
        v vVar = (v) this.f11756b.get(this.f11757c);
        D dA = vVar.a(gVarD);
        if (dA == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (this.f11758d != null && this.f11757c + 1 < this.f11756b.size() && gVarD.f11763i != 1) {
            throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
        }
        if (dA.m() != null) {
            return dA;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }

    @Override // Hc.v.a
    public B b() {
        return this.f11759e;
    }

    public final g c(int i10, Mc.c cVar, B b10, int i11, int i12, int i13) {
        n.g(b10, "request");
        return new g(this.f11755a, this.f11756b, i10, cVar, b10, i11, i12, i13);
    }

    @Override // Hc.v.a
    public InterfaceC0921e call() {
        return this.f11755a;
    }

    public final Mc.e e() {
        return this.f11755a;
    }

    public final int f() {
        return this.f11760f;
    }

    public final Mc.c g() {
        return this.f11758d;
    }

    public final int h() {
        return this.f11761g;
    }

    public final B i() {
        return this.f11759e;
    }

    public final int j() {
        return this.f11762h;
    }

    public int k() {
        return this.f11761g;
    }
}
