.class public final Lcom/swmansion/rnscreens/L$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/rnscreens/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/L$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/swmansion/rnscreens/L$a;Lcom/swmansion/rnscreens/A;Lcom/swmansion/rnscreens/s$d;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/L$a;->b(Lcom/swmansion/rnscreens/A;Lcom/swmansion/rnscreens/s$d;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final b(Lcom/swmansion/rnscreens/A;Lcom/swmansion/rnscreens/s$d;)Z
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/swmansion/rnscreens/A;->f()Lcom/swmansion/rnscreens/s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getStackAnimation()Lcom/swmansion/rnscreens/s$d;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v0, 0x21

    .line 14
    .line 15
    if-ge p1, v0, :cond_1

    .line 16
    .line 17
    sget-object p1, Lcom/swmansion/rnscreens/s$d;->t:Lcom/swmansion/rnscreens/s$d;

    .line 18
    .line 19
    if-eq p2, p1, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/swmansion/rnscreens/s$d;->w:Lcom/swmansion/rnscreens/s$d;

    .line 22
    .line 23
    if-eq p2, p1, :cond_1

    .line 24
    .line 25
    sget-object p1, Lcom/swmansion/rnscreens/s$d;->x:Lcom/swmansion/rnscreens/s$d;

    .line 26
    .line 27
    if-eq p2, p1, :cond_1

    .line 28
    .line 29
    sget-object p1, Lcom/swmansion/rnscreens/s$d;->y:Lcom/swmansion/rnscreens/s$d;

    .line 30
    .line 31
    if-ne p2, p1, :cond_2

    .line 32
    .line 33
    :cond_1
    sget-object p1, Lcom/swmansion/rnscreens/s$d;->r:Lcom/swmansion/rnscreens/s$d;

    .line 34
    .line 35
    if-eq p2, p1, :cond_2

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_2
    const/4 p1, 0x0

    .line 40
    return p1
.end method
