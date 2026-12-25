package Lb;

/* JADX INFO: loaded from: classes2.dex */
public enum y implements Sb.j.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Sb.j.b f9230x = new Sb.j.b() { // from class: Lb.y.a
        @Override // Sb.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public y a(int i10) {
            return y.a(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f9232q;

    y(int i10, int i11) {
        this.f9232q = i11;
    }

    public static y a(int i10) {
        if (i10 == 0) {
            return INTERNAL;
        }
        if (i10 == 1) {
            return PRIVATE;
        }
        if (i10 == 2) {
            return PROTECTED;
        }
        if (i10 == 3) {
            return PUBLIC;
        }
        if (i10 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i10 != 5) {
            return null;
        }
        return LOCAL;
    }

    @Override // Sb.j.a
    public final int b() {
        return this.f9232q;
    }
}
