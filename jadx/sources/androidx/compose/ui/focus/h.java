package androidx.compose.ui.focus;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21779b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f21780c = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f21781d = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f21782e = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I.c f21783a = new I.c(new Y.m[16], 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a() {
            return h.f21781d;
        }

        public final h b() {
            return h.f21780c;
        }

        public final h c() {
            return h.f21782e;
        }

        private a() {
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f21784r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(1);
            this.f21784r = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(k kVar) {
            return Boolean.valueOf(kVar.b(this.f21784r));
        }
    }

    public static /* synthetic */ boolean f(h hVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = androidx.compose.ui.focus.b.f21752b.b();
        }
        return hVar.e(i10);
    }

    public final boolean d(Function1 function1) {
        a aVar = f21779b;
        if (this == aVar.b()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == aVar.a()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this.f21783a.o() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        I.c cVar = this.f21783a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        boolean z10 = false;
        for (int i10 = 0; i10 < iO; i10++) {
            Y.m mVar = (Y.m) objArr[i10];
            int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            if (!mVar.e0().t1()) {
                p156l0.a.b("visitChildren called on an unattached node");
            }
            I.c cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
            androidx.compose.ui.e.c cVarK1 = mVar.e0().k1();
            if (cVarK1 == null) {
                AbstractC2703k.c(cVar2, mVar.e0(), false);
            } else {
                cVar2.b(cVarK1);
            }
            while (cVar2.o() != 0) {
                androidx.compose.ui.e.c cVarH = (androidx.compose.ui.e.c) cVar2.t(cVar2.o() - 1);
                if ((cVarH.j1() & iA) == 0) {
                    AbstractC2703k.c(cVar2, cVarH, false);
                } else {
                    while (cVarH != null) {
                        if ((cVarH.o1() & iA) != 0) {
                            I.c cVar3 = null;
                            while (cVarH != null) {
                                if (cVarH instanceof k) {
                                    k kVar = (k) cVarH;
                                    if (kVar.R1().g() ? ((Boolean) function1.c(kVar)).booleanValue() : q.k(kVar, androidx.compose.ui.focus.b.f21752b.b(), function1)) {
                                        z10 = true;
                                        break;
                                    }
                                } else if (((cVarH.o1() & iA) != 0) && (cVarH instanceof AbstractC2705m)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarH = cVarN1;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar3.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar3.b(cVarN1);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar3);
                            }
                            break;
                        }
                        cVarH = cVarH.k1();
                    }
                }
            }
        }
        return z10;
    }

    public final boolean e(int i10) {
        return d(new b(i10));
    }
}
