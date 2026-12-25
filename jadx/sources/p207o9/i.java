package p207o9;

import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.z;
import L9.s;
import Ma.q;
import Ma.r;
import N9.f;
import Qa.e;
import Ra.b;
import Sa.h;
import Sa.m;
import U9.l;
import W9.c;
import W9.d;
import android.net.Uri;
import android.util.Base64;
import android.webkit.URLUtil;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.DirectoryInfo;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.EncodingType;
import expo.modules.filesystem.FileInfo;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.PathInfo;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p012ab.o;
import p025ba.j;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.a0;
import p125ib.p;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lo9/i;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "Ljava/io/File;", "q", "()Ljava/io/File;", "filesDirectory", "p", "cacheDirectory", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class i extends c {

    public static final class A implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) throws n, IOException {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ((FileSystemFile) sVar).W0();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws n, IOException {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class A0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final A0 f40667q = new A0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFileHandle.class);
        }
    }

    public static final class B implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final B f40668q = new B();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class B0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws IOException {
            n.g(objArr, "<destruct>");
            ((FileSystemFileHandle) objArr[0]).close();
            return Ma.D.f10906a;
        }
    }

    public static final class C implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).W0();
        }
    }

    public static final class C0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFileHandle) objArr[0]).Y();
        }
    }

    public static final class D implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D f40669q = new D();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Uri.class);
        }
    }

    public static final class D0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFileHandle) objArr[0]).a0();
        }
    }

    public static final class E implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return new FileSystemFile((Uri) objArr[0]);
        }
    }

    public static final class E0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final E0 f40670q = new E0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Long.TYPE);
        }
    }

    public static final class F implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final F f40671q = new F();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(WriteOptions.class);
        }
    }

    public static final class F0 implements Function1 {
        public final void a(Object[] objArr) throws IOException {
            n.g(objArr, "it");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            ((FileSystemFileHandle) obj).o0(Long.valueOf(((Long) obj2).longValue()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) throws IOException {
            a((Object[]) obj);
            return Ma.D.f10906a;
        }
    }

    public static final class G implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws n, IOException, s {
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            WriteOptions writeOptions = (WriteOptions) objArr[2];
            Either either = (Either) obj2;
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            if (either.e(p026bb.E.b(String.class))) {
                String str = (String) either.b(p026bb.E.b(String.class));
                if ((writeOptions != null ? writeOptions.getEncoding() : null) == EncodingType.BASE64) {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    n.f(bArrDecode, "decode(...)");
                    fileSystemFile.write(bArrDecode);
                } else {
                    fileSystemFile.h1(str);
                }
            }
            if (either.f(p026bb.E.b(j.class))) {
                fileSystemFile.g1((j) either.c(p026bb.E.b(j.class)));
            }
            return Ma.D.f10906a;
        }
    }

    public static final class G0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final G0 f40672q = new G0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Uri.class);
        }
    }

    public static final class H implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final H f40673q = new H();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class H0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return new FileSystemDirectory((Uri) objArr[0]);
        }
    }

    public static final class I implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).e1();
        }
    }

    public static final class I0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).Z0((String) objArr[1]);
        }
    }

    public static final class J implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final J f40674q = new J();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class J0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final J0 f40675q = new J0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class K implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).V0();
        }
    }

    public static final class K0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final K0 f40676q = new K0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class L implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final L f40677q = new L();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class L0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final L0 f40678q = new L0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class M implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).W0();
        }
    }

    public static final class M0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((FileSystemDirectory) obj).a1((String) objArr[2], (String) objArr[1]);
        }
    }

    public static final class N implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final N f40679q = new N();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class N0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final N0 f40680q = new N0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class O implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final O f40681q = new O();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(InfoOptions.class);
        }
    }

    public static final class O0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).h1();
            return Ma.D.f10906a;
        }
    }

    public static final class P implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final P f40682q = new P();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class P0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final P0 f40683q = new P0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class Q implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).d1((InfoOptions) objArr[1]);
        }
    }

    public static final class Q0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Q0 f40684q = new Q0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemPath.class);
        }
    }

    public static final class R implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final R f40685q = new R();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class R0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).U((FileSystemPath) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class S implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final S f40686q = new S();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemPath.class);
        }
    }

    public static final class S0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final S0 f40687q = new S0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class T implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).U((FileSystemPath) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class T0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final T0 f40688q = new T0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class U implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final U f40689q = new U();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class U0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final U0 f40690q = new U0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemPath.class);
        }
    }

    public static final class V implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final V f40691q = new V();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemPath.class);
        }
    }

    public static final class V0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws c, a {
            n.g(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).v0((FileSystemPath) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class W implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws c, a {
            n.g(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).v0((FileSystemPath) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class W0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final W0 f40692q = new W0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    public static final class X implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final X f40693q = new X();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class X0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final X0 f40694q = new X0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class Y implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Y f40695q = new Y();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class Y0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws IOException, s {
            n.g(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).x0((String) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class Z implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws IOException, s {
            n.g(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).x0((String) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    public static final class Z0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Z0 f40696q = new Z0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$a, reason: case insensitive filesystem */
    static final class C2743a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40697u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f40698v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p026bb.D f40699w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ i f40700x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2743a(p026bb.D d10, i iVar, e eVar) {
            super(2, eVar);
            this.f40699w = d10;
            this.f40700x = iVar;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            C2743a c2743a = new C2743a(this.f40699w, this.f40700x, eVar);
            c2743a.f40698v = obj;
            return c2743a;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            p026bb.D d10;
            Object objE = b.e();
            int i10 = this.f40697u;
            if (i10 == 0) {
                r.b(obj);
                N9.c cVar = (N9.c) this.f40698v;
                p026bb.D d11 = this.f40699w;
                d dVar = new d(this.f40700x);
                this.f40698v = d11;
                this.f40697u = 1;
                Object objB = N9.c.a.b(cVar, dVar, null, this, 2, null);
                if (objB == objE) {
                    return objE;
                }
                d10 = d11;
                obj = objB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d10 = (p026bb.D) this.f40698v;
                r.b(obj);
            }
            d10.f27317q = obj;
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N9.c cVar, e eVar) {
            return ((C2743a) m(cVar, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: o9.i$a0, reason: case insensitive filesystem */
    public static final class C2744a0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws t {
            n.g(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).W();
            return Ma.D.f10906a;
        }
    }

    public static final class a1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).e1();
        }
    }

    /* JADX INFO: renamed from: o9.i$b, reason: case insensitive filesystem */
    public static final class C2745b implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2745b f40701q = new C2745b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$b0, reason: case insensitive filesystem */
    public static final class C2746b0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2746b0 f40702q = new C2746b0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class b1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).d1();
        }
    }

    /* JADX INFO: renamed from: o9.i$c, reason: case insensitive filesystem */
    public static final class C2747c implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2747c f40703q = new C2747c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$c0, reason: case insensitive filesystem */
    public static final class C2748c0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return new FileSystemFileHandle((FileSystemFile) objArr[0]);
        }
    }

    public static final class c1 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c1 f40704q = new c1();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$d, reason: case insensitive filesystem */
    public static final class C2749d implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2749d f40705q = new C2749d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$d0, reason: case insensitive filesystem */
    public static final class C2750d0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2750d0 f40706q = new C2750d0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class d1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws t {
            n.g(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).W();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o9.i$e, reason: case insensitive filesystem */
    public static final class C2751e implements a {
        public C2751e() {
        }

        @Override // p012ab.a
        public final Object invoke() {
            return Uri.fromFile(i.this.q()) + "/";
        }
    }

    /* JADX INFO: renamed from: o9.i$e0, reason: case insensitive filesystem */
    public static final class C2752e0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).f1();
            return Ma.D.f10906a;
        }
    }

    public static final class e1 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e1 f40708q = new e1();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$f, reason: case insensitive filesystem */
    public static final class C2753f implements a {
        public C2753f() {
        }

        @Override // p012ab.a
        public final Object invoke() {
            return Uri.fromFile(i.this.p()) + "/";
        }
    }

    /* JADX INFO: renamed from: o9.i$f0, reason: case insensitive filesystem */
    public static final class C2754f0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2754f0 f40710q = new C2754f0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class f1 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f1 f40711q = new f1();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(CreateOptions.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$g, reason: case insensitive filesystem */
    public static final class C2755g implements a {
        @Override // p012ab.a
        public final Object invoke() {
            return "asset://";
        }
    }

    /* JADX INFO: renamed from: o9.i$g0, reason: case insensitive filesystem */
    public static final class C2756g0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2756g0 f40712q = new C2756g0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(CreateOptions.class);
        }
    }

    public static final class g1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws o, s {
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            CreateOptions createOptions = (CreateOptions) objArr[1];
            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj;
            if (createOptions == null) {
                createOptions = new CreateOptions(false, false, false, 7, null);
            }
            fileSystemDirectory.Y0(createOptions);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o9.i$h, reason: case insensitive filesystem */
    public static final class C2757h implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2757h f40713q = new C2757h();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(URI.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$h0, reason: case insensitive filesystem */
    public static final class C2758h0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws n, s {
            n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            CreateOptions createOptions = (CreateOptions) objArr[1];
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            if (createOptions == null) {
                createOptions = new CreateOptions(false, false, false, 7, null);
            }
            fileSystemFile.X0(createOptions);
            return Ma.D.f10906a;
        }
    }

    public static final class h1 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h1 f40714q = new h1();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$i, reason: collision with other inner class name */
    public static final class C0542i implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0542i f40715q = new C0542i();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$i0, reason: case insensitive filesystem */
    public static final class C2759i0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2759i0 f40716q = new C2759i0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    public static final class i1 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final i1 f40717q = new i1();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$j, reason: case insensitive filesystem */
    public static final class C2760j implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2760j f40718q = new C2760j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(DownloadOptions.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$j0, reason: case insensitive filesystem */
    public static final class C2761j0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2761j0 f40719q = new C2761j0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.m(j.class)));
        }
    }

    public static final class j1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(((FileSystemDirectory) objArr[0]).b1());
        }
    }

    /* JADX INFO: renamed from: o9.i$k, reason: case insensitive filesystem */
    public static final class C2762k extends m implements o {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        Object f40720A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40721u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f40722v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f40723w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f40724x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f40725y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f40726z;

        public C2762k(e eVar) {
            super(3, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws u, IOException, b {
            URI uri;
            FileSystemPath fileSystemPath;
            DownloadOptions downloadOptions;
            Map<String, String> headers;
            Object objE = b.e();
            int i10 = this.f40721u;
            if (i10 == 0) {
                r.b(obj);
                Object[] objArr = (Object[]) this.f40722v;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                DownloadOptions downloadOptions2 = (DownloadOptions) objArr[2];
                FileSystemPath fileSystemPath2 = (FileSystemPath) obj3;
                URI uri2 = (URI) obj2;
                fileSystemPath2.M0(H9.c.WRITE);
                Hc.B.a aVar = new Hc.B.a();
                URL url = uri2.toURL();
                n.f(url, "toURL(...)");
                Hc.B.a aVarN = aVar.n(url);
                if (downloadOptions2 != null && (headers = downloadOptions2.getHeaders()) != null) {
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        aVarN.a(entry.getKey(), entry.getValue());
                    }
                }
                Hc.B b10 = aVarN.b();
                z zVar = new z();
                this.f40722v = downloadOptions2;
                this.f40723w = fileSystemPath2;
                this.f40724x = uri2;
                this.f40725y = zVar;
                this.f40726z = b10;
                this.f40720A = this;
                this.f40721u = 1;
                C3157o c3157o = new C3157o(b.c(this), 1);
                c3157o.D();
                zVar.c(b10).P(new m1(c3157o));
                Object objW = c3157o.w();
                if (objW == b.e()) {
                    h.c(this);
                }
                if (objW == objE) {
                    return objE;
                }
                uri = uri2;
                fileSystemPath = fileSystemPath2;
                downloadOptions = downloadOptions2;
                obj = objW;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uri = (URI) this.f40724x;
                fileSystemPath = (FileSystemPath) this.f40723w;
                downloadOptions = (DownloadOptions) this.f40722v;
                r.b(obj);
            }
            Hc.D d10 = (Hc.D) obj;
            if (!d10.U()) {
                throw new u("response has status: " + d10.z());
            }
            File file = fileSystemPath instanceof FileSystemDirectory ? new File(fileSystemPath.b0(), URLUtil.guessFileName(uri.toString(), d10.S().b("content-disposition"), d10.S().b("content-type"))) : fileSystemPath.b0();
            if ((downloadOptions == null || !downloadOptions.getIdempotent()) && file.exists()) {
                throw new b();
            }
            Hc.E eM = d10.m();
            if (eM == null) {
                throw new u("response body is null");
            }
            InputStream inputStreamA = eM.a();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    Xa.b.b(inputStreamA, fileOutputStream, 0, 2, null);
                    Xa.c.a(fileOutputStream, null);
                    Xa.c.a(inputStreamA, null);
                    return file.toURI();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Xa.c.a(inputStreamA, th3);
                    throw th4;
                }
            }
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2762k c2762k = new C2762k(eVar);
            c2762k.f40722v = objArr;
            return c2762k.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: o9.i$k0, reason: case insensitive filesystem */
    public static final class C2763k0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(((FileSystemFile) objArr[0]).Z0());
        }
    }

    public static final class k1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemDirectory) objArr[0]).X0();
        }
    }

    /* JADX INFO: renamed from: o9.i$l, reason: case insensitive filesystem */
    public static final class C2764l implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2764l f40727q = new C2764l();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Uri.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$l0, reason: case insensitive filesystem */
    public static final class C2765l0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFile) objArr[0]).o0();
        }
    }

    public static final class l1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Long.valueOf(((FileSystemDirectory) objArr[0]).c1());
        }
    }

    /* JADX INFO: renamed from: o9.i$m, reason: case insensitive filesystem */
    public static final class C2766m extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40728u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f40729v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p026bb.D f40730w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2766m(e eVar, p026bb.D d10) {
            super(3, eVar);
            this.f40730w = d10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws q {
            f fVar;
            Object objE = b.e();
            int i10 = this.f40728u;
            if (i10 == 0) {
                r.b(obj);
                Uri uri = (Uri) ((Object[]) this.f40729v)[0];
                Object obj2 = this.f40730w.f27317q;
                if (obj2 == null) {
                    n.t("filePickerLauncher");
                    fVar = null;
                } else {
                    fVar = (f) obj2;
                }
                e eVar = new e(uri, null, r.DIRECTORY);
                this.f40728u = 1;
                obj = fVar.a(eVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            f fVar2 = (f) obj;
            if (fVar2 instanceof f.b) {
                FileSystemPath fileSystemPathA = ((f.b) fVar2).a();
                n.e(fileSystemPathA, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemDirectory");
                return (FileSystemDirectory) fileSystemPathA;
            }
            if (fVar2 instanceof f.a) {
                throw new q();
            }
            throw new Ma.n();
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2766m c2766m = new C2766m(eVar, this.f40730w);
            c2766m.f40729v = objArr;
            return c2766m.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: o9.i$m0, reason: case insensitive filesystem */
    public static final class C2767m0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFile) objArr[0]).Y();
        }
    }

    public static final class m1 implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f40731q;

        public m1(InterfaceC3153m interfaceC3153m) {
            this.f40731q = interfaceC3153m;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            n.g(interfaceC0921e, "call");
            n.g(iOException, "e");
            if (this.f40731q.isCancelled()) {
                return;
            }
            InterfaceC3153m interfaceC3153m = this.f40731q;
            q.a aVar = q.f10928r;
            interfaceC3153m.H(q.b(r.a(iOException)));
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, Hc.D d10) {
            n.g(interfaceC0921e, "call");
            n.g(d10, "response");
            this.f40731q.H(q.b(d10));
        }
    }

    /* JADX INFO: renamed from: o9.i$n, reason: case insensitive filesystem */
    public static final class C2768n implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2768n f40732q = new C2768n();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Uri.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$n0, reason: case insensitive filesystem */
    public static final class C2769n0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFile) objArr[0]).R0();
        }
    }

    /* JADX INFO: renamed from: o9.i$o, reason: case insensitive filesystem */
    public static final class C2770o implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2770o f40733q = new C2770o();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$o0, reason: case insensitive filesystem */
    public static final class C2771o0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFile) objArr[0]).Q0();
        }
    }

    /* JADX INFO: renamed from: o9.i$p, reason: case insensitive filesystem */
    public static final class C2772p extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40734u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f40735v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p026bb.D f40736w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2772p(e eVar, p026bb.D d10) {
            super(3, eVar);
            this.f40736w = d10;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws q {
            f fVar;
            Object objE = b.e();
            int i10 = this.f40734u;
            if (i10 == 0) {
                r.b(obj);
                Object[] objArr = (Object[]) this.f40735v;
                Object obj2 = objArr[0];
                String str = (String) objArr[1];
                Uri uri = (Uri) obj2;
                Object obj3 = this.f40736w.f27317q;
                if (obj3 == null) {
                    n.t("filePickerLauncher");
                    fVar = null;
                } else {
                    fVar = (f) obj3;
                }
                e eVar = new e(uri, str, r.FILE);
                this.f40734u = 1;
                obj = fVar.a(eVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            f fVar2 = (f) obj;
            if (fVar2 instanceof f.b) {
                FileSystemPath fileSystemPathA = ((f.b) fVar2).a();
                n.e(fileSystemPathA, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemFile");
                return (FileSystemFile) fileSystemPathA;
            }
            if (fVar2 instanceof f.a) {
                throw new q();
            }
            throw new Ma.n();
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2772p c2772p = new C2772p(eVar, this.f40736w);
            c2772p.f40735v = objArr;
            return c2772p.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: o9.i$p0, reason: case insensitive filesystem */
    public static final class C2773p0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            try {
                return ((FileSystemFile) objArr[0]).a1();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: o9.i$q, reason: case insensitive filesystem */
    public static final class C2774q implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2774q f40737q = new C2774q();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(URI.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$q0, reason: case insensitive filesystem */
    public static final class C2775q0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            try {
                return ((FileSystemFile) objArr[0]).b1();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: o9.i$r, reason: case insensitive filesystem */
    public static final class C2776r implements Function1 {
        public C2776r() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            EnumSet enumSetNoneOf;
            n.g(objArr, "<destruct>");
            File file = new File((URI) objArr[0]);
            H9.b bVarQ = i.this.a().q();
            if (bVarQ == null || (enumSetNoneOf = bVarQ.a(i.this.a().y(), file.getPath())) == null) {
                enumSetNoneOf = EnumSet.noneOf(H9.c.class);
            }
            return (enumSetNoneOf.contains(H9.c.READ) && file.exists()) ? new PathInfo(file.exists(), Boolean.valueOf(file.isDirectory())) : new PathInfo(false, null);
        }
    }

    /* JADX INFO: renamed from: o9.i$r0, reason: case insensitive filesystem */
    public static final class C2777r0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return ((FileSystemFile) objArr[0]).c1();
        }
    }

    /* JADX INFO: renamed from: o9.i$s, reason: case insensitive filesystem */
    public static final class C2778s implements Function1 {
        public C2778s() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Long.valueOf(i.this.q().getTotalSpace());
        }
    }

    /* JADX INFO: renamed from: o9.i$s0, reason: case insensitive filesystem */
    public static final class C2779s0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2779s0 f40740q = new C2779s0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$t, reason: case insensitive filesystem */
    public static final class C2780t implements Function1 {
        public C2780t() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Long.valueOf(i.this.q().getFreeSpace());
        }
    }

    /* JADX INFO: renamed from: o9.i$t0, reason: case insensitive filesystem */
    public static final class C2781t0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return new FileSystemFileHandle((FileSystemFile) objArr[0]);
        }
    }

    /* JADX INFO: renamed from: o9.i$u, reason: case insensitive filesystem */
    public static final class C2782u implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) throws n, IOException {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ((FileSystemFile) sVar).e1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws n, IOException {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o9.i$u0, reason: case insensitive filesystem */
    public static final class C2783u0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2783u0 f40742q = new C2783u0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$v, reason: case insensitive filesystem */
    public static final class C2784v implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2784v f40743q = new C2784v();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$v0, reason: case insensitive filesystem */
    public static final class C2785v0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2785v0 f40744q = new C2785v0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: o9.i$w, reason: case insensitive filesystem */
    public static final class C2786w implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).e1();
        }
    }

    /* JADX INFO: renamed from: o9.i$w0, reason: case insensitive filesystem */
    public static final class C2787w0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFileHandle) objArr[0]).b0(((Number) objArr[1]).intValue());
        }
    }

    /* JADX INFO: renamed from: o9.i$x, reason: case insensitive filesystem */
    public static final class C2788x implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) throws n, IOException {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ((FileSystemFile) sVar).V0();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws n, IOException {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: o9.i$x0, reason: case insensitive filesystem */
    public static final class C2789x0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2789x0 f40745q = new C2789x0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$y, reason: case insensitive filesystem */
    public static final class C2790y implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2790y f40746q = new C2790y();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: o9.i$y0, reason: case insensitive filesystem */
    public static final class C2791y0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2791y0 f40747q = new C2791y0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(byte[].class);
        }
    }

    /* JADX INFO: renamed from: o9.i$z, reason: case insensitive filesystem */
    public static final class C2792z implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).V0();
        }
    }

    /* JADX INFO: renamed from: o9.i$z0, reason: case insensitive filesystem */
    public static final class C2793z0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws w, v {
            n.g(objArr, "<destruct>");
            ((FileSystemFileHandle) objArr[0]).write((byte[]) objArr[1]);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File p() {
        return a().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File q() {
        return a().x();
    }

    @Override // W9.c
    public W9.e d() {
        C1967b c1967b;
        Class cls;
        U9.a nVar;
        U9.a fVar;
        U9.a nVar2;
        U9.a fVar2;
        U9.a nVar3;
        U9.a fVar3;
        C1967b c1967b2;
        C1967b c1967b3;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            d dVar = new d(this);
            dVar.u("FileSystem");
            X9.c cVar = new X9.c("documentDirectory");
            cVar.b(new C2751e());
            dVar.o().put("documentDirectory", cVar);
            X9.c cVar2 = new X9.c("cacheDirectory");
            cVar2.b(new C2753f());
            dVar.o().put("cacheDirectory", cVar2);
            X9.c cVar3 = new X9.c("bundleDirectory");
            cVar3.b(new C2755g());
            dVar.o().put("bundleDirectory", cVar3);
            X9.m mVar = new X9.m("totalDiskSpace");
            C1967b[] c1967bArr = new C1967b[0];
            p039ca.Y y10 = p039ca.Y.f27864a;
            p039ca.X x10 = (p039ca.X) y10.a().get(p026bb.E.b(Long.class));
            if (x10 == null) {
                x10 = new p039ca.X(p026bb.E.b(Long.class));
                y10.a().put(p026bb.E.b(Long.class), x10);
            }
            mVar.b(new U9.r("get", c1967bArr, x10, new C2778s()));
            dVar.r().put("totalDiskSpace", mVar);
            X9.m mVar2 = new X9.m("availableDiskSpace");
            C1967b[] c1967bArr2 = new C1967b[0];
            p039ca.X x11 = (p039ca.X) y10.a().get(p026bb.E.b(Long.class));
            if (x11 == null) {
                x11 = new p039ca.X(p026bb.E.b(Long.class));
                y10.a().put(p026bb.E.b(Long.class), x11);
            }
            mVar2.b(new U9.r("get", c1967bArr2, x11, new C2780t()));
            dVar.r().put("availableDiskSpace", mVar2);
            U9.b bVarC = dVar.c("downloadFileAsync");
            String strC = bVarC.c();
            a0 a0VarB = bVarC.b();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = p026bb.E.b(URI.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new p039ca.P(p026bb.E.b(URI.class), false, C2757h.f40713q), a0VarB);
            }
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemPath.class), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemPath.class), false, C0542i.f40715q), a0VarB);
            }
            p125ib.d dVarB2 = p026bb.E.b(DownloadOptions.class);
            Boolean bool2 = Boolean.TRUE;
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool2));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new p039ca.P(p026bb.E.b(DownloadOptions.class), true, C2760j.f40718q), a0VarB);
            }
            bVarC.d(new U9.p(strC, new C1967b[]{c1967b4, c1967b5, c1967b6}, new C2762k(null)));
            p026bb.D d10 = new p026bb.D();
            dVar.v(new C2743a(d10, this, null));
            U9.b bVarC2 = dVar.c("pickDirectoryAsync");
            String strC2 = bVarC2.c();
            a0 a0VarB2 = bVarC2.b();
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool2));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), true, C2764l.f40727q), a0VarB2);
            }
            bVarC2.d(new U9.p(strC2, new C1967b[]{c1967b7}, new C2766m(null, d10)));
            U9.b bVarC3 = dVar.c("pickFileAsync");
            String strC3 = bVarC3.c();
            a0 a0VarB3 = bVarC3.b();
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool2));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), true, C2768n.f40732q), a0VarB3);
            }
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r14), bool2));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new p039ca.P(p026bb.E.b(String.class), true, C2770o.f40733q), a0VarB3);
            }
            bVarC3.d(new U9.p(strC3, new C1967b[]{c1967b8, c1967b9}, new C2772p(null, d10)));
            a0 a0VarP = dVar.p();
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(URI.class), bool));
            if (c1967b10 == null) {
                c1967b10 = new C1967b(new p039ca.P(p026bb.E.b(URI.class), false, C2774q.f40737q), a0VarP);
            }
            C1967b[] c1967bArr3 = {c1967b10};
            p039ca.X x12 = (p039ca.X) y10.a().get(p026bb.E.b(PathInfo.class));
            if (x12 == null) {
                x12 = new p039ca.X(p026bb.E.b(PathInfo.class));
                y10.a().put(p026bb.E.b(PathInfo.class), x12);
            }
            dVar.s().put("info", new U9.r("info", c1967bArr3, x12, new C2776r()));
            p125ib.d dVarB3 = p026bb.E.b(r15);
            c cVarZ = dVar.z();
            if (cVarZ == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA = cVarZ.a();
            String simpleName = Za.a.b(dVarB3).getSimpleName();
            n.f(simpleName, "getSimpleName(...)");
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b11 == null) {
                c1967b = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C2745b.f40701q), null);
            } else {
                c1967b = c1967b11;
            }
            P9.c cVar4 = new P9.c(cVarA, simpleName, dVarB3, c1967b, dVar.p());
            a0 a0VarP2 = cVar4.p();
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), false, D.f40669q), a0VarP2);
            }
            C1967b[] c1967bArr4 = {c1967b12};
            p039ca.X x13 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x13 == null) {
                x13 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x13);
            }
            cVar4.A(new U9.r("constructor", c1967bArr4, x13, new E()));
            a0 a0VarP3 = cVar4.p();
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, P.f40682q), a0VarP3);
            }
            C1967b[] c1967bArr5 = {c1967b13};
            p039ca.X x14 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x14 == null) {
                x14 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x14);
            }
            cVar4.s().put("delete", new U9.r("delete", c1967bArr5, x14, new C2744a0()));
            a0 a0VarP4 = cVar4.p();
            C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b14 == null) {
                c1967b14 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C2750d0.f40706q), a0VarP4);
            }
            C1967b[] c1967bArr6 = {c1967b14};
            p039ca.X x15 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x15 == null) {
                x15 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x15);
            }
            cVar4.s().put("validatePath", new U9.r("validatePath", c1967bArr6, x15, new C2752e0()));
            a0 a0VarP5 = cVar4.p();
            C1967b c1967b15 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b15 == null) {
                c1967b15 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C2754f0.f40710q), a0VarP5);
            }
            C1967b c1967b16 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(CreateOptions.class), bool2));
            if (c1967b16 == null) {
                c1967b16 = new C1967b(new p039ca.P(p026bb.E.b(CreateOptions.class), true, C2756g0.f40712q), a0VarP5);
            }
            C1967b[] c1967bArr7 = {c1967b15, c1967b16};
            p039ca.X x16 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x16 == null) {
                x16 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x16);
            }
            cVar4.s().put("create", new U9.r("create", c1967bArr7, x16, new C2758h0()));
            a0 a0VarP6 = cVar4.p();
            C1967b c1967b17 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r15), bool));
            if (c1967b17 == null) {
                c1967b17 = new C1967b(new p039ca.P(p026bb.E.b(r15), false, C2759i0.f40716q), a0VarP6);
            }
            C1967b c1967b18 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b18 == null) {
                c1967b18 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, C2761j0.f40719q), a0VarP6);
            }
            C1967b c1967b19 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(WriteOptions.class), bool2));
            if (c1967b19 == null) {
                c1967b19 = new C1967b(new p039ca.P(p026bb.E.b(WriteOptions.class), true, F.f40671q), a0VarP6);
            }
            C1967b[] c1967bArr8 = {c1967b17, c1967b18, c1967b19};
            p039ca.X x17 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x17 == null) {
                x17 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x17);
            }
            cVar4.s().put("write", new U9.r("write", c1967bArr8, x17, new G()));
            if (n.c(FileSystemFile.class, s.class)) {
                fVar = new U9.f("text", new C1967b[0], new C2782u());
                cls = r14;
            } else {
                a0 a0VarP7 = cVar4.p();
                C1967b c1967b20 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
                if (c1967b20 == null) {
                    c1967b20 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, C2784v.f40743q), a0VarP7);
                }
                C1967b[] c1967bArr9 = {c1967b20};
                C2786w c2786w = new C2786w();
                cls = r14;
                if (n.c(cls, Integer.TYPE)) {
                    nVar = new l("text", c1967bArr9, c2786w);
                } else if (n.c(cls, Boolean.TYPE)) {
                    nVar = new U9.h("text", c1967bArr9, c2786w);
                } else if (n.c(cls, Double.TYPE)) {
                    nVar = new U9.i("text", c1967bArr9, c2786w);
                } else if (n.c(cls, Float.TYPE)) {
                    nVar = new U9.j("text", c1967bArr9, c2786w);
                } else {
                    nVar = n.c(cls, cls) ? new U9.n("text", c1967bArr9, c2786w) : new U9.s("text", c1967bArr9, c2786w);
                }
                fVar = nVar;
            }
            cVar4.n().put("text", fVar);
            a0 a0VarP8 = cVar4.p();
            C1967b c1967b21 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
            if (c1967b21 == null) {
                c1967b21 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, H.f40673q), a0VarP8);
            }
            C1967b[] c1967bArr10 = {c1967b21};
            p039ca.X x18 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x18 == null) {
                x18 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x18);
            }
            cVar4.s().put("textSync", new U9.r("textSync", c1967bArr10, x18, new I()));
            if (n.c(FileSystemFile.class, s.class)) {
                fVar2 = new U9.f("base64", new C1967b[0], new C2788x());
            } else {
                a0 a0VarP9 = cVar4.p();
                C1967b c1967b22 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
                if (c1967b22 == null) {
                    c1967b22 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, C2790y.f40746q), a0VarP9);
                }
                C1967b[] c1967bArr11 = {c1967b22};
                C2792z c2792z = new C2792z();
                if (n.c(cls, Integer.TYPE)) {
                    nVar2 = new l("base64", c1967bArr11, c2792z);
                } else if (n.c(cls, Boolean.TYPE)) {
                    nVar2 = new U9.h("base64", c1967bArr11, c2792z);
                } else if (n.c(cls, Double.TYPE)) {
                    nVar2 = new U9.i("base64", c1967bArr11, c2792z);
                } else if (n.c(cls, Float.TYPE)) {
                    nVar2 = new U9.j("base64", c1967bArr11, c2792z);
                } else {
                    nVar2 = n.c(cls, cls) ? new U9.n("base64", c1967bArr11, c2792z) : new U9.s("base64", c1967bArr11, c2792z);
                }
                fVar2 = nVar2;
            }
            cVar4.n().put("base64", fVar2);
            a0 a0VarP10 = cVar4.p();
            C1967b c1967b23 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
            if (c1967b23 == null) {
                c1967b23 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, J.f40674q), a0VarP10);
            }
            C1967b[] c1967bArr12 = {c1967b23};
            p039ca.X x19 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x19 == null) {
                x19 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x19);
            }
            cVar4.s().put("base64Sync", new U9.r("base64Sync", c1967bArr12, x19, new K()));
            if (n.c(FileSystemFile.class, s.class)) {
                fVar3 = new U9.f("bytes", new C1967b[0], new A());
            } else {
                a0 a0VarP11 = cVar4.p();
                C1967b c1967b24 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
                if (c1967b24 == null) {
                    c1967b24 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, B.f40668q), a0VarP11);
                }
                C1967b[] c1967bArr13 = {c1967b24};
                C c10 = new C();
                if (n.c(byte[].class, Integer.TYPE)) {
                    nVar3 = new l("bytes", c1967bArr13, c10);
                } else if (n.c(byte[].class, Boolean.TYPE)) {
                    nVar3 = new U9.h("bytes", c1967bArr13, c10);
                } else if (n.c(byte[].class, Double.TYPE)) {
                    nVar3 = new U9.i("bytes", c1967bArr13, c10);
                } else if (n.c(byte[].class, Float.TYPE)) {
                    nVar3 = new U9.j("bytes", c1967bArr13, c10);
                } else {
                    nVar3 = n.c(byte[].class, cls) ? new U9.n("bytes", c1967bArr13, c10) : new U9.s("bytes", c1967bArr13, c10);
                }
                fVar3 = nVar3;
            }
            cVar4.n().put("bytes", fVar3);
            a0 a0VarP12 = cVar4.p();
            C1967b c1967b25 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
            if (c1967b25 == null) {
                c1967b25 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, L.f40677q), a0VarP12);
            }
            C1967b[] c1967bArr14 = {c1967b25};
            p039ca.X x20 = (p039ca.X) y10.a().get(p026bb.E.b(byte[].class));
            if (x20 == null) {
                x20 = new p039ca.X(p026bb.E.b(byte[].class));
                y10.a().put(p026bb.E.b(byte[].class), x20);
            }
            r3.s().put("bytesSync", new U9.r("bytesSync", c1967bArr14, x20, new M()));
            a0 a0VarP13 = r3.p();
            C1967b c1967b26 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
            if (c1967b26 == null) {
                c1967b26 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, N.f40679q), a0VarP13);
            }
            C1967b c1967b27 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(InfoOptions.class), bool2));
            if (c1967b27 == null) {
                c1967b27 = new C1967b(new p039ca.P(p026bb.E.b(InfoOptions.class), true, O.f40681q), a0VarP13);
            }
            C1967b[] c1967bArr15 = {c1967b26, c1967b27};
            p039ca.X x21 = (p039ca.X) y10.a().get(p026bb.E.b(FileInfo.class));
            if (x21 == null) {
                x21 = new p039ca.X(p026bb.E.b(FileInfo.class));
                y10.a().put(p026bb.E.b(FileInfo.class), x21);
            }
            r3.s().put("info", new U9.r("info", c1967bArr15, x21, new Q()));
            X9.n nVar4 = new X9.n(r3.z().g(), "exists");
            C1967b[] c1967bArr16 = {new C1967b(nVar4.d(), null, 2, null)};
            p039ca.X x22 = (p039ca.X) y10.a().get(p026bb.E.b(Boolean.class));
            if (x22 == null) {
                x22 = new p039ca.X(p026bb.E.b(Boolean.class));
                y10.a().put(p026bb.E.b(Boolean.class), x22);
            }
            U9.r rVar = new U9.r("get", c1967bArr16, x22, new C2763k0());
            rVar.l(nVar4.d());
            rVar.k(true);
            nVar4.b(rVar);
            r3.r().put("exists", nVar4);
            X9.n nVar5 = new X9.n(r3.z().g(), "modificationTime");
            C1967b[] c1967bArr17 = {new C1967b(nVar5.d(), null, 2, null)};
            p039ca.X x23 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x23 == null) {
                x23 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(Long.class), x23);
            }
            U9.r rVar2 = new U9.r("get", c1967bArr17, x23, new C2765l0());
            rVar2.l(nVar5.d());
            rVar2.k(true);
            nVar5.b(rVar2);
            r3.r().put("modificationTime", nVar5);
            X9.n nVar6 = new X9.n(r3.z().g(), "creationTime");
            C1967b[] c1967bArr18 = {new C1967b(nVar6.d(), null, 2, null)};
            p039ca.X x24 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x24 == null) {
                x24 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(r13), x24);
            }
            U9.r rVar3 = new U9.r("get", c1967bArr18, x24, new C2767m0());
            rVar3.l(nVar6.d());
            rVar3.k(true);
            nVar6.b(rVar3);
            r3.r().put("creationTime", nVar6);
            a0 a0VarP14 = r3.p();
            C1967b c1967b28 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemFile.class), bool));
            if (c1967b28 == null) {
                c1967b28 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, R.f40685q), a0VarP14);
            }
            C1967b c1967b29 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemPath.class), bool));
            if (c1967b29 == null) {
                c1967b29 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemPath.class), false, S.f40686q), a0VarP14);
            }
            C1967b[] c1967bArr19 = {c1967b28, c1967b29};
            p039ca.X x25 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x25 == null) {
                x25 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x25);
            }
            r3.s().put("copy", new U9.r("copy", c1967bArr19, x25, new T()));
            a0 a0VarP15 = r3.p();
            C1967b c1967b30 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b30 == null) {
                c1967b30 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemFile.class), false, U.f40689q), a0VarP15);
            }
            C1967b c1967b31 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemPath.class), bool));
            if (c1967b31 == null) {
                c1967b31 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemPath.class), false, V.f40691q), a0VarP15);
            }
            C1967b[] c1967bArr20 = {c1967b30, c1967b31};
            p039ca.X x26 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x26 == null) {
                x26 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x26);
            }
            r3.s().put("move", new U9.r("move", c1967bArr20, x26, new W()));
            a0 a0VarP16 = r3.p();
            C1967b c1967b32 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b32 == null) {
                c1967b32 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, X.f40693q), a0VarP16);
            }
            C1967b c1967b33 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b33 == null) {
                c1967b33 = new C1967b(new p039ca.P(p026bb.E.b(cls), false, Y.f40695q), a0VarP16);
            }
            C1967b[] c1967bArr21 = {c1967b32, c1967b33};
            p039ca.X x27 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x27 == null) {
                x27 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x27);
            }
            r3.s().put("rename", new U9.r("rename", c1967bArr21, x27, new Z()));
            X9.n nVar7 = new X9.n(r3.z().g(), "uri");
            C1967b[] c1967bArr22 = {new C1967b(nVar7.d(), null, 2, null)};
            p039ca.X x28 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x28 == null) {
                x28 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x28);
            }
            U9.r rVar4 = new U9.r("get", c1967bArr22, x28, new C2769n0());
            rVar4.l(nVar7.d());
            rVar4.k(true);
            nVar7.b(rVar4);
            r3.r().put("uri", nVar7);
            X9.n nVar8 = new X9.n(r3.z().g(), "contentUri");
            C1967b[] c1967bArr23 = {new C1967b(nVar8.d(), null, 2, null)};
            p039ca.X x29 = (p039ca.X) y10.a().get(p026bb.E.b(Uri.class));
            if (x29 == null) {
                x29 = new p039ca.X(p026bb.E.b(Uri.class));
                y10.a().put(p026bb.E.b(Uri.class), x29);
            }
            U9.r rVar5 = new U9.r("get", c1967bArr23, x29, new C2771o0());
            rVar5.l(nVar8.d());
            rVar5.k(true);
            nVar8.b(rVar5);
            r3.r().put("contentUri", nVar8);
            X9.n nVar9 = new X9.n(r3.z().g(), "md5");
            C1967b[] c1967bArr24 = {new C1967b(nVar9.d(), null, 2, null)};
            p039ca.X x30 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x30 == null) {
                x30 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x30);
            }
            U9.r rVar6 = new U9.r("get", c1967bArr24, x30, new C2773p0());
            rVar6.l(nVar9.d());
            rVar6.k(true);
            nVar9.b(rVar6);
            r3.r().put("md5", nVar9);
            X9.n nVar10 = new X9.n(r3.z().g(), "size");
            C1967b[] c1967bArr25 = {new C1967b(nVar10.d(), null, 2, null)};
            p039ca.X x31 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x31 == null) {
                x31 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(r13), x31);
            }
            U9.r rVar7 = new U9.r("get", c1967bArr25, x31, new C2775q0());
            rVar7.l(nVar10.d());
            rVar7.k(true);
            nVar10.b(rVar7);
            r3.r().put("size", nVar10);
            X9.n nVar11 = new X9.n(r3.z().g(), "type");
            C1967b[] c1967bArr26 = {new C1967b(nVar11.d(), null, 2, null)};
            p039ca.X x32 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x32 == null) {
                x32 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x32);
            }
            U9.r rVar8 = new U9.r("get", c1967bArr26, x32, new C2777r0());
            rVar8.l(nVar11.d());
            rVar8.k(true);
            nVar11.b(rVar8);
            r3.r().put("type", nVar11);
            a0 a0VarP17 = r3.p();
            C1967b c1967b34 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b34 == null) {
                c1967b34 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, C2746b0.f40702q), a0VarP17);
            }
            C1967b[] c1967bArr27 = {c1967b34};
            p039ca.X x33 = (p039ca.X) y10.a().get(p026bb.E.b(r10));
            if (x33 == null) {
                x33 = new p039ca.X(p026bb.E.b(r10));
                y10.a().put(p026bb.E.b(FileSystemFileHandle.class), x33);
            }
            r3.s().put("open", new U9.r("open", c1967bArr27, x33, new C2748c0()));
            dVar.x().add(cVar4.w());
            p125ib.d dVarB4 = p026bb.E.b(r10);
            c cVarZ2 = dVar.z();
            if (cVarZ2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA2 = cVarZ2.a();
            String simpleName2 = Za.a.b(dVarB4).getSimpleName();
            n.f(simpleName2, "getSimpleName(...)");
            C1967b c1967b35 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r10), bool));
            if (c1967b35 == null) {
                c1967b2 = new C1967b(new p039ca.P(p026bb.E.b(r10), false, C2747c.f40703q), null);
            } else {
                c1967b2 = c1967b35;
            }
            P9.c cVar5 = new P9.c(cVarA2, simpleName2, dVarB4, c1967b2, dVar.p());
            a0 a0VarP18 = cVar5.p();
            C1967b c1967b36 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b36 == null) {
                c1967b36 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, C2779s0.f40740q), a0VarP18);
            }
            C1967b[] c1967bArr28 = {c1967b36};
            p039ca.X x34 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x34 == null) {
                x34 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x34);
            }
            cVar5.A(new U9.r("constructor", c1967bArr28, x34, new C2781t0()));
            a0 a0VarP19 = cVar5.p();
            C1967b c1967b37 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r10), bool));
            if (c1967b37 == null) {
                c1967b37 = new C1967b(new p039ca.P(p026bb.E.b(r10), false, C2783u0.f40742q), a0VarP19);
            }
            C1967b c1967b38 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Integer.class), bool));
            if (c1967b38 == null) {
                c1967b38 = new C1967b(new p039ca.P(p026bb.E.b(Integer.class), false, C2785v0.f40744q), a0VarP19);
            }
            C1967b[] c1967bArr29 = {c1967b37, c1967b38};
            p039ca.X x35 = (p039ca.X) y10.a().get(p026bb.E.b(r6));
            if (x35 == null) {
                x35 = new p039ca.X(p026bb.E.b(r6));
                y10.a().put(p026bb.E.b(byte[].class), x35);
            }
            r1.s().put("readBytes", new U9.r("readBytes", c1967bArr29, x35, new C2787w0()));
            a0 a0VarP20 = r1.p();
            C1967b c1967b39 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r10), bool));
            if (c1967b39 == null) {
                c1967b39 = new C1967b(new p039ca.P(p026bb.E.b(r10), false, C2789x0.f40745q), a0VarP20);
            }
            C1967b c1967b40 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r6), bool));
            if (c1967b40 == null) {
                c1967b40 = new C1967b(new p039ca.P(p026bb.E.b(r6), false, C2791y0.f40747q), a0VarP20);
            }
            C1967b[] c1967bArr30 = {c1967b39, c1967b40};
            p039ca.X x36 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x36 == null) {
                x36 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x36);
            }
            r1.s().put("writeBytes", new U9.r("writeBytes", c1967bArr30, x36, new C2793z0()));
            a0 a0VarP21 = r1.p();
            C1967b c1967b41 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r10), bool));
            if (c1967b41 == null) {
                c1967b41 = new C1967b(new p039ca.P(p026bb.E.b(r10), false, A0.f40667q), a0VarP21);
            }
            C1967b[] c1967bArr31 = {c1967b41};
            p039ca.X x37 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x37 == null) {
                x37 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x37);
            }
            r1.s().put("close", new U9.r("close", c1967bArr31, x37, new B0()));
            X9.n nVar12 = new X9.n(r1.z().g(), "offset");
            C1967b[] c1967bArr32 = {new C1967b(nVar12.d(), null, 2, null)};
            p039ca.X x38 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x38 == null) {
                x38 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(r13), x38);
            }
            U9.r rVar9 = new U9.r("get", c1967bArr32, x38, new C0());
            rVar9.l(nVar12.d());
            rVar9.k(true);
            nVar12.b(rVar9);
            r1.r().put("offset", nVar12);
            C1967b c1967b42 = new C1967b(nVar12.d(), null, 2, null);
            C1967b c1967b43 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b43 == null) {
                c1967b43 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, E0.f40670q), null);
            }
            C1967b[] c1967bArr33 = {c1967b42, c1967b43};
            p039ca.X x39 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x39 == null) {
                x39 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x39);
            }
            U9.r rVar10 = new U9.r("set", c1967bArr33, x39, new F0());
            rVar10.l(nVar12.d());
            rVar10.k(true);
            nVar12.c(rVar10);
            X9.n nVar13 = new X9.n(r1.z().g(), "size");
            C1967b[] c1967bArr34 = {new C1967b(nVar13.d(), null, 2, null)};
            p039ca.X x40 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x40 == null) {
                x40 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(r13), x40);
            }
            U9.r rVar11 = new U9.r("get", c1967bArr34, x40, new D0());
            rVar11.l(nVar13.d());
            rVar11.k(true);
            nVar13.b(rVar11);
            r1.r().put("size", nVar13);
            dVar.x().add(cVar5.w());
            p125ib.d dVarB5 = p026bb.E.b(r12);
            c cVarZ3 = dVar.z();
            if (cVarZ3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA3 = cVarZ3.a();
            String simpleName3 = Za.a.b(dVarB5).getSimpleName();
            n.f(simpleName3, "getSimpleName(...)");
            C1967b c1967b44 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b44 == null) {
                c1967b3 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemDirectory.class), false, C2749d.f40705q), null);
            } else {
                c1967b3 = c1967b44;
            }
            P9.c cVar6 = new P9.c(cVarA3, simpleName3, dVarB5, c1967b3, dVar.p());
            a0 a0VarP22 = cVar6.p();
            C1967b c1967b45 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Uri.class), bool));
            if (c1967b45 == null) {
                c1967b45 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), false, G0.f40672q), a0VarP22);
            }
            C1967b[] c1967bArr35 = {c1967b45};
            p039ca.X x41 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x41 == null) {
                x41 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x41);
            }
            cVar6.A(new U9.r("constructor", c1967bArr35, x41, new H0()));
            a0 a0VarP23 = cVar6.p();
            C1967b c1967b46 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b46 == null) {
                c1967b46 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, S0.f40687q), a0VarP23);
            }
            C1967b[] c1967bArr36 = {c1967b46};
            p039ca.X x42 = (p039ca.X) y10.a().get(p026bb.E.b(DirectoryInfo.class));
            if (x42 == null) {
                x42 = new p039ca.X(p026bb.E.b(DirectoryInfo.class));
                y10.a().put(p026bb.E.b(DirectoryInfo.class), x42);
            }
            cVar6.s().put("info", new U9.r("info", c1967bArr36, x42, new b1()));
            a0 a0VarP24 = cVar6.p();
            C1967b c1967b47 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b47 == null) {
                c1967b47 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, c1.f40704q), a0VarP24);
            }
            C1967b[] c1967bArr37 = {c1967b47};
            p039ca.X x43 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x43 == null) {
                x43 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x43);
            }
            cVar6.s().put("delete", new U9.r("delete", c1967bArr37, x43, new d1()));
            a0 a0VarP25 = cVar6.p();
            C1967b c1967b48 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b48 == null) {
                c1967b48 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, e1.f40708q), a0VarP25);
            }
            C1967b c1967b49 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(CreateOptions.class), bool2));
            if (c1967b49 == null) {
                c1967b49 = new C1967b(new p039ca.P(p026bb.E.b(CreateOptions.class), true, f1.f40711q), a0VarP25);
            }
            C1967b[] c1967bArr38 = {c1967b48, c1967b49};
            p039ca.X x44 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x44 == null) {
                x44 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x44);
            }
            cVar6.s().put("create", new U9.r("create", c1967bArr38, x44, new g1()));
            a0 a0VarP26 = cVar6.p();
            C1967b c1967b50 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b50 == null) {
                c1967b50 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, h1.f40714q), a0VarP26);
            }
            C1967b c1967b51 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b51 == null) {
                c1967b51 = new C1967b(new p039ca.P(p026bb.E.b(cls), false, i1.f40717q), a0VarP26);
            }
            C1967b[] c1967bArr39 = {c1967b50, c1967b51};
            p039ca.X x45 = (p039ca.X) y10.a().get(p026bb.E.b(r12));
            if (x45 == null) {
                x45 = new p039ca.X(p026bb.E.b(r12));
                y10.a().put(p026bb.E.b(r12), x45);
            }
            cVar6.s().put("createDirectory", new U9.r("createDirectory", c1967bArr39, x45, new I0()));
            a0 a0VarP27 = cVar6.p();
            C1967b c1967b52 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b52 == null) {
                c1967b52 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, J0.f40675q), a0VarP27);
            }
            C1967b c1967b53 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b53 == null) {
                c1967b53 = new C1967b(new p039ca.P(p026bb.E.b(cls), false, K0.f40676q), a0VarP27);
            }
            C1967b c1967b54 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool2));
            if (c1967b54 == null) {
                c1967b54 = new C1967b(new p039ca.P(p026bb.E.b(cls), true, L0.f40678q), a0VarP27);
            }
            C1967b[] c1967bArr40 = {c1967b52, c1967b53, c1967b54};
            p039ca.X x46 = (p039ca.X) y10.a().get(p026bb.E.b(r5));
            if (x46 == null) {
                x46 = new p039ca.X(p026bb.E.b(r5));
                y10.a().put(p026bb.E.b(r5), x46);
            }
            cVar6.s().put("createFile", new U9.r("createFile", c1967bArr40, x46, new M0()));
            X9.n nVar14 = new X9.n(cVar6.z().g(), "exists");
            C1967b[] c1967bArr41 = {new C1967b(nVar14.d(), null, 2, null)};
            p039ca.X x47 = (p039ca.X) y10.a().get(p026bb.E.b(Boolean.class));
            if (x47 == null) {
                x47 = new p039ca.X(p026bb.E.b(Boolean.class));
                y10.a().put(p026bb.E.b(Boolean.class), x47);
            }
            U9.r rVar12 = new U9.r("get", c1967bArr41, x47, new j1());
            rVar12.l(nVar14.d());
            rVar12.k(true);
            nVar14.b(rVar12);
            cVar6.r().put("exists", nVar14);
            a0 a0VarP28 = cVar6.p();
            C1967b c1967b55 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b55 == null) {
                c1967b55 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, N0.f40680q), a0VarP28);
            }
            C1967b[] c1967bArr42 = {c1967b55};
            p039ca.X x48 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x48 == null) {
                x48 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x48);
            }
            cVar6.s().put("validatePath", new U9.r("validatePath", c1967bArr42, x48, new O0()));
            a0 a0VarP29 = cVar6.p();
            C1967b c1967b56 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b56 == null) {
                c1967b56 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, P0.f40683q), a0VarP29);
            }
            C1967b c1967b57 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemPath.class), bool));
            if (c1967b57 == null) {
                c1967b57 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemPath.class), false, Q0.f40684q), a0VarP29);
            }
            C1967b[] c1967bArr43 = {c1967b56, c1967b57};
            p039ca.X x49 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x49 == null) {
                x49 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x49);
            }
            cVar6.s().put("copy", new U9.r("copy", c1967bArr43, x49, new R0()));
            a0 a0VarP30 = cVar6.p();
            C1967b c1967b58 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b58 == null) {
                c1967b58 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, T0.f40688q), a0VarP30);
            }
            C1967b c1967b59 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(FileSystemPath.class), bool));
            if (c1967b59 == null) {
                c1967b59 = new C1967b(new p039ca.P(p026bb.E.b(FileSystemPath.class), false, U0.f40690q), a0VarP30);
            }
            C1967b[] c1967bArr44 = {c1967b58, c1967b59};
            p039ca.X x50 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x50 == null) {
                x50 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x50);
            }
            cVar6.s().put("move", new U9.r("move", c1967bArr44, x50, new V0()));
            a0 a0VarP31 = cVar6.p();
            C1967b c1967b60 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b60 == null) {
                c1967b60 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, W0.f40692q), a0VarP31);
            }
            C1967b c1967b61 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool));
            if (c1967b61 == null) {
                c1967b61 = new C1967b(new p039ca.P(p026bb.E.b(cls), false, X0.f40694q), a0VarP31);
            }
            C1967b[] c1967bArr45 = {c1967b60, c1967b61};
            p039ca.X x51 = (p039ca.X) y10.a().get(p026bb.E.b(Ma.D.class));
            if (x51 == null) {
                x51 = new p039ca.X(p026bb.E.b(Ma.D.class));
                y10.a().put(p026bb.E.b(Ma.D.class), x51);
            }
            cVar6.s().put("rename", new U9.r("rename", c1967bArr45, x51, new Y0()));
            X9.n nVar15 = new X9.n(cVar6.z().g(), "uri");
            C1967b[] c1967bArr46 = {new C1967b(nVar15.d(), null, 2, null)};
            p039ca.X x52 = (p039ca.X) y10.a().get(p026bb.E.b(cls));
            if (x52 == null) {
                x52 = new p039ca.X(p026bb.E.b(cls));
                y10.a().put(p026bb.E.b(cls), x52);
            }
            U9.r rVar13 = new U9.r("get", c1967bArr46, x52, new k1());
            rVar13.l(nVar15.d());
            rVar13.k(true);
            nVar15.b(rVar13);
            cVar6.r().put("uri", nVar15);
            X9.n nVar16 = new X9.n(cVar6.z().g(), "size");
            C1967b[] c1967bArr47 = {new C1967b(nVar16.d(), null, 2, null)};
            p039ca.X x53 = (p039ca.X) y10.a().get(p026bb.E.b(r13));
            if (x53 == null) {
                x53 = new p039ca.X(p026bb.E.b(r13));
                y10.a().put(p026bb.E.b(r13), x53);
            }
            U9.r rVar14 = new U9.r("get", c1967bArr47, x53, new l1());
            rVar14.l(nVar16.d());
            rVar14.k(true);
            nVar16.b(rVar14);
            cVar6.r().put("size", nVar16);
            a0 a0VarP32 = cVar6.p();
            C1967b c1967b62 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool));
            if (c1967b62 == null) {
                c1967b62 = new C1967b(new p039ca.P(p026bb.E.b(r12), false, Z0.f40696q), a0VarP32);
            }
            C1967b[] c1967bArr48 = {c1967b62};
            p039ca.X x54 = (p039ca.X) y10.a().get(p026bb.E.b(List.class));
            if (x54 == null) {
                x54 = new p039ca.X(p026bb.E.b(List.class));
                y10.a().put(p026bb.E.b(List.class), x54);
            }
            cVar6.s().put("listAsRecords", new U9.r("listAsRecords", c1967bArr48, x54, new a1()));
            dVar.x().add(cVar6.w());
            W9.e eVarW = dVar.w();
            p018b3.a.f();
            return eVarW;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }
}
