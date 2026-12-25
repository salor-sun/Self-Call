package p338y0;

import Z.e;
import Z.g;
import p001a0.o0;
import p026bb.n;

/* JADX INFO: renamed from: y0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3241v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3239u f45645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f45650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f45651g;

    public C3241v(InterfaceC3239u interfaceC3239u, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f45645a = interfaceC3239u;
        this.f45646b = i10;
        this.f45647c = i11;
        this.f45648d = i12;
        this.f45649e = i13;
        this.f45650f = f10;
        this.f45651g = f11;
    }

    public final float a() {
        return this.f45651g;
    }

    public final int b() {
        return this.f45647c;
    }

    public final int c() {
        return this.f45649e;
    }

    public final int d() {
        return this.f45647c - this.f45646b;
    }

    public final InterfaceC3239u e() {
        return this.f45645a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3241v)) {
            return false;
        }
        C3241v c3241v = (C3241v) obj;
        return n.c(this.f45645a, c3241v.f45645a) && this.f45646b == c3241v.f45646b && this.f45647c == c3241v.f45647c && this.f45648d == c3241v.f45648d && this.f45649e == c3241v.f45649e && Float.compare(this.f45650f, c3241v.f45650f) == 0 && Float.compare(this.f45651g, c3241v.f45651g) == 0;
    }

    public final int f() {
        return this.f45646b;
    }

    public final int g() {
        return this.f45648d;
    }

    public final float h() {
        return this.f45650f;
    }

    public int hashCode() {
        return (((((((((((this.f45645a.hashCode() * 31) + Integer.hashCode(this.f45646b)) * 31) + Integer.hashCode(this.f45647c)) * 31) + Integer.hashCode(this.f45648d)) * 31) + Integer.hashCode(this.f45649e)) * 31) + Float.hashCode(this.f45650f)) * 31) + Float.hashCode(this.f45651g);
    }

    public final g i(g gVar) {
        float f10 = this.f45650f;
        return gVar.n(e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
    }

    public final o0 j(o0 o0Var) {
        float f10 = this.f45650f;
        o0Var.e(e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
        return o0Var;
    }

    public final int k(int i10) {
        return i10 + this.f45646b;
    }

    public final int l(int i10) {
        return i10 + this.f45648d;
    }

    public final float m(float f10) {
        return f10 + this.f45650f;
    }

    public final int n(int i10) {
        return p111hb.g.m(i10, this.f45646b, this.f45647c) - this.f45646b;
    }

    public final int o(int i10) {
        return i10 - this.f45648d;
    }

    public final float p(float f10) {
        return f10 - this.f45650f;
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.f45645a + ", startIndex=" + this.f45646b + ", endIndex=" + this.f45647c + ", startLineIndex=" + this.f45648d + ", endLineIndex=" + this.f45649e + ", top=" + this.f45650f + ", bottom=" + this.f45651g + ')';
    }
}
