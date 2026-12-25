package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class k extends f.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f23670k = new a();

    public static class a {
        public Typeface a(Context context, c1.h.b bVar) {
            return p030c1.h.a(context, null, new c1.h.b[]{bVar});
        }

        public c1.h.a b(Context context, p030c1.f fVar) {
            return p030c1.h.b(context, null, fVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements f.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f23671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p030c1.f f23672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f23673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f23674d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f23675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f23676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f23677g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f.i f23678h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f23679i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f23680j;

        b(Context context, p030c1.f fVar, a aVar) {
            p073f1.g.h(context, "Context cannot be null");
            p073f1.g.h(fVar, "FontRequest cannot be null");
            this.f23671a = context.getApplicationContext();
            this.f23672b = fVar;
            this.f23673c = aVar;
        }

        private void b() {
            synchronized (this.f23674d) {
                try {
                    this.f23678h = null;
                    ContentObserver contentObserver = this.f23679i;
                    if (contentObserver != null) {
                        this.f23673c.c(this.f23671a, contentObserver);
                        this.f23679i = null;
                    }
                    Handler handler = this.f23675e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f23680j);
                    }
                    this.f23675e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f23677g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f23676f = null;
                    this.f23677g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private c1.h.b e() {
            try {
                c1.h.a aVarB = this.f23673c.b(this.f23671a, this.f23672b);
                if (aVarB.e() == 0) {
                    c1.h.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            p073f1.g.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f23674d) {
                this.f23678h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f23674d) {
                try {
                    if (this.f23678h == null) {
                        return;
                    }
                    try {
                        c1.h.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f23674d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            p016b1.j.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f23673c.a(this.f23671a, bVarE);
                            ByteBuffer byteBufferF = X0.o.f(this.f23671a, null, bVarE.d());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferF);
                            p016b1.j.b();
                            synchronized (this.f23674d) {
                                try {
                                    f.i iVar = this.f23678h;
                                    if (iVar != null) {
                                        iVar.b(nVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            p016b1.j.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f23674d) {
                            try {
                                f.i iVar2 = this.f23678h;
                                if (iVar2 != null) {
                                    iVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f23674d) {
                try {
                    if (this.f23678h == null) {
                        return;
                    }
                    if (this.f23676f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f23677g = threadPoolExecutorB;
                        this.f23676f = threadPoolExecutorB;
                    }
                    this.f23676f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f23681q.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f23674d) {
                this.f23676f = executor;
            }
        }
    }

    public k(Context context, p030c1.f fVar) {
        super(new b(context, fVar, f23670k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
