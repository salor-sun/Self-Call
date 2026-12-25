.class final LR2/H6$d;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/H6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic b:LR2/H6;


# direct methods
.method private constructor <init>(LR2/H6;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/H6$d;->b:LR2/H6;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LR2/H6;LR2/H6$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LR2/H6$d;-><init>(LR2/H6;)V

    return-void
.end method


# virtual methods
.method public a()LR2/H6;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/H6$d;->b:LR2/H6;

    .line 2
    .line 3
    return-object v0
.end method
