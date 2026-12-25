package p321wb;

import java.lang.annotation.Annotation;
import p026bb.n;
import p251rb.h0;
import p251rb.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation f45074b;

    public b(Annotation annotation) {
        n.g(annotation, "annotation");
        this.f45074b = annotation;
    }

    @Override // p251rb.h0
    public i0 b() {
        i0 i0Var = i0.f42541a;
        n.f(i0Var, "NO_SOURCE_FILE");
        return i0Var;
    }

    public final Annotation d() {
        return this.f45074b;
    }
}
