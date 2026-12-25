package p335xb;

import Hb.B;
import Qb.c;
import Qb.f;
import java.lang.annotation.Annotation;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends u implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f45213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation[] f45214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f45215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45216d;

    public G(E e10, Annotation[] annotationArr, String str, boolean z10) {
        n.g(e10, "type");
        n.g(annotationArr, "reflectAnnotations");
        this.f45213a = e10;
        this.f45214b = annotationArr;
        this.f45215c = str;
        this.f45216d = z10;
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.B
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public E getType() {
        return this.f45213a;
    }

    @Override // Hb.B
    public boolean a() {
        return this.f45216d;
    }

    @Override // Hb.B
    public f getName() {
        String str = this.f45215c;
        if (str != null) {
            return f.j(str);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(G.class.getName());
        sb2.append(": ");
        sb2.append(a() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    @Override // Hb.InterfaceC0916d
    public List getAnnotations() {
        return k.b(this.f45214b);
    }

    @Override // Hb.InterfaceC0916d
    public C3127g h(c cVar) {
        n.g(cVar, "fqName");
        return k.a(this.f45214b, cVar);
    }
}
