.class final Lo0/d0$g;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/d0;->h2()Lkotlin/jvm/functions/Function2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lo0/d0;

.field final synthetic s:Lab/a;


# direct methods
.method constructor <init>(Lo0/d0;Lab/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 2
    .line 3
    iput-object p2, p0, Lo0/d0$g;->s:Lab/a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(La0/S;Ld0/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo0/d0;->p1()Lo0/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lo0/I;->o()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 14
    .line 15
    invoke-static {v0, p1}, Lo0/d0;->Q1(Lo0/d0;La0/S;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 19
    .line 20
    invoke-static {p1, p2}, Lo0/d0;->R1(Lo0/d0;Ld0/c;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 24
    .line 25
    invoke-static {p1}, Lo0/d0;->N1(Lo0/d0;)Lo0/p0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 30
    .line 31
    invoke-static {}, Lo0/d0;->K1()Lkotlin/jvm/functions/Function1;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Lo0/d0$g;->s:Lab/a;

    .line 36
    .line 37
    invoke-virtual {p1, p2, v0, v1}, Lo0/p0;->h(Lo0/o0;Lkotlin/jvm/functions/Function1;Lab/a;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-static {p1, p2}, Lo0/d0;->S1(Lo0/d0;Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object p1, p0, Lo0/d0$g;->r:Lo0/d0;

    .line 48
    .line 49
    const/4 p2, 0x1

    .line 50
    invoke-static {p1, p2}, Lo0/d0;->S1(Lo0/d0;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, La0/S;

    .line 2
    .line 3
    check-cast p2, Ld0/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo0/d0$g;->a(La0/S;Ld0/c;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
