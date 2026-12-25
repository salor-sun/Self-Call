package p208oa;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.d;
import Sa.m;
import Xa.j;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.f;
import p166la.h;
import p166la.p;
import p166la.x;
import p166la.y;
import p308vc.q;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f40763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f40765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri f40766d;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f40767u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f40768v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f40769w;

        a(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = c.this.new a(eVar);
            aVar.f40769w = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws h {
            Uri uriH;
            N n10;
            Object objE = Ra.b.e();
            int i10 = this.f40768v;
            if (i10 == 0) {
                r.b(obj);
                N n11 = (N) this.f40769w;
                uriH = c.this.h();
                if (uriH == null) {
                    throw new h();
                }
                c cVar = c.this;
                String path = c.this.f40766d.getPath();
                n.d(path);
                File file = new File(path);
                this.f40769w = n11;
                this.f40767u = uriH;
                this.f40768v = 1;
                if (cVar.l(file, uriH, this) != objE) {
                    n10 = n11;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            uriH = (Uri) this.f40767u;
            n10 = (N) this.f40769w;
            r.b(obj);
            AbstractC3179z0.i(n10.getCoroutineContext());
            if (!c.this.f40764b) {
                return null;
            }
            String[] strArr = {String.valueOf(ContentUris.parseId(uriH))};
            Context context = c.this.f40763a;
            this.f40769w = null;
            this.f40767u = null;
            this.f40768v = 2;
            Object objH = p208oa.a.h(context, "_id=?", strArr, false, this);
            return objH == objE ? objE : objH;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f40771t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f40773v;

        b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f40771t = obj;
            this.f40773v |= Integer.MIN_VALUE;
            return c.this.i(this);
        }
    }

    /* JADX INFO: renamed from: oa.c$c, reason: collision with other inner class name */
    static final class C0544c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f40774u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f40775v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ File f40777x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Uri f40778y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0544c(File file, Uri uri, e eVar) {
            super(2, eVar);
            this.f40777x = file;
            this.f40778y = uri;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            C0544c c0544c = c.this.new C0544c(this.f40777x, this.f40778y, eVar);
            c0544c.f40775v = obj;
            return c0544c;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            Ra.b.e();
            if (this.f40774u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f40775v;
            ContentResolver contentResolver = c.this.f40763a.getContentResolver();
            AbstractC3179z0.i(n10.getCoroutineContext());
            FileChannel channel = new FileInputStream(this.f40777x).getChannel();
            Uri uri = this.f40778y;
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                n.e(outputStreamOpenOutputStream, "null cannot be cast to non-null type java.io.FileOutputStream");
                FileChannel channel2 = ((FileOutputStream) outputStreamOpenOutputStream).getChannel();
                try {
                    if (channel.transferTo(0L, channel.size(), channel2) == channel.size()) {
                        D d10 = D.f10906a;
                        Xa.c.a(channel2, null);
                        Xa.c.a(channel, null);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("is_pending", Sa.b.c(0));
                        return Sa.b.c(contentResolver.update(this.f40778y, contentValues, null, null));
                    }
                    contentResolver.delete(uri, null, null);
                    throw new IOException("Could not save file to " + uri + " Not enough space.");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(channel2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Xa.c.a(channel, th3);
                    throw th4;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((C0544c) m(n10, eVar)).t(D.f10906a);
        }
    }

    public c(Context context, String str, boolean z10, File file) {
        n.g(context, "context");
        n.g(str, "uri");
        this.f40763a = context;
        this.f40764b = z10;
        this.f40765c = file;
        this.f40766d = k(str);
    }

    private final File f(File file) throws IOException, f {
        String path = this.f40766d.getPath();
        n.d(path);
        File file2 = new File(path);
        p pVar = p.f38880a;
        ContentResolver contentResolver = this.f40763a.getContentResolver();
        n.f(contentResolver, "getContentResolver(...)");
        String strG = pVar.g(contentResolver, this.f40766d);
        if (strG == null) {
            throw new f("Could not guess file type.");
        }
        if (file == null) {
            file = pVar.d(strG, true);
        }
        File fileM = pVar.m(file2, file);
        if (file.exists() && fileM.isFile()) {
            return fileM;
        }
        throw new f("Could not create asset record. Related file does not exist.");
    }

    private final Object g(e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    public final Uri h() {
        String strI;
        ContentResolver contentResolver = this.f40763a.getContentResolver();
        p pVar = p.f38880a;
        n.d(contentResolver);
        String strG = pVar.g(contentResolver, this.f40766d);
        String lastPathSegment = this.f40766d.getLastPathSegment();
        File file = this.f40765c;
        if (file != null) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            n.f(externalStorageDirectory, "getExternalStorageDirectory(...)");
            File fileO = j.o(file, externalStorageDirectory);
            if (fileO == null || (strI = fileO.getPath()) == null) {
                strI = pVar.i(strG, true);
            }
        } else {
            strI = pVar.i(strG, true);
        }
        Uri uriK = pVar.k(strG);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", lastPathSegment);
        contentValues.put("mime_type", strG);
        contentValues.put("relative_path", strI);
        contentValues.put("is_pending", (Integer) 1);
        return contentResolver.insert(uriK, contentValues);
    }

    private final boolean j() {
        String lastPathSegment = this.f40766d.getLastPathSegment();
        if (lastPathSegment != null) {
            return q.T(lastPathSegment, ".", false, 2, null);
        }
        return false;
    }

    private final Uri k(String str) {
        if (q.N(str, "/", false, 2, null)) {
            Uri uriFromFile = Uri.fromFile(new File(str));
            n.d(uriFromFile);
            return uriFromFile;
        }
        Uri uri = Uri.parse(str);
        n.d(uri);
        return uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l(File file, Uri uri, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C0544c(file, uri, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(e eVar) throws Throwable {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f40773v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f40773v = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object objO = bVar.f40771t;
        Object objE = Ra.b.e();
        int i11 = bVar.f40773v;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        r.b(objO);
                    } else if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                r.b(objO);
                return objO;
            }
            r.b(objO);
            if (!j()) {
                throw new f("Could not get the file's extension.");
            }
            if (Build.VERSION.SDK_INT >= 30) {
                bVar.f40773v = 1;
                Object objG = g(bVar);
                if (objG != objE) {
                    return objG;
                }
            } else {
                File fileF = f(this.f40765c);
                AbstractC3179z0.i(bVar.a());
                p pVar = p.f38880a;
                Context context = this.f40763a;
                String[] strArr = {fileF.getPath()};
                bVar.f40773v = 2;
                objO = pVar.o(context, strArr, null, bVar);
                if (objO == objE) {
                }
            }
            Pair pair = (Pair) objO;
            String str = (String) pair.getFirst();
            Uri uri = (Uri) pair.getSecond();
            AbstractC3179z0.i(bVar.a());
            if (uri == null) {
                throw new p166la.e();
            }
            if (!this.f40764b) {
                return null;
            }
            Context context2 = this.f40763a;
            bVar.f40773v = 3;
            Object objH = p208oa.a.h(context2, "_data=?", new String[]{str}, false, bVar);
            return objH == objE ? objE : objH;
        } catch (IOException e10) {
            throw new IOException("Unable to copy file into external storage.", e10);
        } catch (SecurityException e11) {
            throw new x("Could not get asset: need READ_EXTERNAL_STORAGE permission", e11);
        } catch (Exception e12) {
            throw new y("Could not create asset: " + e12.getMessage(), e12);
        }
    }
}
