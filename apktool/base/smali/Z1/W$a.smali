.class LZ1/W$a;
.super Lh2/A;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ1/W;->T()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:LZ1/W;


# direct methods
.method constructor <init>(LZ1/W;Lh2/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ1/W$a;->b:LZ1/W;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lh2/A;-><init>(Lh2/J;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public m()J
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/W$a;->b:LZ1/W;

    .line 2
    .line 3
    invoke-static {v0}, LZ1/W;->G(LZ1/W;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
