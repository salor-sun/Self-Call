.class public final synthetic Laa/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Laa/i;


# direct methods
.method public synthetic constructor <init>(Laa/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Laa/h;->q:Laa/i;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Laa/h;->q:Laa/i;

    invoke-static {v0}, Laa/i;->e(Laa/i;)Lib/n;

    move-result-object v0

    return-object v0
.end method
