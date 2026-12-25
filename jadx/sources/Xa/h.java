package Xa;

import Na.AbstractC1182c;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements p294uc.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f18680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f18681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f18682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f18683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function2 f18684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f18685f;

    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            p026bb.n.g(file, "rootDir");
        }
    }

    private final class b extends AbstractC1182c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final ArrayDeque f18686s;

        private final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f18688b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f18689c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f18690d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f18691e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f18692f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                p026bb.n.g(file, "rootDir");
                this.f18692f = bVar;
            }

            @Override // Xa.h.c
            public File b() {
                if (!this.f18691e && this.f18689c == null) {
                    Function1 function1 = h.this.f18682c;
                    if (function1 != null && !((Boolean) function1.c(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.f18689c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = h.this.f18684e;
                        if (function2 != null) {
                            function2.w(a(), new Xa.a(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f18691e = true;
                    }
                }
                File[] fileArr = this.f18689c;
                if (fileArr != null) {
                    int i10 = this.f18690d;
                    p026bb.n.d(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f18689c;
                        p026bb.n.d(fileArr2);
                        int i11 = this.f18690d;
                        this.f18690d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f18688b) {
                    this.f18688b = true;
                    return a();
                }
                Function1 function3 = h.this.f18683d;
                if (function3 != null) {
                    function3.c(a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: Xa.h$b$b, reason: collision with other inner class name */
        private final class C0272b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f18693b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f18694c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0272b(b bVar, File file) {
                super(file);
                p026bb.n.g(file, "rootFile");
                this.f18694c = bVar;
            }

            @Override // Xa.h.c
            public File b() {
                if (this.f18693b) {
                    return null;
                }
                this.f18693b = true;
                return a();
            }
        }

        private final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f18695b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f18696c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f18697d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f18698e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                p026bb.n.g(file, "rootDir");
                this.f18698e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // Xa.h.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File b() {
                /*
                    r9 = this;
                    boolean r0 = r9.f18695b
                    r1 = 0
                    if (r0 != 0) goto L28
                    Xa.h$b r0 = r9.f18698e
                    Xa.h r0 = Xa.h.this
                    kotlin.jvm.functions.Function1 r0 = Xa.h.d(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.a()
                    java.lang.Object r0 = r0.c(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f18695b = r0
                    java.io.File r0 = r9.a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f18696c
                    if (r0 == 0) goto L47
                    int r2 = r9.f18697d
                    p026bb.n.d(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    Xa.h$b r0 = r9.f18698e
                    Xa.h r0 = Xa.h.this
                    kotlin.jvm.functions.Function1 r0 = Xa.h.f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.a()
                    r0.c(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f18696c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f18696c = r0
                    if (r0 != 0) goto L76
                    Xa.h$b r0 = r9.f18698e
                    Xa.h r0 = Xa.h.this
                    kotlin.jvm.functions.Function2 r0 = Xa.h.e(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.a()
                    Xa.a r3 = new Xa.a
                    java.io.File r4 = r9.a()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.w(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f18696c
                    if (r0 == 0) goto L80
                    p026bb.n.d(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    Xa.h$b r0 = r9.f18698e
                    Xa.h r0 = Xa.h.this
                    kotlin.jvm.functions.Function1 r0 = Xa.h.f(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.a()
                    r0.c(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f18696c
                    p026bb.n.d(r0)
                    int r1 = r9.f18697d
                    int r2 = r1 + 1
                    r9.f18697d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: Xa.h.b.c.b():java.io.File");
            }
        }

        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f18699a;

            static {
                int[] iArr = new int[i.values().length];
                try {
                    iArr[i.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f18699a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f18686s = arrayDeque;
            if (h.this.f18680a.isDirectory()) {
                arrayDeque.push(m(h.this.f18680a));
            } else if (h.this.f18680a.isFile()) {
                arrayDeque.push(new C0272b(this, h.this.f18680a));
            } else {
                b();
            }
        }

        private final a m(File file) {
            int i10 = d.f18699a[h.this.f18681b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new Ma.n();
        }

        private final File n() {
            while (true) {
                c cVar = (c) this.f18686s.peek();
                if (cVar == null) {
                    return null;
                }
                File fileB = cVar.b();
                if (fileB == null) {
                    this.f18686s.pop();
                } else {
                    if (p026bb.n.c(fileB, cVar.a()) || !fileB.isDirectory() || this.f18686s.size() >= h.this.f18685f) {
                        return fileB;
                    }
                    this.f18686s.push(m(fileB));
                }
            }
        }

        @Override // Na.AbstractC1182c
        protected void a() {
            File fileN = n();
            if (fileN != null) {
                d(fileN);
            } else {
                b();
            }
        }
    }

    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f18700a;

        public c(File file) {
            p026bb.n.g(file, "root");
            this.f18700a = file;
        }

        public final File a() {
            return this.f18700a;
        }

        public abstract File b();
    }

    private h(File file, i iVar, Function1 function1, Function1 function2, Function2 function3, int i10) {
        this.f18680a = file;
        this.f18681b = iVar;
        this.f18682c = function1;
        this.f18683d = function2;
        this.f18684e = function3;
        this.f18685f = i10;
    }

    public final h h(Function2 function2) {
        p026bb.n.g(function2, "function");
        return new h(this.f18680a, this.f18681b, this.f18682c, this.f18683d, function2, this.f18685f);
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new b();
    }

    /* synthetic */ h(File file, i iVar, Function1 function1, Function1 function2, Function2 function3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? i.TOP_DOWN : iVar, function1, function2, function3, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(File file, i iVar) {
        this(file, iVar, null, null, null, 0, 32, null);
        p026bb.n.g(file, "start");
        p026bb.n.g(iVar, "direction");
    }
}
