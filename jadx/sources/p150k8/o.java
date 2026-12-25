package p150k8;

import java.io.IOException;
import java.math.BigDecimal;
import p178m8.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o implements p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o f38537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o f38538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o f38539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o f38540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ o[] f38541u;

    final enum a extends o {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p150k8.p
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Double a(p262s8.a aVar) {
            return Double.valueOf(aVar.U());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f38537q = aVar;
        o oVar = new o("LAZILY_PARSED_NUMBER", 1) { // from class: k8.o.b
            {
                a aVar2 = null;
            }

            @Override // p150k8.p
            public Number a(p262s8.a aVar2) {
                return new g(aVar2.r0());
            }
        };
        f38538r = oVar;
        o oVar2 = new o("LONG_OR_DOUBLE", 2) { // from class: k8.o.c
            {
                a aVar2 = null;
            }

            @Override // p150k8.p
            public Number a(p262s8.a aVar2) throws IOException {
                String strR0 = aVar2.r0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strR0));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strR0);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.M()) {
                                throw new p262s8.d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.E());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e10) {
                    throw new j("Cannot parse " + strR0 + "; at path " + aVar2.E(), e10);
                }
            }
        };
        f38539s = oVar2;
        o oVar3 = new o("BIG_DECIMAL", 3) { // from class: k8.o.d
            {
                a aVar2 = null;
            }

            @Override // p150k8.p
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(p262s8.a aVar2) throws IOException {
                String strR0 = aVar2.r0();
                try {
                    return new BigDecimal(strR0);
                } catch (NumberFormatException e10) {
                    throw new j("Cannot parse " + strR0 + "; at path " + aVar2.E(), e10);
                }
            }
        };
        f38540t = oVar3;
        f38541u = new o[]{aVar, oVar, oVar2, oVar3};
    }

    private o(String str, int i10) {
        super(str, i10);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f38541u.clone();
    }

    /* synthetic */ o(String str, int i10, a aVar) {
        this(str, i10);
    }
}
