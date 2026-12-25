.class public final LC8/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/U;


# instance fields
.field private final q:LC8/b;


# direct methods
.method public constructor <init>(LC8/b;)V
    .locals 1

    .line 1
    const-string v0, "dimmingView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC8/f;->q:LC8/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getPointerEvents()Lcom/facebook/react/uimanager/K;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/f;->q:LC8/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LC8/b;->getBlockGestures$react_native_screens_release()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/facebook/react/uimanager/K;->u:Lcom/facebook/react/uimanager/K;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Lcom/facebook/react/uimanager/K;->r:Lcom/facebook/react/uimanager/K;

    .line 13
    .line 14
    return-object v0
.end method
