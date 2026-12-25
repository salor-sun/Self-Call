.class public final Lka/g$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lka/g;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lka/g;


# direct methods
.method public constructor <init>(Lka/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lka/g$d;->q:Lka/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lka/g$d;->q:Lka/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lka/g$d;->q:Lka/g;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lka/g;->s(Lka/g;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lka/g$d;->q:Lka/g;

    .line 19
    .line 20
    new-instance v1, Lka/g$a;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lka/g$a;-><init>(Lka/g;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, Lka/g;->r(Lka/g;Lab/a;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lka/i;->a:Lka/i;

    .line 29
    .line 30
    iget-object v1, p0, Lka/g$d;->q:Lka/g;

    .line 31
    .line 32
    invoke-static {v1}, Lka/g;->p(Lka/g;)Lab/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lka/i;->c(Lab/a;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lka/g$d;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
