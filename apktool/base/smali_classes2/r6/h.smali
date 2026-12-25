.class public final enum Lr6/h;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/h$a;
    }
.end annotation


# static fields
.field public static final q:Lr6/h$a;

.field public static final enum r:Lr6/h;

.field public static final enum s:Lr6/h;

.field public static final enum t:Lr6/h;

.field private static final synthetic u:[Lr6/h;

.field private static final synthetic v:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lr6/h;

    .line 2
    .line 3
    const-string v1, "CREATE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lr6/h;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lr6/h;->r:Lr6/h;

    .line 10
    .line 11
    new-instance v0, Lr6/h;

    .line 12
    .line 13
    const-string v1, "UPDATE"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lr6/h;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lr6/h;->s:Lr6/h;

    .line 20
    .line 21
    new-instance v0, Lr6/h;

    .line 22
    .line 23
    const-string v1, "DELETE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lr6/h;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lr6/h;->t:Lr6/h;

    .line 30
    .line 31
    invoke-static {}, Lr6/h;->a()[Lr6/h;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lr6/h;->u:[Lr6/h;

    .line 36
    .line 37
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lr6/h;->v:Lkotlin/enums/EnumEntries;

    .line 42
    .line 43
    new-instance v0, Lr6/h$a;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lr6/h$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lr6/h;->q:Lr6/h$a;

    .line 50
    .line 51
    const-string v0, "LayoutAnimationType"

    .line 52
    .line 53
    sget-object v1, LG5/a;->r:LG5/a;

    .line 54
    .line 55
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 56
    .line 57
    .line 58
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

.method private static final synthetic a()[Lr6/h;
    .locals 3

    .line 1
    sget-object v0, Lr6/h;->r:Lr6/h;

    .line 2
    .line 3
    sget-object v1, Lr6/h;->s:Lr6/h;

    .line 4
    .line 5
    sget-object v2, Lr6/h;->t:Lr6/h;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lr6/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr6/h;
    .locals 1

    .line 1
    const-class v0, Lr6/h;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lr6/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lr6/h;
    .locals 1

    .line 1
    sget-object v0, Lr6/h;->u:[Lr6/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lr6/h;

    .line 8
    .line 9
    return-object v0
.end method
