package p019b4;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f26592c = new e(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f26593d = new e(a.none, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f26594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f26595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f26596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f26597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f26598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f26599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f26600k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f26601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f26602b;

    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f26594e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f26595f = new e(aVar2, bVar);
        f26596g = new e(a.xMaxYMax, bVar);
        f26597h = new e(a.xMidYMin, bVar);
        f26598i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f26599j = new e(aVar, bVar2);
        f26600k = new e(aVar2, bVar2);
    }

    e(a aVar, b bVar) {
        this.f26601a = aVar;
        this.f26602b = bVar;
    }

    public a a() {
        return this.f26601a;
    }

    public b b() {
        return this.f26602b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f26601a == eVar.f26601a && this.f26602b == eVar.f26602b;
    }

    public String toString() {
        return this.f26601a + " " + this.f26602b;
    }
}
