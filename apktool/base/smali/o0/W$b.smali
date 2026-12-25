.class final Lo0/W$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/W;-><init>(Lo0/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lo0/W;


# direct methods
.method constructor <init>(Lo0/W;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/W$b;->r:Lo0/W;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/W$b;->r:Lo0/W;

    .line 2
    .line 3
    invoke-static {v0}, Lo0/W;->Y0(Lo0/W;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo0/W$b;->r:Lo0/W;

    .line 7
    .line 8
    sget-object v1, Lo0/W$b$a;->r:Lo0/W$b$a;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lo0/W;->a0(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lo0/W$b;->r:Lo0/W;

    .line 14
    .line 15
    invoke-virtual {v0}, Lo0/W;->S()Lo0/d0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lo0/d0;->q1()Lm0/t;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Lm0/t;->z()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lo0/W$b;->r:Lo0/W;

    .line 27
    .line 28
    invoke-static {v0}, Lo0/W;->Q0(Lo0/W;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lo0/W$b;->r:Lo0/W;

    .line 32
    .line 33
    sget-object v1, Lo0/W$b$b;->r:Lo0/W$b$b;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lo0/W;->a0(Lkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/W$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
