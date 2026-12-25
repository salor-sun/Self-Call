.class public final Lcom/facebook/react/uimanager/H;
.super Lcom/facebook/react/uimanager/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/H$a;
    }
.end annotation


# static fields
.field private static final r:Lcom/facebook/react/uimanager/H$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/H$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/H$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/uimanager/H;->r:Lcom/facebook/react/uimanager/H$a;

    .line 8
    .line 9
    const-string v0, "NoSuchNativeViewException"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "detailMessage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/u;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
