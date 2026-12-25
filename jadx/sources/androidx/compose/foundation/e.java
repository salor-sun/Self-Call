package androidx.compose.foundation;

import G.AbstractC0867w;
import G.InterfaceC0838m;
import android.view.KeyEvent;
import androidx.compose.foundation.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p026bb.z;
import p198o0.F0;
import p198o0.G0;
import p295v.v;
import p296v0.C3040g;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    public static final class a implements p012ab.o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p281u.m f21479q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f21480r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f21481s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ C3040g f21482t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p012ab.a f21483u;

        public a(p281u.m mVar, boolean z10, String str, C3040g c3040g, p012ab.a aVar) {
            this.f21479q = mVar;
            this.f21480r = z10;
            this.f21481s = str;
            this.f21482t = c3040g;
            this.f21483u = aVar;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, InterfaceC0838m interfaceC0838m, int i10) {
            interfaceC0838m.X(-1525724089);
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objC = interfaceC0838m.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = p309w.j.a();
                interfaceC0838m.u(objC);
            }
            p309w.k kVar = (p309w.k) objC;
            androidx.compose.ui.e eVarC = p.d(androidx.compose.ui.e.f21722a, kVar, this.f21479q).c(new ClickableElement(kVar, null, false, this.f21480r, this.f21481s, this.f21482t, this.f21483u, null));
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
            interfaceC0838m.P();
            return eVarC;
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
        }
    }

    public static final class b implements p012ab.o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p281u.m f21484q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f21485r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f21486s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ C3040g f21487t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p012ab.a f21488u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f21489v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p012ab.a f21490w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p012ab.a f21491x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ boolean f21492y;

        public b(p281u.m mVar, boolean z10, String str, C3040g c3040g, p012ab.a aVar, String str2, p012ab.a aVar2, p012ab.a aVar3, boolean z11) {
            this.f21484q = mVar;
            this.f21485r = z10;
            this.f21486s = str;
            this.f21487t = c3040g;
            this.f21488u = aVar;
            this.f21489v = str2;
            this.f21490w = aVar2;
            this.f21491x = aVar3;
            this.f21492y = z11;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, InterfaceC0838m interfaceC0838m, int i10) {
            interfaceC0838m.X(-1525724089);
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objC = interfaceC0838m.C();
            if (objC == InterfaceC0838m.f5942a.a()) {
                objC = p309w.j.a();
                interfaceC0838m.u(objC);
            }
            p309w.k kVar = (p309w.k) objC;
            androidx.compose.ui.e eVarC = p.d(androidx.compose.ui.e.f21722a, kVar, this.f21484q).c(new CombinedClickableElement(kVar, null, false, this.f21485r, this.f21486s, this.f21487t, this.f21488u, this.f21489v, this.f21490w, this.f21491x, this.f21492y, null));
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
            interfaceC0838m.P();
            return eVarC;
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
        }
    }

    public static final androidx.compose.ui.e e(androidx.compose.ui.e eVar, p309w.k kVar, p281u.m mVar, boolean z10, String str, C3040g c3040g, p012ab.a aVar) {
        androidx.compose.ui.e eVarC;
        if (mVar instanceof p281u.p) {
            eVarC = new ClickableElement(kVar, (p281u.p) mVar, false, z10, str, c3040g, aVar, null);
        } else if (mVar == null) {
            eVarC = new ClickableElement(kVar, null, false, z10, str, c3040g, aVar, null);
        } else if (kVar != null) {
            eVarC = p.d(androidx.compose.ui.e.f21722a, kVar, mVar).c(new ClickableElement(kVar, null, false, z10, str, c3040g, aVar, null));
        } else {
            eVarC = androidx.compose.ui.c.c(androidx.compose.ui.e.f21722a, null, new a(mVar, z10, str, c3040g, aVar), 1, null);
        }
        return eVar.c(eVarC);
    }

    public static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, p309w.k kVar, p281u.m mVar, boolean z10, String str, C3040g c3040g, String str2, p012ab.a aVar, p012ab.a aVar2, boolean z11, p012ab.a aVar3) {
        androidx.compose.ui.e eVarC;
        if (mVar instanceof p281u.p) {
            eVarC = new CombinedClickableElement(kVar, (p281u.p) mVar, false, z10, str, c3040g, aVar3, str2, aVar, aVar2, z11, null);
        } else if (mVar == null) {
            eVarC = new CombinedClickableElement(kVar, null, false, z10, str, c3040g, aVar3, str2, aVar, aVar2, z11, null);
        } else if (kVar != null) {
            eVarC = p.d(androidx.compose.ui.e.f21722a, kVar, mVar).c(new CombinedClickableElement(kVar, null, false, z10, str, c3040g, aVar3, str2, aVar, aVar2, z11, null));
        } else {
            eVarC = androidx.compose.ui.c.c(androidx.compose.ui.e.f21722a, null, new b(mVar, z10, str, c3040g, aVar3, str2, aVar, aVar2, z11), 1, null);
        }
        return eVar.c(eVarC);
    }

    public static /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, p309w.k kVar, p281u.m mVar, boolean z10, String str, C3040g c3040g, String str2, p012ab.a aVar, p012ab.a aVar2, boolean z11, p012ab.a aVar3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str = null;
        }
        if ((i10 & 16) != 0) {
            c3040g = null;
        }
        if ((i10 & 32) != 0) {
            str2 = null;
        }
        if ((i10 & 64) != 0) {
            aVar = null;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            aVar2 = null;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
            z11 = true;
        }
        return f(eVar, kVar, mVar, z10, str, c3040g, str2, aVar, aVar2, z11, aVar3);
    }

    public static final boolean h(F0 f10) {
        final z zVar = new z();
        G0.b(f10, v.f44269E, new Function1() { // from class: u.f
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(e.i(zVar, (F0) obj));
            }
        });
        return zVar.f27359q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(z zVar, F0 f10) {
        if (zVar.f27359q) {
            zVar.f27359q = true;
            return !true;
        }
        p026bb.n.e(f10, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
        android.support.v4.media.session.b.a(f10);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(KeyEvent keyEvent) {
        return p100h0.c.e(p100h0.d.b(keyEvent), p100h0.c.f36821a.b()) && k(keyEvent);
    }

    private static final boolean k(KeyEvent keyEvent) {
        long jA = p100h0.d.a(keyEvent);
        p100h0.a.C0476a c0476a = p100h0.a.f36664a;
        return p100h0.a.q(jA, c0476a.b()) || p100h0.a.q(jA, c0476a.g()) || p100h0.a.q(jA, c0476a.k()) || p100h0.a.q(jA, c0476a.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(KeyEvent keyEvent) {
        return p100h0.c.e(p100h0.d.b(keyEvent), p100h0.c.f36821a.a()) && k(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m(p281u.m mVar) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + mVar;
    }
}
