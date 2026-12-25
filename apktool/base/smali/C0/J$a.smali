.class final enum LC0/J$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC0/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "a"
.end annotation


# static fields
.field public static final enum q:LC0/J$a;

.field public static final enum r:LC0/J$a;

.field public static final enum s:LC0/J$a;

.field public static final enum t:LC0/J$a;

.field private static final synthetic u:[LC0/J$a;

.field private static final synthetic v:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LC0/J$a;

    .line 2
    .line 3
    const-string v1, "StartInput"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LC0/J$a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LC0/J$a;->q:LC0/J$a;

    .line 10
    .line 11
    new-instance v0, LC0/J$a;

    .line 12
    .line 13
    const-string v1, "StopInput"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LC0/J$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LC0/J$a;->r:LC0/J$a;

    .line 20
    .line 21
    new-instance v0, LC0/J$a;

    .line 22
    .line 23
    const-string v1, "ShowKeyboard"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LC0/J$a;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LC0/J$a;->s:LC0/J$a;

    .line 30
    .line 31
    new-instance v0, LC0/J$a;

    .line 32
    .line 33
    const-string v1, "HideKeyboard"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LC0/J$a;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LC0/J$a;->t:LC0/J$a;

    .line 40
    .line 41
    invoke-static {}, LC0/J$a;->a()[LC0/J$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LC0/J$a;->u:[LC0/J$a;

    .line 46
    .line 47
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LC0/J$a;->v:Lkotlin/enums/EnumEntries;

    .line 52
    .line 53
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

.method private static final synthetic a()[LC0/J$a;
    .locals 4

    .line 1
    sget-object v0, LC0/J$a;->q:LC0/J$a;

    .line 2
    .line 3
    sget-object v1, LC0/J$a;->r:LC0/J$a;

    .line 4
    .line 5
    sget-object v2, LC0/J$a;->s:LC0/J$a;

    .line 6
    .line 7
    sget-object v3, LC0/J$a;->t:LC0/J$a;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LC0/J$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LC0/J$a;
    .locals 1

    .line 1
    const-class v0, LC0/J$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LC0/J$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LC0/J$a;
    .locals 1

    .line 1
    sget-object v0, LC0/J$a;->u:[LC0/J$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LC0/J$a;

    .line 8
    .line 9
    return-object v0
.end method
