package p236qa;

import L9.s;
import Ma.j;
import Ma.r;
import Na.AbstractC1199u;
import Ra.b;
import Sa.m;
import T9.k;
import W9.c;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.types.Either;
import expo.modules.medialibrary.next.objects.album.Album;
import expo.modules.medialibrary.next.objects.asset.Asset;
import expo.modules.medialibrary.next.objects.query.Query;
import expo.modules.medialibrary.next.objects.wrappers.MediaType;
import expo.modules.medialibrary.next.permissions.enums.GranularPermission;
import expo.modules.medialibrary.next.records.AssetField;
import expo.modules.medialibrary.next.records.SortDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p012ab.o;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.a0;
import p125ib.d;
import p125ib.n;
import p125ib.p;
import p250ra.f;
import p250ra.g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lqa/e;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "LBa/e;", "Lkotlin/Lazy;", "C", "()LBa/e;", "systemPermissionsDelegate", "LBa/b;", "e", "B", "()LBa/b;", "mediaStorePermissionsDelegate", "Lua/a;", "f", "y", "()Lua/a;", "albumFactory", "Lxa/a;", "g", "z", "()Lxa/a;", "assetFactory", "Landroid/content/Context;", "A", "()Landroid/content/Context;", "context", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Lazy systemPermissionsDelegate = j.b(new a() { // from class: qa.a
        @Override // p012ab.a
        public final Object invoke() {
            return e.E(this.f42063q);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Lazy mediaStorePermissionsDelegate = j.b(new a() { // from class: qa.b
        @Override // p012ab.a
        public final Object invoke() {
            return e.D(this.f42064q);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Lazy albumFactory = j.b(new a() { // from class: qa.c
        @Override // p012ab.a
        public final Object invoke() {
            return e.w(this.f42065q);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Lazy assetFactory = j.b(new a() { // from class: qa.d
        @Override // p012ab.a
        public final Object invoke() {
            return e.x(this.f42066q);
        }
    });

    public static final class A implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final A f42071q = new A();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class A0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final A0 f42072q = new A0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    public static final class B extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42073u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42074v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42075w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42075w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42073u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42074v)[0];
            this.f42075w.C().t(false);
            this.f42073u = 1;
            Object objM0 = asset.M0(this);
            return objM0 == objE ? objE : objM0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            B b10 = new B(eVar, this.f42075w);
            b10.f42074v = objArr;
            return b10.t(Ma.D.f10906a);
        }
    }

    public static final class B0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final B0 f42076q = new B0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    public static final class C implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C f42077q = new C();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class C0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0 f42078q = new C0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    public static final class D extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42079u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42080v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42081w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42081w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42079u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42080v)[0];
            this.f42081w.C().t(false);
            this.f42079u = 1;
            Object objN0 = asset.N0(this);
            return objN0 == objE ? objE : objN0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            D d10 = new D(eVar, this.f42081w);
            d10.f42080v = objArr;
            return d10.t(Ma.D.f10906a);
        }
    }

    public static final class D0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D0 f42082q = new D0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    public static final class E implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final E f42083q = new E();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class E0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((Query) obj).R0((AssetField) objArr[1], p348ya.a.f45761a.a(((Number) objArr[2]).intValue()));
        }
    }

    public static final class F extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42084u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42085v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42086w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42086w = eVar2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
        
            if (r1.Y(r5) == r0) goto L15;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r6) throws p250ra.g {
            /*
                r5 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r5.f42084u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                Ma.r.b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f42085v
                expo.modules.medialibrary.next.objects.asset.Asset r1 = (expo.modules.medialibrary.next.objects.asset.Asset) r1
                Ma.r.b(r6)
                goto L51
            L22:
                Ma.r.b(r6)
                java.lang.Object r6 = r5.f42085v
                java.lang.Object[] r6 = (java.lang.Object[]) r6
                r1 = 0
                r6 = r6[r1]
                r1 = r6
                expo.modules.medialibrary.next.objects.asset.Asset r1 = (expo.modules.medialibrary.next.objects.asset.Asset) r1
                qa.e r6 = r5.f42086w
                Ba.e r6 = p236qa.e.v(r6)
                r6.t(r3)
                qa.e r6 = r5.f42086w
                Ba.b r6 = p236qa.e.u(r6)
                android.net.Uri r4 = r1.b0()
                java.util.List r4 = Na.AbstractC1199u.e(r4)
                r5.f42085v = r1
                r5.f42084u = r3
                java.lang.Object r6 = r6.d(r4, r3, r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r6 = 0
                r5.f42085v = r6
                r5.f42084u = r2
                java.lang.Object r6 = r1.Y(r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                Ma.D r6 = Ma.D.f10906a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: qa.e.F.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            F f10 = new F(eVar, this.f42086w);
            f10.f42085v = objArr;
            return f10.t(Ma.D.f10906a);
        }
    }

    public static final class F0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final F0 f42087q = new F0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    public static final class G implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final G f42088q = new G();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class G0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final G0 f42089q = new G0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.m(AssetField.class)), aVar.d(p026bb.E.m(SortDescriptor.class)));
        }
    }

    public static final class H extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42090u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42091v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42092w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42092w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42090u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42091v)[0];
            this.f42092w.C().t(false);
            this.f42090u = 1;
            Object objO0 = asset.o0(this);
            return objO0 == objE ? objE : objO0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            H h10 = new H(eVar, this.f42092w);
            h10.f42091v = objArr;
            return h10.t(Ma.D.f10906a);
        }
    }

    public static final class H0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Either either = (Either) objArr[1];
            Query query = (Query) obj;
            return either.e(p026bb.E.b(AssetField.class)) ? query.W0(new SortDescriptor((AssetField) either.b(p026bb.E.b(AssetField.class)), null, 2, null)) : query.W0((SortDescriptor) either.c(p026bb.E.b(SortDescriptor.class)));
        }
    }

    public static final class I implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final I f42093q = new I();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class I0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return ((Query) objArr[0]).N0(((Number) objArr[1]).intValue());
        }
    }

    public static final class J extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42094u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42095v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42096w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42096w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42094u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42095v)[0];
            this.f42096w.C().t(false);
            this.f42094u = 1;
            Object objP0 = asset.p0(this);
            return objP0 == objE ? objE : objP0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            J j10 = new J(eVar, this.f42096w);
            j10.f42095v = objArr;
            return j10.t(Ma.D.f10906a);
        }
    }

    public static final class J0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final J0 f42097q = new J0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    public static final class K implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final K f42098q = new K();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class K0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final K0 f42099q = new K0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    public static final class L extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42100u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42101v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42102w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42102w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42100u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42101v)[0];
            this.f42102w.C().t(false);
            this.f42100u = 1;
            Object objR0 = asset.r0(this);
            return objR0 == objE ? objE : objR0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            L l10 = new L(eVar, this.f42102w);
            l10.f42101v = objArr;
            return l10.t(Ma.D.f10906a);
        }
    }

    public static final class L0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return ((Query) objArr[0]).V0(((Number) objArr[1]).intValue());
        }
    }

    public static final class M implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final M f42103q = new M();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class M0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final M0 f42104q = new M0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    public static final class N extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42105u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42106v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42107w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42107w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42105u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42106v)[0];
            this.f42107w.C().t(false);
            this.f42105u = 1;
            Object objV0 = asset.v0(this);
            return objV0 == objE ? objE : objV0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            N n11 = new N(eVar, this.f42107w);
            n11.f42106v = objArr;
            return n11.t(Ma.D.f10906a);
        }
    }

    public static final class N0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final N0 f42108q = new N0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    public static final class O implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final O f42109q = new O();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class O0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return ((Query) objArr[0]).r0((Album) objArr[1]);
        }
    }

    public static final class P implements Function1 {
        public P() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws g {
            p026bb.n.g(objArr, "it");
            Asset asset = (Asset) objArr[0];
            e.this.C().t(false);
            return asset.b0();
        }
    }

    public static final class Q implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Q f42111q = new Q();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class R implements Function1 {
        public R() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return new Album((String) objArr[0], e.this.A());
        }
    }

    public static final class S implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final S f42113q = new S();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    public static final class T extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42114u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42115v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42116w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public T(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42116w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.c, f, g {
            Object objE = b.e();
            int i10 = this.f42114u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Album album = (Album) ((Object[]) this.f42115v)[0];
            this.f42116w.C().t(false);
            this.f42114u = 1;
            Object objP0 = album.p0(this);
            return objP0 == objE ? objE : objP0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            T t10 = new T(eVar, this.f42116w);
            t10.f42115v = objArr;
            return t10.t(Ma.D.f10906a);
        }
    }

    public static final class U implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final U f42117q = new U();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    public static final class V extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42118u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42119v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42120w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public V(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42120w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws f, g {
            Object objE = b.e();
            int i10 = this.f42118u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Album album = (Album) ((Object[]) this.f42119v)[0];
            this.f42120w.C().t(false);
            this.f42118u = 1;
            Object objY = album.Y(this);
            return objY == objE ? objE : objY;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            V v10 = new V(eVar, this.f42120w);
            v10.f42119v = objArr;
            return v10.t(Ma.D.f10906a);
        }
    }

    public static final class W implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final W f42121q = new W();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    public static final class X implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final X f42122q = new X();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class Y extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42123u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42124v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42125w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f42126x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Y(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42125w = eVar2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
        
            if (r1.T(r3, r11) == r0) goto L16;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r12) throws p250ra.g {
            /*
                r11 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r11.f42123u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                Ma.r.b(r12)
                r8 = r11
                goto L6f
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1b:
                java.lang.Object r1 = r11.f42126x
                expo.modules.medialibrary.next.objects.album.Album r1 = (expo.modules.medialibrary.next.objects.album.Album) r1
                java.lang.Object r3 = r11.f42124v
                expo.modules.medialibrary.next.objects.asset.Asset r3 = (expo.modules.medialibrary.next.objects.asset.Asset) r3
                Ma.r.b(r12)
                r8 = r11
                goto L61
            L28:
                Ma.r.b(r12)
                java.lang.Object r12 = r11.f42124v
                java.lang.Object[] r12 = (java.lang.Object[]) r12
                r1 = 0
                r1 = r12[r1]
                r12 = r12[r3]
                expo.modules.medialibrary.next.objects.asset.Asset r12 = (expo.modules.medialibrary.next.objects.asset.Asset) r12
                expo.modules.medialibrary.next.objects.album.Album r1 = (expo.modules.medialibrary.next.objects.album.Album) r1
                qa.e r4 = r11.f42125w
                Ba.e r4 = p236qa.e.v(r4)
                r4.t(r3)
                qa.e r4 = r11.f42125w
                Ba.b r5 = p236qa.e.u(r4)
                android.net.Uri r4 = r12.b0()
                java.util.List r6 = Na.AbstractC1199u.e(r4)
                r11.f42124v = r12
                r11.f42126x = r1
                r11.f42123u = r3
                r7 = 0
                r9 = 2
                r10 = 0
                r8 = r11
                java.lang.Object r3 = Ba.b.e(r5, r6, r7, r8, r9, r10)
                if (r3 != r0) goto L60
                goto L6e
            L60:
                r3 = r12
            L61:
                r12 = 0
                r8.f42124v = r12
                r8.f42126x = r12
                r8.f42123u = r2
                java.lang.Object r12 = r1.T(r3, r11)
                if (r12 != r0) goto L6f
            L6e:
                return r0
            L6f:
                Ma.D r12 = Ma.D.f10906a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: qa.e.Y.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            Y y10 = new Y(eVar, this.f42125w);
            y10.f42124v = objArr;
            return y10.t(Ma.D.f10906a);
        }
    }

    public static final class Z implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Z f42127q = new Z();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$a, reason: case insensitive filesystem */
    static final class C2881a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42128u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f42129v;

        C2881a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C2881a c2881a = e.this.new C2881a(eVar);
            c2881a.f42129v = obj;
            return c2881a;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = b.e();
            int i10 = this.f42128u;
            if (i10 == 0) {
                r.b(obj);
                N9.c cVar = (N9.c) this.f42129v;
                Ba.b bVarB = e.this.B();
                e eVar = e.this;
                this.f42128u = 1;
                if (bVarB.c(cVar, eVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N9.c cVar, Qa.e eVar) {
            return ((C2881a) m(cVar, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: qa.e$a0, reason: case insensitive filesystem */
    public static final class C2882a0 extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42131u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42132v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42133w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2882a0(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42133w = eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0092 A[RETURN] */
        @Override // Sa.a
        public final Object t(Object obj) throws f, g {
            Album album;
            Object objW;
            Object objE = b.e();
            int i10 = this.f42131u;
            if (i10 == 0) {
                r.b(obj);
                Album album2 = (Album) ((Object[]) this.f42132v)[0];
                this.f42133w.C().t(true);
                this.f42132v = album2;
                this.f42131u = 1;
                Object objY = album2.Y(this);
                if (objY != objE) {
                    album = album2;
                    obj = objY;
                }
                return objE;
            }
            if (i10 == 1) {
                album = (Album) this.f42132v;
                r.b(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                album = (Album) this.f42132v;
                r.b(obj);
            }
            this.f42132v = null;
            this.f42131u = 3;
            objW = album.W(this);
            if (objW != objE) {
                return objE;
            }
            return objW;
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Asset) it.next()).b0());
            }
            Ba.b bVarB = this.f42133w.B();
            this.f42132v = album;
            this.f42131u = 2;
            if (bVarB.d(arrayList, true, this) != objE) {
                this.f42132v = null;
                this.f42131u = 3;
                objW = album.W(this);
                if (objW != objE) {
                    return objW;
                }
            }
            return objE;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2882a0 c2882a0 = new C2882a0(eVar, this.f42133w);
            c2882a0.f42132v = objArr;
            return c2882a0.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: qa.e$b, reason: case insensitive filesystem */
    public static final class C2883b implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2883b f42134q = new C2883b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    /* JADX INFO: renamed from: qa.e$b0, reason: case insensitive filesystem */
    public static final class C2884b0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return ((Album) objArr[0]).getId();
        }
    }

    /* JADX INFO: renamed from: qa.e$c, reason: case insensitive filesystem */
    public static final class C2885c implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2885c f42135q = new C2885c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.f(List.class, p.f37749c.d(p026bb.E.m(GranularPermission.class)));
        }
    }

    /* JADX INFO: renamed from: qa.e$c0, reason: case insensitive filesystem */
    public static final class C2886c0 implements Function1 {
        public C2886c0() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return new Query(e.this.A());
        }
    }

    /* JADX INFO: renamed from: qa.e$d, reason: case insensitive filesystem */
    public static final class C2887d implements Function2 {
        public C2887d() {
        }

        public final void a(Object[] objArr, s sVar) throws g {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            List list = (List) objArr[1];
            e.this.C().s(((Boolean) obj).booleanValue(), list, sVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws g {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: qa.e$d0, reason: case insensitive filesystem */
    public static final class C2888d0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2888d0 f42138q = new C2888d0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$e, reason: collision with other inner class name */
    public static final class C0560e implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0560e f42139q = new C0560e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    /* JADX INFO: renamed from: qa.e$e0, reason: case insensitive filesystem */
    public static final class C2889e0 extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42140u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42141v;

        public C2889e0(Qa.e eVar) {
            super(3, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = b.e();
            int i10 = this.f42140u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Query query = (Query) ((Object[]) this.f42141v)[0];
            this.f42140u = 1;
            Object objX0 = query.x0(this);
            return objX0 == objE ? objE : objX0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2889e0 c2889e0 = new C2889e0(eVar);
            c2889e0.f42141v = objArr;
            return c2889e0.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: qa.e$f, reason: case insensitive filesystem */
    public static final class C2890f implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2890f f42142q = new C2890f();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.f(List.class, p.f37749c.d(p026bb.E.m(GranularPermission.class)));
        }
    }

    /* JADX INFO: renamed from: qa.e$f0, reason: case insensitive filesystem */
    public static final class C2891f0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2891f0 f42143q = new C2891f0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$g, reason: case insensitive filesystem */
    public static final class C2892g implements Function2 {
        public C2892g() {
        }

        public final void a(Object[] objArr, s sVar) throws g {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            List list = (List) objArr[1];
            e.this.C().k(((Boolean) obj).booleanValue(), list, sVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws g {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: qa.e$g0, reason: case insensitive filesystem */
    public static final class C2893g0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2893g0 f42145q = new C2893g0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$h, reason: case insensitive filesystem */
    public static final class C2894h implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2894h f42146q = new C2894h();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$h0, reason: case insensitive filesystem */
    public static final class C2895h0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2895h0 f42147q = new C2895h0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.m(MediaType.class)), aVar.d(p026bb.E.m(Integer.TYPE)));
        }
    }

    /* JADX INFO: renamed from: qa.e$i, reason: case insensitive filesystem */
    public static final class C2896i implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2896i f42148q = new C2896i();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Album.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$i0, reason: case insensitive filesystem */
    public static final class C2897i0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((Query) obj).v0((AssetField) objArr[1], p348ya.a.f45761a.b((Either) objArr[2]));
        }
    }

    /* JADX INFO: renamed from: qa.e$j, reason: case insensitive filesystem */
    public static final class C2898j implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2898j f42149q = new C2898j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$j0, reason: case insensitive filesystem */
    public static final class C2899j0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2899j0 f42150q = new C2899j0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$k, reason: case insensitive filesystem */
    public static final class C2900k implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2900k f42151q = new C2900k();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.n(List.class, p.f37749c.d(p026bb.E.m(Asset.class)));
        }
    }

    /* JADX INFO: renamed from: qa.e$k0, reason: case insensitive filesystem */
    public static final class C2901k0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2901k0 f42152q = new C2901k0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$l, reason: case insensitive filesystem */
    public static final class C2902l extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42153u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42154v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42155w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2902l(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42155w = eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007b  */
        /* JADX WARN: Code duplicated, block: B:26:0x008b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:18:0x0075->B:28:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
        
            if (r4.d(r7, true, r6) == r0) goto L22;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r7) throws p250ra.g {
            /*
                r6 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r6.f42153u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r1 = r6.f42154v
                java.util.Iterator r1 = (java.util.Iterator) r1
                Ma.r.b(r7)
                goto L75
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1e:
                java.lang.Object r1 = r6.f42154v
                java.util.List r1 = (java.util.List) r1
                Ma.r.b(r7)
                goto L70
            L26:
                Ma.r.b(r7)
                java.lang.Object r7 = r6.f42154v
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                r1 = 0
                r7 = r7[r1]
                r1 = r7
                java.util.List r1 = (java.util.List) r1
                qa.e r7 = r6.f42155w
                Ba.e r7 = p236qa.e.v(r7)
                r7.t(r3)
                java.util.ArrayList r7 = new java.util.ArrayList
                r4 = 10
                int r4 = Na.AbstractC1199u.w(r1, r4)
                r7.<init>(r4)
                java.util.Iterator r4 = r1.iterator()
            L4b:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L5f
                java.lang.Object r5 = r4.next()
                expo.modules.medialibrary.next.objects.asset.Asset r5 = (expo.modules.medialibrary.next.objects.asset.Asset) r5
                android.net.Uri r5 = r5.b0()
                r7.add(r5)
                goto L4b
            L5f:
                qa.e r4 = r6.f42155w
                Ba.b r4 = p236qa.e.u(r4)
                r6.f42154v = r1
                r6.f42153u = r3
                java.lang.Object r7 = r4.d(r7, r3, r6)
                if (r7 != r0) goto L70
                goto L8b
            L70:
                java.util.Iterator r7 = r1.iterator()
                r1 = r7
            L75:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L8c
                java.lang.Object r7 = r1.next()
                expo.modules.medialibrary.next.objects.asset.Asset r7 = (expo.modules.medialibrary.next.objects.asset.Asset) r7
                r6.f42154v = r1
                r6.f42153u = r2
                java.lang.Object r7 = r7.Y(r6)
                if (r7 != r0) goto L75
            L8b:
                return r0
            L8c:
                Ma.D r7 = Ma.D.f10906a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p236qa.e.C2902l.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2902l c2902l = new C2902l(eVar, this.f42155w);
            c2902l.f42154v = objArr;
            return c2902l.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: qa.e$l0, reason: case insensitive filesystem */
    public static final class C2903l0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2903l0 f42156q = new C2903l0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.n(List.class, aVar.d(p026bb.E.o(Either.class, aVar.d(p026bb.E.m(MediaType.class)), aVar.d(p026bb.E.m(Integer.TYPE)))));
        }
    }

    /* JADX INFO: renamed from: qa.e$m, reason: case insensitive filesystem */
    public static final class C2904m implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2904m f42157q = new C2904m();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Uri.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$m0, reason: case insensitive filesystem */
    public static final class C2905m0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            List list = (List) objArr[2];
            AssetField assetField = (AssetField) obj2;
            Query query = (Query) obj;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(p348ya.a.f45761a.b((Either) it.next()));
            }
            return query.X0(assetField, arrayList);
        }
    }

    /* JADX INFO: renamed from: qa.e$n, reason: case insensitive filesystem */
    public static final class C2906n implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2906n f42158q = new C2906n();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.e(Album.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$n0, reason: case insensitive filesystem */
    public static final class C2907n0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2907n0 f42159q = new C2907n0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$o, reason: case insensitive filesystem */
    public static final class C2908o extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42160u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42161v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42162w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f42163x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2908o(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42162w = eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0070 A[RETURN] */
        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.c, f, g {
            Uri uri;
            p334xa.a aVarZ;
            String str;
            Object objO0;
            Uri uri2;
            p334xa.a aVar;
            Object objA;
            Object objE = b.e();
            int i10 = this.f42160u;
            if (i10 == 0) {
                r.b(obj);
                Object[] objArr = (Object[]) this.f42161v;
                Object obj2 = objArr[0];
                Album album = (Album) objArr[1];
                uri = (Uri) obj2;
                this.f42162w.C().t(true);
                aVarZ = this.f42162w.z();
                if (album != null) {
                    this.f42161v = uri;
                    this.f42163x = aVarZ;
                    this.f42160u = 1;
                    objO0 = album.o0(this);
                    if (objO0 != objE) {
                        uri2 = uri;
                        aVar = aVarZ;
                    }
                } else {
                    str = null;
                    this.f42161v = null;
                    this.f42163x = null;
                    this.f42160u = 2;
                    objA = aVarZ.a(uri, str, this);
                    if (objA != objE) {
                        return objA;
                    }
                }
                return objE;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            aVar = (p334xa.a) this.f42163x;
            uri2 = (Uri) this.f42161v;
            r.b(obj);
            objO0 = ((Aa.b) obj).g();
            str = (String) objO0;
            aVarZ = aVar;
            uri = uri2;
            this.f42161v = null;
            this.f42163x = null;
            this.f42160u = 2;
            objA = aVarZ.a(uri, str, this);
            if (objA != objE) {
                return objE;
            }
            return objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2908o c2908o = new C2908o(eVar, this.f42162w);
            c2908o.f42161v = objArr;
            return c2908o.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: qa.e$o0, reason: case insensitive filesystem */
    public static final class C2909o0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2909o0 f42164q = new C2909o0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$p, reason: case insensitive filesystem */
    public static final class C2910p implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2910p f42165q = new C2910p();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class p0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final p0 f42166q = new p0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$q, reason: case insensitive filesystem */
    public static final class C2911q implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2911q f42167q = new C2911q();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.n(List.class, aVar.d(p026bb.E.m(Asset.class)))), aVar.d(p026bb.E.n(List.class, aVar.d(p026bb.E.m(Uri.class)))));
        }
    }

    public static final class q0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final q0 f42168q = new q0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: qa.e$r, reason: case insensitive filesystem */
    public static final class C2912r implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2912r f42169q = new C2912r();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    public static final class r0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((Query) obj).G0((AssetField) objArr[1], p348ya.a.f45761a.a(((Number) objArr[2]).intValue()));
        }
    }

    /* JADX INFO: renamed from: qa.e$s, reason: case insensitive filesystem */
    public static final class C2913s extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42170u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42171v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42172w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2913s(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42172w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42170u;
            if (i10 != 0) {
                if (i10 == 1) {
                    r.b(obj);
                    return obj;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f42171v;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
            Either either = (Either) obj3;
            String str = (String) obj2;
            this.f42172w.C().t(true);
            d dVarB = p026bb.E.b(List.class);
            if (either.e(dVarB)) {
                List list = (List) either.b(dVarB);
                p292ua.a aVarY = this.f42172w.y();
                this.f42170u = 1;
                Object objA = aVarY.a(str, list, zBooleanValue, this);
                if (objA != objE) {
                    return objA;
                }
            } else {
                List list2 = (List) either.c(p026bb.E.b(List.class));
                p292ua.a aVarY2 = this.f42172w.y();
                this.f42170u = 2;
                Object objB = aVarY2.b(str, list2, this);
                if (objB != objE) {
                    return objB;
                }
            }
            return objE;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2913s c2913s = new C2913s(eVar, this.f42172w);
            c2913s.f42171v = objArr;
            return c2913s.t(Ma.D.f10906a);
        }
    }

    public static final class s0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final s0 f42173q = new s0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$t, reason: case insensitive filesystem */
    public static final class C2914t implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2914t f42174q = new C2914t();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.n(List.class, p.f37749c.d(p026bb.E.m(Album.class)));
        }
    }

    public static final class t0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t0 f42175q = new t0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$u, reason: case insensitive filesystem */
    public static final class C2915u extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42176u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42177v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42178w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2915u(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42178w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Iterator it;
            Object objE = b.e();
            int i10 = this.f42176u;
            if (i10 == 0) {
                r.b(obj);
                List list = (List) ((Object[]) this.f42177v)[0];
                this.f42178w.C().t(true);
                it = list.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f42177v;
                r.b(obj);
            }
            while (it.hasNext()) {
                Album album = (Album) it.next();
                this.f42177v = it;
                this.f42176u = 1;
                if (album.W(this) == objE) {
                    return objE;
                }
            }
            return Ma.D.f10906a;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2915u c2915u = new C2915u(eVar, this.f42178w);
            c2915u.f42177v = objArr;
            return c2915u.t(Ma.D.f10906a);
        }
    }

    public static final class u0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final u0 f42179q = new u0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: qa.e$v, reason: case insensitive filesystem */
    public static final class C2916v implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2916v f42180q = new C2916v();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Uri.class);
        }
    }

    public static final class v0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((Query) obj).M0((AssetField) objArr[1], p348ya.a.f45761a.a(((Number) objArr[2]).intValue()));
        }
    }

    /* JADX INFO: renamed from: qa.e$w, reason: case insensitive filesystem */
    public static final class C2917w implements Function1 {
        public C2917w() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return new Asset((Uri) objArr[0], e.this.A());
        }
    }

    public static final class w0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final w0 f42182q = new w0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Query.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$x, reason: case insensitive filesystem */
    public static final class C2918x extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42183u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42184v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42185w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2918x(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42185w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42183u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42184v)[0];
            this.f42185w.C().t(false);
            this.f42183u = 1;
            Object objX0 = asset.x0(this);
            return objX0 == objE ? objE : objX0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2918x c2918x = new C2918x(eVar, this.f42185w);
            c2918x.f42184v = objArr;
            return c2918x.t(Ma.D.f10906a);
        }
    }

    public static final class x0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final x0 f42186q = new x0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(AssetField.class);
        }
    }

    /* JADX INFO: renamed from: qa.e$y, reason: case insensitive filesystem */
    public static final class C2919y implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2919y f42187q = new C2919y();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Asset.class);
        }
    }

    public static final class y0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final y0 f42188q = new y0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: qa.e$z, reason: case insensitive filesystem */
    public static final class C2920z extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42189u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f42190v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e f42191w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2920z(Qa.e eVar, e eVar2) {
            super(3, eVar);
            this.f42191w = eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g {
            Object objE = b.e();
            int i10 = this.f42189u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Asset asset = (Asset) ((Object[]) this.f42190v)[0];
            this.f42191w.C().t(false);
            this.f42189u = 1;
            Object objG0 = asset.G0(this);
            return objG0 == objE ? objE : objG0;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, Qa.e eVar) {
            C2920z c2920z = new C2920z(eVar, this.f42191w);
            c2920z.f42190v = objArr;
            return c2920z.t(Ma.D.f10906a);
        }
    }

    public static final class z0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((Query) obj).Q0((AssetField) objArr[1], p348ya.a.f45761a.a(((Number) objArr[2]).intValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context A() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ba.b B() {
        return (Ba.b) this.mediaStorePermissionsDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ba.e C() {
        return (Ba.e) this.systemPermissionsDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ba.b D(e eVar) {
        return new Ba.b(eVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ba.e E(e eVar) {
        return new Ba.e(eVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p292ua.a w(e eVar) {
        return Build.VERSION.SDK_INT >= 29 ? new p292ua.c(eVar.z(), eVar.A()) : new p292ua.b(eVar.z(), eVar.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p334xa.a x(e eVar) {
        return Build.VERSION.SDK_INT >= 29 ? new p334xa.c(eVar.A()) : new p334xa.b(eVar.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p292ua.a y() {
        return (p292ua.a) this.albumFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p334xa.a z() {
        return (p334xa.a) this.assetFactory.getValue();
    }

    @Override // W9.c
    public W9.e d() {
        C1967b c1967b;
        C1967b c1967b2;
        C1967b c1967b3;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoMediaLibraryNext");
            d dVarB = p026bb.E.b(Asset.class);
            c cVarZ = dVar.z();
            if (cVarZ == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA = cVarZ.a();
            String simpleName = Za.a.b(dVarB).getSimpleName();
            p026bb.n.f(simpleName, "getSimpleName(...)");
            C1969d c1969d = C1969d.f27873a;
            d dVarB2 = p026bb.E.b(Asset.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool));
            if (c1967b4 == null) {
                c1967b = new C1967b(new p039ca.P(p026bb.E.b(Asset.class), false, C2894h.f42146q), null);
            } else {
                c1967b = c1967b4;
            }
            P9.c cVar = new P9.c(cVarA, simpleName, dVarB, c1967b, dVar.p());
            a0 a0VarP = cVar.p();
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), false, C2916v.f42180q), a0VarP);
            }
            C1967b[] c1967bArr = {c1967b5};
            p039ca.Y y10 = p039ca.Y.f27864a;
            p039ca.X x10 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x10 == null) {
                x10 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x10);
            }
            cVar.A(new U9.r("constructor", c1967bArr, x10, new C2917w()));
            X9.n nVar = new X9.n(cVar.z().g(), "id");
            C1967b[] c1967bArr2 = {new C1967b(nVar.d(), null, 2, null)};
            p039ca.X x11 = (p039ca.X) y10.a().get(p026bb.E.b(Uri.class));
            if (x11 == null) {
                x11 = new p039ca.X(p026bb.E.b(Uri.class));
                y10.a().put(p026bb.E.b(Uri.class), x11);
            }
            U9.r rVar = new U9.r("get", c1967bArr2, x11, new P());
            rVar.l(nVar.d());
            rVar.k(true);
            nVar.b(rVar);
            cVar.r().put("id", nVar);
            U9.b bVarC = cVar.c("getCreationTime");
            String strC = bVarC.c();
            a0 a0VarB = bVarC.b();
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new p039ca.P(p026bb.E.b(Asset.class), false, G.f42088q), a0VarB);
            }
            bVarC.d(new U9.p(strC, new C1967b[]{c1967b6}, new H(null, this)));
            U9.b bVarC2 = cVar.c("getDuration");
            String strC2 = bVarC2.c();
            a0 a0VarB2 = bVarC2.b();
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, I.f42093q), a0VarB2);
            }
            bVarC2.d(new U9.p(strC2, new C1967b[]{c1967b7}, new J(null, this)));
            U9.b bVarC3 = cVar.c("getFilename");
            String strC3 = bVarC3.c();
            a0 a0VarB3 = bVarC3.b();
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, K.f42098q), a0VarB3);
            }
            bVarC3.d(new U9.p(strC3, new C1967b[]{c1967b8}, new L(null, this)));
            U9.b bVarC4 = cVar.c("getHeight");
            String strC4 = bVarC4.c();
            a0 a0VarB4 = bVarC4.b();
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, M.f42103q), a0VarB4);
            }
            bVarC4.d(new U9.p(strC4, new C1967b[]{c1967b9}, new N(null, this)));
            U9.b bVarC5 = cVar.c("getMediaType");
            String strC5 = bVarC5.c();
            a0 a0VarB5 = bVarC5.b();
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b10 == null) {
                c1967b10 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, O.f42109q), a0VarB5);
            }
            bVarC5.d(new U9.p(strC5, new C1967b[]{c1967b10}, new C2918x(null, this)));
            U9.b bVarC6 = cVar.c("getModificationTime");
            String strC6 = bVarC6.c();
            a0 a0VarB6 = bVarC6.b();
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b11 == null) {
                c1967b11 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C2919y.f42187q), a0VarB6);
            }
            bVarC6.d(new U9.p(strC6, new C1967b[]{c1967b11}, new C2920z(null, this)));
            U9.b bVarC7 = cVar.c("getUri");
            String strC7 = bVarC7.c();
            a0 a0VarB7 = bVarC7.b();
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, A.f42071q), a0VarB7);
            }
            bVarC7.d(new U9.p(strC7, new C1967b[]{c1967b12}, new B(null, this)));
            U9.b bVarC8 = cVar.c("getWidth");
            String strC8 = bVarC8.c();
            a0 a0VarB8 = bVarC8.b();
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C.f42077q), a0VarB8);
            }
            bVarC8.d(new U9.p(strC8, new C1967b[]{c1967b13}, new D(null, this)));
            U9.b bVarC9 = cVar.c("delete");
            String strC9 = bVarC9.c();
            a0 a0VarB9 = bVarC9.b();
            C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b14 == null) {
                c1967b14 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, E.f42083q), a0VarB9);
            }
            bVarC9.d(new U9.p(strC9, new C1967b[]{c1967b14}, new F(null, this)));
            dVar.x().add(cVar.w());
            d dVarB3 = p026bb.E.b(r14);
            c cVarZ2 = dVar.z();
            if (cVarZ2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA2 = cVarZ2.a();
            String simpleName2 = Za.a.b(dVarB3).getSimpleName();
            p026bb.n.f(simpleName2, "getSimpleName(...)");
            C1967b c1967b15 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b15 == null) {
                c1967b2 = new C1967b(new p039ca.P(p026bb.E.b(Album.class), false, C2896i.f42148q), null);
            } else {
                c1967b2 = c1967b15;
            }
            P9.c cVar2 = new P9.c(cVarA2, simpleName2, dVarB3, c1967b2, dVar.p());
            a0 a0VarP2 = cVar2.p();
            C1967b c1967b16 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b16 == null) {
                c1967b16 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, Q.f42111q), a0VarP2);
            }
            C1967b[] c1967bArr3 = {c1967b16};
            p039ca.X x12 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x12 == null) {
                x12 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x12);
            }
            cVar2.A(new U9.r("constructor", c1967bArr3, x12, new R()));
            X9.n nVar2 = new X9.n(cVar2.z().g(), "id");
            C1967b[] c1967bArr4 = {new C1967b(nVar2.d(), null, 2, null)};
            p039ca.X x13 = (p039ca.X) y10.a().get(p026bb.E.b(String.class));
            if (x13 == null) {
                x13 = new p039ca.X(p026bb.E.b(String.class));
                y10.a().put(p026bb.E.b(String.class), x13);
            }
            U9.r rVar2 = new U9.r("get", c1967bArr4, x13, new C2884b0());
            rVar2.l(nVar2.d());
            rVar2.k(true);
            nVar2.b(rVar2);
            cVar2.r().put("id", nVar2);
            U9.b bVarC10 = cVar2.c("getTitle");
            String strC10 = bVarC10.c();
            a0 a0VarB10 = bVarC10.b();
            C1967b c1967b17 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b17 == null) {
                c1967b17 = new C1967b(new p039ca.P(p026bb.E.b(r14), false, S.f42113q), a0VarB10);
            }
            bVarC10.d(new U9.p(strC10, new C1967b[]{c1967b17}, new T(null, this)));
            U9.b bVarC11 = cVar2.c("getAssets");
            String strC11 = bVarC11.c();
            a0 a0VarB11 = bVarC11.b();
            C1967b c1967b18 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b18 == null) {
                c1967b18 = new C1967b(new p039ca.P(p026bb.E.b(r14), false, U.f42117q), a0VarB11);
            }
            bVarC11.d(new U9.p(strC11, new C1967b[]{c1967b18}, new V(null, this)));
            U9.b bVarC12 = cVar2.c("add");
            String strC12 = bVarC12.c();
            a0 a0VarB12 = bVarC12.b();
            C1967b c1967b19 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b19 == null) {
                c1967b19 = new C1967b(new p039ca.P(p026bb.E.b(r14), false, W.f42121q), a0VarB12);
            }
            C1967b c1967b20 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b20 == null) {
                c1967b20 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, X.f42122q), a0VarB12);
            }
            bVarC12.d(new U9.p(strC12, new C1967b[]{c1967b19, c1967b20}, new Y(null, this)));
            U9.b bVarC13 = cVar2.c("delete");
            String strC13 = bVarC13.c();
            a0 a0VarB13 = bVarC13.b();
            C1967b c1967b21 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b21 == null) {
                c1967b21 = new C1967b(new p039ca.P(p026bb.E.b(r14), false, Z.f42127q), a0VarB13);
            }
            bVarC13.d(new U9.p(strC13, new C1967b[]{c1967b21}, new C2882a0(null, this)));
            dVar.x().add(cVar2.w());
            d dVarB4 = p026bb.E.b(Query.class);
            c cVarZ3 = dVar.z();
            if (cVarZ3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA3 = cVarZ3.a();
            String simpleName3 = Za.a.b(dVarB4).getSimpleName();
            p026bb.n.f(simpleName3, "getSimpleName(...)");
            C1967b c1967b22 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b22 == null) {
                c1967b3 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, C2898j.f42149q), null);
            } else {
                c1967b3 = c1967b22;
            }
            P9.c cVar3 = new P9.c(cVarA3, simpleName3, dVarB4, c1967b3, dVar.p());
            C1967b[] c1967bArr5 = new C1967b[0];
            p039ca.X x14 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x14 == null) {
                x14 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x14);
            }
            cVar3.A(new U9.r("constructor", c1967bArr5, x14, new C2886c0()));
            a0 a0VarP3 = cVar3.p();
            C1967b c1967b23 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b23 == null) {
                c1967b23 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, p0.f42166q), a0VarP3);
            }
            C1967b c1967b24 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b24 == null) {
                c1967b24 = new C1967b(new p039ca.P(p026bb.E.b(Integer.class), false, A0.f42072q), a0VarP3);
            }
            C1967b[] c1967bArr6 = {c1967b23, c1967b24};
            p039ca.X x15 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x15 == null) {
                x15 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x15);
            }
            cVar3.s().put("limit", new U9.r("limit", c1967bArr6, x15, new I0()));
            a0 a0VarP4 = cVar3.p();
            C1967b c1967b25 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b25 == null) {
                c1967b25 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, J0.f42097q), a0VarP4);
            }
            C1967b c1967b26 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b26 == null) {
                c1967b26 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, K0.f42099q), a0VarP4);
            }
            C1967b[] c1967bArr7 = {c1967b25, c1967b26};
            p039ca.X x16 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x16 == null) {
                x16 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x16);
            }
            cVar3.s().put("offset", new U9.r("offset", c1967bArr7, x16, new L0()));
            a0 a0VarP5 = cVar3.p();
            C1967b c1967b27 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b27 == null) {
                c1967b27 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, M0.f42104q), a0VarP5);
            }
            C1967b c1967b28 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool));
            if (c1967b28 == null) {
                c1967b28 = new C1967b(new p039ca.P(p026bb.E.b(r14), false, N0.f42108q), a0VarP5);
            }
            C1967b[] c1967bArr8 = {c1967b27, c1967b28};
            p039ca.X x17 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x17 == null) {
                x17 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x17);
            }
            cVar3.s().put("album", new U9.r("album", c1967bArr8, x17, new O0()));
            a0 a0VarP6 = cVar3.p();
            C1967b c1967b29 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b29 == null) {
                c1967b29 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, C2891f0.f42143q), a0VarP6);
            }
            C1967b c1967b30 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b30 == null) {
                c1967b30 = new C1967b(new p039ca.P(p026bb.E.b(AssetField.class), false, C2893g0.f42145q), a0VarP6);
            }
            C1967b c1967b31 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b31 == null) {
                c1967b31 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, C2895h0.f42147q), a0VarP6);
            }
            C1967b[] c1967bArr9 = {c1967b29, c1967b30, c1967b31};
            p039ca.X x18 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x18 == null) {
                x18 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x18);
            }
            cVar3.s().put("eq", new U9.r("eq", c1967bArr9, x18, new C2897i0()));
            a0 a0VarP7 = cVar3.p();
            C1967b c1967b32 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b32 == null) {
                c1967b32 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, C2899j0.f42150q), a0VarP7);
            }
            C1967b c1967b33 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b33 == null) {
                c1967b33 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, C2901k0.f42152q), a0VarP7);
            }
            C1967b c1967b34 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r11), bool));
            if (c1967b34 == null) {
                c1967b34 = new C1967b(new p039ca.P(p026bb.E.b(List.class), false, C2903l0.f42156q), a0VarP7);
            }
            C1967b[] c1967bArr10 = {c1967b32, c1967b33, c1967b34};
            p039ca.X x19 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x19 == null) {
                x19 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x19);
            }
            cVar3.s().put("within", new U9.r("within", c1967bArr10, x19, new C2905m0()));
            a0 a0VarP8 = cVar3.p();
            C1967b c1967b35 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b35 == null) {
                c1967b35 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, C2907n0.f42159q), a0VarP8);
            }
            C1967b c1967b36 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b36 == null) {
                c1967b36 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, C2909o0.f42164q), a0VarP8);
            }
            C1967b c1967b37 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b37 == null) {
                c1967b37 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, q0.f42168q), a0VarP8);
            }
            C1967b[] c1967bArr11 = {c1967b35, c1967b36, c1967b37};
            p039ca.X x20 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x20 == null) {
                x20 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x20);
            }
            cVar3.s().put("gt", new U9.r("gt", c1967bArr11, x20, new r0()));
            a0 a0VarP9 = cVar3.p();
            C1967b c1967b38 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b38 == null) {
                c1967b38 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, s0.f42173q), a0VarP9);
            }
            C1967b c1967b39 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b39 == null) {
                c1967b39 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, t0.f42175q), a0VarP9);
            }
            C1967b c1967b40 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b40 == null) {
                c1967b40 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, u0.f42179q), a0VarP9);
            }
            C1967b[] c1967bArr12 = {c1967b38, c1967b39, c1967b40};
            p039ca.X x21 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x21 == null) {
                x21 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x21);
            }
            cVar3.s().put("gte", new U9.r("gte", c1967bArr12, x21, new v0()));
            a0 a0VarP10 = cVar3.p();
            C1967b c1967b41 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b41 == null) {
                c1967b41 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, w0.f42182q), a0VarP10);
            }
            C1967b c1967b42 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b42 == null) {
                c1967b42 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, x0.f42186q), a0VarP10);
            }
            C1967b c1967b43 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b43 == null) {
                c1967b43 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, y0.f42188q), a0VarP10);
            }
            C1967b[] c1967bArr13 = {c1967b41, c1967b42, c1967b43};
            p039ca.X x22 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x22 == null) {
                x22 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x22);
            }
            cVar3.s().put("lt", new U9.r("lt", c1967bArr13, x22, new z0()));
            a0 a0VarP11 = cVar3.p();
            C1967b c1967b44 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b44 == null) {
                c1967b44 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, B0.f42076q), a0VarP11);
            }
            C1967b c1967b45 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b45 == null) {
                c1967b45 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, C0.f42078q), a0VarP11);
            }
            C1967b c1967b46 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b46 == null) {
                c1967b46 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, D0.f42082q), a0VarP11);
            }
            C1967b[] c1967bArr14 = {c1967b44, c1967b45, c1967b46};
            p039ca.X x23 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x23 == null) {
                x23 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x23);
            }
            cVar3.s().put("lte", new U9.r("lte", c1967bArr14, x23, new E0()));
            a0 a0VarP12 = cVar3.p();
            C1967b c1967b47 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b47 == null) {
                c1967b47 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, F0.f42087q), a0VarP12);
            }
            C1967b c1967b48 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b48 == null) {
                c1967b48 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, G0.f42089q), a0VarP12);
            }
            C1967b[] c1967bArr15 = {c1967b47, c1967b48};
            p039ca.X x24 = (p039ca.X) y10.a().get(p026bb.E.b(Query.class));
            if (x24 == null) {
                x24 = new p039ca.X(p026bb.E.b(Query.class));
                y10.a().put(p026bb.E.b(Query.class), x24);
            }
            cVar3.s().put("orderBy", new U9.r("orderBy", c1967bArr15, x24, new H0()));
            U9.b bVarC14 = cVar3.c("exe");
            String strC14 = bVarC14.c();
            a0 a0VarB14 = bVarC14.b();
            C1967b c1967b49 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Query.class), bool));
            if (c1967b49 == null) {
                c1967b49 = new C1967b(new p039ca.P(p026bb.E.b(Query.class), false, C2888d0.f42138q), a0VarB14);
            }
            bVarC14.d(new U9.p(strC14, new C1967b[]{c1967b49}, new C2889e0(null)));
            dVar.x().add(cVar3.w());
            U9.b bVarC15 = dVar.c("createAsset");
            String strC15 = bVarC15.c();
            a0 a0VarB15 = bVarC15.b();
            C1967b c1967b50 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool));
            if (c1967b50 == null) {
                c1967b50 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), false, C2904m.f42157q), a0VarB15);
            }
            d dVarB5 = p026bb.E.b(r14);
            Boolean bool2 = Boolean.TRUE;
            C1967b c1967b51 = (C1967b) c1969d.a().get(new Pair(dVarB5, bool2));
            if (c1967b51 == null) {
                c1967b51 = new C1967b(new p039ca.P(p026bb.E.b(r14), true, C2906n.f42158q), a0VarB15);
            }
            bVarC15.d(new U9.p(strC15, new C1967b[]{c1967b50, c1967b51}, new C2908o(null, this)));
            U9.b bVarC16 = dVar.c("createAlbum");
            String strC16 = bVarC16.c();
            a0 a0VarB16 = bVarC16.b();
            C1967b c1967b52 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b52 == null) {
                c1967b52 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, C2910p.f42165q), a0VarB16);
            }
            C1967b c1967b53 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b53 == null) {
                c1967b53 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, C2911q.f42167q), a0VarB16);
            }
            C1967b c1967b54 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Boolean.class), bool));
            if (c1967b54 == null) {
                c1967b54 = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, C2912r.f42169q), a0VarB16);
            }
            bVarC16.d(new U9.p(strC16, new C1967b[]{c1967b52, c1967b53, c1967b54}, new C2913s(null, this)));
            U9.b bVarC17 = dVar.c("deleteAlbums");
            String strC17 = bVarC17.c();
            a0 a0VarB17 = bVarC17.b();
            C1967b c1967b55 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r11), bool));
            if (c1967b55 == null) {
                c1967b55 = new C1967b(new p039ca.P(p026bb.E.b(r11), false, C2914t.f42174q), a0VarB17);
            }
            bVarC17.d(new U9.p(strC17, new C1967b[]{c1967b55}, new C2915u(null, this)));
            U9.b bVarC18 = dVar.c("deleteAssets");
            String strC18 = bVarC18.c();
            a0 a0VarB18 = bVarC18.b();
            C1967b c1967b56 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r11), bool));
            if (c1967b56 == null) {
                c1967b56 = new C1967b(new p039ca.P(p026bb.E.b(r11), false, C2900k.f42151q), a0VarB18);
            }
            bVarC18.d(new U9.p(strC18, new C1967b[]{c1967b56}, new C2902l(null, this)));
            a0 a0VarP13 = dVar.p();
            C1967b c1967b57 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Boolean.class), bool));
            if (c1967b57 == null) {
                c1967b57 = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, C2883b.f42134q), a0VarP13);
            }
            C1967b c1967b58 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r11), bool2));
            if (c1967b58 == null) {
                c1967b58 = new C1967b(new p039ca.P(p026bb.E.b(r11), true, C2885c.f42135q), a0VarP13);
            }
            dVar.n().put("requestPermissionsAsync", new U9.f("requestPermissionsAsync", new C1967b[]{c1967b57, c1967b58}, new C2887d()));
            a0 a0VarP14 = dVar.p();
            C1967b c1967b59 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Boolean.class), bool));
            if (c1967b59 == null) {
                c1967b59 = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, C0560e.f42139q), a0VarP14);
            }
            C1967b c1967b60 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r11), bool2));
            if (c1967b60 == null) {
                c1967b60 = new C1967b(new p039ca.P(p026bb.E.b(r11), true, C2890f.f42142q), a0VarP14);
            }
            dVar.n().put("getPermissionsAsync", new U9.f("getPermissionsAsync", new C1967b[]{c1967b59, c1967b60}, new C2892g()));
            dVar.v(new C2881a(null));
            W9.e eVarW = dVar.w();
            p018b3.a.f();
            return eVarW;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }
}
