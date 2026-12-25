.class LP0/d$b;
.super LP0/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic g:LP0/d;


# direct methods
.method public constructor <init>(LP0/d;LP0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP0/d$b;->g:LP0/d;

    .line 2
    .line 3
    invoke-direct {p0}, LP0/b;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, LP0/j;

    .line 7
    .line 8
    invoke-direct {p1, p0, p2}, LP0/j;-><init>(LP0/b;LP0/c;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LP0/b;->e:LP0/b$a;

    .line 12
    .line 13
    return-void
.end method
