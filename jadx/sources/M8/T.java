package M8;

import Na.AbstractC1199u;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class T extends Exception {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C1047c f9919t = new C1047c(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f9920u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Lazy f9921v = Ma.j.b(new p012ab.a() { // from class: M8.S
        @Override // p012ab.a
        public final Object invoke() {
            return T.c();
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private G1 f9922q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f9923r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f9924s;

    public static final class A extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f9925A = new a(null);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final int f9926B = 8;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f9927C = EnumC1143x.SkuNotFound.f();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9928w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9929x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9930y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final String f9931z;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return A.f9927C;
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(String str) {
            super(null);
            p026bb.n.g(str, "sku");
            this.f9928w = str;
            String strF = EnumC1143x.SkuNotFound.f();
            this.f9929x = strF;
            this.f9930y = strF;
            this.f9931z = "SKU not found";
        }

        @Override // M8.T
        public String d() {
            return this.f9930y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9931z;
        }

        public final String l() {
            return this.f9928w;
        }
    }

    public static final class B extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9932w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9933x;

        public B() {
            super(null);
            this.f9932w = "sku-offer-mismatch";
            this.f9933x = "SKU and offer token count mismatch";
        }

        @Override // M8.T
        public String d() {
            return this.f9932w;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9933x;
        }
    }

    public static final class C extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9937w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9938x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9939y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9936z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9934A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9935B = EnumC1143x.Unknown.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return C.f9935B;
            }

            private a() {
            }
        }

        public C(String str) {
            super(null);
            this.f9937w = str;
            this.f9938x = f9935B;
            this.f9939y = "Unknown error";
        }

        @Override // M8.T
        public String d() {
            return this.f9938x;
        }

        @Override // M8.T
        public String e() {
            return this.f9937w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C) && p026bb.n.c(this.f9937w, ((C) obj).f9937w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9939y;
        }

        public int hashCode() {
            String str = this.f9937w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "UnknownError(debugMessage=" + this.f9937w + ")";
        }
    }

    public static final class D extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9943w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9944x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9945y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9942z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9940A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9941B = EnumC1143x.UserCancelled.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return D.f9941B;
            }

            private a() {
            }
        }

        public D(String str) {
            super(null);
            this.f9943w = str;
            this.f9944x = f9941B;
            this.f9945y = "User cancelled the operation";
        }

        @Override // M8.T
        public String d() {
            return this.f9944x;
        }

        @Override // M8.T
        public String e() {
            return this.f9943w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof D) && p026bb.n.c(this.f9943w, ((D) obj).f9943w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9945y;
        }

        public int hashCode() {
            String str = this.f9943w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "UserCancelled(debugMessage=" + this.f9943w + ")";
        }
    }

    public static final class E extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9946A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final E f9947w = new E();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f9948x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f9949y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f9950z;

        static {
            String strF = EnumC1143x.TransactionValidationFailed.f();
            f9948x = strF;
            f9949y = strF;
            f9950z = "Verification failed";
            f9946A = 8;
        }

        private E() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f9949y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f9950z;
        }

        public final String k() {
            return f9948x;
        }
    }

    /* JADX INFO: renamed from: M8.T$a, reason: case insensitive filesystem */
    public static final class C1045a extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9954w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9955x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9956y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final C0151a f9953z = new C0151a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9951A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9952B = EnumC1143x.ServiceError.f();

        /* JADX INFO: renamed from: M8.T$a$a, reason: collision with other inner class name */
        public static final class C0151a {
            public /* synthetic */ C0151a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return C1045a.f9952B;
            }

            private C0151a() {
            }
        }

        public C1045a(String str) {
            super(null);
            this.f9954w = str;
            this.f9955x = f9952B;
            this.f9956y = "Billing error";
        }

        @Override // M8.T
        public String d() {
            return this.f9955x;
        }

        @Override // M8.T
        public String e() {
            return this.f9954w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1045a) && p026bb.n.c(this.f9954w, ((C1045a) obj).f9954w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9956y;
        }

        public int hashCode() {
            String str = this.f9954w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "BillingError(debugMessage=" + this.f9954w + ")";
        }
    }

    /* JADX INFO: renamed from: M8.T$b, reason: case insensitive filesystem */
    public static final class C1046b extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9960w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9961x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9962y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9959z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9957A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9958B = EnumC1143x.BillingUnavailable.f();

        /* JADX INFO: renamed from: M8.T$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return C1046b.f9958B;
            }

            private a() {
            }
        }

        public C1046b(String str) {
            super(null);
            this.f9960w = str;
            this.f9961x = f9958B;
            this.f9962y = "Billing API version is not supported";
        }

        @Override // M8.T
        public String d() {
            return this.f9961x;
        }

        @Override // M8.T
        public String e() {
            return this.f9960w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1046b) && p026bb.n.c(this.f9960w, ((C1046b) obj).f9960w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9962y;
        }

        public int hashCode() {
            String str = this.f9960w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "BillingUnavailable(debugMessage=" + this.f9960w + ")";
        }
    }

    /* JADX INFO: renamed from: M8.T$c, reason: case insensitive filesystem */
    public static final class C1047c {
        public /* synthetic */ C1047c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map c() {
            return (Map) T.f9921v.getValue();
        }

        public final String a(String str) {
            p026bb.n.g(str, "code");
            String str2 = (String) c().get(str);
            return str2 == null ? "Unknown error occurred" : str2;
        }

        public final Map b() {
            return c();
        }

        public final String d(T t10) {
            p026bb.n.g(t10, "error");
            return t10.d();
        }

        private C1047c() {
        }
    }

    /* JADX INFO: renamed from: M8.T$d, reason: case insensitive filesystem */
    public static final class C1048d extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9966w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9967x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9968y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9965z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9963A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9964B = EnumC1143x.DeveloperError.f();

        /* JADX INFO: renamed from: M8.T$d$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return C1048d.f9964B;
            }

            private a() {
            }
        }

        public C1048d(String str) {
            super(null);
            this.f9966w = str;
            this.f9967x = f9964B;
            this.f9968y = "Invalid arguments provided to the API";
        }

        @Override // M8.T
        public String d() {
            return this.f9967x;
        }

        @Override // M8.T
        public String e() {
            return this.f9966w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1048d) && p026bb.n.c(this.f9966w, ((C1048d) obj).f9966w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9968y;
        }

        public int hashCode() {
            String str = this.f9966w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "DeveloperError(debugMessage=" + this.f9966w + ")";
        }
    }

    /* JADX INFO: renamed from: M8.T$e, reason: case insensitive filesystem */
    public static final class C1049e extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final C1049e f9969w = new C1049e();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f9970x = "empty-sku-list";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f9971y = "SKU list cannot be empty";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f9972z = 8;

        private C1049e() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f9970x;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f9971y;
        }
    }

    public static final class g extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9979A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final g f9980w = new g();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f9981x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f9982y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f9983z;

        static {
            String strF = EnumC1143x.InitConnection.f();
            f9981x = strF;
            f9982y = strF;
            f9983z = "Failed to initialize billing connection";
            f9979A = 8;
        }

        private g() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f9982y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f9983z;
        }

        public final String k() {
            return f9981x;
        }
    }

    public static final class h extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9984A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final h f9985w = new h();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f9986x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f9987y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f9988z;

        static {
            String strF = EnumC1143x.PurchaseVerificationFailed.f();
            f9986x = strF;
            f9987y = strF;
            f9988z = "Purchase verification failed";
            f9984A = 8;
        }

        private h() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f9987y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f9988z;
        }

        public final String k() {
            return f9986x;
        }
    }

    public static final class i extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9992w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9993x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9994y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9991z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9989A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9990B = EnumC1143x.AlreadyOwned.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return i.f9990B;
            }

            private a() {
            }
        }

        public i(String str) {
            super(null);
            this.f9992w = str;
            this.f9993x = f9990B;
            this.f9994y = "Item is already owned";
        }

        @Override // M8.T
        public String d() {
            return this.f9993x;
        }

        @Override // M8.T
        public String e() {
            return this.f9992w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && p026bb.n.c(this.f9992w, ((i) obj).f9992w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9994y;
        }

        public int hashCode() {
            String str = this.f9992w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemAlreadyOwned(debugMessage=" + this.f9992w + ")";
        }
    }

    public static final class j extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9998w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9999x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10000y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9997z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9995A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9996B = EnumC1143x.ItemNotOwned.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return j.f9996B;
            }

            private a() {
            }
        }

        public j(String str) {
            super(null);
            this.f9998w = str;
            this.f9999x = f9996B;
            this.f10000y = "Item is not owned";
        }

        @Override // M8.T
        public String d() {
            return this.f9999x;
        }

        @Override // M8.T
        public String e() {
            return this.f9998w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && p026bb.n.c(this.f9998w, ((j) obj).f9998w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10000y;
        }

        public int hashCode() {
            String str = this.f9998w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemNotOwned(debugMessage=" + this.f9998w + ")";
        }
    }

    public static final class k extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10004w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10005x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10006y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10003z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10001A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10002B = EnumC1143x.ItemUnavailable.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return k.f10002B;
            }

            private a() {
            }
        }

        public k(String str) {
            super(null);
            this.f10004w = str;
            this.f10005x = f10002B;
            this.f10006y = "Requested product is not available for purchase";
        }

        @Override // M8.T
        public String d() {
            return this.f10005x;
        }

        @Override // M8.T
        public String e() {
            return this.f10004w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && p026bb.n.c(this.f10004w, ((k) obj).f10004w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10006y;
        }

        public int hashCode() {
            String str = this.f10004w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ItemUnavailable(debugMessage=" + this.f10004w + ")";
        }
    }

    public static final class l extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10007A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final l f10008w = new l();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10009x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10010y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10011z;

        static {
            String strF = EnumC1143x.ActivityUnavailable.f();
            f10009x = strF;
            f10010y = strF;
            f10011z = "Current activity is not available";
            f10007A = 8;
        }

        private l() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10010y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10011z;
        }

        public final String k() {
            return f10009x;
        }
    }

    public static final class m extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10012A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final m f10013w = new m();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10014x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10015y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10016z;

        static {
            String strF = EnumC1143x.NetworkError.f();
            f10014x = strF;
            f10015y = strF;
            f10016z = "Network connection error";
            f10012A = 8;
        }

        private m() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10015y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10016z;
        }

        public final String k() {
            return f10014x;
        }
    }

    public static final class n extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10017w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10018x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10019y;

        public n(String str) {
            super(null);
            this.f10017w = str;
            this.f10018x = m.f10013w.k();
            this.f10019y = "Network connection error";
        }

        @Override // M8.T
        public String d() {
            return this.f10018x;
        }

        @Override // M8.T
        public String e() {
            return this.f10017w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && p026bb.n.c(this.f10017w, ((n) obj).f10017w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10019y;
        }

        public int hashCode() {
            String str = this.f10017w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "NetworkFailure(debugMessage=" + this.f10017w + ")";
        }
    }

    public static final class o extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final o f10020w = new o();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10021x = "not-prepared";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10022y = "Billing client not ready";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f10023z = 8;

        private o() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10021x;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10022y;
        }
    }

    public static final class p extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10024A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final p f10025w = new p();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10026x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10027y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10028z;

        static {
            String strF = EnumC1143x.UserError.f();
            f10026x = strF;
            f10027y = strF;
            f10028z = "Payment not allowed";
            f10024A = 8;
        }

        private p() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10027y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10028z;
        }

        public final String k() {
            return f10026x;
        }
    }

    public static final class q extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f10029w = new a(null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f10030x = 8;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10031y = EnumC1143x.SkuNotFound.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return q.f10031y;
            }

            private a() {
            }
        }
    }

    public static final class r extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10032A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final r f10033w = new r();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10034x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10035y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10036z;

        static {
            String strF = EnumC1143x.UserCancelled.f();
            f10034x = strF;
            f10035y = strF;
            f10036z = "Purchase was cancelled by the user";
            f10032A = 8;
        }

        private r() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10035y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10036z;
        }

        public final String k() {
            return f10034x;
        }
    }

    public static final class s extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10037A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final s f10038w = new s();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10039x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10040y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10041z;

        static {
            String strF = EnumC1143x.DeferredPayment.f();
            f10039x = strF;
            f10040y = strF;
            f10041z = "Purchase was deferred";
            f10037A = 8;
        }

        private s() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10040y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10041z;
        }

        public final String k() {
            return f10039x;
        }
    }

    public static final class t extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10045w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10046x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10047y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10044z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10042A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10043B = EnumC1143x.PurchaseError.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return t.f10043B;
            }

            private a() {
            }
        }

        public t(String str) {
            super(null);
            this.f10045w = str;
            this.f10046x = f10043B;
            this.f10047y = "Purchase failed";
        }

        @Override // M8.T
        public String d() {
            return this.f10046x;
        }

        @Override // M8.T
        public String e() {
            return this.f10045w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof t) && p026bb.n.c(this.f10045w, ((t) obj).f10045w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10047y;
        }

        public int hashCode() {
            String str = this.f10045w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "PurchaseFailed(debugMessage=" + this.f10045w + ")";
        }
    }

    public static final class u extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10051w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10052x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10053y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10050z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10048A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10049B = EnumC1143x.PurchaseVerificationFailed.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str) {
            super(null);
            p026bb.n.g(str, "providerError");
            this.f10051w = str;
            this.f10052x = EnumC1143x.PurchaseVerificationFailed.f();
            this.f10053y = "Purchase verification failed: " + str;
        }

        @Override // M8.T
        public String d() {
            return this.f10052x;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10053y;
        }
    }

    public static final class w extends T {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10064A;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final w f10065w = new w();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f10066x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f10067y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f10068z;

        static {
            String strF = EnumC1143x.SyncError.f();
            f10066x = strF;
            f10067y = strF;
            f10068z = "Restore failed";
            f10064A = 8;
        }

        private w() {
            super(null);
        }

        @Override // M8.T
        public String d() {
            return f10067y;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return f10068z;
        }

        public final String k() {
            return f10066x;
        }
    }

    public static final class x extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10072w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10073x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10074y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10071z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10069A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10070B = EnumC1143x.ServiceDisconnected.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return x.f10070B;
            }

            private a() {
            }
        }

        public x(String str) {
            super(null);
            this.f10072w = str;
            this.f10073x = f10070B;
            this.f10074y = "Play Store service is not connected";
        }

        @Override // M8.T
        public String d() {
            return this.f10073x;
        }

        @Override // M8.T
        public String e() {
            return this.f10072w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && p026bb.n.c(this.f10072w, ((x) obj).f10072w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10074y;
        }

        public int hashCode() {
            String str = this.f10072w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceDisconnected(debugMessage=" + this.f10072w + ")";
        }
    }

    public static final class y extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10078w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10079x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10080y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10077z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10075A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10076B = EnumC1143x.ServiceTimeout.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return y.f10076B;
            }

            private a() {
            }
        }

        public y(String str) {
            super(null);
            this.f10078w = str;
            this.f10079x = f10076B;
            this.f10080y = "The request has reached the maximum timeout before billing service responds";
        }

        @Override // M8.T
        public String d() {
            return this.f10079x;
        }

        @Override // M8.T
        public String e() {
            return this.f10078w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof y) && p026bb.n.c(this.f10078w, ((y) obj).f10078w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10080y;
        }

        public int hashCode() {
            String str = this.f10078w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceTimeout(debugMessage=" + this.f10078w + ")";
        }
    }

    public static final class z extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f10084w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10085x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f10086y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f10083z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f10081A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f10082B = EnumC1143x.ServiceError.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return z.f10082B;
            }

            private a() {
            }
        }

        public z(String str) {
            super(null);
            this.f10084w = str;
            this.f10085x = f10082B;
            this.f10086y = "Billing service is unavailable";
        }

        @Override // M8.T
        public String d() {
            return this.f10085x;
        }

        @Override // M8.T
        public String e() {
            return this.f10084w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof z) && p026bb.n.c(this.f10084w, ((z) obj).f10084w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10086y;
        }

        public int hashCode() {
            String str = this.f10084w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "ServiceUnavailable(debugMessage=" + this.f10084w + ")";
        }
    }

    public /* synthetic */ T(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map c() {
        return Na.O.l(Ma.v.a(q.f10029w.a(), "Product not found"), Ma.v.a(t.f10044z.a(), "Purchase failed"), Ma.v.a(r.f10033w.k(), "Purchase was cancelled by the user"), Ma.v.a(s.f10038w.k(), "Purchase was deferred"), Ma.v.a(m.f10013w.k(), "Network connection error"), Ma.v.a(C.f9936z.a(), "Unknown error"), Ma.v.a("not-prepared", "Billing client not ready"), Ma.v.a(g.f9980w.k(), "Failed to initialize billing connection"), Ma.v.a(v.f10054D.p(), "Failed to query product"), Ma.v.a("empty-sku-list", "SKU list cannot be empty"), Ma.v.a(A.f9925A.a(), "SKU not found"), Ma.v.a("sku-offer-mismatch", "SKU and offer token count mismatch"), Ma.v.a(D.f9942z.a(), "User cancelled the operation"), Ma.v.a(i.f9991z.a(), "Item is already owned"), Ma.v.a(j.f9997z.a(), "Item is not owned"), Ma.v.a(z.f10083z.a(), "Billing service is unavailable"), Ma.v.a(C1046b.f9959z.a(), "Billing API version is not supported"), Ma.v.a(k.f10003z.a(), "Requested product is not available for purchase"), Ma.v.a(C1048d.f9965z.a(), "Invalid arguments provided to the API"), Ma.v.a(f.f9975z.a(), "Requested feature is not supported by Play Store"), Ma.v.a(x.f10071z.a(), "Play Store service is not connected"), Ma.v.a(y.f10077z.a(), "The request has reached the maximum timeout before billing service responds"), Ma.v.a(p.f10025w.k(), "Payment not allowed"), Ma.v.a(C1045a.f9953z.a(), "Billing error"), Ma.v.a(h.f9985w.k(), "Purchase verification failed"), Ma.v.a(E.f9947w.k(), "Verification failed"), Ma.v.a(w.f10065w.k(), "Restore failed"), Ma.v.a(l.f10008w.k(), "Current activity is not available"));
    }

    public abstract String d();

    public String e() {
        return this.f9924s;
    }

    public final String f() {
        return this.f9923r;
    }

    public final G1 g() {
        return this.f9922q;
    }

    @Override // java.lang.Throwable
    public abstract String getMessage();

    public Map h() {
        Map mapC = Na.O.c();
        mapC.put("code", f9919t.d(this));
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        mapC.put("message", message);
        mapC.put("platform", "android");
        mapC.put("debugMessage", e());
        G1 g10 = this.f9922q;
        mapC.put("subResponseCodeAndroid", g10 != null ? g10.f() : null);
        String strL = this instanceof A ? ((A) this).l() : this.f9923r;
        if (strL != null) {
            mapC.put("productId", strL);
        }
        return Na.O.b(mapC);
    }

    public final T i(String str) {
        this.f9923r = str;
        return this;
    }

    public final T j(G1 g10) {
        this.f9922q = g10;
        return this;
    }

    public static class v extends T {

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f10054D = new a(null);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final int f10055E = 8;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f10056F = EnumC1143x.QueryProduct.f();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final Boolean f10057A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final String f10058B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final String f10059C;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Integer f10060w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f10061x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final List f10062y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final String f10063z;

        public static final class a extends v {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String p() {
                return v.f10056F;
            }

            public final v q(Integer num, String str, List list, String str2, Boolean bool) {
                p026bb.n.g(list, "productIds");
                return new v(num, str, list, str2, bool);
            }

            private a() {
                super(null, null, null, null, null, 31, null);
            }
        }

        public /* synthetic */ v(Integer num, String str, List list, String str2, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? AbstractC1199u.l() : list, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : bool);
        }

        @Override // M8.T
        public String d() {
            return this.f10058B;
        }

        @Override // M8.T
        public String e() {
            return this.f10061x;
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f10059C;
        }

        @Override // M8.T
        public Map h() {
            return (this.f10060w == null && this.f10062y.isEmpty() && this.f10063z == null && this.f10057A == null) ? super.h() : Na.O.o(super.h(), Na.O.l(Ma.v.a("responseCode", this.f10060w), Ma.v.a("productIds", this.f10062y), Ma.v.a("productType", this.f10063z), Ma.v.a("isEmptyProductList", this.f10057A)));
        }

        public final List l() {
            return this.f10062y;
        }

        public final String m() {
            return this.f10063z;
        }

        public final Integer n() {
            return this.f10060w;
        }

        public final Boolean o() {
            return this.f10057A;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Integer num, String str, List list, String str2, Boolean bool) {
            super(null);
            p026bb.n.g(list, "productIds");
            this.f10060w = num;
            this.f10061x = str;
            this.f10062y = list;
            this.f10063z = str2;
            this.f10057A = bool;
            this.f10058B = EnumC1143x.QueryProduct.f();
            this.f10059C = "Failed to query product";
        }
    }

    private T() {
    }

    public static final class f extends T {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final String f9976w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final String f9977x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final String f9978y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9975z = new a(null);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final int f9973A = 8;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f9974B = EnumC1143x.FeatureNotSupported.f();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a() {
                return f.f9974B;
            }

            private a() {
            }
        }

        public f(String str) {
            super(null);
            this.f9976w = str;
            this.f9977x = f9974B;
            this.f9978y = "Requested feature is not supported by Play Store";
        }

        @Override // M8.T
        public String d() {
            return this.f9977x;
        }

        @Override // M8.T
        public String e() {
            return this.f9976w;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && p026bb.n.c(this.f9976w, ((f) obj).f9976w);
        }

        @Override // M8.T, java.lang.Throwable
        public String getMessage() {
            return this.f9978y;
        }

        public int hashCode() {
            String str = this.f9976w;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "FeatureNotSupported(debugMessage=" + this.f9976w + ")";
        }

        public /* synthetic */ f(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }
    }
}
