package p338y0;

import B0.AbstractC0689h;
import B0.InterfaceC0688g;
import I0.s;
import K0.b;
import K0.d;
import K0.t;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3206d f45543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R0 f45544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f45545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f45549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t f45550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC0689h.b f45551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f45552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC0688g f45553k;

    public /* synthetic */ M0(C3206d c3206d, R0 r10, List list, int i10, boolean z10, int i11, d dVar, t tVar, AbstractC0689h.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, r10, list, i10, z10, i11, dVar, tVar, bVar, j10);
    }

    public final long a() {
        return this.f45552j;
    }

    public final d b() {
        return this.f45549g;
    }

    public final AbstractC0689h.b c() {
        return this.f45551i;
    }

    public final t d() {
        return this.f45550h;
    }

    public final int e() {
        return this.f45546d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        M0 m10 = (M0) obj;
        return n.c(this.f45543a, m10.f45543a) && n.c(this.f45544b, m10.f45544b) && n.c(this.f45545c, m10.f45545c) && this.f45546d == m10.f45546d && this.f45547e == m10.f45547e && s.g(this.f45548f, m10.f45548f) && n.c(this.f45549g, m10.f45549g) && this.f45550h == m10.f45550h && n.c(this.f45551i, m10.f45551i) && b.f(this.f45552j, m10.f45552j);
    }

    public final int f() {
        return this.f45548f;
    }

    public final List g() {
        return this.f45545c;
    }

    public final boolean h() {
        return this.f45547e;
    }

    public int hashCode() {
        return (((((((((((((((((this.f45543a.hashCode() * 31) + this.f45544b.hashCode()) * 31) + this.f45545c.hashCode()) * 31) + this.f45546d) * 31) + Boolean.hashCode(this.f45547e)) * 31) + s.h(this.f45548f)) * 31) + this.f45549g.hashCode()) * 31) + this.f45550h.hashCode()) * 31) + this.f45551i.hashCode()) * 31) + b.o(this.f45552j);
    }

    public final R0 i() {
        return this.f45544b;
    }

    public final C3206d j() {
        return this.f45543a;
    }

    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f45543a) + ", style=" + this.f45544b + ", placeholders=" + this.f45545c + ", maxLines=" + this.f45546d + ", softWrap=" + this.f45547e + ", overflow=" + ((Object) s.i(this.f45548f)) + ", density=" + this.f45549g + ", layoutDirection=" + this.f45550h + ", fontFamilyResolver=" + this.f45551i + ", constraints=" + ((Object) b.p(this.f45552j)) + ')';
    }

    private M0(C3206d c3206d, R0 r10, List list, int i10, boolean z10, int i11, d dVar, t tVar, InterfaceC0688g interfaceC0688g, AbstractC0689h.b bVar, long j10) {
        this.f45543a = c3206d;
        this.f45544b = r10;
        this.f45545c = list;
        this.f45546d = i10;
        this.f45547e = z10;
        this.f45548f = i11;
        this.f45549g = dVar;
        this.f45550h = tVar;
        this.f45551i = bVar;
        this.f45552j = j10;
        this.f45553k = interfaceC0688g;
    }

    private M0(C3206d c3206d, R0 r10, List list, int i10, boolean z10, int i11, d dVar, t tVar, AbstractC0689h.b bVar, long j10) {
        this(c3206d, r10, list, i10, z10, i11, dVar, tVar, (InterfaceC0688g) null, bVar, j10);
    }
}
