.class LE2/i$a;
.super LE2/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE2/i;->A()LE2/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic w:LE2/i;


# direct methods
.method constructor <init>(LE2/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE2/i$a;->w:LE2/i;

    .line 2
    .line 3
    invoke-direct {p0}, LE2/p;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public x()V
    .locals 1

    .line 1
    iget-object v0, p0, LE2/i$a;->w:LE2/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, LE2/i;->y(LE2/i;LK1/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
