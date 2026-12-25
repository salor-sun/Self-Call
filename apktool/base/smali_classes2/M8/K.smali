.class public final enum LM8/K;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/K$a;
    }
.end annotation


# static fields
.field public static final r:LM8/K$a;

.field public static final enum s:LM8/K;

.field public static final enum t:LM8/K;

.field private static final synthetic u:[LM8/K;

.field private static final synthetic v:Lkotlin/enums/EnumEntries;


# instance fields
.field private final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LM8/K;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "no-action-needed"

    .line 5
    .line 6
    const-string v3, "NoActionNeeded"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LM8/K;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LM8/K;->s:LM8/K;

    .line 12
    .line 13
    new-instance v0, LM8/K;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "subscription-status-updated"

    .line 17
    .line 18
    const-string v3, "SubscriptionStatusUpdated"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LM8/K;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LM8/K;->t:LM8/K;

    .line 24
    .line 25
    invoke-static {}, LM8/K;->a()[LM8/K;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LM8/K;->u:[LM8/K;

    .line 30
    .line 31
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LM8/K;->v:Lkotlin/enums/EnumEntries;

    .line 36
    .line 37
    new-instance v0, LM8/K$a;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, v1}, LM8/K$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    .line 42
    .line 43
    sput-object v0, LM8/K;->r:LM8/K$a;

    .line 44
    .line 45
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LM8/K;->q:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[LM8/K;
    .locals 2

    .line 1
    sget-object v0, LM8/K;->s:LM8/K;

    .line 2
    .line 3
    sget-object v1, LM8/K;->t:LM8/K;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [LM8/K;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LM8/K;
    .locals 1

    .line 1
    const-class v0, LM8/K;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM8/K;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LM8/K;
    .locals 1

    .line 1
    sget-object v0, LM8/K;->u:[LM8/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LM8/K;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/K;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
