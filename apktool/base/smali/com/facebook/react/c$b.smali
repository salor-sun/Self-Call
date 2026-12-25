.class public final Lcom/facebook/react/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/L0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/c;->createUIManager(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/uimanager/UIManagerModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/c;


# direct methods
.method constructor <init>(Lcom/facebook/react/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/c$b;->a:Lcom/facebook/react/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/c$b;->a:Lcom/facebook/react/c;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/facebook/react/c;->f(Lcom/facebook/react/c;)Lcom/facebook/react/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/I;->J()Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getViewManagerNames(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public b(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;
    .locals 1

    .line 1
    const-string v0, "viewManagerName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/c$b;->a:Lcom/facebook/react/c;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/facebook/react/c;->f(Lcom/facebook/react/c;)Lcom/facebook/react/I;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Lcom/facebook/react/I;->A(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
