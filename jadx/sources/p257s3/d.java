package p257s3;

import Ma.AbstractC1151c;
import Qa.e;
import Qa.j;
import Wc.InterfaceC1575j;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p061e3.n;
import p061e3.r;
import p061e3.u;
import p075f3.C2404k;
import p075f3.C2405l;
import p075f3.InterfaceC2406m;
import p075f3.w;
import p229q3.o;
import p243r3.g;
import p271t3.b;
import p271t3.f;
import p313w3.p;
import p336xc.AbstractC3167t0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC2406m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f42819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f42820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42823e;

    public d(w wVar, o oVar, boolean z10, boolean z11, boolean z12) {
        this.f42819a = wVar;
        this.f42820b = oVar;
        this.f42821c = z10;
        this.f42822d = z11;
        this.f42823e = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2404k c(d dVar) throws Throwable {
        Throwable th;
        b bVarA;
        float width;
        float height;
        InterfaceC1575j interfaceC1575jP0 = dVar.f42819a.P0();
        try {
            bVarA = p271t3.d.a(interfaceC1575jP0);
            if (interfaceC1575jP0 != null) {
                try {
                    interfaceC1575jP0.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = null;
        } catch (Throwable th3) {
            if (interfaceC1575jP0 != null) {
                try {
                    interfaceC1575jP0.close();
                } catch (Throwable th4) {
                    AbstractC1151c.a(th3, th4);
                }
            }
            th = th3;
            bVarA = null;
        }
        if (th != null) {
            throw th;
        }
        float[] fArrE = bVarA.e();
        if (!dVar.f42821c || fArrE == null) {
            width = bVarA.getWidth();
            height = bVarA.getHeight();
        } else {
            width = fArrE[2] - fArrE[0];
            height = fArrE[3] - fArrE[1];
        }
        if (dVar.f42823e && g.b(dVar.f42820b.k())) {
            float fA = f.a(dVar.f42820b.c());
            if (width > 0.0f) {
                width *= fA;
            }
            if (height > 0.0f) {
                height *= fA;
            }
        }
        int iC = IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        int iC2 = width > 0.0f ? p055db.a.c(width) : 512;
        if (height > 0.0f) {
            iC = p055db.a.c(height);
        }
        long jB = C2405l.b(iC2, iC, dVar.f42820b.k(), dVar.f42820b.j(), p229q3.g.c(dVar.f42820b));
        int iC3 = p.c(jB);
        int iD = p.d(jB);
        if (width > 0.0f && height > 0.0f) {
            float fE = C2405l.e(width, height, iC3, iD, dVar.f42820b.j());
            int i10 = (int) (fE * width);
            iD = (int) (fE * height);
            if (fArrE == null) {
                bVarA.d(new float[]{0.0f, 0.0f, width, height});
            }
            iC3 = i10;
        }
        bVarA.b("100%");
        bVarA.c("100%");
        bVarA.a(dVar.f42820b);
        n nVarF = bVarA.f(iC3, iD);
        if (dVar.f42822d) {
            nVarF = u.d(u.g(nVarF, 0, 0, 3, null), false, 1, null);
        }
        return new C2404k(nVarF, dVar.f42822d);
    }

    @Override // p075f3.InterfaceC2406m
    public Object a(e eVar) {
        return AbstractC3167t0.b(j.f13810q, new p012ab.a() { // from class: s3.c
            @Override // p012ab.a
            public final Object invoke() {
                return d.c(this.f42818q);
            }
        }, eVar);
    }

    public static final class a implements InterfaceC2406m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f42824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f42825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f42826c;

        public a(boolean z10, boolean z11, boolean z12) {
            this.f42824a = z10;
            this.f42825b = z11;
            this.f42826c = z12;
        }

        private final boolean b(p103h3.o oVar) {
            return p026bb.n.c(oVar.b(), "image/svg+xml") || p257s3.a.a(C2405l.f35461a, oVar.c().P0());
        }

        @Override // p075f3.InterfaceC2406m.a
        public InterfaceC2406m a(p103h3.o oVar, o oVar2, r rVar) {
            if (b(oVar)) {
                return new d(oVar.c(), oVar2, this.f42824a, this.f42825b, this.f42826c);
            }
            return null;
        }

        public /* synthetic */ a(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12);
        }
    }
}
