package p338y0;

import D0.a;
import I0.d;
import I0.e;
import I0.g;
import I0.i;
import I0.k;
import I0.q;
import I0.r;
import K0.v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class A implements C3206d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f45506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f45507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final D f45508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f45509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f45510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f45511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r f45512i;

    public /* synthetic */ A(int i10, int i11, long j10, q qVar, D d10, g gVar, int i12, int i13, r rVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, j10, qVar, d10, gVar, i12, i13, rVar);
    }

    public static /* synthetic */ A b(A a10, int i10, int i11, long j10, q qVar, D d10, g gVar, int i12, int i13, r rVar, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = a10.f45504a;
        }
        if ((i14 & 2) != 0) {
            i11 = a10.f45505b;
        }
        if ((i14 & 4) != 0) {
            j10 = a10.f45506c;
        }
        if ((i14 & 8) != 0) {
            qVar = a10.f45507d;
        }
        if ((i14 & 16) != 0) {
            d10 = a10.f45508e;
        }
        if ((i14 & 32) != 0) {
            gVar = a10.f45509f;
        }
        if ((i14 & 64) != 0) {
            i12 = a10.f45510g;
        }
        if ((i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            i13 = a10.f45511h;
        }
        if ((i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
            rVar = a10.f45512i;
        }
        int i15 = i13;
        r rVar2 = rVar;
        long j11 = j10;
        return a10.a(i10, i11, j11, qVar, d10, gVar, i12, i15, rVar2);
    }

    public final A a(int i10, int i11, long j10, q qVar, D d10, g gVar, int i12, int i13, r rVar) {
        return new A(i10, i11, j10, qVar, d10, gVar, i12, i13, rVar, null);
    }

    public final int c() {
        return this.f45511h;
    }

    public final int d() {
        return this.f45510g;
    }

    public final long e() {
        return this.f45506c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return i.k(this.f45504a, a10.f45504a) && k.j(this.f45505b, a10.f45505b) && v.e(this.f45506c, a10.f45506c) && n.c(this.f45507d, a10.f45507d) && n.c(this.f45508e, a10.f45508e) && n.c(this.f45509f, a10.f45509f) && e.f(this.f45510g, a10.f45510g) && d.g(this.f45511h, a10.f45511h) && n.c(this.f45512i, a10.f45512i);
    }

    public final g f() {
        return this.f45509f;
    }

    public final D g() {
        return this.f45508e;
    }

    public final int h() {
        return this.f45504a;
    }

    public int hashCode() {
        int iL = ((((i.l(this.f45504a) * 31) + k.k(this.f45505b)) * 31) + v.i(this.f45506c)) * 31;
        q qVar = this.f45507d;
        int iHashCode = (iL + (qVar != null ? qVar.hashCode() : 0)) * 31;
        D d10 = this.f45508e;
        int iHashCode2 = (iHashCode + (d10 != null ? d10.hashCode() : 0)) * 31;
        g gVar = this.f45509f;
        int iHashCode3 = (((((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31) + e.j(this.f45510g)) * 31) + d.h(this.f45511h)) * 31;
        r rVar = this.f45512i;
        return iHashCode3 + (rVar != null ? rVar.hashCode() : 0);
    }

    public final int i() {
        return this.f45505b;
    }

    public final q j() {
        return this.f45507d;
    }

    public final r k() {
        return this.f45512i;
    }

    public final A l(A a10) {
        return a10 == null ? this : B.a(this, a10.f45504a, a10.f45505b, a10.f45506c, a10.f45507d, a10.f45508e, a10.f45509f, a10.f45510g, a10.f45511h, a10.f45512i);
    }

    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) i.m(this.f45504a)) + ", textDirection=" + ((Object) k.l(this.f45505b)) + ", lineHeight=" + ((Object) v.j(this.f45506c)) + ", textIndent=" + this.f45507d + ", platformStyle=" + this.f45508e + ", lineHeightStyle=" + this.f45509f + ", lineBreak=" + ((Object) e.k(this.f45510g)) + ", hyphens=" + ((Object) d.i(this.f45511h)) + ", textMotion=" + this.f45512i + ')';
    }

    private A(int i10, int i11, long j10, q qVar, D d10, g gVar, int i12, int i13, r rVar) {
        this.f45504a = i10;
        this.f45505b = i11;
        this.f45506c = j10;
        this.f45507d = qVar;
        this.f45508e = d10;
        this.f45509f = gVar;
        this.f45510g = i12;
        this.f45511h = i13;
        this.f45512i = rVar;
        if (v.e(j10, v.f8105b.a())) {
            return;
        }
        if (v.h(j10) >= 0.0f) {
            return;
        }
        a.c("lineHeight can't be negative (" + v.h(j10) + ')');
    }
}
