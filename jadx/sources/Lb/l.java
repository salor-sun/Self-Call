package Lb;

/* JADX INFO: loaded from: classes2.dex */
public enum l implements Sb.j.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Sb.j.b f8939v = new Sb.j.b() { // from class: Lb.l.a
        @Override // Sb.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l a(int i10) {
            return l.a(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f8941q;

    l(int i10, int i11) {
        this.f8941q = i11;
    }

    public static l a(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // Sb.j.a
    public final int b() {
        return this.f8941q;
    }
}
