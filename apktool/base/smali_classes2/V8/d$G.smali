.class public final LV8/d$G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LV8/d;


# direct methods
.method public constructor <init>(LV8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$G;->q:LV8/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-object v0, p0, LV8/d$G;->q:LV8/d;

    .line 16
    .line 17
    invoke-static {v0, p1}, LV8/d;->F(LV8/d;Z)V

    .line 18
    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, LV8/d$G;->q:LV8/d;

    .line 23
    .line 24
    invoke-static {p1}, LV8/d;->B(LV8/d;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LV8/d$G;->q:LV8/d;

    .line 28
    .line 29
    new-instance v0, LV8/d$c;

    .line 30
    .line 31
    invoke-direct {v0, p1}, LV8/d$c;-><init>(LV8/d;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v0}, LV8/d;->D(LV8/d;Lab/a;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 38
    .line 39
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV8/d$G;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
