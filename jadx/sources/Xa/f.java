package Xa;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f18675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18676b;

    public f(File file, List list) {
        p026bb.n.g(file, "root");
        p026bb.n.g(list, "segments");
        this.f18675a = file;
        this.f18676b = list;
    }

    public final File a() {
        return this.f18675a;
    }

    public final List b() {
        return this.f18676b;
    }

    public final int c() {
        return this.f18676b.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return p026bb.n.c(this.f18675a, fVar.f18675a) && p026bb.n.c(this.f18676b, fVar.f18676b);
    }

    public int hashCode() {
        return (this.f18675a.hashCode() * 31) + this.f18676b.hashCode();
    }

    public String toString() {
        return "FilePathComponents(root=" + this.f18675a + ", segments=" + this.f18676b + ')';
    }
}
