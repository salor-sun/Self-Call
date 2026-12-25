.class public final Ls6/s$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls6/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/facebook/react/uimanager/A;

.field private final b:Lcom/facebook/react/uimanager/A;

.field private final c:Lcom/facebook/react/uimanager/A;

.field private final d:Lcom/facebook/react/uimanager/A;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/s$c;->a:Lcom/facebook/react/uimanager/A;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/s$c;->b:Lcom/facebook/react/uimanager/A;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/s$c;->c:Lcom/facebook/react/uimanager/A;

    .line 9
    .line 10
    iput-object p4, p0, Ls6/s$c;->d:Lcom/facebook/react/uimanager/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/uimanager/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls6/s$c;->d:Lcom/facebook/react/uimanager/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lcom/facebook/react/uimanager/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls6/s$c;->b:Lcom/facebook/react/uimanager/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lcom/facebook/react/uimanager/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls6/s$c;->c:Lcom/facebook/react/uimanager/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lcom/facebook/react/uimanager/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls6/s$c;->a:Lcom/facebook/react/uimanager/A;

    .line 2
    .line 3
    return-object v0
.end method
