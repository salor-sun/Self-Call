.class final LN8/h$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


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


# direct methods
.method constructor <init>(LN8/h;LN8/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/h$c;->q:LN8/h;

    .line 2
    .line 3
    iput-object p2, p0, LN8/h$c;->r:LN8/h$b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Boolean;
    .locals 2

    .line 1
    iget-object v0, p0, LN8/h$c;->q:LN8/h;

    .line 2
    .line 3
    iget-object v1, p0, LN8/h$c;->r:LN8/h$b;

    .line 4
    .line 5
    invoke-static {v0, v1}, LN8/h;->d(LN8/h;LN8/h$b;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LN8/h$c;->a()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
