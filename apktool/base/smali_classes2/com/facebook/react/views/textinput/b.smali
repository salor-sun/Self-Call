.class public final Lcom/facebook/react/views/textinput/b;
.super Lp6/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/textinput/b$a;
    }
.end annotation


# static fields
.field public static final k:Lcom/facebook/react/views/textinput/b$a;


# instance fields
.field private final i:F

.field private final j:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/facebook/react/views/textinput/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/react/views/textinput/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/facebook/react/views/textinput/b;->k:Lcom/facebook/react/views/textinput/b$a;

    return-void
.end method

.method public constructor <init>(IIFF)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lp6/d;-><init>(II)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/facebook/react/views/textinput/b;->i:F

    .line 5
    .line 6
    iput p4, p0, Lcom/facebook/react/views/textinput/b;->j:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "topContentSizeChange"

    .line 2
    .line 3
    return-object v0
.end method

.method protected l()Lcom/facebook/react/bridge/WritableMap;
    .locals 6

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
    new-instance v2, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 13
    .line 14
    .line 15
    iget v3, p0, Lcom/facebook/react/views/textinput/b;->i:F

    .line 16
    .line 17
    float-to-double v3, v3

    .line 18
    const-string v5, "width"

    .line 19
    .line 20
    invoke-virtual {v2, v5, v3, v4}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 21
    .line 22
    .line 23
    iget v3, p0, Lcom/facebook/react/views/textinput/b;->j:F

    .line 24
    .line 25
    float-to-double v3, v3

    .line 26
    const-string v5, "height"

    .line 27
    .line 28
    invoke-virtual {v2, v5, v3, v4}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "contentSize"

    .line 39
    .line 40
    invoke-interface {v2, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "target"

    .line 44
    .line 45
    invoke-virtual {p0}, Lp6/d;->p()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-interface {v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    return-object v2
.end method
