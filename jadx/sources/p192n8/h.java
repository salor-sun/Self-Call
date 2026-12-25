package p192n8;

import java.io.IOException;
import p150k8.d;
import p150k8.l;
import p150k8.o;
import p150k8.p;
import p150k8.q;
import p150k8.r;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r f39743b = f(o.f38538r);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f39744a;

    class a implements r {
        a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            if (aVar.c() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39746a;

        static {
            int[] iArr = new int[p262s8.b.values().length];
            f39746a = iArr;
            try {
                iArr[p262s8.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39746a[p262s8.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39746a[p262s8.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(p pVar) {
        this.f39744a = pVar;
    }

    public static r e(p pVar) {
        return pVar == o.f38538r ? f39743b : f(pVar);
    }

    private static r f(p pVar) {
        return new h(pVar).new a();
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(p262s8.a aVar) throws IOException {
        p262s8.b bVarX0 = aVar.x0();
        int i10 = b.f39746a[bVarX0.ordinal()];
        if (i10 == 1) {
            aVar.o0();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f39744a.a(aVar);
        }
        throw new l("Expecting number, got: " + bVarX0 + "; at path " + aVar.z());
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Number number) throws IOException {
        cVar.B0(number);
    }
}
