.class public final synthetic LR2/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LR2/N1;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/M;->a:LR2/N1;

    iput-object p2, p0, LR2/M;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/M;->a:LR2/N1;

    iget-object v1, p0, LR2/M;->b:Ljava/util/List;

    invoke-static {v0, v1, p1, p2}, LR2/N1;->y1(LR2/N1;Ljava/util/List;LR2/r;I)V

    return-void
.end method
