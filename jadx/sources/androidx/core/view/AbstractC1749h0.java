package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;

/* JADX INFO: renamed from: androidx.core.view.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1749h0 {

    /* JADX INFO: renamed from: androidx.core.view.h0$a */
    static final class a extends Sa.k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f23466s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f23467t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ View f23468u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, Qa.e eVar) {
            super(2, eVar);
            this.f23468u = view;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f23468u, eVar);
            aVar.f23467t = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.m(r5, r4) == r0) goto L17;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r4.f23466s
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                Ma.r.b(r5)
                goto L4f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.f23467t
                uc.k r1 = (p294uc.k) r1
                Ma.r.b(r5)
                goto L37
            L22:
                Ma.r.b(r5)
                java.lang.Object r5 = r4.f23467t
                r1 = r5
                uc.k r1 = (p294uc.k) r1
                android.view.View r5 = r4.f23468u
                r4.f23467t = r1
                r4.f23466s = r3
                java.lang.Object r5 = r1.d(r5, r4)
                if (r5 != r0) goto L37
                goto L4e
            L37:
                android.view.View r5 = r4.f23468u
                boolean r3 = r5 instanceof android.view.ViewGroup
                if (r3 == 0) goto L4f
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                uc.i r5 = androidx.core.view.AbstractC1747g0.b(r5)
                r3 = 0
                r4.f23467t = r3
                r4.f23466s = r2
                java.lang.Object r5 = r1.m(r5, r4)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                Ma.D r5 = Ma.D.f10906a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.AbstractC1749h0.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, Qa.e eVar) {
            return ((a) m(kVar, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.h0$b */
    /* synthetic */ class b extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f23469z = new b();

        b() {
            super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final ViewParent c(ViewParent viewParent) {
            return viewParent.getParent();
        }
    }

    public static final p294uc.i a(View view) {
        return p294uc.l.b(new a(view, null));
    }

    public static final p294uc.i b(View view) {
        return p294uc.l.o(view.getParent(), b.f23469z);
    }
}
