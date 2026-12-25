.class public final Lexpo/modules/image/records/ImageLoadEvent;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\u0008\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ$\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fH\u00d6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0017\u0012\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0018\u0010\tR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u001b\u0012\u0004\u0008\u001d\u0010\u001a\u001a\u0004\u0008\u001c\u0010\u000b\u00a8\u0006\u001e"
    }
    d2 = {
        "Lexpo/modules/image/records/ImageLoadEvent;",
        "LZ9/c;",
        "",
        "cacheType",
        "Lexpo/modules/image/records/ImageSource;",
        "source",
        "<init>",
        "(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)V",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "()Lexpo/modules/image/records/ImageSource;",
        "copy",
        "(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)Lexpo/modules/image/records/ImageLoadEvent;",
        "toString",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getCacheType",
        "getCacheType$annotations",
        "()V",
        "Lexpo/modules/image/records/ImageSource;",
        "getSource",
        "getSource$annotations",
        "expo-image_release"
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
.field private final cacheType:Ljava/lang/String;

.field private final source:Lexpo/modules/image/records/ImageSource;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)V
    .locals 1

    .line 1
    const-string v0, "cacheType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic copy$default(Lexpo/modules/image/records/ImageLoadEvent;Ljava/lang/String;Lexpo/modules/image/records/ImageSource;ILjava/lang/Object;)Lexpo/modules/image/records/ImageLoadEvent;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/image/records/ImageLoadEvent;->copy(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)Lexpo/modules/image/records/ImageLoadEvent;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getCacheType$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method

.method public static synthetic getSource$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lexpo/modules/image/records/ImageSource;
    .locals 1

    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)Lexpo/modules/image/records/ImageLoadEvent;
    .locals 1

    const-string v0, "cacheType"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lexpo/modules/image/records/ImageLoadEvent;

    invoke-direct {v0, p1, p2}, Lexpo/modules/image/records/ImageLoadEvent;-><init>(Ljava/lang/String;Lexpo/modules/image/records/ImageSource;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lexpo/modules/image/records/ImageLoadEvent;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lexpo/modules/image/records/ImageLoadEvent;

    iget-object v1, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    iget-object v3, p1, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    iget-object p1, p1, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    invoke-static {v1, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getCacheType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSource()Lexpo/modules/image/records/ImageSource;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    invoke-virtual {v1}, Lexpo/modules/image/records/ImageSource;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lexpo/modules/image/records/ImageLoadEvent;->cacheType:Ljava/lang/String;

    iget-object v1, p0, Lexpo/modules/image/records/ImageLoadEvent;->source:Lexpo/modules/image/records/ImageSource;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "ImageLoadEvent(cacheType="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", source="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
