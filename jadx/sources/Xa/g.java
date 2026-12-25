package Xa;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class g extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final File f18677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final File f18678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f18679s;

    public /* synthetic */ g(File file, File file2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i10 & 2) != 0 ? null : file2, (i10 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(File file, File file2, String str) {
        super(d.b(file, file2, str));
        p026bb.n.g(file, "file");
        this.f18677q = file;
        this.f18678r = file2;
        this.f18679s = str;
    }
}
