.class LR2/H4$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/util/concurrent/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR2/H4;->I0(LD1/A;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LR2/c3$g;

.field final synthetic b:Z

.field final synthetic c:LR2/H4;


# direct methods
.method constructor <init>(LR2/H4;LR2/c3$g;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/H4$a;->c:LR2/H4;

    .line 2
    .line 3
    iput-object p2, p0, LR2/H4$a;->a:LR2/c3$g;

    .line 4
    .line 5
    iput-boolean p3, p0, LR2/H4$a;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic c(LR2/H4$a;LR2/c3$i;ZLR2/c3$g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/H4$a;->c:LR2/H4;

    .line 2
    .line 3
    invoke-static {v0}, LR2/H4;->r0(LR2/H4;)LR2/D3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/D3;->j0()LR2/I6;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p1}, LR2/G6;->i(LD1/N;LR2/c3$i;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LR2/I6;->c()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne p1, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, LR2/I6;->i1()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x4

    .line 26
    if-ne p1, v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, LR2/I6;->j1()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, LR2/I6;->h1()V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object p0, p0, LR2/H4$a;->c:LR2/H4;

    .line 37
    .line 38
    invoke-static {p0}, LR2/H4;->r0(LR2/H4;)LR2/D3;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance p1, LD1/N$b$a;

    .line 43
    .line 44
    invoke-direct {p1}, LD1/N$b$a;-><init>()V

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x1f

    .line 48
    .line 49
    const/4 v2, 0x2

    .line 50
    filled-new-array {v0, v2}, [I

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1, v0}, LD1/N$b$a;->c([I)LD1/N$b$a;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1, v1, p2}, LD1/N$b$a;->e(IZ)LD1/N$b$a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, LD1/N$b$a;->f()LD1/N$b;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p0, p3, p1}, LR2/D3;->F0(LR2/c3$g;LD1/N$b;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LR2/c3$i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LR2/H4$a;->d(LR2/c3$i;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(LR2/c3$i;)V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/H4$a;->c:LR2/H4;

    .line 2
    .line 3
    invoke-static {v0}, LR2/H4;->r0(LR2/H4;)LR2/D3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/D3;->X()Landroid/os/Handler;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LR2/H4$a;->c:LR2/H4;

    .line 12
    .line 13
    invoke-static {v1}, LR2/H4;->r0(LR2/H4;)LR2/D3;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, LR2/H4$a;->a:LR2/c3$g;

    .line 18
    .line 19
    iget-boolean v3, p0, LR2/H4$a;->b:Z

    .line 20
    .line 21
    new-instance v4, LR2/G4;

    .line 22
    .line 23
    invoke-direct {v4, p0, p1, v3, v2}, LR2/G4;-><init>(LR2/H4$a;LR2/c3$i;ZLR2/c3$g;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2, v4}, LR2/D3;->L(LR2/c3$g;Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0, p1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method
