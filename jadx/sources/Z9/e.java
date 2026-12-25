package Z9;

import Ma.D;
import Ma.j;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import T9.y;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import p026bb.E;
import p039ca.AbstractC1988x;
import p039ca.a0;
import p125ib.m;
import p125ib.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f19662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f19663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O9.e f19664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f19665d;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final expo.modules.kotlin.types.b f19666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f19667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f19668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f19669d;

        public a(expo.modules.kotlin.types.b bVar, b bVar2, boolean z10, List list) {
            p026bb.n.g(bVar, "typeConverter");
            p026bb.n.g(bVar2, "fieldAnnotation");
            p026bb.n.g(list, "validators");
            this.f19666a = bVar;
            this.f19667b = bVar2;
            this.f19668c = z10;
            this.f19669d = list;
        }

        public final b a() {
            return this.f19667b;
        }

        public final expo.modules.kotlin.types.b b() {
            return this.f19666a;
        }

        public final List c() {
            return this.f19669d;
        }

        public final boolean d() {
            return this.f19668c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f19666a, aVar.f19666a) && p026bb.n.c(this.f19667b, aVar.f19667b) && this.f19668c == aVar.f19668c && p026bb.n.c(this.f19669d, aVar.f19669d);
        }

        public int hashCode() {
            return (((((this.f19666a.hashCode() * 31) + this.f19667b.hashCode()) * 31) + Boolean.hashCode(this.f19668c)) * 31) + this.f19669d.hashCode();
        }

        public String toString() {
            return "PropertyDescriptor(typeConverter=" + this.f19666a + ", fieldAnnotation=" + this.f19667b + ", isRequired=" + this.f19668c + ", validators=" + this.f19669d + ")";
        }
    }

    public e(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "type");
        this.f19662a = a0Var;
        this.f19663b = nVar;
        this.f19664c = new O9.e();
        this.f19665d = j.b(new p012ab.a() { // from class: Z9.d
            @Override // p012ab.a
            public final Object invoke() {
                return e.n(this.f19661q);
            }
        });
    }

    private final c j(ReadableMap readableMap, L9.c cVar, boolean z10) throws T9.n {
        CodedException unexpectedException;
        p125ib.e eVarD = this.f19663b.d();
        p026bb.n.e(eVarD, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        Object objA = k((p125ib.d) eVarD).a();
        for (Map.Entry entry : l().entrySet()) {
            m mVar = (m) entry.getKey();
            a aVar = (a) entry.getValue();
            String strKey = aVar.a().key();
            if (q.i0(strKey)) {
                strKey = null;
            }
            if (strKey == null) {
                strKey = mVar.getName();
            }
            if (readableMap.hasKey(strKey)) {
                Dynamic dynamic = readableMap.getDynamic(strKey);
                try {
                    Field fieldB = p153kb.c.b(mVar);
                    p026bb.n.d(fieldB);
                    try {
                        Object objA2 = aVar.b().a(dynamic, cVar, z10);
                        if (objA2 != null) {
                            Iterator it = aVar.c().iterator();
                            if (it.hasNext()) {
                                android.support.v4.media.session.b.a(it.next());
                                p026bb.n.e(null, "null cannot be cast to non-null type expo.modules.kotlin.records.FieldValidator<kotlin.Any>");
                                throw null;
                            }
                        }
                        fieldB.setAccessible(true);
                        fieldB.set(objA, objA2);
                        D d10 = D.f10906a;
                        dynamic.recycle();
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            unexpectedException = (CodedException) th;
                        } else if (th instanceof p053d9.a) {
                            String strA = ((p053d9.a) th).a();
                            p026bb.n.f(strA, "getCode(...)");
                            unexpectedException = new CodedException(strA, ((p053d9.a) th).getMessage(), ((p053d9.a) th).getCause());
                        } else {
                            unexpectedException = new UnexpectedException(th);
                        }
                        throw new T9.m(mVar.getName(), mVar.e(), dynamic.getType(), unexpectedException);
                    }
                } catch (Throwable th2) {
                    dynamic.recycle();
                    throw th2;
                }
            } else if (aVar.d()) {
                throw new T9.n(mVar);
            }
        }
        p026bb.n.e(objA, "null cannot be cast to non-null type T of expo.modules.kotlin.records.RecordTypeConverter");
        return (c) objA;
    }

    private final O9.a k(p125ib.d dVar) {
        return this.f19664c.d(dVar);
    }

    private final Map l() {
        return (Map) this.f19665d.getValue();
    }

    private final List m(m mVar) {
        Object next;
        List annotations = mVar.getAnnotations();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(annotations, 10));
        Iterator it = annotations.iterator();
        while (true) {
            Pair pairA = null;
            if (!it.hasNext()) {
                break;
            }
            Annotation annotation = (Annotation) it.next();
            Iterator it2 = Za.a.a(annotation).getAnnotations().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((Annotation) next) instanceof Z9.a));
            Z9.a aVar = (Z9.a) next;
            if (aVar != null) {
                pairA = v.a(annotation, aVar);
            }
            arrayList.add(pairA);
        }
        List listG0 = AbstractC1199u.g0(arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listG0, 10));
        Iterator it3 = listG0.iterator();
        if (!it3.hasNext()) {
            return arrayList2;
        }
        Pair pair = (Pair) it3.next();
        Object objA = p139jb.c.a(E.b(((Z9.a) pair.getSecond()).binder()));
        p026bb.n.e(objA, "null cannot be cast to non-null type expo.modules.kotlin.records.ValidationBinder");
        android.support.v4.media.session.b.a(objA);
        mVar.e();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map n(e eVar) {
        Object objA;
        Object next;
        p125ib.e eVarD = eVar.f19663b.d();
        p026bb.n.e(eVarD, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        Collection<m> collectionC = p139jb.c.c((p125ib.d) eVarD);
        ArrayList arrayList = new ArrayList();
        for (m mVar : collectionC) {
            Iterator it = mVar.getAnnotations().iterator();
            do {
                objA = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Annotation) next) instanceof b));
            b bVar = (b) next;
            if (bVar != null) {
                expo.modules.kotlin.types.b bVarA = eVar.f19662a.a(mVar.e());
                for (Object obj : mVar.getAnnotations()) {
                    if (((Annotation) obj) instanceof f) {
                        objA = obj;
                        break;
                    }
                }
                objA = v.a(mVar, new a(bVarA, bVar, ((f) objA) != null, eVar.m(mVar)));
            }
            if (objA != null) {
                arrayList.add(objA);
            }
        }
        return O.r(arrayList);
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17975C);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public c e(Object obj, L9.c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        return obj instanceof ReadableMap ? j((ReadableMap) obj, cVar, z10) : (c) obj;
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c f(Dynamic dynamic, L9.c cVar, boolean z10) throws y {
        CodedException unexpectedException;
        p026bb.n.g(dynamic, "value");
        try {
            ReadableMap readableMapAsMap = dynamic.asMap();
            if (readableMapAsMap != null) {
                return j(readableMapAsMap, cVar, z10);
            }
            throw new DynamicCastException(E.b(ReadableMap.class));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof p053d9.a) {
                p053d9.a aVar = (p053d9.a) th;
                String strA = aVar.a();
                p026bb.n.f(strA, "getCode(...)");
                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new y(this.f19663b, unexpectedException);
        }
    }
}
