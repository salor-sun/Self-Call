package p337y;

import K0.h;
import K0.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p351z.a;

/* JADX INFO: loaded from: classes.dex */
public final class E implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f45404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f45405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f45406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f45407d;

    public /* synthetic */ E(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    @Override // p337y.D
    public float a() {
        return this.f45407d;
    }

    @Override // p337y.D
    public float b(t tVar) {
        return tVar == t.Ltr ? this.f45406c : this.f45404a;
    }

    @Override // p337y.D
    public float c() {
        return this.f45405b;
    }

    @Override // p337y.D
    public float d(t tVar) {
        return tVar == t.Ltr ? this.f45404a : this.f45406c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return h.m(this.f45404a, e10.f45404a) && h.m(this.f45405b, e10.f45405b) && h.m(this.f45406c, e10.f45406c) && h.m(this.f45407d, e10.f45407d);
    }

    public int hashCode() {
        return (((((h.n(this.f45404a) * 31) + h.n(this.f45405b)) * 31) + h.n(this.f45406c)) * 31) + h.n(this.f45407d);
    }

    public String toString() {
        return "PaddingValues(start=" + ((Object) h.o(this.f45404a)) + ", top=" + ((Object) h.o(this.f45405b)) + ", end=" + ((Object) h.o(this.f45406c)) + ", bottom=" + ((Object) h.o(this.f45407d)) + ')';
    }

    private E(float f10, float f11, float f12, float f13) {
        this.f45404a = f10;
        this.f45405b = f11;
        this.f45406c = f12;
        this.f45407d = f13;
        if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
            a.a("Padding must be non-negative");
        }
    }
}
