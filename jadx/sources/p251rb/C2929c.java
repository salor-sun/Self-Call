package p251rb;

import Qb.f;
import java.util.List;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.N0;
import p126ic.v0;
import p265sb.h;

/* JADX INFO: renamed from: rb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2929c implements m0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f42519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC2939m f42520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f42521s;

    public C2929c(m0 m0Var, InterfaceC2939m interfaceC2939m, int i10) {
        n.g(m0Var, "originalDescriptor");
        n.g(interfaceC2939m, "declarationDescriptor");
        this.f42519q = m0Var;
        this.f42520r = interfaceC2939m;
        this.f42521s = i10;
    }

    @Override // p251rb.m0
    public boolean C() {
        return this.f42519q.C();
    }

    @Override // p251rb.m0
    public p112hc.n R() {
        p112hc.n nVarR = this.f42519q.R();
        n.f(nVarR, "getStorageManager(...)");
        return nVarR;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return this.f42519q.U(interfaceC2941o, obj);
    }

    @Override // p251rb.m0
    public boolean W() {
        return true;
    }

    @Override // p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        return this.f42520r;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        return this.f42519q.getAnnotations();
    }

    @Override // p251rb.m0
    public int getIndex() {
        return this.f42521s + this.f42519q.getIndex();
    }

    @Override // p251rb.J
    public f getName() {
        f name = this.f42519q.getName();
        n.f(name, "getName(...)");
        return name;
    }

    @Override // p251rb.m0
    public List getUpperBounds() {
        List upperBounds = this.f42519q.getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0VarM = this.f42519q.m();
        n.f(h0VarM, "getSource(...)");
        return h0VarM;
    }

    @Override // p251rb.m0, p251rb.InterfaceC2934h
    public v0 n() {
        v0 v0VarN = this.f42519q.n();
        n.f(v0VarN, "getTypeConstructor(...)");
        return v0VarN;
    }

    @Override // p251rb.m0
    public N0 o() {
        N0 n0O = this.f42519q.o();
        n.f(n0O, "getVariance(...)");
        return n0O;
    }

    @Override // p251rb.InterfaceC2934h
    public AbstractC2530d0 r() {
        AbstractC2530d0 abstractC2530d0R = this.f42519q.r();
        n.f(abstractC2530d0R, "getDefaultType(...)");
        return abstractC2530d0R;
    }

    public String toString() {
        return this.f42519q + "[inner-copy]";
    }

    @Override // p251rb.InterfaceC2939m
    public m0 a() {
        m0 m0VarA = this.f42519q.a();
        n.f(m0VarA, "getOriginal(...)");
        return m0VarA;
    }
}
