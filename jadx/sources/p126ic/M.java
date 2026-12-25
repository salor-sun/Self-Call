package p126ic;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends E0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m0[] f37813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B0[] f37814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37815e;

    public /* synthetic */ M(m0[] m0VarArr, B0[] b0Arr, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0VarArr, b0Arr, (i10 & 4) != 0 ? false : z10);
    }

    @Override // p126ic.E0
    public boolean b() {
        return this.f37815e;
    }

    @Override // p126ic.E0
    public B0 e(S s10) {
        n.g(s10, "key");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        m0 m0Var = interfaceC2934hR instanceof m0 ? (m0) interfaceC2934hR : null;
        if (m0Var == null) {
            return null;
        }
        int index = m0Var.getIndex();
        m0[] m0VarArr = this.f37813c;
        if (index >= m0VarArr.length || !n.c(m0VarArr[index].n(), m0Var.n())) {
            return null;
        }
        return this.f37814d[index];
    }

    @Override // p126ic.E0
    public boolean f() {
        return this.f37814d.length == 0;
    }

    public final B0[] i() {
        return this.f37814d;
    }

    public final m0[] j() {
        return this.f37813c;
    }

    public M(m0[] m0VarArr, B0[] b0Arr, boolean z10) {
        n.g(m0VarArr, "parameters");
        n.g(b0Arr, "arguments");
        this.f37813c = m0VarArr;
        this.f37814d = b0Arr;
        this.f37815e = z10;
        int length = m0VarArr.length;
        int length2 = b0Arr.length;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M(List list, List list2) {
        this((m0[]) list.toArray(new m0[0]), (B0[]) list2.toArray(new B0[0]), false, 4, null);
        n.g(list, "parameters");
        n.g(list2, "argumentsList");
    }
}
