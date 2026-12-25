package expo.modules.crypto;

import Ma.D;
import Na.AbstractC1193n;
import android.util.Base64;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.crypto.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;
import p308vc.AbstractC3083a;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lexpo/modules/crypto/a;", "LW9/c;", "<init>", "()V", "", "randomByteCount", "", "w", "(I)Ljava/lang/String;", "Lexpo/modules/crypto/DigestAlgorithm;", "algorithm", "data", "Lexpo/modules/crypto/DigestOptions;", "options", "u", "(Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;", "Lba/j;", "output", "LMa/D;", "t", "(Lexpo/modules/crypto/DigestAlgorithm;Lba/j;Lba/j;)V", "typedArray", "x", "(Lba/j;)V", "LW9/e;", "d", "()LW9/e;", "Ljava/security/SecureRandom;", "Lkotlin/Lazy;", "y", "()Ljava/security/SecureRandom;", "secureRandom", "expo-crypto_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Lazy secureRandom = Ma.j.b(new p012ab.a() { // from class: i9.a
        @Override // p012ab.a
        public final Object invoke() {
            return expo.modules.crypto.a.z();
        }
    });

    /* JADX INFO: renamed from: expo.modules.crypto.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0459a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34912a;

        static {
            int[] iArr = new int[DigestOptions.Encoding.values().length];
            try {
                iArr[DigestOptions.Encoding.BASE64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigestOptions.Encoding.HEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34912a = iArr;
        }
    }

    public static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f34913q = new b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(DigestAlgorithm.class);
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f34914q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f34915q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(DigestOptions.class);
        }
    }

    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DigestOptions digestOptions = (DigestOptions) objArr[2];
            DigestAlgorithm digestAlgorithm = (DigestAlgorithm) obj;
            return a.this.u(digestAlgorithm, (String) obj2, digestOptions);
        }
    }

    public static final class f implements Function2 {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            a.this.w(((Integer) sVar).intValue());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f34918q = new g();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(Integer.TYPE);
        }
    }

    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return a.this.w(((Number) objArr[0]).intValue());
        }
    }

    public static final class i implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final i f34920q = new i();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(p025ba.j.class);
        }
    }

    public static final class j implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f34921q = new j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(p025ba.j.class);
        }
    }

    public static final class k implements Function1 {
        public k() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws NoSuchAlgorithmException {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            p025ba.j jVar = (p025ba.j) objArr[2];
            a aVar = a.this;
            aVar.t((DigestAlgorithm) obj, (p025ba.j) obj2, jVar);
            return D.f10906a;
        }
    }

    public static final class l implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f34923q = new l();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(DigestAlgorithm.class);
        }
    }

    public static final class m implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final m f34924q = new m();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class n implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final n f34925q = new n();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(DigestOptions.class);
        }
    }

    public static final class o implements Function1 {
        public o() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DigestOptions digestOptions = (DigestOptions) objArr[2];
            DigestAlgorithm digestAlgorithm = (DigestAlgorithm) obj;
            return a.this.u(digestAlgorithm, (String) obj2, digestOptions);
        }
    }

    public static final class p implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final p f34927q = new p();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(Integer.TYPE);
        }
    }

    public static final class q implements Function1 {
        public q() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            return a.this.w(((Number) objArr[0]).intValue());
        }
    }

    public static final class r implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final r f34929q = new r();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(p025ba.j.class);
        }
    }

    public static final class s implements Function1 {
        public s() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            a.this.x((p025ba.j) objArr[0]);
            return D.f10906a;
        }
    }

    public static final class t implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t f34931q = new t();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(DigestAlgorithm.class);
        }
    }

    public static final class u implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return UUID.randomUUID().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(DigestAlgorithm algorithm, p025ba.j output, p025ba.j data) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.getValue());
        messageDigest.update(data.toDirectBuffer());
        byte[] bArrDigest = messageDigest.digest();
        p026bb.n.f(bArrDigest, "digest(...)");
        output.write(bArrDigest, output.b(), output.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String u(DigestAlgorithm algorithm, String data, DigestOptions options) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.getValue());
        byte[] bytes = data.getBytes(C3086d.f44783b);
        p026bb.n.f(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        p026bb.n.f(bArrDigest, "digest(...)");
        int i10 = C0459a.f34912a[options.getEncoding().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return AbstractC1193n.l0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: i9.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return a.v(((Byte) obj).byteValue());
                    }
                }, 30, null);
            }
            throw new Ma.n();
        }
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        p026bb.n.d(strEncodeToString);
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(byte b10) {
        String string = Integer.toString((b10 & 255) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, AbstractC3083a.a(16));
        p026bb.n.f(string, "toString(...)");
        String strSubstring = string.substring(1);
        p026bb.n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String w(int randomByteCount) {
        byte[] bArr = new byte[randomByteCount];
        y().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        p026bb.n.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(p025ba.j typedArray) {
        byte[] bArr = new byte[typedArray.n()];
        y().nextBytes(bArr);
        typedArray.write(bArr, typedArray.b(), typedArray.n());
    }

    private final SecureRandom y() {
        return (SecureRandom) this.secureRandom.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecureRandom z() {
        return new SecureRandom();
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a nVar2;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoCrypto");
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(DigestAlgorithm.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(DigestAlgorithm.class), false, l.f34923q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), false, m.f34924q), a0VarP);
            }
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(E.b(r2), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(E.b(DigestOptions.class), false, n.f34925q), a0VarP);
            }
            C1967b[] c1967bArr = {c1967b, c1967b2, c1967b3};
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(String.class));
            if (x10 == null) {
                x10 = new X(E.b(String.class));
                y10.a().put(E.b(String.class), x10);
            }
            dVar.s().put("digestString", new U9.r("digestString", c1967bArr, x10, new o()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(E.b(r6), bool));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new P(E.b(DigestAlgorithm.class), false, b.f34913q), a0VarP2);
            }
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new P(E.b(String.class), false, c.f34914q), a0VarP2);
            }
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(E.b(r2), bool));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new P(E.b(r2), false, d.f34915q), a0VarP2);
            }
            C1967b[] c1967bArr2 = {c1967b4, c1967b5, c1967b6};
            e eVar = new e();
            Class cls = Integer.TYPE;
            boolean zC = p026bb.n.c(String.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                nVar = new U9.l("digestStringAsync", c1967bArr2, eVar);
            } else if (p026bb.n.c(String.class, cls4)) {
                nVar = new U9.h("digestStringAsync", c1967bArr2, eVar);
            } else if (p026bb.n.c(String.class, cls3)) {
                nVar = new U9.i("digestStringAsync", c1967bArr2, eVar);
            } else if (p026bb.n.c(String.class, cls2)) {
                nVar = new U9.j("digestStringAsync", c1967bArr2, eVar);
            } else {
                nVar = p026bb.n.c(String.class, String.class) ? new U9.n("digestStringAsync", c1967bArr2, eVar) : new U9.s("digestStringAsync", c1967bArr2, eVar);
            }
            dVar.n().put("digestStringAsync", nVar);
            a0 a0VarP3 = dVar.p();
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(E.b(Integer.class), bool));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new P(E.b(Integer.class), false, p.f34927q), a0VarP3);
            }
            C1967b[] c1967bArr3 = {c1967b7};
            X x11 = (X) y10.a().get(E.b(String.class));
            if (x11 == null) {
                x11 = new X(E.b(String.class));
                y10.a().put(E.b(String.class), x11);
            }
            dVar.s().put("getRandomBase64String", new U9.r("getRandomBase64String", c1967bArr3, x11, new q()));
            if (p026bb.n.c(Integer.class, L9.s.class)) {
                fVar = new U9.f("getRandomBase64StringAsync", new C1967b[0], new f());
            } else {
                a0 a0VarP4 = dVar.p();
                C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(E.b(Integer.class), bool));
                if (c1967b8 == null) {
                    c1967b8 = new C1967b(new P(E.b(Integer.class), false, g.f34918q), a0VarP4);
                }
                C1967b[] c1967bArr4 = {c1967b8};
                h hVar = new h();
                if (p026bb.n.c(String.class, cls)) {
                    nVar2 = new U9.l("getRandomBase64StringAsync", c1967bArr4, hVar);
                } else if (p026bb.n.c(String.class, cls4)) {
                    nVar2 = new U9.h("getRandomBase64StringAsync", c1967bArr4, hVar);
                } else if (p026bb.n.c(String.class, cls3)) {
                    nVar2 = new U9.i("getRandomBase64StringAsync", c1967bArr4, hVar);
                } else if (p026bb.n.c(String.class, cls2)) {
                    nVar2 = new U9.j("getRandomBase64StringAsync", c1967bArr4, hVar);
                } else {
                    nVar2 = p026bb.n.c(String.class, String.class) ? new U9.n("getRandomBase64StringAsync", c1967bArr4, hVar) : new U9.s("getRandomBase64StringAsync", c1967bArr4, hVar);
                }
                fVar = nVar2;
            }
            dVar.n().put("getRandomBase64StringAsync", fVar);
            a0 a0VarP5 = dVar.p();
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(E.b(r5), bool));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new P(E.b(p025ba.j.class), false, r.f34929q), a0VarP5);
            }
            C1967b[] c1967bArr5 = {c1967b9};
            X x12 = (X) y10.a().get(E.b(r4));
            if (x12 == null) {
                x12 = new X(E.b(r4));
                y10.a().put(E.b(D.class), x12);
            }
            dVar.s().put("getRandomValues", new U9.r("getRandomValues", c1967bArr5, x12, new s()));
            a0 a0VarP6 = dVar.p();
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(E.b(r6), bool));
            if (c1967b10 == null) {
                c1967b10 = new C1967b(new P(E.b(r6), false, t.f34931q), a0VarP6);
            }
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(E.b(r5), bool));
            if (c1967b11 == null) {
                c1967b11 = new C1967b(new P(E.b(r5), false, i.f34920q), a0VarP6);
            }
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(E.b(r5), bool));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new P(E.b(r5), false, j.f34921q), a0VarP6);
            }
            C1967b[] c1967bArr6 = {c1967b10, c1967b11, c1967b12};
            X x13 = (X) y10.a().get(E.b(r4));
            if (x13 == null) {
                x13 = new X(E.b(r4));
                y10.a().put(E.b(r4), x13);
            }
            dVar.s().put("digest", new U9.r("digest", c1967bArr6, x13, new k()));
            C1967b[] c1967bArr7 = new C1967b[0];
            X x14 = (X) y10.a().get(E.b(r0));
            if (x14 == null) {
                x14 = new X(E.b(r0));
                y10.a().put(E.b(Object.class), x14);
            }
            dVar.s().put("randomUUID", new U9.r("randomUUID", c1967bArr7, x14, new u()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
