package p192n8;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p150k8.d;
import p150k8.o;
import p150k8.p;
import p150k8.q;
import p150k8.r;
import p178m8.h;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f39747c = f(o.f38537q);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f39748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f39749b;

    class a implements r {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f39750q;

        a(p pVar) {
            this.f39750q = pVar;
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            a aVar2 = null;
            if (aVar.c() == Object.class) {
                return new i(dVar, this.f39750q, aVar2);
            }
            return null;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39751a;

        static {
            int[] iArr = new int[p262s8.b.values().length];
            f39751a = iArr;
            try {
                iArr[p262s8.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39751a[p262s8.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39751a[p262s8.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39751a[p262s8.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39751a[p262s8.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39751a[p262s8.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ i(d dVar, p pVar, a aVar) {
        this(dVar, pVar);
    }

    public static r e(p pVar) {
        return pVar == o.f38537q ? f39747c : f(pVar);
    }

    private static r f(p pVar) {
        return new a(pVar);
    }

    private Object g(p262s8.a aVar, p262s8.b bVar) throws IOException {
        int i10 = b.f39751a[bVar.ordinal()];
        if (i10 == 3) {
            return aVar.r0();
        }
        if (i10 == 4) {
            return this.f39749b.a(aVar);
        }
        if (i10 == 5) {
            return Boolean.valueOf(aVar.T());
        }
        if (i10 == 6) {
            aVar.o0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + bVar);
    }

    private Object h(p262s8.a aVar, p262s8.b bVar) throws IOException {
        int i10 = b.f39751a[bVar.ordinal()];
        if (i10 == 1) {
            aVar.a();
            return new ArrayList();
        }
        if (i10 != 2) {
            return null;
        }
        aVar.b();
        return new h();
    }

    @Override // p150k8.q
    public Object b(p262s8.a aVar) throws IOException {
        p262s8.b bVarX0 = aVar.x0();
        Object objH = h(aVar, bVarX0);
        if (objH == null) {
            return g(aVar, bVarX0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.J()) {
                String strA0 = objH instanceof Map ? aVar.a0() : null;
                p262s8.b bVarX1 = aVar.x0();
                Object objH2 = h(aVar, bVarX1);
                boolean z10 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, bVarX1);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strA0, objH2);
                }
                if (z10) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.o();
                } else {
                    aVar.s();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // p150k8.q
    public void d(c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.P();
            return;
        }
        q qVarL = this.f39748a.l(obj.getClass());
        if (!(qVarL instanceof i)) {
            qVarL.d(cVar, obj);
        } else {
            cVar.j();
            cVar.s();
        }
    }

    private i(d dVar, p pVar) {
        this.f39748a = dVar;
        this.f39749b = pVar;
    }
}
