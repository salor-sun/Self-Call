package p041cc;

import Qb.f;
import p026bb.n;
import p126ic.S;
import p251rb.InterfaceC2927a;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2927a f27936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f27937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC2927a interfaceC2927a, S s10, f fVar, g gVar) {
        super(s10, gVar);
        n.g(interfaceC2927a, "declarationDescriptor");
        n.g(s10, "receiverType");
        this.f27936c = interfaceC2927a;
        this.f27937d = fVar;
    }

    @Override // p041cc.f
    public f a() {
        return this.f27937d;
    }

    public InterfaceC2927a c() {
        return this.f27936c;
    }

    public String toString() {
        return "Cxt { " + c() + " }";
    }
}
