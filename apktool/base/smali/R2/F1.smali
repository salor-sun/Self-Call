.class public final synthetic LR2/F1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LR2/N1;Ljava/util/List;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/F1;->a:LR2/N1;

    iput-object p2, p0, LR2/F1;->b:Ljava/util/List;

    iput-boolean p3, p0, LR2/F1;->c:Z

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/F1;->a:LR2/N1;

    iget-object v1, p0, LR2/F1;->b:Ljava/util/List;

    iget-boolean v2, p0, LR2/F1;->c:Z

    invoke-static {v0, v1, v2, p1, p2}, LR2/N1;->X1(LR2/N1;Ljava/util/List;ZLR2/r;I)V

    return-void
.end method
