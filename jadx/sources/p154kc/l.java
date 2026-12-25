package p154kc;

import Na.AbstractC1199u;
import Na.X;
import Qb.f;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p026bb.n;
import p126ic.S;
import p126ic.v0;
import p196nc.d;
import p251rb.H;
import p251rb.InterfaceC2939m;
import p251rb.Z;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f38704a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final H f38705b = e.f38585q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f38706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final S f38707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final S f38708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Z f38709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f38710g;

    static {
        String str = String.format(b.ERROR_CLASS.f(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        n.f(str, "format(...)");
        f fVarO = f.o(str);
        n.f(fVarO, "special(...)");
        f38706c = new a(fVarO);
        f38707d = d(k.f38639L, new String[0]);
        f38708e = d(k.f38632H0, new String[0]);
        f fVar = new f();
        f38709f = fVar;
        f38710g = X.c(fVar);
    }

    private l() {
    }

    public static final g a(h hVar, boolean z10, String... strArr) {
        n.g(hVar, "kind");
        n.g(strArr, "formatParams");
        return z10 ? new m(hVar, (String[]) Arrays.copyOf(strArr, strArr.length)) : new g(hVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final g b(h hVar, String... strArr) {
        n.g(hVar, "kind");
        n.g(strArr, "formatParams");
        return a(hVar, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final i d(k kVar, String... strArr) {
        n.g(kVar, "kind");
        n.g(strArr, "formatParams");
        return f38704a.g(kVar, AbstractC1199u.l(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean m(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m == null) {
            return false;
        }
        l lVar = f38704a;
        return lVar.n(interfaceC2939m) || lVar.n(interfaceC2939m.b()) || interfaceC2939m == f38705b;
    }

    private final boolean n(InterfaceC2939m interfaceC2939m) {
        return interfaceC2939m instanceof a;
    }

    public static final boolean o(S s10) {
        if (s10 == null) {
            return false;
        }
        v0 v0VarU0 = s10.U0();
        return (v0VarU0 instanceof j) && ((j) v0VarU0).c() == k.f38645O;
    }

    public final i c(k kVar, v0 v0Var, String... strArr) {
        n.g(kVar, "kind");
        n.g(v0Var, "typeConstructor");
        n.g(strArr, "formatParams");
        return f(kVar, AbstractC1199u.l(), v0Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final j e(k kVar, String... strArr) {
        n.g(kVar, "kind");
        n.g(strArr, "formatParams");
        return new j(kVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final i f(k kVar, List list, v0 v0Var, String... strArr) {
        n.g(kVar, "kind");
        n.g(list, "arguments");
        n.g(v0Var, "typeConstructor");
        n.g(strArr, "formatParams");
        return new i(v0Var, b(h.ERROR_TYPE_SCOPE, v0Var.toString()), kVar, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final i g(k kVar, List list, String... strArr) {
        n.g(kVar, "kind");
        n.g(list, "arguments");
        n.g(strArr, "formatParams");
        return f(kVar, list, e(kVar, (String[]) Arrays.copyOf(strArr, strArr.length)), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final a h() {
        return f38706c;
    }

    public final H i() {
        return f38705b;
    }

    public final Set j() {
        return f38710g;
    }

    public final S k() {
        return f38708e;
    }

    public final S l() {
        return f38707d;
    }

    public final String p(S s10) {
        n.g(s10, "type");
        d.z(s10);
        v0 v0VarU0 = s10.U0();
        n.e(v0VarU0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((j) v0VarU0).d(0);
    }
}
