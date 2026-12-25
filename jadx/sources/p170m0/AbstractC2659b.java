package p170m0;

import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2659b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f39201a = new f(a.f39203z);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f39202b = new f(C0513b.f39204z);

    /* JADX INFO: renamed from: m0.b$a */
    /* synthetic */ class a extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f39203z = new a();

        a() {
            super(2, p055db.a.class, "min", "min(II)I", 1);
        }

        public final Integer J(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    /* synthetic */ class C0513b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final C0513b f39204z = new C0513b();

        C0513b() {
            super(2, p055db.a.class, "max", "max(II)I", 1);
        }

        public final Integer J(int i10, int i11) {
            return Integer.valueOf(Math.max(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    public static final f a() {
        return f39201a;
    }

    public static final f b() {
        return f39202b;
    }

    public static final int c(AbstractC2658a abstractC2658a, int i10, int i11) {
        return ((Number) abstractC2658a.a().w(Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
    }
}
