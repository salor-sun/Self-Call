.class public final Lcom/lalstef/selfcall/panicgesture/a$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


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

    iput-object p1, p0, Lcom/lalstef/selfcall/panicgesture/a$l;->q:Lcom/lalstef/selfcall/panicgesture/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    sget-object v0, Lcom/lalstef/selfcall/panicgesture/PanicGestureService;->u:Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;

    .line 2
    .line 3
    new-instance v1, Lcom/lalstef/selfcall/panicgesture/a$b;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/lalstef/selfcall/panicgesture/a$l;->q:Lcom/lalstef/selfcall/panicgesture/a;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lcom/lalstef/selfcall/panicgesture/a$b;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/lalstef/selfcall/panicgesture/PanicGestureService$a;->g(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/lalstef/selfcall/panicgesture/a$l;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
