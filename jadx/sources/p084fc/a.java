package p084fc;

import Mb.b;
import Qb.c;
import Sb.g;
import Sb.i;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p056dc.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f35585r = new a();

    /* JADX WARN: Illegal instructions before constructor call */
    private a() {
        g gVarD = g.d();
        b.a(gVarD);
        n.f(gVarD, "apply(...)");
        i.f fVar = b.f10951a;
        n.f(fVar, "packageFqName");
        i.f fVar2 = b.f10953c;
        n.f(fVar2, "constructorAnnotation");
        i.f fVar3 = b.f10952b;
        n.f(fVar3, "classAnnotation");
        i.f fVar4 = b.f10954d;
        n.f(fVar4, "functionAnnotation");
        i.f fVar5 = b.f10955e;
        n.f(fVar5, "propertyAnnotation");
        i.f fVar6 = b.f10956f;
        n.f(fVar6, "propertyGetterAnnotation");
        i.f fVar7 = b.f10957g;
        n.f(fVar7, "propertySetterAnnotation");
        i.f fVar8 = b.f10959i;
        n.f(fVar8, "enumEntryAnnotation");
        i.f fVar9 = b.f10958h;
        n.f(fVar9, "compileTimeValue");
        i.f fVar10 = b.f10960j;
        n.f(fVar10, "parameterAnnotation");
        i.f fVar11 = b.f10961k;
        n.f(fVar11, "typeAnnotation");
        i.f fVar12 = b.f10962l;
        n.f(fVar12, "typeParameterAnnotation");
        super(gVarD, fVar, fVar2, fVar3, fVar4, null, fVar5, fVar6, fVar7, null, null, null, fVar8, fVar9, fVar10, fVar11, fVar12);
    }

    private final String s(c cVar) {
        if (cVar.c()) {
            return "default-package";
        }
        String strF = cVar.f().f();
        n.f(strF, "asString(...)");
        return strF;
    }

    public final String q(c cVar) {
        n.g(cVar, "fqName");
        return s(cVar) + ".kotlin_builtins";
    }

    public final String r(c cVar) {
        n.g(cVar, "fqName");
        return q.G(cVar.a(), '.', '/', false, 4, null) + '/' + q(cVar);
    }
}
