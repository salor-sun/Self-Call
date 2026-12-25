.class public final enum Lcom/facebook/react/views/virtualview/f;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum r:Lcom/facebook/react/views/virtualview/f;

.field public static final enum s:Lcom/facebook/react/views/virtualview/f;

.field public static final enum t:Lcom/facebook/react/views/virtualview/f;

.field private static final synthetic u:[Lcom/facebook/react/views/virtualview/f;

.field private static final synthetic v:Lkotlin/enums/EnumEntries;


# instance fields
.field private final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/react/views/virtualview/f;

    .line 2
    .line 3
    const-string v1, "Visible"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/react/views/virtualview/f;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 10
    .line 11
    new-instance v0, Lcom/facebook/react/views/virtualview/f;

    .line 12
    .line 13
    const-string v1, "Prerender"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/react/views/virtualview/f;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    .line 20
    .line 21
    new-instance v0, Lcom/facebook/react/views/virtualview/f;

    .line 22
    .line 23
    const-string v1, "Hidden"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/facebook/react/views/virtualview/f;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/facebook/react/views/virtualview/f;->t:Lcom/facebook/react/views/virtualview/f;

    .line 30
    .line 31
    invoke-static {}, Lcom/facebook/react/views/virtualview/f;->a()[Lcom/facebook/react/views/virtualview/f;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/facebook/react/views/virtualview/f;->u:[Lcom/facebook/react/views/virtualview/f;

    .line 36
    .line 37
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/facebook/react/views/virtualview/f;->v:Lkotlin/enums/EnumEntries;

    .line 42
    .line 43
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/facebook/react/views/virtualview/f;->q:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Lcom/facebook/react/views/virtualview/f;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    sget-object v1, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    sget-object v2, Lcom/facebook/react/views/virtualview/f;->t:Lcom/facebook/react/views/virtualview/f;

    filled-new-array {v0, v1, v2}, [Lcom/facebook/react/views/virtualview/f;

    move-result-object v0

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/facebook/react/views/virtualview/f;
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/react/views/virtualview/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/react/views/virtualview/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/facebook/react/views/virtualview/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/views/virtualview/f;->u:[Lcom/facebook/react/views/virtualview/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/facebook/react/views/virtualview/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/views/virtualview/f;->q:I

    .line 2
    .line 3
    return v0
.end method
