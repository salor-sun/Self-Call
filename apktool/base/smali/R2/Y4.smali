.class public final synthetic LR2/Y4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LR2/T2;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;IILR2/T2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Y4;->a:Ljava/lang/String;

    iput p2, p0, LR2/Y4;->b:I

    iput p3, p0, LR2/Y4;->c:I

    iput-object p4, p0, LR2/Y4;->d:LR2/T2;

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LR2/Y4;->a:Ljava/lang/String;

    iget v1, p0, LR2/Y4;->b:I

    iget v2, p0, LR2/Y4;->c:I

    iget-object v3, p0, LR2/Y4;->d:LR2/T2;

    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const/4 v4, 0x0

    move-object v5, p2

    move v6, p3

    invoke-static/range {v0 .. v6}, LR2/D6;->f3(Ljava/lang/String;IILR2/T2;LR2/U2;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
