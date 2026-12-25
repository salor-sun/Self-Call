package p192n8;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p150k8.d;
import p150k8.q;
import p262s8.a;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
final class l extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f39777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f39778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f39779c;

    l(d dVar, q qVar, Type type) {
        this.f39777a = dVar;
        this.f39778b = qVar;
        this.f39779c = type;
    }

    private static Type e(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    private static boolean f(q qVar) {
        q qVarE;
        while ((qVar instanceof k) && (qVarE = ((k) qVar).e()) != qVar) {
            qVar = qVarE;
        }
        return qVar instanceof j.b;
    }

    @Override // p150k8.q
    public Object b(a aVar) {
        return this.f39778b.b(aVar);
    }

    @Override // p150k8.q
    public void d(c cVar, Object obj) {
        q qVarM = this.f39778b;
        Type typeE = e(this.f39779c, obj);
        if (typeE != this.f39779c) {
            qVarM = this.f39777a.m(p248r8.a.b(typeE));
            if ((qVarM instanceof j.b) && !f(this.f39778b)) {
                qVarM = this.f39778b;
            }
        }
        qVarM.d(cVar, obj);
    }
}
