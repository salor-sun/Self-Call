.class public final synthetic LR2/a5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:Lb8/u;


# direct methods
.method public synthetic constructor <init>(Lb8/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/a5;->a:Lb8/u;

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/a5;->a:Lb8/u;

    invoke-static {v0, p1, p2, p3}, LR2/D6;->X2(Lb8/u;LR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
