.class Ln8/m$i;
.super Lk8/q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln8/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lk8/q;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls8/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln8/m$i;->e(Ls8/a;)Lm8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Ls8/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lm8/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ln8/m$i;->f(Ls8/c;Lm8/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Ls8/a;)Lm8/g;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ls8/a;->x0()Ls8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ls8/b;->y:Ls8/b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ls8/a;->o0()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance v0, Lm8/g;

    .line 15
    .line 16
    invoke-virtual {p1}, Ls8/a;->r0()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {v0, p1}, Lm8/g;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public f(Ls8/c;Lm8/g;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Ls8/c;->B0(Ljava/lang/Number;)Ls8/c;

    .line 2
    .line 3
    .line 4
    return-void
.end method
