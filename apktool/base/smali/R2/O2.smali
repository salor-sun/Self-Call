.class public final synthetic LR2/O2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:LR2/T2;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILR2/T2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/O2;->a:Ljava/lang/String;

    iput p2, p0, LR2/O2;->b:I

    iput-object p3, p0, LR2/O2;->c:LR2/T2;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/O2;->a:Ljava/lang/String;

    iget v1, p0, LR2/O2;->b:I

    iget-object v2, p0, LR2/O2;->c:LR2/T2;

    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-static {v0, v1, v2, p1}, LR2/S2;->B2(Ljava/lang/String;ILR2/T2;LR2/x;)V

    return-void
.end method
