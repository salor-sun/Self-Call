.class final LF2/e$c;
.super LE2/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private w:LK1/g$a;


# direct methods
.method public constructor <init>(LK1/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LE2/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF2/e$c;->w:LK1/g$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/e$c;->w:LK1/g$a;

    .line 2
    .line 3
    invoke-interface {v0, p0}, LK1/g$a;->a(LK1/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
