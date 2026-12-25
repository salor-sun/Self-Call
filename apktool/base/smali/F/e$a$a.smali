.class public final LF/e$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/e$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LF/l;

.field final synthetic r:Lxc/N;


# direct methods
.method public constructor <init>(LF/l;Lxc/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF/e$a$a;->q:LF/l;

    .line 2
    .line 3
    iput-object p2, p0, LF/e$a$a;->r:Lxc/N;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lw/h;

    .line 2
    .line 3
    instance-of p2, p1, Lw/n;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, LF/e$a$a;->q:LF/l;

    .line 8
    .line 9
    check-cast p1, Lw/n;

    .line 10
    .line 11
    iget-object v0, p0, LF/e$a$a;->r:Lxc/N;

    .line 12
    .line 13
    invoke-virtual {p2, p1, v0}, LF/l;->e(Lw/n;Lxc/N;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of p2, p1, Lw/o;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, LF/e$a$a;->q:LF/l;

    .line 22
    .line 23
    check-cast p1, Lw/o;

    .line 24
    .line 25
    invoke-virtual {p1}, Lw/o;->a()Lw/n;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p2, p1}, LF/l;->g(Lw/n;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of p2, p1, Lw/m;

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, LF/e$a$a;->q:LF/l;

    .line 38
    .line 39
    check-cast p1, Lw/m;

    .line 40
    .line 41
    invoke-virtual {p1}, Lw/m;->a()Lw/n;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p2, p1}, LF/l;->g(Lw/n;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object p2, p0, LF/e$a$a;->q:LF/l;

    .line 50
    .line 51
    iget-object v0, p0, LF/e$a$a;->r:Lxc/N;

    .line 52
    .line 53
    invoke-virtual {p2, p1, v0}, LF/l;->h(Lw/h;Lxc/N;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 57
    .line 58
    return-object p1
.end method
