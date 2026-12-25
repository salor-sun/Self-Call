.class final LR2/m$b;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic b:LR2/m;


# direct methods
.method private constructor <init>(LR2/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/m$b;->b:LR2/m;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LR2/m;LR2/m$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LR2/m$b;-><init>(LR2/m;)V

    return-void
.end method


# virtual methods
.method public a()LR2/m;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/m$b;->b:LR2/m;

    .line 2
    .line 3
    return-object v0
.end method
