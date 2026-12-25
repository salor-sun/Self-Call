package R2;

import G1.AbstractC0886h;
import G1.AbstractC0899v;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
class S2 extends InterfaceC1389q.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f14731b;

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a(N1 n10);
    }

    public S2(N1 n10) {
        this.f14731b = new WeakReference(n10);
    }

    public static /* synthetic */ void B2(String str, int i10, T2 t10, AbstractC1443x abstractC1443x) {
        throw null;
    }

    private void E2(final a aVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final N1 n10 = (N1) this.f14731b.get();
            if (n10 == null) {
                return;
            }
            G1.Y.f1(n10.r3().f14081e, new Runnable() { // from class: R2.I2
                @Override // java.lang.Runnable
                public final void run() {
                    S2.x(n10, aVar);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private int F2() {
        T6 t6O3;
        N1 n10 = (N1) this.f14731b.get();
        if (n10 == null || (t6O3 = n10.o3()) == null) {
            return -1;
        }
        return t6O3.d();
    }

    private void G2(int i10, Object obj) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            N1 n10 = (N1) this.f14731b.get();
            if (n10 == null) {
                return;
            }
            n10.i4(i10, obj);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public static /* synthetic */ void r2(String str, int i10, T2 t10, AbstractC1443x abstractC1443x) {
        throw null;
    }

    public static /* synthetic */ void w2(N1 n10) {
        A aR3 = n10.r3();
        A aR4 = n10.r3();
        Objects.requireNonNull(aR4);
        aR3.c1(new E(aR4));
    }

    public static /* synthetic */ void x(N1 n10, a aVar) {
        if (n10.B3()) {
            return;
        }
        aVar.a(n10);
    }

    @Override // R2.InterfaceC1389q
    public void C(final int i10, List list) {
        if (list == null) {
            return;
        }
        try {
            final int iF2 = F2();
            if (iF2 == -1) {
                return;
            }
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new p009a8.e() { // from class: R2.D2
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return C1269b.e((Bundle) obj, iF2);
                }
            }, list);
            E2(new a() { // from class: R2.E2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.T3(i10, abstractC1937uD);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void C1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final R6 r6B = R6.b(bundle);
            E2(new a() { // from class: R2.C2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.J3(r6B);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e10);
        }
    }

    public void D2() {
        this.f14731b.clear();
    }

    @Override // R2.InterfaceC1389q
    public void F1(final int i10, Bundle bundle, final Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            AbstractC0899v.i("MediaControllerStub", "Ignoring custom command with null args.");
            return;
        }
        try {
            final O6 o6A = O6.a(bundle);
            E2(new a() { // from class: R2.Q2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.O3(i10, o6A, bundle2);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void I1(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int iF2 = F2();
            if (iF2 == -1) {
                return;
            }
            final H6 h6B = H6.B(bundle, iF2);
            try {
                final H6.c cVarA = H6.c.a(bundle2);
                E2(new a() { // from class: R2.H2
                    @Override // R2.S2.a
                    public final void a(N1 n10) {
                        n10.R3(h6B, cVarA);
                    }
                });
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e10);
            }
        } catch (RuntimeException e11) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e11);
        }
    }

    @Override // R2.InterfaceC1389q
    public void O1(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            final P6 p6E = P6.e(bundle);
            try {
                final D1.N.b bVarE = D1.N.b.e(bundle2);
                E2(new a() { // from class: R2.M2
                    @Override // R2.S2.a
                    public final void a(N1 n10) {
                        n10.M3(p6E, bVarE);
                    }
                });
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for Commands", e10);
            }
        } catch (RuntimeException e11) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e11);
        }
    }

    @Override // R2.InterfaceC1389q
    public void V(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final C1357m c1357mD = C1357m.d(bundle);
            E2(new a() { // from class: R2.B2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.N3(c1357mD);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e10);
            f(i10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void a1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            G2(i10, S6.a(bundle));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void f(int i10) {
        E2(new a() { // from class: R2.N2
            @Override // R2.S2.a
            public final void a(N1 n10) {
                S2.w2(n10);
            }
        });
    }

    @Override // R2.InterfaceC1389q
    public void h2(int i10, final Bundle bundle) {
        if (bundle == null) {
            AbstractC0899v.i("MediaControllerStub", "Ignoring null Bundle for extras");
        } else {
            E2(new a() { // from class: R2.R2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.Q3(bundle);
                }
            });
        }
    }

    @Override // R2.InterfaceC1389q
    public void l2(int i10, Bundle bundle, boolean z10) {
        I1(i10, bundle, new H6.c(z10, true).b());
    }

    @Override // R2.InterfaceC1389q
    public void m2(int i10, final String str, final int i11, Bundle bundle) {
        final T2 t2A;
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            AbstractC0899v.i("MediaControllerStub", "onChildrenChanged(): Ignoring negative itemCount: " + i11);
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        E2(new a() { // from class: R2.O2
            @Override // R2.S2.a
            public final void a(N1 n10) {
                String str2 = str;
                int i12 = i11;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(n10);
                S2.B2(str2, i12, t10, null);
            }
        });
    }

    @Override // R2.InterfaceC1389q
    public void p0(final int i10, List list) {
        if (list == null) {
            return;
        }
        try {
            final int iF2 = F2();
            if (iF2 == -1) {
                return;
            }
            final AbstractC1937u abstractC1937uD = AbstractC0886h.d(new p009a8.e() { // from class: R2.A2
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return C1269b.e((Bundle) obj, iF2);
                }
            }, list);
            E2(new a() { // from class: R2.J2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.U3(i10, abstractC1937uD);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void q1(final int i10, Bundle bundle) {
        try {
            final Q6 q6A = Q6.a(bundle);
            E2(new a() { // from class: R2.K2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.P3(i10, q6A);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void t0(final int i10, final PendingIntent pendingIntent) {
        E2(new a() { // from class: R2.P2
            @Override // R2.S2.a
            public final void a(N1 n10) {
                n10.V3(i10, pendingIntent);
            }
        });
    }

    @Override // R2.InterfaceC1389q
    public void u(int i10) {
        E2(new a() { // from class: R2.L2
            @Override // R2.S2.a
            public final void a(N1 n10) {
                n10.S3();
            }
        });
    }

    @Override // R2.InterfaceC1389q
    public void u1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            final D1.N.b bVarE = D1.N.b.e(bundle);
            E2(new a() { // from class: R2.G2
                @Override // R2.S2.a
                public final void a(N1 n10) {
                    n10.L3(bVarE);
                }
            });
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for Commands", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void x0(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            G2(i10, C1436w.b(bundle));
        } catch (RuntimeException e10) {
            AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e10);
        }
    }

    @Override // R2.InterfaceC1389q
    public void y0(int i10, final String str, final int i11, Bundle bundle) {
        final T2 t2A;
        if (TextUtils.isEmpty(str)) {
            AbstractC0899v.i("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            AbstractC0899v.i("MediaControllerStub", "onSearchResultChanged(): Ignoring negative itemCount: " + i11);
            return;
        }
        if (bundle == null) {
            t2A = null;
        } else {
            try {
                t2A = T2.a(bundle);
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        E2(new a() { // from class: R2.F2
            @Override // R2.S2.a
            public final void a(N1 n10) {
                String str2 = str;
                int i12 = i11;
                T2 t10 = t2A;
                android.support.v4.media.session.b.a(n10);
                S2.r2(str2, i12, t10, null);
            }
        });
    }
}
