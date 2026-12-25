.class public final Lcom/facebook/react/uimanager/I;
.super Lp6/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/I$a;
    }
.end annotation


# static fields
.field public static final m:Lcom/facebook/react/uimanager/I$a;

.field private static final n:Lf1/f;


# instance fields
.field private i:I

.field private j:I

.field private k:I

.field private l:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/I$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/I$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/uimanager/I;->m:Lcom/facebook/react/uimanager/I$a;

    .line 8
    .line 9
    const-string v0, "OnLayoutEvent"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lf1/f;

    .line 17
    .line 18
    const/16 v1, 0x14

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lf1/f;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/facebook/react/uimanager/I;->n:Lf1/f;

    .line 24
    .line 25
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lp6/d;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/I;-><init>()V

    return-void
.end method

.method public static final A(IIIIII)Lcom/facebook/react/uimanager/I;
    .locals 7

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/I;->m:Lcom/facebook/react/uimanager/I$a;

    move v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    invoke-virtual/range {v0 .. v6}, Lcom/facebook/react/uimanager/I$a;->a(IIIIII)Lcom/facebook/react/uimanager/I;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic y()Lf1/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/I;->n:Lf1/f;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "topLayout"

    .line 2
    .line 3
    return-object v0
.end method

.method protected l()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "createMap(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 13
    .line 14
    .line 15
    iget v2, p0, Lcom/facebook/react/uimanager/I;->i:I

    .line 16
    .line 17
    int-to-float v2, v2

    .line 18
    invoke-static {v2}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    float-to-double v2, v2

    .line 23
    const-string v4, "x"

    .line 24
    .line 25
    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 26
    .line 27
    .line 28
    iget v2, p0, Lcom/facebook/react/uimanager/I;->j:I

    .line 29
    .line 30
    int-to-float v2, v2

    .line 31
    invoke-static {v2}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    float-to-double v2, v2

    .line 36
    const-string v4, "y"

    .line 37
    .line 38
    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 39
    .line 40
    .line 41
    iget v2, p0, Lcom/facebook/react/uimanager/I;->k:I

    .line 42
    .line 43
    int-to-float v2, v2

    .line 44
    invoke-static {v2}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    float-to-double v2, v2

    .line 49
    const-string v4, "width"

    .line 50
    .line 51
    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 52
    .line 53
    .line 54
    iget v2, p0, Lcom/facebook/react/uimanager/I;->l:I

    .line 55
    .line 56
    int-to-float v2, v2

    .line 57
    invoke-static {v2}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    float-to-double v2, v2

    .line 62
    const-string v4, "height"

    .line 63
    .line 64
    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-string v2, "layout"

    .line 72
    .line 73
    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 74
    .line 75
    .line 76
    const-string v0, "target"

    .line 77
    .line 78
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    const-string v0, "apply(...)"

    .line 86
    .line 87
    invoke-static {v1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-object v1
.end method

.method public x()V
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/I;->n:Lf1/f;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lf1/f;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected final z(IIIIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lp6/d;->q(II)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/facebook/react/uimanager/I;->i:I

    .line 5
    .line 6
    iput p4, p0, Lcom/facebook/react/uimanager/I;->j:I

    .line 7
    .line 8
    iput p5, p0, Lcom/facebook/react/uimanager/I;->k:I

    .line 9
    .line 10
    iput p6, p0, Lcom/facebook/react/uimanager/I;->l:I

    .line 11
    .line 12
    return-void
.end method
