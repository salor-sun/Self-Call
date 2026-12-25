.class LQ1/u$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ1/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ1/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(LD1/v;)I
    .locals 0

    .line 1
    iget-object p1, p1, LD1/v;->s:LD1/p;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method public d(Landroid/os/Looper;LM1/K1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public e(LQ1/t$a;LD1/v;)LQ1/m;
    .locals 2

    .line 1
    iget-object p1, p2, LD1/v;->s:LD1/p;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    new-instance p1, LQ1/z;

    .line 8
    .line 9
    new-instance p2, LQ1/m$a;

    .line 10
    .line 11
    new-instance v0, LQ1/O;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, LQ1/O;-><init>(I)V

    .line 15
    .line 16
    .line 17
    const/16 v1, 0x1771

    .line 18
    .line 19
    invoke-direct {p2, v0, v1}, LQ1/m$a;-><init>(Ljava/lang/Throwable;I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, p2}, LQ1/z;-><init>(LQ1/m$a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method
