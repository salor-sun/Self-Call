.class public final Lexpo/modules/audio/Metadata;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0018\u00002\u00020\u0001B/\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\n\u0012\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\n\u0012\u0004\u0008\u0010\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u000cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\n\u0012\u0004\u0008\u0012\u0010\u000e\u001a\u0004\u0008\u0011\u0010\u000cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0013\u0012\u0004\u0008\u0016\u0010\u000e\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lexpo/modules/audio/Metadata;",
        "LZ9/c;",
        "",
        "title",
        "artist",
        "albumTitle",
        "Ljava/net/URL;",
        "artworkUrl",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V",
        "Ljava/lang/String;",
        "getTitle",
        "()Ljava/lang/String;",
        "getTitle$annotations",
        "()V",
        "getArtist",
        "getArtist$annotations",
        "getAlbumTitle",
        "getAlbumTitle$annotations",
        "Ljava/net/URL;",
        "getArtworkUrl",
        "()Ljava/net/URL;",
        "getArtworkUrl$annotations",
        "expo-audio_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final albumTitle:Ljava/lang/String;

.field private final artist:Ljava/lang/String;

.field private final artworkUrl:Ljava/net/URL;

.field private final title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lexpo/modules/audio/Metadata;->title:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lexpo/modules/audio/Metadata;->artist:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lexpo/modules/audio/Metadata;->albumTitle:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lexpo/modules/audio/Metadata;->artworkUrl:Ljava/net/URL;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic getAlbumTitle$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method

.method public static synthetic getArtist$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method

.method public static synthetic getArtworkUrl$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method

.method public static synthetic getTitle$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method


# virtual methods
.method public final getAlbumTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/Metadata;->albumTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/Metadata;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getArtworkUrl()Ljava/net/URL;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/Metadata;->artworkUrl:Ljava/net/URL;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/audio/Metadata;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
