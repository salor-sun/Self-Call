package p295v;

import K0.h;
import Ma.D;
import Qa.e;
import Ra.b;
import Sa.k;
import androidx.compose.ui.platform.d1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.C;
import p114i0.B;
import p114i0.C2521q;
import p114i0.InterfaceC2506b;
import p114i0.J;
import p114i0.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f44147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f44148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f44149c;

    static final class a extends k implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f44150A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private /* synthetic */ Object f44151B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ p012ab.a f44152C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        final /* synthetic */ C f44153D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        final /* synthetic */ s f44154E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        final /* synthetic */ o f44155F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        final /* synthetic */ Function2 f44156G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        final /* synthetic */ p012ab.a f44157H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ Function1 f44158I;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f44159s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44160t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44161u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f44162v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f44163w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f44164x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f44165y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        float f44166z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p012ab.a aVar, C c10, s sVar, o oVar, Function2 function2, p012ab.a aVar2, Function1 function1, e eVar) {
            super(2, eVar);
            this.f44152C = aVar;
            this.f44153D = c10;
            this.f44154E = sVar;
            this.f44155F = oVar;
            this.f44156G = function2;
            this.f44157H = aVar2;
            this.f44158I = function1;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f44152C, this.f44153D, this.f44154E, this.f44155F, this.f44156G, this.f44157H, this.f44158I, eVar);
            aVar.f44151B = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:242:0x0214 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:38:0x020a A[LOOP:8: B:34:0x01f1->B:38:0x020a, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v32, types: [ab.o] */
        /* JADX WARN: Type inference failed for: r0v33, types: [kotlin.jvm.functions.Function2] */
        /* JADX WARN: Type inference failed for: r0v37 */
        /* JADX WARN: Type inference failed for: r0v55 */
        /* JADX WARN: Type inference failed for: r0v56 */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v10, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
        /* JADX WARN: Type inference failed for: r13v11 */
        /* JADX WARN: Type inference failed for: r13v12 */
        /* JADX WARN: Type inference failed for: r13v2 */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v9, types: [i0.s, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v19 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v20, types: [i0.C] */
        /* JADX WARN: Type inference failed for: r7v21 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v31 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v40, types: [i0.C, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v43 */
        /* JADX WARN: Type inference failed for: r7v58 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0377 -> B:113:0x0379). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x03e2 -> B:113:0x0379). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x0434 -> B:81:0x02b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x043b -> B:115:0x0392). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x045b -> B:155:0x045d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x046d -> B:81:0x02b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x04ce -> B:174:0x04d1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01b2 -> B:74:0x029e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x021a -> B:43:0x021b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0269 -> B:74:0x029e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0291 -> B:71:0x0294). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0324 -> B:89:0x02da). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 1450
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.c.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC2506b interfaceC2506b, e eVar) {
            return ((a) m(interfaceC2506b, eVar)).t(D.f10906a);
        }
    }

    static {
        float fJ = h.j((float) 0.125d);
        f44147a = fJ;
        float fJ2 = h.j(18);
        f44148b = fJ2;
        f44149c = fJ / fJ2;
    }

    public static final Object b(J j10, s sVar, o oVar, Function1 function1, p012ab.a aVar, p012ab.a aVar2, Function2 function2, e eVar) {
        Object objD = q.d(j10, new a(aVar2, new C(), sVar, oVar, function2, aVar, function1, null), eVar);
        return objD == b.e() ? objD : D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(C2521q c2521q, long j10) {
        Object obj;
        List listC = c2521q.c();
        int size = listC.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = listC.get(i10);
            if (B.b(((p114i0.C) obj).f(), j10)) {
                break;
            }
            i10++;
        }
        p114i0.C c10 = (p114i0.C) obj;
        if (c10 != null && c10.i()) {
            z10 = true;
        }
        return true ^ z10;
    }

    public static final float d(d1 d1Var, int i10) {
        return L.g(i10, L.f37405a.b()) ? d1Var.f() * f44149c : d1Var.f();
    }
}
