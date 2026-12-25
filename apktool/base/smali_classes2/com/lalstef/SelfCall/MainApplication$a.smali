.class public final Lcom/lalstef/SelfCall/MainApplication$a;
.super Lcom/facebook/react/defaults/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/lalstef/SelfCall/MainApplication;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final c:Z


# direct methods
.method constructor <init>(Lcom/lalstef/SelfCall/MainApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/defaults/d;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/lalstef/SelfCall/MainApplication$a;->c:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method protected getJSMainModuleName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ".expo/.virtual-metro-entry"

    .line 2
    .line 3
    return-object v0
.end method

.method protected getPackages()Ljava/util/List;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/facebook/react/j;-><init>(Lcom/facebook/react/O;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/facebook/react/j;->a()Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "apply(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method protected j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/lalstef/SelfCall/MainApplication$a;->c:Z

    .line 2
    .line 3
    return v0
.end method
