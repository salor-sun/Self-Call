package p062e4;

import android.content.Context;
import java.io.File;
import p048d4.c;
import p048d4.g;
import p048d4.h;
import p132j4.k;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f34514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f34515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f34516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f34517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f34518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p048d4.a f34519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f34520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p090g4.b f34521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f34522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f34523l;

    class a implements n {
        a() {
        }

        @Override // p132j4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            k.g(d.this.f34522k);
            return d.this.f34522k.getApplicationContext().getCacheDir();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f34525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f34526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f34527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f34528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f34529e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f34530f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f34531g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p048d4.a f34532h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f34533i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p090g4.b f34534j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f34535k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Context f34536l;

        public d n() {
            return new d(this);
        }

        private b(Context context) {
            this.f34525a = 1;
            this.f34526b = "image_cache";
            this.f34528d = 41943040L;
            this.f34529e = 10485760L;
            this.f34530f = 2097152L;
            this.f34531g = new c();
            this.f34536l = context;
        }
    }

    protected d(b bVar) {
        Context context = bVar.f34536l;
        this.f34522k = context;
        k.j((bVar.f34527c == null && context == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.f34527c == null && context != null) {
            bVar.f34527c = new a();
        }
        this.f34512a = bVar.f34525a;
        this.f34513b = (String) k.g(bVar.f34526b);
        this.f34514c = (n) k.g(bVar.f34527c);
        this.f34515d = bVar.f34528d;
        this.f34516e = bVar.f34529e;
        this.f34517f = bVar.f34530f;
        this.f34518g = (j) k.g(bVar.f34531g);
        this.f34519h = bVar.f34532h == null ? g.b() : bVar.f34532h;
        this.f34520i = bVar.f34533i == null ? h.i() : bVar.f34533i;
        this.f34521j = bVar.f34534j == null ? p090g4.c.b() : bVar.f34534j;
        this.f34523l = bVar.f34535k;
    }

    public static b m(Context context) {
        return new b(context);
    }

    public String b() {
        return this.f34513b;
    }

    public n c() {
        return this.f34514c;
    }

    public p048d4.a d() {
        return this.f34519h;
    }

    public c e() {
        return this.f34520i;
    }

    public long f() {
        return this.f34515d;
    }

    public p090g4.b g() {
        return this.f34521j;
    }

    public j h() {
        return this.f34518g;
    }

    public boolean i() {
        return this.f34523l;
    }

    public long j() {
        return this.f34516e;
    }

    public long k() {
        return this.f34517f;
    }

    public int l() {
        return this.f34512a;
    }
}
