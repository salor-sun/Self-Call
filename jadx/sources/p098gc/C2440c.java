package p098gc;

import Lb.e;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.h0;
import p293ub.C3018i;

/* JADX INFO: renamed from: gc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2440c extends C3018i implements InterfaceC2439b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final e f35999V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final d f36000W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final h f36001X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final i f36002Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final InterfaceC2455s f36003Z;

    public /* synthetic */ C2440c(InterfaceC2931e interfaceC2931e, InterfaceC2938l interfaceC2938l, p265sb.h hVar, boolean z10, InterfaceC2928b.a aVar, e eVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s, h0 h0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2931e, interfaceC2938l, hVar, z10, aVar, eVar, dVar, hVar2, iVar, interfaceC2455s, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : h0Var);
    }

    @Override // p098gc.InterfaceC2456t
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public e k0() {
        return this.f35999V;
    }

    public i B1() {
        return this.f36002Y;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z
    public boolean I() {
        return false;
    }

    @Override // p098gc.InterfaceC2456t
    public h K() {
        return this.f36001X;
    }

    @Override // p098gc.InterfaceC2456t
    public d N() {
        return this.f36000W;
    }

    @Override // p098gc.InterfaceC2456t
    public InterfaceC2455s P() {
        return this.f36003Z;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z
    public boolean s() {
        return false;
    }

    @Override // p293ub.AbstractC3027s, p251rb.D
    public boolean v() {
        return false;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z
    public boolean z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.C3018i
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C2440c v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, f fVar, p265sb.h hVar, h0 h0Var) {
        n.g(interfaceC2939m, "newOwner");
        n.g(aVar, "kind");
        n.g(hVar, "annotations");
        n.g(h0Var, "source");
        C2440c c2440c = new C2440c((InterfaceC2931e) interfaceC2939m, (InterfaceC2938l) interfaceC2951z, hVar, this.f43976U, aVar, k0(), N(), K(), B1(), P(), h0Var);
        c2440c.f1(X0());
        return c2440c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2440c(InterfaceC2931e interfaceC2931e, InterfaceC2938l interfaceC2938l, p265sb.h hVar, boolean z10, InterfaceC2928b.a aVar, e eVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s, h0 h0Var) {
        super(interfaceC2931e, interfaceC2938l, hVar, z10, aVar, h0Var == null ? h0.f42540a : h0Var);
        n.g(interfaceC2931e, "containingDeclaration");
        n.g(hVar, "annotations");
        n.g(aVar, "kind");
        n.g(eVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar2, "typeTable");
        n.g(iVar, "versionRequirementTable");
        this.f35999V = eVar;
        this.f36000W = dVar;
        this.f36001X = hVar2;
        this.f36002Y = iVar;
        this.f36003Z = interfaceC2455s;
    }
}
