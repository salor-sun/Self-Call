.class public final enum Lla/u;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lla/u$a;
    }
.end annotation


# static fields
.field private static final synthetic A:[Lla/u;

.field private static final synthetic B:Lkotlin/enums/EnumEntries;

.field public static final s:Lla/u$a;

.field public static final enum t:Lla/u;

.field public static final enum u:Lla/u;

.field public static final enum v:Lla/u;

.field public static final enum w:Lla/u;

.field public static final enum x:Lla/u;

.field public static final enum y:Lla/u;

.field public static final enum z:Lla/u;


# instance fields
.field private final q:Ljava/lang/String;

.field private final r:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lla/u;

    .line 2
    .line 3
    const-string v1, "default"

    .line 4
    .line 5
    const-string v2, "_id"

    .line 6
    .line 7
    const-string v3, "DEFAULT"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v3, v4, v1, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lla/u;->t:Lla/u;

    .line 14
    .line 15
    new-instance v0, Lla/u;

    .line 16
    .line 17
    const-string v1, "creationTime"

    .line 18
    .line 19
    const-string v2, "datetaken"

    .line 20
    .line 21
    const-string v3, "CREATION_TIME"

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    invoke-direct {v0, v3, v4, v1, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lla/u;->u:Lla/u;

    .line 28
    .line 29
    new-instance v0, Lla/u;

    .line 30
    .line 31
    const-string v1, "modificationTime"

    .line 32
    .line 33
    const-string v2, "date_modified"

    .line 34
    .line 35
    const-string v3, "MODIFICATION_TIME"

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    invoke-direct {v0, v3, v4, v1, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lla/u;->v:Lla/u;

    .line 42
    .line 43
    new-instance v0, Lla/u;

    .line 44
    .line 45
    const-string v1, "mediaType"

    .line 46
    .line 47
    const-string v2, "media_type"

    .line 48
    .line 49
    const-string v3, "MEDIA_TYPE"

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    invoke-direct {v0, v3, v4, v1, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lla/u;->w:Lla/u;

    .line 56
    .line 57
    new-instance v0, Lla/u;

    .line 58
    .line 59
    const/4 v1, 0x4

    .line 60
    const-string v2, "width"

    .line 61
    .line 62
    const-string v3, "WIDTH"

    .line 63
    .line 64
    invoke-direct {v0, v3, v1, v2, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lla/u;->x:Lla/u;

    .line 68
    .line 69
    new-instance v0, Lla/u;

    .line 70
    .line 71
    const/4 v1, 0x5

    .line 72
    const-string v2, "height"

    .line 73
    .line 74
    const-string v3, "HEIGHT"

    .line 75
    .line 76
    invoke-direct {v0, v3, v1, v2, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lla/u;->y:Lla/u;

    .line 80
    .line 81
    new-instance v0, Lla/u;

    .line 82
    .line 83
    const/4 v1, 0x6

    .line 84
    const-string v2, "duration"

    .line 85
    .line 86
    const-string v3, "DURATION"

    .line 87
    .line 88
    invoke-direct {v0, v3, v1, v2, v2}, Lla/u;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lla/u;->z:Lla/u;

    .line 92
    .line 93
    invoke-static {}, Lla/u;->a()[Lla/u;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lla/u;->A:[Lla/u;

    .line 98
    .line 99
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lla/u;->B:Lkotlin/enums/EnumEntries;

    .line 104
    .line 105
    new-instance v0, Lla/u$a;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-direct {v0, v1}, Lla/u$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Lla/u;->s:Lla/u$a;

    .line 112
    .line 113
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lla/u;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lla/u;->r:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method private static final synthetic a()[Lla/u;
    .locals 7

    .line 1
    sget-object v0, Lla/u;->t:Lla/u;

    .line 2
    .line 3
    sget-object v1, Lla/u;->u:Lla/u;

    .line 4
    .line 5
    sget-object v2, Lla/u;->v:Lla/u;

    .line 6
    .line 7
    sget-object v3, Lla/u;->w:Lla/u;

    .line 8
    .line 9
    sget-object v4, Lla/u;->x:Lla/u;

    .line 10
    .line 11
    sget-object v5, Lla/u;->y:Lla/u;

    .line 12
    .line 13
    sget-object v6, Lla/u;->z:Lla/u;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lla/u;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lla/u;
    .locals 1

    .line 1
    const-class v0, Lla/u;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lla/u;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lla/u;
    .locals 1

    .line 1
    sget-object v0, Lla/u;->A:[Lla/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lla/u;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lla/u;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lla/u;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
