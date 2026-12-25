package p235q9;

import L9.c;
import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Sa.k;
import Xa.b;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p294uc.i;
import p294uc.l;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f42042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Uri f42043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f42044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Uri f42045t;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    static final class C0559a extends k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f42046s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f42047t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42048u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f42049v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f42050w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f42051x;

        C0559a(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            C0559a c0559a = a.this.new C0559a(eVar);
            c0559a.f42051x = obj;
            return c0559a;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0075  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
        
            if (r2.d(r5, r19) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00bd, code lost:
        
            if (r8.m(r9, r19) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00bf, code lost:
        
            return r1;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:19:0x0075, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bd -> B:22:0x00c0). Please report as a decompilation issue!!! */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r20) {
            /*
                r19 = this;
                r0 = r19
                java.lang.Object r1 = Ra.b.e()
                int r2 = r0.f42050w
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L35
                if (r2 == r4) goto L2d
                if (r2 != r3) goto L25
                int r2 = r0.f42049v
                int r5 = r0.f42048u
                java.lang.Object r6 = r0.f42047t
                q9.a r6 = (p235q9.a) r6
                java.lang.Object r7 = r0.f42046s
                java.lang.String[] r7 = (java.lang.String[]) r7
                java.lang.Object r8 = r0.f42051x
                uc.k r8 = (p294uc.k) r8
                Ma.r.b(r20)
                goto Lc0
            L25:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L2d:
                java.lang.Object r2 = r0.f42051x
                uc.k r2 = (p294uc.k) r2
                Ma.r.b(r20)
                goto L4a
            L35:
                Ma.r.b(r20)
                java.lang.Object r2 = r0.f42051x
                uc.k r2 = (p294uc.k) r2
                q9.a r5 = p235q9.a.this
                r0.f42051x = r2
                r0.f42050w = r4
                java.lang.Object r5 = r2.d(r5, r0)
                if (r5 != r1) goto L4a
                goto Lbf
            L4a:
                q9.a r5 = p235q9.a.this
                boolean r5 = r5.isDirectory()
                if (r5 == 0) goto Lc2
                q9.a r5 = p235q9.a.this
                android.content.Context r5 = p235q9.a.b(r5)
                android.content.res.AssetManager r5 = r5.getAssets()
                q9.a r6 = p235q9.a.this
                java.lang.String r6 = r6.c()
                java.lang.String[] r5 = r5.list(r6)
                if (r5 == 0) goto Lc2
                q9.a r6 = p235q9.a.this
                int r7 = r5.length
                r8 = 0
                r18 = r8
                r8 = r2
                r2 = r7
                r7 = r5
                r5 = r18
            L73:
                if (r5 >= r2) goto Lc2
                r9 = r7[r5]
                android.net.Uri r10 = r6.f()
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>()
                r11.append(r10)
                java.lang.String r10 = "/"
                r11.append(r10)
                r11.append(r9)
                java.lang.String r12 = r11.toString()
                r16 = 4
                r17 = 0
                java.lang.String r13 = "//"
                java.lang.String r14 = "/"
                r15 = 0
                java.lang.String r9 = p308vc.q.H(r12, r13, r14, r15, r16, r17)
                android.net.Uri r9 = android.net.Uri.parse(r9)
                q9.a r10 = new q9.a
                android.content.Context r11 = p235q9.a.b(r6)
                r10.<init>(r11, r9)
                uc.i r9 = r10.g()
                r0.f42051x = r8
                r0.f42046s = r7
                r0.f42047t = r6
                r0.f42048u = r5
                r0.f42049v = r2
                r0.f42050w = r3
                java.lang.Object r9 = r8.m(r9, r0)
                if (r9 != r1) goto Lc0
            Lbf:
                return r1
            Lc0:
                int r5 = r5 + r4
                goto L73
            Lc2:
                Ma.D r1 = Ma.D.f10906a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p235q9.a.C0559a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, e eVar) {
            return ((C0559a) m(kVar, eVar)).t(D.f10906a);
        }
    }

    public a(Context context, Uri uri) {
        String strH1;
        n.g(context, "context");
        n.g(uri, "uri");
        this.f42042q = context;
        this.f42043r = uri;
        String path = f().getPath();
        if (path != null && (strH1 = q.h1(path, '/')) != null) {
            this.f42044s = strH1;
            return;
        }
        throw new IllegalArgumentException("Invalid asset URI: " + f());
    }

    @Override // p235q9.k
    public k a(String str, String str2) {
        n.g(str, "mimeType");
        n.g(str2, "displayName");
        throw new UnsupportedOperationException("Asset files are not writable and cannot be created");
    }

    public final String c() {
        return this.f42044s;
    }

    @Override // p235q9.k
    public boolean delete() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // p235q9.k
    public boolean exists() {
        return isDirectory() || isFile();
    }

    @Override // p235q9.k
    public Uri f() {
        return this.f42043r;
    }

    @Override // p235q9.k
    public i g() {
        return l.b(new C0559a(null));
    }

    @Override // p235q9.k
    public Long getCreationTime() {
        return null;
    }

    @Override // p235q9.k
    public String getFileName() {
        return f().getLastPathSegment();
    }

    @Override // p235q9.k
    public String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(f().toString());
        n.d(fileExtensionFromUrl);
        if (fileExtensionFromUrl.length() <= 0) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // p235q9.k
    public Uri h(c cVar) throws IOException {
        n.g(cVar, "appContext");
        InputStream inputStreamQ = q();
        try {
            File file = new File(this.f42042q.getCacheDir(), "expo_shared_assets/" + getFileName());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                b.b(inputStreamQ, fileOutputStream, 0, 2, null);
                Xa.c.a(fileOutputStream, null);
                Uri uriH = new h(Uri.fromFile(file)).h(cVar);
                this.f42045t = uriH;
                Xa.c.a(inputStreamQ, null);
                return uriH;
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
                Xa.c.a(inputStreamQ, th3);
                throw th4;
            }
        }
    }

    @Override // p235q9.k
    public boolean isDirectory() throws IOException {
        String[] list = this.f42042q.getAssets().list(this.f42044s);
        if (list != null) {
            if (!(list.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p235q9.k
    public boolean isFile() {
        Object objB;
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            Xa.c.a(this.f42042q.getAssets().open(this.f42044s), null);
            objB = Ma.q.b(Boolean.TRUE);
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(r.a(th));
        }
        if (Ma.q.d(objB) != null) {
            objB = Boolean.FALSE;
        }
        return ((Boolean) objB).booleanValue();
    }

    @Override // p235q9.k
    public k j(String str) {
        n.g(str, "displayName");
        throw new UnsupportedOperationException("Asset directories are not writable and cannot be created");
    }

    @Override // p235q9.k
    public List l() throws IOException {
        String[] list = this.f42042q.getAssets().list(this.f42044s);
        if (list == null) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(list.length);
        for (String str : list) {
            arrayList.add(new a(this.f42042q, Uri.fromFile(new File(this.f42044s, str))));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: all -> 0x005d, LOOP:0: B:23:0x004b->B:25:0x0052, LOOP_END, TryCatch #3 {all -> 0x005d, blocks: (B:22:0x0048, B:23:0x004b, B:25:0x0052, B:26:0x0055), top: B:43:0x0048, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[SYNTHETIC] */
    @Override // p235q9.k
    public long length() {
        InputStream inputStreamOpen;
        byte[] bArr;
        long j10;
        int i10;
        try {
            try {
                try {
                    Ma.q.a aVar = Ma.q.f10928r;
                    AssetFileDescriptor assetFileDescriptorOpenFd = this.f42042q.getAssets().openFd(this.f42044s);
                    try {
                        long length = assetFileDescriptorOpenFd.getLength();
                        if (length > 0) {
                            Xa.c.a(assetFileDescriptorOpenFd, null);
                            return length;
                        }
                        D d10 = D.f10906a;
                        Xa.c.a(assetFileDescriptorOpenFd, null);
                        Ma.q.b(D.f10906a);
                        inputStreamOpen = this.f42042q.getAssets().open(this.f42044s);
                        bArr = new byte[8192];
                        j10 = 0;
                        while (true) {
                            i10 = inputStreamOpen.read(bArr);
                            if (i10 != -1) {
                                D d11 = D.f10906a;
                                Xa.c.a(inputStreamOpen, null);
                                return j10;
                            }
                            j10 += (long) i10;
                        }
                        while (true) {
                            i10 = inputStreamOpen.read(bArr);
                            if (i10 != -1) {
                                D d12 = D.f10906a;
                                Xa.c.a(inputStreamOpen, null);
                                return j10;
                            }
                            j10 += (long) i10;
                            Ma.q.a aVar2 = Ma.q.f10928r;
                            Ma.q.b(r.a(th));
                            return 0L;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Xa.c.a(assetFileDescriptorOpenFd, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Ma.q.a aVar3 = Ma.q.f10928r;
                    Ma.q.b(r.a(th3));
                }
                bArr = new byte[8192];
                j10 = 0;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    Xa.c.a(inputStreamOpen, th4);
                    throw th5;
                }
            }
            inputStreamOpen = this.f42042q.getAssets().open(this.f42044s);
        } catch (Throwable th6) {
            Ma.q.a aVar4 = Ma.q.f10928r;
            Ma.q.b(r.a(th6));
            return 0L;
        }
        Ma.q.a aVar5 = Ma.q.f10928r;
        Ma.q.b(r.a(th3));
    }

    @Override // p235q9.k
    public boolean m() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // p235q9.k
    public Long n() {
        return null;
    }

    @Override // p235q9.k
    public OutputStream p() {
        throw new UnsupportedOperationException("Asset files are not writable");
    }

    @Override // p235q9.k
    public InputStream q() throws IOException {
        InputStream inputStreamOpen = this.f42042q.getAssets().open(this.f42044s);
        n.f(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }
}
