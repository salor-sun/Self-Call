.class public final enum LTb/C;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum q:LTb/C;

.field public static final enum r:LTb/C;

.field public static final enum s:LTb/C;

.field private static final synthetic t:[LTb/C;

.field private static final synthetic u:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LTb/C;

    .line 2
    .line 3
    const-string v1, "RENDER_OVERRIDE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LTb/C;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LTb/C;->q:LTb/C;

    .line 10
    .line 11
    new-instance v0, LTb/C;

    .line 12
    .line 13
    const-string v1, "RENDER_OPEN"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LTb/C;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LTb/C;->r:LTb/C;

    .line 20
    .line 21
    new-instance v0, LTb/C;

    .line 22
    .line 23
    const-string v1, "RENDER_OPEN_OVERRIDE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LTb/C;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LTb/C;->s:LTb/C;

    .line 30
    .line 31
    invoke-static {}, LTb/C;->a()[LTb/C;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LTb/C;->t:[LTb/C;

    .line 36
    .line 37
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, LTb/C;->u:Lkotlin/enums/EnumEntries;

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

.method private static final synthetic a()[LTb/C;
    .locals 3

    .line 1
    sget-object v0, LTb/C;->q:LTb/C;

    .line 2
    .line 3
    sget-object v1, LTb/C;->r:LTb/C;

    .line 4
    .line 5
    sget-object v2, LTb/C;->s:LTb/C;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [LTb/C;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LTb/C;
    .locals 1

    .line 1
    const-class v0, LTb/C;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LTb/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LTb/C;
    .locals 1

    .line 1
    sget-object v0, LTb/C;->t:[LTb/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LTb/C;

    .line 8
    .line 9
    return-object v0
.end method
