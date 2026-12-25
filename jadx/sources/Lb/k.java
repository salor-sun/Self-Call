package Lb;

/* JADX INFO: loaded from: classes2.dex */
public enum k implements Sb.j.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Sb.j.b f8932v = new Sb.j.b() { // from class: Lb.k.a
        @Override // Sb.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k a(int i10) {
            return k.a(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f8934q;

    k(int i10, int i11) {
        this.f8934q = i11;
    }

    public static k a(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i10 == 2) {
            return DELEGATION;
        }
        if (i10 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }

    @Override // Sb.j.a
    public final int b() {
        return this.f8934q;
    }
}
