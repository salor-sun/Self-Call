package expo.modules.medialibrary.next.records;

import Ma.n;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lexpo/modules/medialibrary/next/records/AssetField;", "Lexpo/modules/kotlin/types/Enumerable;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CREATION_TIME", "MODIFICATION_TIME", "MEDIA_TYPE", "WIDTH", "HEIGHT", "DURATION", "toMediaStoreColumn", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public enum AssetField implements Enumerable {
    CREATION_TIME("creationTime"),
    MODIFICATION_TIME("modificationTime"),
    MEDIA_TYPE("mediaType"),
    WIDTH(Snapshot.WIDTH),
    HEIGHT(Snapshot.HEIGHT),
    DURATION("duration");

    private static final /* synthetic */ EnumEntries $ENTRIES = Ta.a.a(values());
    private final String key;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35112a;

        static {
            int[] iArr = new int[AssetField.values().length];
            try {
                iArr[AssetField.CREATION_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetField.MODIFICATION_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetField.MEDIA_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetField.WIDTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetField.HEIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetField.DURATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f35112a = iArr;
        }
    }

    AssetField(String str) {
        this.key = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String toMediaStoreColumn() {
        switch (a.f35112a[ordinal()]) {
            case 1:
                return "datetaken";
            case 2:
                return "date_modified";
            case 3:
                return "media_type";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return Snapshot.WIDTH;
            case 5:
                return Snapshot.HEIGHT;
            case 6:
                return "duration";
            default:
                throw new n();
        }
    }
}
