package p154kc;

import Na.AbstractC1199u;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.I;
import p026bb.n;
import p027bc.k;
import p126ic.AbstractC2530d0;
import p126ic.r0;
import p126ic.v0;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC2530d0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final v0 f38607r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k f38608s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final k f38609t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f38610u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f38611v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String[] f38612w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f38613x;

    public /* synthetic */ i(v0 v0Var, k kVar, k kVar2, List list, boolean z10, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(v0Var, kVar, kVar2, (i10 & 8) != 0 ? AbstractC1199u.l() : list, (i10 & 16) != 0 ? false : z10, strArr);
    }

    @Override // p126ic.S
    public List S0() {
        return this.f38610u;
    }

    @Override // p126ic.S
    public r0 T0() {
        return r0.f37907r.k();
    }

    @Override // p126ic.S
    public v0 U0() {
        return this.f38607r;
    }

    @Override // p126ic.S
    public boolean V0() {
        return this.f38611v;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        v0 v0VarU0 = U0();
        k kVarQ = q();
        k kVar = this.f38609t;
        List listS0 = S0();
        String[] strArr = this.f38612w;
        return new i(v0VarU0, kVarQ, kVar, listS0, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return this;
    }

    public final String d1() {
        return this.f38613x;
    }

    public final k e1() {
        return this.f38609t;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public i e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return this;
    }

    public final i g1(List list) {
        n.g(list, "newArguments");
        v0 v0VarU0 = U0();
        k kVarQ = q();
        k kVar = this.f38609t;
        boolean zV0 = V0();
        String[] strArr = this.f38612w;
        return new i(v0VarU0, kVarQ, kVar, list, zV0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p126ic.S
    public k q() {
        return this.f38608s;
    }

    public i(v0 v0Var, k kVar, k kVar2, List list, boolean z10, String... strArr) {
        n.g(v0Var, "constructor");
        n.g(kVar, "memberScope");
        n.g(kVar2, "kind");
        n.g(list, "arguments");
        n.g(strArr, "formatParams");
        this.f38607r = v0Var;
        this.f38608s = kVar;
        this.f38609t = kVar2;
        this.f38610u = list;
        this.f38611v = z10;
        this.f38612w = strArr;
        I i10 = I.f27321a;
        String strF = kVar2.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        n.f(str, "format(...)");
        this.f38613x = str;
    }
}
