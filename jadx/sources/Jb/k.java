package Jb;

import Ab.InterfaceC0647u;
import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.C2372n;
import p070ec.C2383z;
import p070ec.InterfaceC2371m;
import p070ec.InterfaceC2373o;
import p070ec.InterfaceC2380w;
import p251rb.M;
import p293ub.C3021l;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7991b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2372n f7992a;

    public static final class a {

        /* JADX INFO: renamed from: Jb.k$a$a, reason: collision with other inner class name */
        public static final class C0123a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f7993a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final n f7994b;

            public C0123a(k kVar, n nVar) {
                p026bb.n.g(kVar, "deserializationComponentsForJava");
                p026bb.n.g(nVar, "deserializedDescriptorResolver");
                this.f7993a = kVar;
                this.f7994b = nVar;
            }

            public final k a() {
                return this.f7993a;
            }

            public final n b() {
                return this.f7994b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0123a a(v vVar, v vVar2, InterfaceC0647u interfaceC0647u, String str, InterfaceC2380w interfaceC2380w, Gb.b bVar) {
            p026bb.n.g(vVar, "kotlinClassFinder");
            p026bb.n.g(vVar2, "jvmBuiltInsKotlinClassFinder");
            p026bb.n.g(interfaceC0647u, "javaClassFinder");
            p026bb.n.g(str, "moduleName");
            p026bb.n.g(interfaceC2380w, "errorReporter");
            p026bb.n.g(bVar, "javaSourceElementFactory");
            p112hc.f fVar = new p112hc.f("DeserializationComponentsForJava.ModuleData");
            p237qb.k kVar = new p237qb.k(fVar, qb.k.a.FROM_DEPENDENCIES);
            Qb.f fVarO = Qb.f.o('<' + str + '>');
            p026bb.n.f(fVarO, "special(...)");
            p293ub.F f10 = new p293ub.F(fVarO, fVar, kVar, null, null, null, 56, null);
            kVar.F0(f10);
            kVar.N0(f10, true);
            n nVar = new n();
            Db.o oVar = new Db.o();
            M m10 = new M(fVar, f10);
            Db.j jVarB = l.b(interfaceC0647u, f10, fVar, m10, vVar, nVar, interfaceC2380w, bVar, oVar, (IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? D.a.f7916a : null);
            k kVarA = l.a(f10, fVar, m10, jVarB, vVar, nVar, interfaceC2380w, Nb.c.f11736i);
            nVar.o(kVarA);
            Bb.j jVar = Bb.j.f2162a;
            p026bb.n.f(jVar, "EMPTY");
            Zb.c cVar = new Zb.c(jVarB, jVar);
            oVar.c(cVar);
            p237qb.w wVar = new p237qb.w(fVar, vVar2, f10, m10, kVar.M0(), kVar.M0(), InterfaceC2373o.a.f34764a, p140jc.p.f38427b.a(), new p013ac.b(fVar, AbstractC1199u.l()));
            f10.d1(f10);
            f10.V0(new C3021l(AbstractC1199u.o(cVar.a(), wVar), "CompositeProvider@RuntimeModuleData for " + f10));
            return new C0123a(kVarA, nVar);
        }

        private a() {
        }
    }

    public k(p112hc.n nVar, p251rb.H h10, InterfaceC2373o interfaceC2373o, o oVar, C0961h c0961h, Db.j jVar, M m10, InterfaceC2380w interfaceC2380w, p363zb.c cVar, InterfaceC2371m interfaceC2371m, p140jc.p pVar, p168lc.a aVar) {
        p279tb.c cVarM0;
        p279tb.a aVarM0;
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(h10, "moduleDescriptor");
        p026bb.n.g(interfaceC2373o, "configuration");
        p026bb.n.g(oVar, "classDataFinder");
        p026bb.n.g(c0961h, "annotationAndConstantLoader");
        p026bb.n.g(jVar, "packageFragmentProvider");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(interfaceC2380w, "errorReporter");
        p026bb.n.g(cVar, "lookupTracker");
        p026bb.n.g(interfaceC2371m, "contractDeserializer");
        p026bb.n.g(pVar, "kotlinTypeChecker");
        p026bb.n.g(aVar, "typeAttributeTranslators");
        p209ob.i iVarP = h10.p();
        p237qb.k kVar = iVarP instanceof p237qb.k ? (p237qb.k) iVarP : null;
        this.f7992a = new C2372n(nVar, h10, interfaceC2373o, oVar, c0961h, jVar, ec.B.a.f34639a, interfaceC2380w, cVar, p.f8005a, AbstractC1199u.l(), m10, interfaceC2371m, (kVar == null || (aVarM0 = kVar.M0()) == null) ? p279tb.a.C0586a.f43293a : aVarM0, (kVar == null || (cVarM0 = kVar.M0()) == null) ? tb.c.b.f43295a : cVarM0, Pb.h.f12919a.a(), pVar, new p013ac.b(nVar, AbstractC1199u.l()), aVar.a(), C2383z.f34793a);
    }

    public final C2372n a() {
        return this.f7992a;
    }
}
