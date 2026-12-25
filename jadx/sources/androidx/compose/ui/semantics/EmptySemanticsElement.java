package androidx.compose.ui.semantics;

import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p198o0.X;
import p296v0.C3036c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/semantics/EmptySemanticsElement;", "Lo0/X;", "Lv0/c;", "node", "<init>", "(Lv0/c;)V", "g", "()Lv0/c;", "LMa/D;", "h", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lv0/c;", "ui_release"}, k = 1, mv = {2, BuildConfig.EXOPACKAGE_FLAGS, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class EmptySemanticsElement extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C3036c node;

    public EmptySemanticsElement(C3036c c3036c) {
        this.node = c3036c;
    }

    public boolean equals(Object other) {
        return other == this;
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: g, reason: from getter and merged with bridge method [inline-methods] */
    public C3036c e() {
        return this.node;
    }

    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(C3036c node) {
    }
}
