package Wc;

import Ma.AbstractC1151c;
import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends AbstractC1580o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f18331i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Q f18332j = Q.a.e(Q.f18287r, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q f18333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1580o f18334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f18335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18336h;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d0(Q q10, AbstractC1580o abstractC1580o, Map map, String str) {
        p026bb.n.g(q10, "zipPath");
        p026bb.n.g(abstractC1580o, "fileSystem");
        p026bb.n.g(map, "entries");
        this.f18333e = q10;
        this.f18334f = abstractC1580o;
        this.f18335g = map;
        this.f18336h = str;
    }

    private final Q r(Q q10) {
        return f18332j.o(q10, true);
    }

    private final List s(Q q10, boolean z10) throws IOException {
        Xc.i iVar = (Xc.i) this.f18335g.get(r(q10));
        if (iVar != null) {
            return AbstractC1199u.U0(iVar.c());
        }
        if (!z10) {
            return null;
        }
        throw new IOException("not a directory: " + q10);
    }

    @Override // Wc.AbstractC1580o
    public Y b(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Wc.AbstractC1580o
    public void c(Q q10, Q q11) throws IOException {
        p026bb.n.g(q10, "source");
        p026bb.n.g(q11, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Wc.AbstractC1580o
    public void g(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Wc.AbstractC1580o
    public void i(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Wc.AbstractC1580o
    public List k(Q q10) throws IOException {
        p026bb.n.g(q10, "dir");
        List listS = s(q10, true);
        p026bb.n.d(listS);
        return listS;
    }

    @Override // Wc.AbstractC1580o
    public C1579n m(Q q10) throws Throwable {
        Throwable th;
        Throwable th2;
        p026bb.n.g(q10, "path");
        Xc.i iVarK = (Xc.i) this.f18335g.get(r(q10));
        if (iVarK == null) {
            return null;
        }
        if (iVarK.i() != -1) {
            AbstractC1578m abstractC1578mN = this.f18334f.n(this.f18333e);
            try {
                InterfaceC1575j interfaceC1575jD = K.d(abstractC1578mN.B(iVarK.i()));
                try {
                    iVarK = Xc.j.k(interfaceC1575jD, iVarK);
                    if (interfaceC1575jD != null) {
                        try {
                            interfaceC1575jD.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC1575jD != null) {
                        try {
                            interfaceC1575jD.close();
                        } catch (Throwable th5) {
                            AbstractC1151c.a(th4, th5);
                        }
                    }
                    th2 = th4;
                    iVarK = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (abstractC1578mN != null) {
                    try {
                        abstractC1578mN.close();
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                th = null;
            } catch (Throwable th7) {
                if (abstractC1578mN != null) {
                    try {
                        abstractC1578mN.close();
                    } catch (Throwable th8) {
                        AbstractC1151c.a(th7, th8);
                    }
                }
                th = th7;
                iVarK = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new C1579n(!iVarK.k(), iVarK.k(), null, iVarK.k() ? null : Long.valueOf(iVarK.j()), iVarK.f(), iVarK.h(), iVarK.g(), null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);
    }

    @Override // Wc.AbstractC1580o
    public AbstractC1578m n(Q q10) {
        p026bb.n.g(q10, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // Wc.AbstractC1580o
    public Y p(Q q10, boolean z10) throws IOException {
        p026bb.n.g(q10, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // Wc.AbstractC1580o
    public a0 q(Q q10) throws IOException {
        p026bb.n.g(q10, "file");
        Xc.i iVar = (Xc.i) this.f18335g.get(r(q10));
        if (iVar == null) {
            throw new FileNotFoundException("no such file: " + q10);
        }
        AbstractC1578m abstractC1578mN = this.f18334f.n(this.f18333e);
        InterfaceC1575j th = null;
        try {
            InterfaceC1575j interfaceC1575jD = K.d(abstractC1578mN.B(iVar.i()));
            if (abstractC1578mN != null) {
                try {
                    abstractC1578mN.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = interfaceC1575jD;
        } catch (Throwable th3) {
            th = th3;
            if (abstractC1578mN != null) {
                try {
                    abstractC1578mN.close();
                } catch (Throwable th4) {
                    AbstractC1151c.a(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        Xc.j.n(th);
        return iVar.e() == 0 ? new Xc.g(th, iVar.j(), true) : new Xc.g(new C1585u(new Xc.g(th, iVar.d(), true), new Inflater(true)), iVar.j(), false);
    }
}
