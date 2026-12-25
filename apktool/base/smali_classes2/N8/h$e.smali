.class final LN8/h$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:LN8/h;

.field final synthetic r:LN8/h$b;

.field final synthetic s:LN8/m;


# direct methods
.method constructor <init>(LN8/h;LN8/h$b;LN8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/h$e;->q:LN8/h;

    .line 2
    .line 3
    iput-object p2, p0, LN8/h$e;->r:LN8/h$b;

    .line 4
    .line 5
    iput-object p3, p0, LN8/h$e;->s:LN8/m;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;Lab/a;)V
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "beforeResume"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LN8/h$e;->q:LN8/h;

    .line 12
    .line 13
    iget-object v1, p0, LN8/h$e;->r:LN8/h$b;

    .line 14
    .line 15
    invoke-static {v0, v1, p2}, LN8/h;->c(LN8/h;LN8/h$b;Lab/a;)LN8/h$a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, LN8/h$a;->a()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LN8/h$e;->s:LN8/m;

    .line 26
    .line 27
    invoke-virtual {p2}, LN8/h$a;->b()Ljava/lang/Throwable;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-nez p2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object p1, p2

    .line 35
    :goto_0
    invoke-virtual {v0, p1}, LN8/m;->e(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    check-cast p2, Lab/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LN8/h$e;->a(Ljava/lang/Throwable;Lab/a;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
