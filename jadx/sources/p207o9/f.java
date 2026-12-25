package p207o9;

import expo.modules.filesystem.FileSystemPath;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f40665a = new a();

        private a() {
            super(null);
        }
    }

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileSystemPath f40666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FileSystemPath fileSystemPath) {
            super(null);
            n.g(fileSystemPath, "path");
            this.f40666a = fileSystemPath;
        }

        public final FileSystemPath a() {
            return this.f40666a;
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f() {
    }
}
