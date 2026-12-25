package p098gc;

import Lb.j;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.g0;
import p251rb.h0;
import p293ub.AbstractC3027s;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends p293ub.O implements InterfaceC2439b {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final j f35979U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final d f35980V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final h f35981W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final i f35982X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final InterfaceC2455s f35983Y;

    public /* synthetic */ O(InterfaceC2939m interfaceC2939m, g0 g0Var, p265sb.h hVar, f fVar, InterfaceC2928b.a aVar, j jVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s, h0 h0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2939m, g0Var, hVar, fVar, aVar, jVar, dVar, hVar2, iVar, interfaceC2455s, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : h0Var);
    }

    @Override // p098gc.InterfaceC2456t
    public h K() {
        return this.f35981W;
    }

    @Override // p098gc.InterfaceC2456t
    public d N() {
        return this.f35980V;
    }

    @Override // p098gc.InterfaceC2456t
    public InterfaceC2455s P() {
        return this.f35983Y;
    }

    @Override // p293ub.O, p293ub.AbstractC3027s
    /* JADX INFO: renamed from: S0 */
    protected AbstractC3027s v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, f fVar, p265sb.h hVar, h0 h0Var) {
        f fVar2;
        n.g(interfaceC2939m, "newOwner");
        n.g(aVar, "kind");
        n.g(hVar, "annotations");
        n.g(h0Var, "source");
        g0 g0Var = (g0) interfaceC2951z;
        if (fVar == null) {
            f name = getName();
            n.f(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        O o10 = new O(interfaceC2939m, g0Var, hVar, fVar2, aVar, k0(), N(), K(), x1(), P(), h0Var);
        o10.f1(X0());
        return o10;
    }

    @Override // p098gc.InterfaceC2456t
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public j k0() {
        return this.f35979U;
    }

    public i x1() {
        return this.f35982X;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(InterfaceC2939m interfaceC2939m, g0 g0Var, p265sb.h hVar, f fVar, InterfaceC2928b.a aVar, j jVar, d dVar, h hVar2, i iVar, InterfaceC2455s interfaceC2455s, h0 h0Var) {
        super(interfaceC2939m, g0Var, hVar, fVar, aVar, h0Var == null ? h0.f42540a : h0Var);
        n.g(interfaceC2939m, "containingDeclaration");
        n.g(hVar, "annotations");
        n.g(fVar, "name");
        n.g(aVar, "kind");
        n.g(jVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar2, "typeTable");
        n.g(iVar, "versionRequirementTable");
        this.f35979U = jVar;
        this.f35980V = dVar;
        this.f35981W = hVar2;
        this.f35982X = iVar;
        this.f35983Y = interfaceC2455s;
    }
}
