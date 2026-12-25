package B0;

import G.c2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class k implements AbstractC0689h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G f967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1 f970f;

    public k(w wVar, x xVar, G g10, n nVar, v vVar) {
        this.f965a = wVar;
        this.f966b = xVar;
        this.f967c = g10;
        this.f968d = nVar;
        this.f969e = vVar;
        this.f970f = new Function1() { // from class: B0.i
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return k.e(this.f962q, (E) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(k kVar, E e10) {
        return kVar.f(E.b(e10, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final c2 f(final E e10) {
        return this.f967c.b(e10, new Function1() { // from class: B0.j
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return k.g(this.f963q, e10, (Function1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H g(k kVar, E e10, Function1 function1) {
        H hA = kVar.f968d.a(e10, kVar.f965a, function1, kVar.f970f);
        if (hA != null) {
            return hA;
        }
        H hA2 = kVar.f969e.a(e10, kVar.f965a, function1, kVar.f970f);
        if (hA2 != null) {
            return hA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // B0.AbstractC0689h.b
    public c2 b(AbstractC0689h abstractC0689h, r rVar, int i10, int i11) {
        return f(new E(this.f966b.b(abstractC0689h), this.f966b.c(rVar), this.f966b.a(i10), this.f966b.d(i11), this.f965a.a(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k(w wVar, x xVar, G g10, n nVar, v vVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, (i10 & 2) != 0 ? x.f1015a.a() : xVar, (i10 & 4) != 0 ? l.b() : g10, (i10 & 8) != 0 ? new n(l.a(), null, 2, 0 == true ? 1 : 0) : nVar, (i10 & 16) != 0 ? new v() : vVar);
    }
}
