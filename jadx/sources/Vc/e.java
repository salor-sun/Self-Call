package Vc;

import Hc.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f18081g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f18083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f18085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18087f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(t tVar) {
            n.g(tVar, "responseHeaders");
            int size = tVar.size();
            boolean z10 = false;
            Integer numN = null;
            boolean z11 = false;
            Integer numN2 = null;
            boolean z12 = false;
            boolean z13 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (q.y(tVar.n(i10), "Sec-WebSocket-Extensions", true)) {
                    String strR = tVar.r(i10);
                    int i11 = 0;
                    while (i11 < strR.length()) {
                        int i12 = i11;
                        int iR = Ic.e.r(strR, ',', i12, 0, 4, null);
                        int iP = Ic.e.p(strR, ';', i12, iR);
                        String strZ = Ic.e.Z(strR, i12, iP);
                        int i13 = iP + 1;
                        if (!q.y(strZ, "permessage-deflate", true)) {
                            i11 = i13;
                            z13 = true;
                        } else if (z10) {
                            z13 = true;
                        } else {
                            z13 = true;
                            while (i13 < iR) {
                                int iP2 = Ic.e.p(strR, ';', i13, iR);
                                int iP3 = Ic.e.p(strR, '=', i13, iP2);
                                String strZ2 = Ic.e.Z(strR, i13, iP3);
                                String strB0 = iP3 < iP2 ? q.B0(Ic.e.Z(strR, iP3 + 1, iP2), "\"") : null;
                                i13 = iP2 + 1;
                                if (q.y(strZ2, "client_max_window_bits", true)) {
                                    if (numN != null) {
                                        z13 = true;
                                    }
                                    numN = strB0 != null ? q.n(strB0) : null;
                                    if (numN == null) {
                                        z13 = true;
                                    }
                                } else if (q.y(strZ2, "client_no_context_takeover", true)) {
                                    if (z11) {
                                        z13 = true;
                                    }
                                    if (strB0 != null) {
                                        z13 = true;
                                    }
                                    z11 = true;
                                } else {
                                    if (q.y(strZ2, "server_max_window_bits", true)) {
                                        if (numN2 != null) {
                                            z13 = true;
                                        }
                                        numN2 = strB0 != null ? q.n(strB0) : null;
                                        if (numN2 == null) {
                                        }
                                    } else if (q.y(strZ2, "server_no_context_takeover", true)) {
                                        if (z12) {
                                            z13 = true;
                                        }
                                        if (strB0 != null) {
                                            z13 = true;
                                        }
                                        z12 = true;
                                    }
                                    z13 = true;
                                }
                            }
                            i11 = i13;
                            z10 = true;
                        }
                    }
                }
            }
            return new e(z10, numN, z11, numN2, z12, z13);
        }

        private a() {
        }
    }

    public e(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        this.f18082a = z10;
        this.f18083b = num;
        this.f18084c = z11;
        this.f18085d = num2;
        this.f18086e = z12;
        this.f18087f = z13;
    }

    public final boolean a(boolean z10) {
        return z10 ? this.f18084c : this.f18086e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f18082a == eVar.f18082a && n.c(this.f18083b, eVar.f18083b) && this.f18084c == eVar.f18084c && n.c(this.f18085d, eVar.f18085d) && this.f18086e == eVar.f18086e && this.f18087f == eVar.f18087f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z10 = this.f18082a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        Integer num = this.f18083b;
        int iHashCode = (i10 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z11 = this.f18084c;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (iHashCode + r11) * 31;
        Integer num2 = this.f18085d;
        int iHashCode2 = (i11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z12 = this.f18086e;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (iHashCode2 + r12) * 31;
        boolean z13 = this.f18087f;
        return i12 + (z13 ? 1 : z13);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f18082a + ", clientMaxWindowBits=" + this.f18083b + ", clientNoContextTakeover=" + this.f18084c + ", serverMaxWindowBits=" + this.f18085d + ", serverNoContextTakeover=" + this.f18086e + ", unknownValues=" + this.f18087f + ')';
    }
}
