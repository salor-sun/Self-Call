package expo.modules.audio;

import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u0012\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lexpo/modules/audio/Metadata;", "LZ9/c;", "", "title", "artist", "albumTitle", "Ljava/net/URL;", "artworkUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle$annotations", "()V", "getArtist", "getArtist$annotations", "getAlbumTitle", "getAlbumTitle$annotations", "Ljava/net/URL;", "getArtworkUrl", "()Ljava/net/URL;", "getArtworkUrl$annotations", "expo-audio_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class Metadata implements c {
    private final String albumTitle;
    private final String artist;
    private final URL artworkUrl;
    private final String title;

    public Metadata(String str, String str2, String str3, URL url) {
        this.title = str;
        this.artist = str2;
        this.albumTitle = str3;
        this.artworkUrl = url;
    }

    @b
    public static /* synthetic */ void getAlbumTitle$annotations() {
    }

    @b
    public static /* synthetic */ void getArtist$annotations() {
    }

    @b
    public static /* synthetic */ void getArtworkUrl$annotations() {
    }

    @b
    public static /* synthetic */ void getTitle$annotations() {
    }

    public final String getAlbumTitle() {
        return this.albumTitle;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final URL getArtworkUrl() {
        return this.artworkUrl;
    }

    public final String getTitle() {
        return this.title;
    }
}
