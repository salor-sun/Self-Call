.class final enum LE/J;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum q:LE/J;

.field public static final enum r:LE/J;

.field public static final enum s:LE/J;

.field public static final enum t:LE/J;

.field public static final enum u:LE/J;

.field private static final synthetic v:[LE/J;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE/J;

    .line 2
    .line 3
    const-string v1, "TopBar"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LE/J;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LE/J;->q:LE/J;

    .line 10
    .line 11
    new-instance v0, LE/J;

    .line 12
    .line 13
    const-string v1, "MainContent"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LE/J;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LE/J;->r:LE/J;

    .line 20
    .line 21
    new-instance v0, LE/J;

    .line 22
    .line 23
    const-string v1, "Snackbar"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LE/J;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LE/J;->s:LE/J;

    .line 30
    .line 31
    new-instance v0, LE/J;

    .line 32
    .line 33
    const-string v1, "Fab"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LE/J;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LE/J;->t:LE/J;

    .line 40
    .line 41
    new-instance v0, LE/J;

    .line 42
    .line 43
    const-string v1, "BottomBar"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LE/J;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LE/J;->u:LE/J;

    .line 50
    .line 51
    invoke-static {}, LE/J;->a()[LE/J;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, LE/J;->v:[LE/J;

    .line 56
    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final synthetic a()[LE/J;
    .locals 5

    .line 1
    sget-object v0, LE/J;->q:LE/J;

    .line 2
    .line 3
    sget-object v1, LE/J;->r:LE/J;

    .line 4
    .line 5
    sget-object v2, LE/J;->s:LE/J;

    .line 6
    .line 7
    sget-object v3, LE/J;->t:LE/J;

    .line 8
    .line 9
    sget-object v4, LE/J;->u:LE/J;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LE/J;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LE/J;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-class v0, LE/J;

    .line 7
    .line 8
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LE/J;

    .line 13
    .line 14
    return-object p0
.end method

.method public static values()[LE/J;
    .locals 2

    .line 1
    sget-object v0, LE/J;->v:[LE/J;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [LE/J;

    .line 9
    .line 10
    return-object v0
.end method
