.class public final enum Lib/q;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum q:Lib/q;

.field public static final enum r:Lib/q;

.field public static final enum s:Lib/q;

.field private static final synthetic t:[Lib/q;

.field private static final synthetic u:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lib/q;

    .line 2
    .line 3
    const-string v1, "INVARIANT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lib/q;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lib/q;->q:Lib/q;

    .line 10
    .line 11
    new-instance v0, Lib/q;

    .line 12
    .line 13
    const-string v1, "IN"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lib/q;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lib/q;->r:Lib/q;

    .line 20
    .line 21
    new-instance v0, Lib/q;

    .line 22
    .line 23
    const-string v1, "OUT"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lib/q;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lib/q;->s:Lib/q;

    .line 30
    .line 31
    invoke-static {}, Lib/q;->a()[Lib/q;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lib/q;->t:[Lib/q;

    .line 36
    .line 37
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lib/q;->u:Lkotlin/enums/EnumEntries;

    .line 42
    .line 43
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

.method private static final synthetic a()[Lib/q;
    .locals 3

    .line 1
    sget-object v0, Lib/q;->q:Lib/q;

    .line 2
    .line 3
    sget-object v1, Lib/q;->r:Lib/q;

    .line 4
    .line 5
    sget-object v2, Lib/q;->s:Lib/q;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lib/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lib/q;
    .locals 1

    .line 1
    const-class v0, Lib/q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lib/q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lib/q;
    .locals 1

    .line 1
    sget-object v0, Lib/q;->t:[Lib/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lib/q;

    .line 8
    .line 9
    return-object v0
.end method
