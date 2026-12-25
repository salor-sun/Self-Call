.class public final synthetic LR2/H5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LD1/O;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LD1/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/H5;->a:Ljava/lang/String;

    iput-object p2, p0, LR2/H5;->b:LD1/O;

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/H5;->a:Ljava/lang/String;

    iget-object v1, p0, LR2/H5;->b:LD1/O;

    invoke-static {v0, v1, p1, p2, p3}, LR2/D6;->A2(Ljava/lang/String;LD1/O;LR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
