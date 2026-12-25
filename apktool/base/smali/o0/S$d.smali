.class final Lo0/S$d;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/S;->d1(Lo0/s0;JJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lo0/S;

.field final synthetic s:J

.field final synthetic t:J

.field final synthetic u:Lo0/s0;


# direct methods
.method constructor <init>(Lo0/S;JJLo0/s0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/S$d;->r:Lo0/S;

    .line 2
    .line 3
    iput-wide p2, p0, Lo0/S$d;->s:J

    .line 4
    .line 5
    iput-wide p4, p0, Lo0/S$d;->t:J

    .line 6
    .line 7
    iput-object p6, p0, Lo0/S$d;->u:Lo0/s0;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/S$d;->r:Lo0/S;

    .line 2
    .line 3
    invoke-static {v0}, Lo0/S;->Y0(Lo0/S;)Lo0/S$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lo0/S$c;->o(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo0/S$d;->r:Lo0/S;

    .line 12
    .line 13
    invoke-static {v0}, Lo0/S;->Y0(Lo0/S;)Lo0/S$c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-wide v1, p0, Lo0/S$d;->s:J

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Lo0/S$c;->y(J)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lo0/S$d;->r:Lo0/S;

    .line 23
    .line 24
    invoke-static {v0}, Lo0/S;->Y0(Lo0/S;)Lo0/S$c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-wide v1, p0, Lo0/S$d;->t:J

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Lo0/S$c;->z(J)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lo0/S$d;->u:Lo0/s0;

    .line 34
    .line 35
    invoke-virtual {v0}, Lo0/s0;->b()Lm0/t;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Lm0/t;->A()Lkotlin/jvm/functions/Function1;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    iget-object v1, p0, Lo0/S$d;->r:Lo0/S;

    .line 46
    .line 47
    invoke-static {v1}, Lo0/S;->Y0(Lo0/S;)Lo0/S$c;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/S$d;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
