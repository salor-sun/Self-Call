package expo.modules.documentpicker;

import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u000bR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u0012\u0004\b \u0010\u001d\u001a\u0004\b\u001f\u0010\rR \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u0012\u0004\b\"\u0010\u001d\u001a\u0004\b!\u0010\u000b¨\u0006#"}, d2 = {"Lexpo/modules/documentpicker/DocumentPickerOptions;", "LZ9/c;", "", "copyToCacheDirectory", "", "", "type", "multiple", "<init>", "(ZLjava/util/List;Z)V", "component1", "()Z", "component2", "()Ljava/util/List;", "component3", "copy", "(ZLjava/util/List;Z)Lexpo/modules/documentpicker/DocumentPickerOptions;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getCopyToCacheDirectory", "getCopyToCacheDirectory$annotations", "()V", "Ljava/util/List;", "getType", "getType$annotations", "getMultiple", "getMultiple$annotations", "expo-document-picker_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final /* data */ class DocumentPickerOptions implements c {
    private final boolean copyToCacheDirectory;
    private final boolean multiple;
    private final List<String> type;

    public DocumentPickerOptions(boolean z10, List<String> list, boolean z11) {
        n.g(list, "type");
        this.copyToCacheDirectory = z10;
        this.type = list;
        this.multiple = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DocumentPickerOptions copy$default(DocumentPickerOptions documentPickerOptions, boolean z10, List list, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = documentPickerOptions.copyToCacheDirectory;
        }
        if ((i10 & 2) != 0) {
            list = documentPickerOptions.type;
        }
        if ((i10 & 4) != 0) {
            z11 = documentPickerOptions.multiple;
        }
        return documentPickerOptions.copy(z10, list, z11);
    }

    @b
    public static /* synthetic */ void getCopyToCacheDirectory$annotations() {
    }

    @b
    public static /* synthetic */ void getMultiple$annotations() {
    }

    @b
    public static /* synthetic */ void getType$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCopyToCacheDirectory() {
        return this.copyToCacheDirectory;
    }

    public final List<String> component2() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMultiple() {
        return this.multiple;
    }

    public final DocumentPickerOptions copy(boolean copyToCacheDirectory, List<String> type, boolean multiple) {
        n.g(type, "type");
        return new DocumentPickerOptions(copyToCacheDirectory, type, multiple);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocumentPickerOptions)) {
            return false;
        }
        DocumentPickerOptions documentPickerOptions = (DocumentPickerOptions) other;
        return this.copyToCacheDirectory == documentPickerOptions.copyToCacheDirectory && n.c(this.type, documentPickerOptions.type) && this.multiple == documentPickerOptions.multiple;
    }

    public final boolean getCopyToCacheDirectory() {
        return this.copyToCacheDirectory;
    }

    public final boolean getMultiple() {
        return this.multiple;
    }

    public final List<String> getType() {
        return this.type;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.copyToCacheDirectory) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.multiple);
    }

    public String toString() {
        return "DocumentPickerOptions(copyToCacheDirectory=" + this.copyToCacheDirectory + ", type=" + this.type + ", multiple=" + this.multiple + ")";
    }
}
