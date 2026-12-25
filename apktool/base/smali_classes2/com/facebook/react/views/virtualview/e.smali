.class public final Lcom/facebook/react/views/virtualview/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/views/virtualview/a;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Lcom/facebook/react/uimanager/events/EventDispatcher;


# direct methods
.method public constructor <init>(IILcom/facebook/react/uimanager/events/EventDispatcher;)V
    .locals 1

    .line 1
    const-string v0, "dispatcher"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/facebook/react/views/virtualview/e;->a:I

    .line 10
    .line 11
    iput p2, p0, Lcom/facebook/react/views/virtualview/e;->b:I

    .line 12
    .line 13
    iput-object p3, p0, Lcom/facebook/react/views/virtualview/e;->c:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/react/views/virtualview/f;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V
    .locals 8

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetRect"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "thresholdRect"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/e;->c:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 17
    .line 18
    new-instance v1, Lcom/facebook/react/views/virtualview/g;

    .line 19
    .line 20
    iget v2, p0, Lcom/facebook/react/views/virtualview/e;->b:I

    .line 21
    .line 22
    iget v3, p0, Lcom/facebook/react/views/virtualview/e;->a:I

    .line 23
    .line 24
    move-object v4, p1

    .line 25
    move-object v5, p2

    .line 26
    move-object v6, p3

    .line 27
    move v7, p4

    .line 28
    invoke-direct/range {v1 .. v7}, Lcom/facebook/react/views/virtualview/g;-><init>(IILcom/facebook/react/views/virtualview/f;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->d(Lp6/d;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
