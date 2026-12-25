package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p225q.C2857b;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f23612o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f23613p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile f f23614q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f23616b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f23619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f23620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f23621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f23622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f23623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f23624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f23626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f23627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f23628n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f23615a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f23617c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f23618d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f23629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile n f23630c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0325a extends i {
            C0325a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f23632a.n(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f23632a.f23620f.a(new C0325a());
            } catch (Throwable th) {
                this.f23632a.n(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f23629b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f23630c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f23632a.f23622h);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f23632a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f23630c = nVar;
            n nVar2 = this.f23630c;
            j jVar = this.f23632a.f23621g;
            e eVar = this.f23632a.f23628n;
            f fVar = this.f23632a;
            this.f23629b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f23623i, fVar.f23624j, androidx.emoji2.text.h.a());
            this.f23632a.o();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f23632a;

        b(f fVar) {
            this.f23632a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void c(EditorInfo editorInfo);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f23633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f23634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f23635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f23636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f23637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set f23638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f23639g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f23640h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f23641i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        e f23642j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            p073f1.g.h(hVar, "metadataLoader cannot be null.");
            this.f23633a = hVar;
        }

        protected final h a() {
            return this.f23633a;
        }

        public c b(int i10) {
            this.f23641i = i10;
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(p pVar) {
            return new q(pVar);
        }
    }

    public interface e {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0326f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    private static class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f23643q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Throwable f23644r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f23645s;

        g(AbstractC0326f abstractC0326f, int i10) {
            this(Arrays.asList((AbstractC0326f) p073f1.g.h(abstractC0326f, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f23643q.size();
            int i10 = 0;
            if (this.f23645s != 1) {
                while (i10 < size) {
                    ((AbstractC0326f) this.f23643q.get(i10)).a(this.f23644r);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((AbstractC0326f) this.f23643q.get(i10)).b();
                    i10++;
                }
            }
        }

        g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        g(Collection collection, int i10, Throwable th) {
            p073f1.g.h(collection, "initCallbacks cannot be null");
            this.f23643q = new ArrayList(collection);
            this.f23645s = i10;
            this.f23644r = th;
        }
    }

    public interface h {
        void a(i iVar);
    }

    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    public interface j {
        androidx.emoji2.text.j a(p pVar);
    }

    private f(c cVar) {
        this.f23622h = cVar.f23635c;
        this.f23623i = cVar.f23636d;
        this.f23624j = cVar.f23637e;
        this.f23625k = cVar.f23639g;
        this.f23626l = cVar.f23640h;
        this.f23620f = cVar.f23633a;
        this.f23627m = cVar.f23641i;
        this.f23628n = cVar.f23642j;
        C2857b c2857b = new C2857b();
        this.f23616b = c2857b;
        j jVar = cVar.f23634b;
        this.f23621g = jVar == null ? new d() : jVar;
        Set set = cVar.f23638f;
        if (set != null && !set.isEmpty()) {
            c2857b.addAll(cVar.f23638f);
        }
        this.f23619e = new a(this);
        m();
    }

    public static f c() {
        f fVar;
        synchronized (f23612o) {
            fVar = f23614q;
            p073f1.g.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean f(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.i.b(inputConnection, editable, i10, i11, z10);
    }

    public static boolean g(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.c(editable, i10, keyEvent);
    }

    public static f h(c cVar) {
        f fVar;
        f fVar2 = f23614q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f23612o) {
            try {
                fVar = f23614q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f23614q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean i() {
        return f23614q != null;
    }

    private boolean k() {
        return e() == 1;
    }

    private void m() {
        this.f23615a.writeLock().lock();
        try {
            if (this.f23627m == 0) {
                this.f23617c = 0;
            }
            this.f23615a.writeLock().unlock();
            if (e() == 0) {
                this.f23619e.a();
            }
        } catch (Throwable th) {
            this.f23615a.writeLock().unlock();
            throw th;
        }
    }

    public int d() {
        return this.f23626l;
    }

    public int e() {
        this.f23615a.readLock().lock();
        try {
            return this.f23617c;
        } finally {
            this.f23615a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f23625k;
    }

    public void l() {
        p073f1.g.i(this.f23627m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f23615a.writeLock().lock();
        try {
            if (this.f23617c == 0) {
                this.f23615a.writeLock().unlock();
                return;
            }
            this.f23617c = 0;
            this.f23615a.writeLock().unlock();
            this.f23619e.a();
        } catch (Throwable th) {
            this.f23615a.writeLock().unlock();
            throw th;
        }
    }

    void n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f23615a.writeLock().lock();
        try {
            this.f23617c = 2;
            arrayList.addAll(this.f23616b);
            this.f23616b.clear();
            this.f23615a.writeLock().unlock();
            this.f23618d.post(new g(arrayList, this.f23617c, th));
        } catch (Throwable th2) {
            this.f23615a.writeLock().unlock();
            throw th2;
        }
    }

    void o() {
        ArrayList arrayList = new ArrayList();
        this.f23615a.writeLock().lock();
        try {
            this.f23617c = 1;
            arrayList.addAll(this.f23616b);
            this.f23616b.clear();
            this.f23615a.writeLock().unlock();
            this.f23618d.post(new g(arrayList, this.f23617c));
        } catch (Throwable th) {
            this.f23615a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11) {
        return r(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12) {
        return s(charSequence, i10, i11, i12, 0);
    }

    public CharSequence s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        p073f1.g.i(k(), "Not initialized yet");
        p073f1.g.e(i10, "start cannot be negative");
        p073f1.g.e(i11, "end cannot be negative");
        p073f1.g.e(i12, "maxEmojiCount cannot be negative");
        p073f1.g.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        p073f1.g.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        p073f1.g.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f23622h : false;
        } else {
            z10 = true;
        }
        return this.f23619e.b(charSequence, i10, i11, i12, z10);
    }

    public void t(AbstractC0326f abstractC0326f) {
        p073f1.g.h(abstractC0326f, "initCallback cannot be null");
        this.f23615a.writeLock().lock();
        try {
            if (this.f23617c == 1 || this.f23617c == 2) {
                this.f23618d.post(new g(abstractC0326f, this.f23617c));
            } else {
                this.f23616b.add(abstractC0326f);
            }
        } finally {
            this.f23615a.writeLock().unlock();
        }
    }

    public void u(AbstractC0326f abstractC0326f) {
        p073f1.g.h(abstractC0326f, "initCallback cannot be null");
        this.f23615a.writeLock().lock();
        try {
            this.f23616b.remove(abstractC0326f);
        } finally {
            this.f23615a.writeLock().unlock();
        }
    }

    public void v(EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f23619e.c(editorInfo);
    }
}
