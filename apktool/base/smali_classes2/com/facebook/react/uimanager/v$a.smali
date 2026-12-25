.class Lcom/facebook/react/uimanager/v$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/uimanager/v;->n(Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:Landroid/view/MotionEvent;

.field final synthetic r:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field final synthetic s:Z

.field final synthetic t:Lcom/facebook/react/uimanager/v;


# direct methods
.method constructor <init>(Lcom/facebook/react/uimanager/v;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/uimanager/v$a;->t:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/react/uimanager/v$a;->q:Landroid/view/MotionEvent;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/react/uimanager/v$a;->r:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/facebook/react/uimanager/v$a;->s:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public doFrame(J)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/facebook/react/uimanager/v$a;->t:Lcom/facebook/react/uimanager/v;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/facebook/react/uimanager/v;->a(Lcom/facebook/react/uimanager/v;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    iget-object v0, p0, Lcom/facebook/react/uimanager/v$a;->q:Landroid/view/MotionEvent;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getEventTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    cmp-long p1, p1, v0

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/facebook/react/uimanager/v$a;->t:Lcom/facebook/react/uimanager/v;

    .line 18
    .line 19
    iget-object p2, p0, Lcom/facebook/react/uimanager/v$a;->q:Landroid/view/MotionEvent;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/facebook/react/uimanager/v$a;->r:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/facebook/react/uimanager/v$a;->s:Z

    .line 24
    .line 25
    invoke-static {p1, p2, v0, v1}, Lcom/facebook/react/uimanager/v;->c(Lcom/facebook/react/uimanager/v;Landroid/view/MotionEvent;Lcom/facebook/react/uimanager/events/EventDispatcher;Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/uimanager/v$a;->t:Lcom/facebook/react/uimanager/v;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-static {p1, p2}, Lcom/facebook/react/uimanager/v;->b(Lcom/facebook/react/uimanager/v;Z)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
