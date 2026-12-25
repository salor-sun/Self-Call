.class final Lcom/facebook/react/uimanager/v0$t;
.super Lcom/facebook/react/uimanager/v0$v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/v0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "t"
.end annotation


# instance fields
.field private final c:Lcom/facebook/react/uimanager/Z;

.field final synthetic d:Lcom/facebook/react/uimanager/v0;


# direct methods
.method private constructor <init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/uimanager/Z;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/uimanager/v0$t;->d:Lcom/facebook/react/uimanager/v0;

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/v0$v;-><init>(Lcom/facebook/react/uimanager/v0;I)V

    .line 4
    iput-object p3, p0, Lcom/facebook/react/uimanager/v0$t;->c:Lcom/facebook/react/uimanager/Z;

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/uimanager/Z;Lcom/facebook/react/uimanager/w0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/v0$t;-><init>(Lcom/facebook/react/uimanager/v0;ILcom/facebook/react/uimanager/Z;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v0$t;->d:Lcom/facebook/react/uimanager/v0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/facebook/react/uimanager/v0;->d(Lcom/facebook/react/uimanager/v0;)Lcom/facebook/react/uimanager/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/facebook/react/uimanager/v0$v;->a:I

    .line 8
    .line 9
    iget-object v2, p0, Lcom/facebook/react/uimanager/v0$t;->c:Lcom/facebook/react/uimanager/Z;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/F;->updateProperties(ILcom/facebook/react/uimanager/Z;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
