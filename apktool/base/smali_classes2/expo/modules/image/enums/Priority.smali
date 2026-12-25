.class public final enum Lexpo/modules/image/enums/Priority;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/types/Enumerable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/image/enums/Priority$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lexpo/modules/image/enums/Priority;",
        ">;",
        "Lexpo/modules/kotlin/types/Enumerable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lexpo/modules/image/enums/Priority;",
        "Lexpo/modules/kotlin/types/Enumerable;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Lcom/bumptech/glide/h;",
        "toGlidePriority$expo_image_release",
        "()Lcom/bumptech/glide/h;",
        "toGlidePriority",
        "Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "LOW",
        "NORMAL",
        "HIGH",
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


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lexpo/modules/image/enums/Priority;

.field public static final enum HIGH:Lexpo/modules/image/enums/Priority;

.field public static final enum LOW:Lexpo/modules/image/enums/Priority;

.field public static final enum NORMAL:Lexpo/modules/image/enums/Priority;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lexpo/modules/image/enums/Priority;
    .locals 3

    sget-object v0, Lexpo/modules/image/enums/Priority;->LOW:Lexpo/modules/image/enums/Priority;

    sget-object v1, Lexpo/modules/image/enums/Priority;->NORMAL:Lexpo/modules/image/enums/Priority;

    sget-object v2, Lexpo/modules/image/enums/Priority;->HIGH:Lexpo/modules/image/enums/Priority;

    filled-new-array {v0, v1, v2}, [Lexpo/modules/image/enums/Priority;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lexpo/modules/image/enums/Priority;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "low"

    .line 5
    .line 6
    const-string v3, "LOW"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/image/enums/Priority;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lexpo/modules/image/enums/Priority;->LOW:Lexpo/modules/image/enums/Priority;

    .line 12
    .line 13
    new-instance v0, Lexpo/modules/image/enums/Priority;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "normal"

    .line 17
    .line 18
    const-string v3, "NORMAL"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/image/enums/Priority;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lexpo/modules/image/enums/Priority;->NORMAL:Lexpo/modules/image/enums/Priority;

    .line 24
    .line 25
    new-instance v0, Lexpo/modules/image/enums/Priority;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "high"

    .line 29
    .line 30
    const-string v3, "HIGH"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/image/enums/Priority;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lexpo/modules/image/enums/Priority;->HIGH:Lexpo/modules/image/enums/Priority;

    .line 36
    .line 37
    invoke-static {}, Lexpo/modules/image/enums/Priority;->$values()[Lexpo/modules/image/enums/Priority;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lexpo/modules/image/enums/Priority;->$VALUES:[Lexpo/modules/image/enums/Priority;

    .line 42
    .line 43
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lexpo/modules/image/enums/Priority;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 48
    .line 49
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lexpo/modules/image/enums/Priority;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    sget-object v0, Lexpo/modules/image/enums/Priority;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lexpo/modules/image/enums/Priority;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/image/enums/Priority;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/image/enums/Priority;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lexpo/modules/image/enums/Priority;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/image/enums/Priority;->$VALUES:[Lexpo/modules/image/enums/Priority;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lexpo/modules/image/enums/Priority;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/image/enums/Priority;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toGlidePriority$expo_image_release()Lcom/bumptech/glide/h;
    .locals 2

    .line 1
    sget-object v0, Lexpo/modules/image/enums/Priority$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    sget-object v0, Lcom/bumptech/glide/h;->q:Lcom/bumptech/glide/h;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance v0, LMa/n;

    .line 22
    .line 23
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0

    .line 27
    :cond_1
    sget-object v0, Lcom/bumptech/glide/h;->s:Lcom/bumptech/glide/h;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_2
    sget-object v0, Lcom/bumptech/glide/h;->t:Lcom/bumptech/glide/h;

    .line 31
    .line 32
    return-object v0
.end method
