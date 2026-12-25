package p336xc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.o;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f45266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3151l f45267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f45268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f45269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f45270e;

    public A(Object obj, InterfaceC3151l interfaceC3151l, o oVar, Object obj2, Throwable th) {
        this.f45266a = obj;
        this.f45267b = interfaceC3151l;
        this.f45268c = oVar;
        this.f45269d = obj2;
        this.f45270e = th;
    }

    public static /* synthetic */ A b(A a10, Object obj, InterfaceC3151l interfaceC3151l, o oVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = a10.f45266a;
        }
        if ((i10 & 2) != 0) {
            interfaceC3151l = a10.f45267b;
        }
        if ((i10 & 4) != 0) {
            oVar = a10.f45268c;
        }
        if ((i10 & 8) != 0) {
            obj2 = a10.f45269d;
        }
        if ((i10 & 16) != 0) {
            th = a10.f45270e;
        }
        Throwable th2 = th;
        o oVar2 = oVar;
        return a10.a(obj, interfaceC3151l, oVar2, obj2, th2);
    }

    public final A a(Object obj, InterfaceC3151l interfaceC3151l, o oVar, Object obj2, Throwable th) {
        return new A(obj, interfaceC3151l, oVar, obj2, th);
    }

    public final boolean c() {
        return this.f45270e != null;
    }

    public final void d(C3157o c3157o, Throwable th) {
        InterfaceC3151l interfaceC3151l = this.f45267b;
        if (interfaceC3151l != null) {
            c3157o.m(interfaceC3151l, th);
        }
        o oVar = this.f45268c;
        if (oVar != null) {
            c3157o.n(oVar, th, this.f45266a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return n.c(this.f45266a, a10.f45266a) && n.c(this.f45267b, a10.f45267b) && n.c(this.f45268c, a10.f45268c) && n.c(this.f45269d, a10.f45269d) && n.c(this.f45270e, a10.f45270e);
    }

    public int hashCode() {
        Object obj = this.f45266a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC3151l interfaceC3151l = this.f45267b;
        int iHashCode2 = (iHashCode + (interfaceC3151l == null ? 0 : interfaceC3151l.hashCode())) * 31;
        o oVar = this.f45268c;
        int iHashCode3 = (iHashCode2 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        Object obj2 = this.f45269d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f45270e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f45266a + ", cancelHandler=" + this.f45267b + ", onCancellation=" + this.f45268c + ", idempotentResume=" + this.f45269d + ", cancelCause=" + this.f45270e + ')';
    }

    public /* synthetic */ A(Object obj, InterfaceC3151l interfaceC3151l, o oVar, Object obj2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC3151l, (i10 & 4) != 0 ? null : oVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
