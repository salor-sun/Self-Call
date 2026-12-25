package expo.modules.medialibrary.next.permissions.enums;

import Ma.n;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AUDIO", "PHOTO", "VIDEO", "toManifestPermission", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public enum GranularPermission implements Enumerable {
    AUDIO("audio"),
    PHOTO("photo"),
    VIDEO("video");

    private static final /* synthetic */ EnumEntries $ENTRIES = Ta.a.a(values());
    private final String value;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35111a;

        static {
            int[] iArr = new int[GranularPermission.values().length];
            try {
                iArr[GranularPermission.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GranularPermission.PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GranularPermission.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35111a = iArr;
        }
    }

    GranularPermission(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final String toManifestPermission() {
        int i10 = a.f35111a[ordinal()];
        if (i10 == 1) {
            return "android.permission.READ_MEDIA_AUDIO";
        }
        if (i10 == 2) {
            return "android.permission.READ_MEDIA_IMAGES";
        }
        if (i10 == 3) {
            return "android.permission.READ_MEDIA_VIDEO";
        }
        throw new n();
    }
}
