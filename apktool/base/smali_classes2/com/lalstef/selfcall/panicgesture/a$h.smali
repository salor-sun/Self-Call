.class public final Lcom/lalstef/selfcall/panicgesture/a$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/lalstef/selfcall/panicgesture/a;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lcom/lalstef/selfcall/panicgesture/a;


# direct methods
.method public constructor <init>(Lcom/lalstef/selfcall/panicgesture/a;)V
    .locals 0

    iput-object p1, p0, Lcom/lalstef/selfcall/panicgesture/a$h;->q:Lcom/lalstef/selfcall/panicgesture/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    iget-object v0, p0, Lcom/lalstef/selfcall/panicgesture/a$h;->q:Lcom/lalstef/selfcall/panicgesture/a;

    .line 16
    .line 17
    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v1, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 28
    .line 29
    invoke-virtual {v1, v0, p1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->h(Landroid/content/Context;Z)V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/lalstef/selfcall/panicgesture/a$h;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
