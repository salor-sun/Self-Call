package p153kb;

import Lb.j;
import Lb.u;
import Ma.InterfaceC1153e;
import Nb.c;
import Pb.e;
import Pb.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.n;
import p070ec.K;
import p125ib.g;
import p167lb.C2624i0;
import p167lb.C2627k;
import p167lb.j1;
import p251rb.g0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* synthetic */ class a extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f38572z = new a();

        a() {
            super(2, K.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final g0 w(K k10, j jVar) {
            n.g(k10, "p0");
            n.g(jVar, "p1");
            return k10.s(jVar);
        }
    }

    public static final g a(InterfaceC1153e interfaceC1153e) {
        n.g(interfaceC1153e, "<this>");
        Metadata metadata = (Metadata) interfaceC1153e.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 == null) {
            return null;
        }
        Pair pairJ = h.j(strArrD1, metadata.d2());
        e eVar = (e) pairJ.getFirst();
        j jVar = (j) pairJ.getSecond();
        c cVar = new c(metadata.mv(), (metadata.xi() & 8) != 0);
        Class<?> cls = interfaceC1153e.getClass();
        u uVarQ0 = jVar.q0();
        n.f(uVarQ0, "getTypeTable(...)");
        return new C2624i0(C2627k.f39078t, (g0) j1.h(cls, jVar, eVar, new Nb.h(uVarQ0), cVar, a.f38572z));
    }
}
