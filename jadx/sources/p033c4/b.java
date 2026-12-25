package p033c4;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p033c4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f27814b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f27815a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(File file) {
            n.g(file, "file");
            return new b(file, null);
        }

        public final b b(File file) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (file != null) {
                return new b(file, defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ b(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    public static final b b(File file) {
        return f27814b.a(file);
    }

    public static final b c(File file) {
        return f27814b.b(file);
    }

    @Override // p033c4.a
    public InputStream a() {
        return new FileInputStream(this.f27815a);
    }

    public final File d() {
        return this.f27815a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return n.c(this.f27815a, ((b) obj).f27815a);
    }

    public int hashCode() {
        return this.f27815a.hashCode();
    }

    @Override // p033c4.a
    public long size() {
        return this.f27815a.length();
    }

    private b(File file) {
        this.f27815a = file;
    }
}
