.class public final Lib/p$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lib/p;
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
    invoke-direct {p0}, Lib/p$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lib/n;)Lib/p;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lib/p;

    .line 7
    .line 8
    sget-object v1, Lib/q;->r:Lib/q;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lib/p;-><init>(Lib/q;Lib/n;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final b(Lib/n;)Lib/p;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lib/p;

    .line 7
    .line 8
    sget-object v1, Lib/q;->s:Lib/q;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lib/p;-><init>(Lib/q;Lib/n;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final c()Lib/p;
    .locals 1

    .line 1
    sget-object v0, Lib/p;->d:Lib/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d(Lib/n;)Lib/p;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lib/p;

    .line 7
    .line 8
    sget-object v1, Lib/q;->q:Lib/q;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lib/p;-><init>(Lib/q;Lib/n;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
