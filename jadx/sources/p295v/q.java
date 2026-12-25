package p295v;

import Ma.D;
import Qa.e;
import Qa.i;
import Sa.d;
import Sa.k;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p114i0.C;
import p114i0.EnumC2522s;
import p114i0.InterfaceC2506b;
import p114i0.J;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44244t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44245u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44246v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f44247w;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44246v = obj;
            this.f44247w |= Integer.MIN_VALUE;
            return q.b(null, null, this);
        }
    }

    static final class b extends k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f44248s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f44249t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ i f44250u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2 f44251v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar, Function2 function2, e eVar) {
            super(2, eVar);
            this.f44250u = iVar;
            this.f44251v = function2;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = new b(this.f44250u, this.f44251v, eVar);
            bVar.f44249t = obj;
            return bVar;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
        /* JADX WARN: Code duplicated, block: B:24:0x0051  */
        /* JADX WARN: Code duplicated, block: B:32:0x0069  */
        /* JADX WARN: Code duplicated, block: B:35:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x0075  */
        /* JADX WARN: Code duplicated, block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
        
            r1 = r9;
            r9 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [i0.b, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [i0.b, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.jvm.functions.Function2] */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v8 */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005a -> B:12:0x0029). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0071 -> B:12:0x0029). Please report as a decompilation issue!!! */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r8.f44248s
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L35
                if (r1 == r5) goto L2d
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r8.f44249t
                i0.b r1 = (p114i0.InterfaceC2506b) r1
                Ma.r.b(r9)
                goto L29
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                java.lang.Object r1 = r8.f44249t
                i0.b r1 = (p114i0.InterfaceC2506b) r1
                Ma.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2b
            L29:
                r9 = r1
                goto L3c
            L2b:
                r9 = move-exception
                goto L61
            L2d:
                java.lang.Object r1 = r8.f44249t
                i0.b r1 = (p114i0.InterfaceC2506b) r1
                Ma.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2b
                goto L52
            L35:
                Ma.r.b(r9)
                java.lang.Object r9 = r8.f44249t
                i0.b r9 = (p114i0.InterfaceC2506b) r9
            L3c:
                Qa.i r1 = r8.f44250u
                boolean r1 = p336xc.AbstractC3179z0.n(r1)
                if (r1 == 0) goto L75
                kotlin.jvm.functions.Function2 r1 = r8.f44251v     // Catch: java.util.concurrent.CancellationException -> L5d
                r8.f44249t = r9     // Catch: java.util.concurrent.CancellationException -> L5d
                r8.f44248s = r5     // Catch: java.util.concurrent.CancellationException -> L5d
                java.lang.Object r1 = r1.w(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5d
                if (r1 != r0) goto L51
                goto L73
            L51:
                r1 = r9
            L52:
                r8.f44249t = r1     // Catch: java.util.concurrent.CancellationException -> L2b
                r8.f44248s = r3     // Catch: java.util.concurrent.CancellationException -> L2b
                java.lang.Object r9 = p295v.q.c(r1, r4, r8, r5, r4)     // Catch: java.util.concurrent.CancellationException -> L2b
                if (r9 != r0) goto L29
                goto L73
            L5d:
                r1 = move-exception
                r7 = r1
                r1 = r9
                r9 = r7
            L61:
                Qa.i r6 = r8.f44250u
                boolean r6 = p336xc.AbstractC3179z0.n(r6)
                if (r6 == 0) goto L74
                r8.f44249t = r1
                r8.f44248s = r2
                java.lang.Object r9 = p295v.q.c(r1, r4, r8, r5, r4)
                if (r9 != r0) goto L29
            L73:
                return r0
            L74:
                throw r9
            L75:
                Ma.D r9 = Ma.D.f10906a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: v.q.b.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC2506b interfaceC2506b, e eVar) {
            return ((b) m(interfaceC2506b, eVar)).t(D.f10906a);
        }
    }

    public static final boolean a(InterfaceC2506b interfaceC2506b) {
        List listC = interfaceC2506b.u0().c();
        int size = listC.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (((C) listC.get(i10)).i()) {
                z10 = true;
                break;
            }
        }
        return !z10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:20:0x005d->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0045 A[EDGE_INSN: B:28:0x0045->B:16:0x0045 BREAK  A[LOOP:0: B:20:0x005d->B:24:0x006c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p114i0.InterfaceC2506b r7, p114i0.EnumC2522s r8, Qa.e r9) {
        /*
            boolean r0 = r9 instanceof v.q.a
            if (r0 == 0) goto L13
            r0 = r9
            v.q$a r0 = (v.q.a) r0
            int r1 = r0.f44247w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44247w = r1
            goto L18
        L13:
            v.q$a r0 = new v.q$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f44246v
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f44247w
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f44245u
            i0.s r7 = (p114i0.EnumC2522s) r7
            java.lang.Object r8 = r0.f44244t
            i0.b r8 = (p114i0.InterfaceC2506b) r8
            Ma.r.b(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L52
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            Ma.r.b(r9)
            boolean r9 = a(r7)
            if (r9 != 0) goto L6f
        L45:
            r0.f44244t = r7
            r0.f44245u = r8
            r0.f44247w = r3
            java.lang.Object r9 = r7.q0(r8, r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            i0.q r9 = (p114i0.C2521q) r9
            java.util.List r9 = r9.c()
            int r2 = r9.size()
            r4 = 0
        L5d:
            if (r4 >= r2) goto L6f
            java.lang.Object r5 = r9.get(r4)
            i0.C r5 = (p114i0.C) r5
            boolean r5 = r5.i()
            if (r5 == 0) goto L6c
            goto L45
        L6c:
            int r4 = r4 + 1
            goto L5d
        L6f:
            Ma.D r7 = Ma.D.f10906a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p295v.q.b(i0.b, i0.s, Qa.e):java.lang.Object");
    }

    public static /* synthetic */ Object c(InterfaceC2506b interfaceC2506b, EnumC2522s enumC2522s, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC2522s = EnumC2522s.Final;
        }
        return b(interfaceC2506b, enumC2522s, eVar);
    }

    public static final Object d(J j10, Function2 function2, e eVar) {
        Object objF0 = j10.F0(new b(eVar.a(), function2, null), eVar);
        return objF0 == Ra.b.e() ? objF0 : D.f10906a;
    }
}
