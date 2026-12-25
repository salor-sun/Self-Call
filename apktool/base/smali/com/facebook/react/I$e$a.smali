.class Lcom/facebook/react/I$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM5/e$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/I$e;->onSetPausedInDebuggerMessage(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/I;

.field final synthetic b:Lcom/facebook/react/I$e;


# direct methods
.method constructor <init>(Lcom/facebook/react/I$e;Lcom/facebook/react/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/I$e$a;->b:Lcom/facebook/react/I$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/react/I$e$a;->a:Lcom/facebook/react/I;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/facebook/react/I$e$a;->a:Lcom/facebook/react/I;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/facebook/react/I;->k(Lcom/facebook/react/I;)Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/facebook/react/I$e$a;->a:Lcom/facebook/react/I;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/facebook/react/I;->k(Lcom/facebook/react/I;)Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget;->sendDebuggerResumeCommand()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
