package p011aa;

import L9.c;
import L9.l;
import Ma.j;
import Na.AbstractC1199u;
import T9.q;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.a;
import java.util.List;
import kotlin.Lazy;
import p026bb.E;
import p125ib.d;
import p125ib.e;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f20025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f20026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f20027c;

    public i(n nVar) {
        p026bb.n.g(nVar, "type");
        this.f20025a = nVar;
        this.f20026b = new f(nVar);
        this.f20027c = j.b(new p012ab.a() { // from class: aa.h
            @Override // p012ab.a
            public final Object invoke() {
                return i.i(this.f20024q);
            }
        });
    }

    private final SharedRef f(SharedRef sharedRef) throws q {
        Object ref = sharedRef.getRef();
        if (ref != null) {
            n nVarH = h();
            e eVarD = nVarH != null ? nVarH.d() : null;
            d dVar = eVarD instanceof d ? (d) eVarD : null;
            if (dVar != null && !l.a(dVar, ref.getClass())) {
                throw new q(this.f20025a, sharedRef.getClass());
            }
        }
        return sharedRef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n i(i iVar) {
        List listN;
        e eVarD = iVar.f20025a.d();
        d dVar = eVarD instanceof d ? (d) eVarD : null;
        n nVar = iVar.f20025a;
        while (dVar != null) {
            if (p026bb.n.c(dVar, E.b(SharedRef.class))) {
                p pVar = (nVar == null || (listN = nVar.n()) == null) ? null : (p) AbstractC1199u.j0(listN);
                if (p026bb.n.c(pVar, p.f37749c.c())) {
                    return null;
                }
                n nVarC = pVar != null ? pVar.c() : null;
                if (nVarC != null) {
                    return nVarC;
                }
                throw new IllegalArgumentException(("The " + iVar.h() + " type should contain the type of the inner ref").toString());
            }
            nVar = (n) AbstractC1199u.l0(dVar.m());
            e eVarD2 = nVar != null ? nVar.d() : null;
            dVar = eVarD2 instanceof d ? (d) eVarD2 : null;
        }
        return null;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return this.f20026b.b();
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return this.f20026b.c();
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public SharedRef d(Object obj, c cVar, boolean z10) throws q {
        p026bb.n.g(obj, "value");
        SharedRef sharedRefF = f((SharedRef) this.f20026b.a(obj, cVar, z10));
        p026bb.n.e(sharedRefF, "null cannot be cast to non-null type T of expo.modules.kotlin.sharedobjects.SharedRefTypeConverter");
        return sharedRefF;
    }

    public final n h() {
        return (n) this.f20027c.getValue();
    }
}
