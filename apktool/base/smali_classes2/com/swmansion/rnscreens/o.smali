.class public final Lcom/swmansion/rnscreens/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/U;


# instance fields
.field private final q:Lcom/facebook/react/uimanager/K;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/facebook/react/uimanager/K;->s:Lcom/facebook/react/uimanager/K;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/swmansion/rnscreens/o;->q:Lcom/facebook/react/uimanager/K;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getPointerEvents()Lcom/facebook/react/uimanager/K;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/o;->q:Lcom/facebook/react/uimanager/K;

    .line 2
    .line 3
    return-object v0
.end method
