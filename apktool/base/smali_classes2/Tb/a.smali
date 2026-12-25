.class public final enum LTb/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum s:LTb/a;

.field public static final enum t:LTb/a;

.field public static final enum u:LTb/a;

.field private static final synthetic v:[LTb/a;

.field private static final synthetic w:Lkotlin/enums/EnumEntries;


# instance fields
.field private final q:Z

.field private final r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LTb/a;

    .line 2
    .line 3
    const/4 v5, 0x3

    .line 4
    const/4 v6, 0x0

    .line 5
    const-string v1, "NO_ARGUMENTS"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct/range {v0 .. v6}, LTb/a;-><init>(Ljava/lang/String;IZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, LTb/a;->s:LTb/a;

    .line 14
    .line 15
    new-instance v1, LTb/a;

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    const/4 v7, 0x0

    .line 19
    const-string v2, "UNLESS_EMPTY"

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x1

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct/range {v1 .. v7}, LTb/a;-><init>(Ljava/lang/String;IZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    .line 26
    .line 27
    sput-object v1, LTb/a;->t:LTb/a;

    .line 28
    .line 29
    new-instance v0, LTb/a;

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    const/4 v2, 0x1

    .line 33
    const-string v3, "ALWAYS_PARENTHESIZED"

    .line 34
    .line 35
    invoke-direct {v0, v3, v1, v2, v2}, LTb/a;-><init>(Ljava/lang/String;IZZ)V

    .line 36
    .line 37
    .line 38
    sput-object v0, LTb/a;->u:LTb/a;

    .line 39
    .line 40
    invoke-static {}, LTb/a;->a()[LTb/a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, LTb/a;->v:[LTb/a;

    .line 45
    .line 46
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, LTb/a;->w:Lkotlin/enums/EnumEntries;

    .line 51
    .line 52
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-boolean p3, p0, LTb/a;->q:Z

    .line 3
    iput-boolean p4, p0, LTb/a;->r:Z

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;IZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move p3, v0

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    move p4, v0

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, LTb/a;-><init>(Ljava/lang/String;IZZ)V

    return-void
.end method

.method private static final synthetic a()[LTb/a;
    .locals 3

    .line 1
    sget-object v0, LTb/a;->s:LTb/a;

    .line 2
    .line 3
    sget-object v1, LTb/a;->t:LTb/a;

    .line 4
    .line 5
    sget-object v2, LTb/a;->u:LTb/a;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [LTb/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LTb/a;
    .locals 1

    .line 1
    const-class v0, LTb/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LTb/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LTb/a;
    .locals 1

    .line 1
    sget-object v0, LTb/a;->v:[LTb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LTb/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LTb/a;->q:Z

    .line 2
    .line 3
    return v0
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LTb/a;->r:Z

    .line 2
    .line 3
    return v0
.end method
