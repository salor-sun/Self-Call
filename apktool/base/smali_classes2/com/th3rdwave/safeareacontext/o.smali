.class public final enum Lcom/th3rdwave/safeareacontext/o;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum q:Lcom/th3rdwave/safeareacontext/o;

.field public static final enum r:Lcom/th3rdwave/safeareacontext/o;

.field private static final synthetic s:[Lcom/th3rdwave/safeareacontext/o;

.field private static final synthetic t:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/th3rdwave/safeareacontext/o;

    .line 2
    .line 3
    const-string v1, "PADDING"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/th3rdwave/safeareacontext/o;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/th3rdwave/safeareacontext/o;->q:Lcom/th3rdwave/safeareacontext/o;

    .line 10
    .line 11
    new-instance v0, Lcom/th3rdwave/safeareacontext/o;

    .line 12
    .line 13
    const-string v1, "MARGIN"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/th3rdwave/safeareacontext/o;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/th3rdwave/safeareacontext/o;->r:Lcom/th3rdwave/safeareacontext/o;

    .line 20
    .line 21
    invoke-static {}, Lcom/th3rdwave/safeareacontext/o;->a()[Lcom/th3rdwave/safeareacontext/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/th3rdwave/safeareacontext/o;->s:[Lcom/th3rdwave/safeareacontext/o;

    .line 26
    .line 27
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/th3rdwave/safeareacontext/o;->t:Lkotlin/enums/EnumEntries;

    .line 32
    .line 33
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

.method private static final synthetic a()[Lcom/th3rdwave/safeareacontext/o;
    .locals 2

    .line 1
    sget-object v0, Lcom/th3rdwave/safeareacontext/o;->q:Lcom/th3rdwave/safeareacontext/o;

    sget-object v1, Lcom/th3rdwave/safeareacontext/o;->r:Lcom/th3rdwave/safeareacontext/o;

    filled-new-array {v0, v1}, [Lcom/th3rdwave/safeareacontext/o;

    move-result-object v0

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/th3rdwave/safeareacontext/o;
    .locals 1

    .line 1
    const-class v0, Lcom/th3rdwave/safeareacontext/o;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/th3rdwave/safeareacontext/o;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/th3rdwave/safeareacontext/o;
    .locals 1

    .line 1
    sget-object v0, Lcom/th3rdwave/safeareacontext/o;->s:[Lcom/th3rdwave/safeareacontext/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/th3rdwave/safeareacontext/o;

    .line 8
    .line 9
    return-object v0
.end method
