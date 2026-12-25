package p293ub;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p027bc.k;
import p126ic.E0;
import p140jc.g;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z implements InterfaceC2931e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f44080q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(InterfaceC2931e interfaceC2931e, E0 e10, g gVar) {
            k kVarM0;
            n.g(interfaceC2931e, "<this>");
            n.g(e10, "typeSubstitution");
            n.g(gVar, "kotlinTypeRefiner");
            z zVar = interfaceC2931e instanceof z ? (z) interfaceC2931e : null;
            if (zVar != null && (kVarM0 = zVar.m0(e10, gVar)) != null) {
                return kVarM0;
            }
            k kVarE0 = interfaceC2931e.e0(e10);
            n.f(kVarE0, "getMemberScope(...)");
            return kVarE0;
        }

        public final k b(InterfaceC2931e interfaceC2931e, g gVar) {
            k kVarX0;
            n.g(interfaceC2931e, "<this>");
            n.g(gVar, "kotlinTypeRefiner");
            z zVar = interfaceC2931e instanceof z ? (z) interfaceC2931e : null;
            if (zVar != null && (kVarX0 = zVar.x0(gVar)) != null) {
                return kVarX0;
            }
            k kVarB0 = interfaceC2931e.b0();
            n.f(kVarB0, "getUnsubstitutedMemberScope(...)");
            return kVarB0;
        }

        private a() {
        }
    }

    protected abstract k m0(E0 e10, g gVar);

    protected abstract k x0(g gVar);
}
