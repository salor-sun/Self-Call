package p335xb;

import Hb.InterfaceC0913a;
import Hb.InterfaceC0915c;
import Qb.f;
import java.lang.annotation.Annotation;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC3128h implements InterfaceC0915c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Annotation f45243c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, Annotation annotation) {
        super(fVar, null);
        n.g(annotation, "annotation");
        this.f45243c = annotation;
    }

    @Override // Hb.InterfaceC0915c
    public InterfaceC0913a a() {
        return new C3127g(this.f45243c);
    }
}
