package p070ec;

import Nb.a;
import Nb.d;
import Nb.h;
import Nb.i;
import Nb.j;
import java.util.List;
import p026bb.n;
import p098gc.InterfaceC2455s;
import p251rb.InterfaceC2939m;

/* JADX INFO: renamed from: ec.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2374p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2372n f34765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f34766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2939m f34767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f34768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f34769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f34770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC2455s f34771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final X f34772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final K f34773i;

    public C2374p(C2372n c2372n, d dVar, InterfaceC2939m interfaceC2939m, h hVar, i iVar, a aVar, InterfaceC2455s interfaceC2455s, X x10, List list) {
        String strA;
        n.g(c2372n, "components");
        n.g(dVar, "nameResolver");
        n.g(interfaceC2939m, "containingDeclaration");
        n.g(hVar, "typeTable");
        n.g(iVar, "versionRequirementTable");
        n.g(aVar, "metadataVersion");
        n.g(list, "typeParameters");
        this.f34765a = c2372n;
        this.f34766b = dVar;
        this.f34767c = interfaceC2939m;
        this.f34768d = hVar;
        this.f34769e = iVar;
        this.f34770f = aVar;
        this.f34771g = interfaceC2455s;
        this.f34772h = new X(this, x10, list, "Deserializer for \"" + interfaceC2939m.getName() + '\"', (interfaceC2455s == null || (strA = interfaceC2455s.a()) == null) ? "[container not found]" : strA);
        this.f34773i = new K(this);
    }

    public static /* synthetic */ C2374p b(C2374p c2374p, InterfaceC2939m interfaceC2939m, List list, d dVar, h hVar, i iVar, a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dVar = c2374p.f34766b;
        }
        d dVar2 = dVar;
        if ((i10 & 8) != 0) {
            hVar = c2374p.f34768d;
        }
        h hVar2 = hVar;
        if ((i10 & 16) != 0) {
            iVar = c2374p.f34769e;
        }
        i iVar2 = iVar;
        if ((i10 & 32) != 0) {
            aVar = c2374p.f34770f;
        }
        return c2374p.a(interfaceC2939m, list, dVar2, hVar2, iVar2, aVar);
    }

    public final C2374p a(InterfaceC2939m interfaceC2939m, List list, d dVar, h hVar, i iVar, a aVar) {
        n.g(interfaceC2939m, "descriptor");
        n.g(list, "typeParameterProtos");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        n.g(iVar, "versionRequirementTable");
        n.g(aVar, "metadataVersion");
        return new C2374p(this.f34765a, dVar, interfaceC2939m, hVar, j.b(aVar) ? iVar : this.f34769e, aVar, this.f34771g, this.f34772h, list);
    }

    public final C2372n c() {
        return this.f34765a;
    }

    public final InterfaceC2455s d() {
        return this.f34771g;
    }

    public final InterfaceC2939m e() {
        return this.f34767c;
    }

    public final K f() {
        return this.f34773i;
    }

    public final d g() {
        return this.f34766b;
    }

    public final p112hc.n h() {
        return this.f34765a.u();
    }

    public final X i() {
        return this.f34772h;
    }

    public final h j() {
        return this.f34768d;
    }

    public final i k() {
        return this.f34769e;
    }
}
