package U;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.U0;
import java.util.List;
import p296v0.C3040g;
import p338y0.C3206d;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    static final class a extends p026bb.p implements p012ab.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x f17031r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ ViewStructure f17032s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x xVar, ViewStructure viewStructure) {
            super(4);
            this.f17031r = xVar;
            this.f17032s = viewStructure;
        }

        public final void a(int i10, int i11, int i12, int i13) {
            this.f17031r.r(this.f17032s, i10, i11, 0, 0, i12 - i10, i13 - i11);
        }

        @Override // p012ab.p
        public /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return Ma.D.f10906a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x01aa A[EDGE_INSN: B:176:0x01aa->B:66:0x01aa BREAK  A[LOOP:0: B:9:0x0041->B:64:0x0189], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0187 A[DONT_INVERT, PHI: r21 r22 r23 r24 r25 r26 r27 r28 r29
      0x0187: PHI (r21v6 U.I) = (r21v5 U.I), (r21v7 U.I) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r22v6 boolean) = (r22v5 boolean), (r22v7 boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r23v10 x0.a) = (r23v9 x0.a), (r23v11 x0.a) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r24v6 U.K) = (r24v5 U.K), (r24v7 U.K) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r26v6 v0.g) = (r26v5 v0.g), (r26v7 v0.g) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r28v6 java.lang.Integer) = (r28v5 java.lang.Integer), (r28v7 java.lang.Integer) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r29v6 y0.d) = (r29v5 y0.d), (r29v7 y0.d) binds: [B:10:0x004d, B:62:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0189 A[LOOP:0: B:9:0x0041->B:64:0x0189, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(ViewStructure viewStructure, p296v0.n nVar, AutofillId autofillId, String str, p310w0.b bVar) {
        long j10;
        char c10;
        long j11;
        p324x0.a aVar;
        I i10;
        boolean z10;
        K k10;
        Boolean bool;
        C3040g c3040g;
        boolean z11;
        Integer num;
        C3206d c3206d;
        List list;
        Integer numValueOf;
        String strE;
        String[] strArrB;
        String[] strArrB2;
        p225q.O oY;
        p296v0.x xVar;
        p296v0.x xVar2;
        p225q.O oY2;
        p324x0.a aVar2;
        int i11;
        x xVar3 = x.f17050a;
        p296v0.x xVar4 = p296v0.x.f44485a;
        p296v0.k kVar = p296v0.k.f44418a;
        p296v0.l lVarD = nVar.d();
        int i12 = 8;
        if (lVarD == null || (oY2 = lVarD.y()) == null) {
            j10 = 255;
            c10 = 7;
            j11 = -9187201950435737472L;
            aVar = null;
            i10 = null;
            z10 = false;
            k10 = null;
            bool = null;
            c3040g = null;
            z11 = false;
            num = null;
            c3206d = null;
        } else {
            Object[] objArr = oY2.f41701b;
            j10 = 255;
            Object[] objArr2 = oY2.f41702c;
            long[] jArr = oY2.f41700a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i13 = 0;
                c10 = 7;
                i10 = null;
                z10 = false;
                aVar2 = null;
                k10 = null;
                bool = null;
                c3040g = null;
                z11 = false;
                num = null;
                c3206d = null;
                j11 = -9187201950435737472L;
                while (true) {
                    long j12 = jArr[i13];
                    Object[] objArr3 = objArr2;
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j12 & 255) < 128) {
                                int i16 = (i13 << 3) + i15;
                                Object obj = objArr[i16];
                                Object obj2 = objArr3[i16];
                                p296v0.B b10 = (p296v0.B) obj;
                                i11 = i12;
                                if (p026bb.n.c(b10, xVar4.c())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    i10 = (I) obj2;
                                } else if (p026bb.n.c(b10, xVar4.d())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    String str2 = (String) AbstractC1199u.l0((List) obj2);
                                    if (str2 != null) {
                                        xVar3.p(viewStructure, str2);
                                    }
                                } else if (p026bb.n.c(b10, xVar4.e())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    k10 = (K) obj2;
                                } else if (p026bb.n.c(b10, xVar4.g())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    c3206d = (C3206d) obj2;
                                } else if (p026bb.n.c(b10, xVar4.i())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    xVar3.u(viewStructure, ((Boolean) obj2).booleanValue());
                                } else if (p026bb.n.c(b10, xVar4.w())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    num = (Integer) obj2;
                                } else if (p026bb.n.c(b10, xVar4.y())) {
                                    z11 = true;
                                } else if (p026bb.n.c(b10, xVar4.A())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                    c3040g = (C3040g) obj2;
                                } else if (p026bb.n.c(b10, xVar4.C())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    bool = (Boolean) obj2;
                                } else if (p026bb.n.c(b10, xVar4.J())) {
                                    p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                    aVar2 = (p324x0.a) obj2;
                                } else if (p026bb.n.c(b10, kVar.k())) {
                                    xVar3.o(viewStructure, true);
                                } else if (p026bb.n.c(b10, kVar.m())) {
                                    xVar3.x(viewStructure, true);
                                } else if (p026bb.n.c(b10, kVar.s())) {
                                    xVar3.t(viewStructure, true);
                                } else if (p026bb.n.c(b10, kVar.x())) {
                                    z10 = true;
                                }
                            } else {
                                i11 = i12;
                            }
                            j12 >>= i11;
                            i15++;
                            i12 = i11;
                        }
                        if (i14 != i12) {
                            break;
                        }
                        if (i13 != length) {
                            break;
                        }
                        i13++;
                        objArr2 = objArr3;
                        i12 = 8;
                    } else if (i13 != length) {
                        break;
                        break;
                    } else {
                        i13++;
                        objArr2 = objArr3;
                        i12 = 8;
                    }
                }
            } else {
                c10 = 7;
                j11 = -9187201950435737472L;
                i10 = null;
                z10 = false;
                aVar2 = null;
                k10 = null;
                bool = null;
                c3040g = null;
                z11 = false;
                num = null;
                c3206d = null;
            }
            aVar = aVar2;
        }
        p296v0.l lVarA = p296v0.o.a(nVar);
        if (lVarA == null || (oY = lVarA.y()) == null) {
            list = null;
        } else {
            Object[] objArr4 = oY.f41701b;
            Object[] objArr5 = oY.f41702c;
            long[] jArr2 = oY.f41700a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                list = null;
                while (true) {
                    long j13 = jArr2[i17];
                    if ((((~j13) << c10) & j13 & j11) != j11) {
                        int i18 = 8 - ((~(i17 - length2)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j13 & j10) < 128) {
                                int i20 = (i17 << 3) + i19;
                                Object obj3 = objArr4[i20];
                                Object obj4 = objArr5[i20];
                                p296v0.B b11 = (p296v0.B) obj3;
                                xVar2 = xVar4;
                                if (p026bb.n.c(b11, xVar2.f())) {
                                    xVar3.s(viewStructure, false);
                                } else if (p026bb.n.c(b11, xVar2.G())) {
                                    p026bb.n.e(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj4;
                                }
                            } else {
                                xVar2 = xVar4;
                            }
                            j13 >>= 8;
                            i19++;
                            xVar4 = xVar2;
                        }
                        xVar = xVar4;
                        if (i18 != 8) {
                            break;
                        }
                    } else {
                        xVar = xVar4;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    xVar4 = xVar;
                }
            } else {
                list = null;
            }
        }
        Integer numValueOf2 = Integer.valueOf(nVar.w());
        if (nVar.g() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        xVar3.i(viewStructure, autofillId, iIntValue);
        xVar3.v(viewStructure, iIntValue, str, null, null);
        if (i10 != null) {
            numValueOf = Integer.valueOf(J.b(i10));
        } else if (z10) {
            numValueOf = 1;
        } else {
            numValueOf = aVar != null ? 2 : null;
        }
        if (numValueOf != null) {
            xVar3.j(viewStructure, numValueOf.intValue());
        }
        if (k10 != null && (strArrB2 = L.b(k10)) != null) {
            xVar3.h(viewStructure, strArrB2);
        }
        bVar.d().l(nVar.w(), new a(xVar3, viewStructure));
        if (bool != null) {
            xVar3.y(viewStructure, bool.booleanValue());
        }
        if (aVar != null) {
            xVar3.l(viewStructure, true);
            xVar3.m(viewStructure, aVar == p324x0.a.On);
        } else if (bool != null) {
            if (!(c3040g == null ? false : C3040g.m(c3040g.p(), C3040g.f44400b.h()))) {
                xVar3.l(viewStructure, true);
                xVar3.m(viewStructure, bool.booleanValue());
            }
        }
        boolean z12 = z11 || (k10 != null && (strArrB = L.b(k10)) != null && AbstractC1193n.M(strArrB, (String) AbstractC1193n.R(L.b(K.f16992a.a()))));
        if (z12) {
            xVar3.q(viewStructure, true);
        }
        xVar3.A(viewStructure, nVar.n() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String str3 = "";
            for (int i21 = 0; i21 < size; i21++) {
                str3 = str3 + ((C3206d) list.get(i21)).i() + '\n';
            }
            xVar3.z(viewStructure, str3);
            xVar3.n(viewStructure, "android.widget.TextView");
        }
        if (nVar.m().isEmpty() && c3040g != null && (strE = U0.e(c3040g.p())) != null) {
            xVar3.n(viewStructure, strE);
        }
        if (z10) {
            xVar3.n(viewStructure, "android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28 && num != null) {
                B.f16981a.a(viewStructure, num.intValue());
            }
            if (c3206d != null) {
                xVar3.k(viewStructure, xVar3.b(c3206d.i()));
            }
            if (z12) {
                xVar3.w(viewStructure, 129);
            }
        }
    }
}
