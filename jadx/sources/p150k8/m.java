package p150k8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final m f38529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f38530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ m[] f38531s;

    final enum a extends m {
        a(String str, int i10) {
            super(str, i10, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f38529q = aVar;
        m mVar = new m("STRING", 1) { // from class: k8.m.b
            {
                a aVar2 = null;
            }
        };
        f38530r = mVar;
        f38531s = new m[]{aVar, mVar};
    }

    private m(String str, int i10) {
        super(str, i10);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f38531s.clone();
    }

    /* synthetic */ m(String str, int i10, a aVar) {
        this(str, i10);
    }
}
