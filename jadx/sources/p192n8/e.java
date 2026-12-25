package p192n8;

import p150k8.d;
import p150k8.q;
import p150k8.r;
import p164l8.b;
import p178m8.c;
import p248r8.a;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f39731q;

    public e(c cVar) {
        this.f39731q = cVar;
    }

    q a(c cVar, d dVar, a aVar, b bVar) {
        q qVarC;
        Object objA = cVar.b(a.a(bVar.value())).a();
        boolean zNullSafe = bVar.nullSafe();
        if (objA instanceof q) {
            qVarC = (q) objA;
        } else {
            if (!(objA instanceof r)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            qVarC = ((r) objA).c(dVar, aVar);
        }
        return (qVarC == null || !zNullSafe) ? qVarC : qVarC.a();
    }

    @Override // p150k8.r
    public q c(d dVar, a aVar) {
        b bVar = (b) aVar.c().getAnnotation(b.class);
        if (bVar == null) {
            return null;
        }
        return a(this.f39731q, dVar, aVar, bVar);
    }
}
