.class public final Lcom/facebook/react/uimanager/R0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/facebook/react/uimanager/R0;

.field private static final b:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/R0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/uimanager/R0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/facebook/react/uimanager/R0;->a:Lcom/facebook/react/uimanager/R0;

    .line 7
    .line 8
    const-string v0, "YogaNodePool"

    .line 9
    .line 10
    sget-object v1, LG5/a;->r:LG5/a;

    .line 11
    .line 12
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LMa/m;->q:LMa/m;

    .line 16
    .line 17
    new-instance v1, Lcom/facebook/react/uimanager/Q0;

    .line 18
    .line 19
    invoke-direct {v1}, Lcom/facebook/react/uimanager/Q0;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/facebook/react/uimanager/R0;->b:Lkotlin/Lazy;

    .line 27
    .line 28
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()LE5/b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/uimanager/R0;->d()LE5/b;

    move-result-object v0

    return-object v0
.end method

.method public static final b()LE5/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/R0;->a:Lcom/facebook/react/uimanager/R0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/uimanager/R0;->c()LE5/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final c()LE5/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/R0;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE5/b;

    .line 8
    .line 9
    return-object v0
.end method

.method private static final d()LE5/b;
    .locals 2

    .line 1
    new-instance v0, LE5/b;

    .line 2
    .line 3
    const/16 v1, 0x400

    .line 4
    .line 5
    invoke-direct {v0, v1}, LE5/b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
