.class final LZ1/h$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field public final a:LZ1/D;

.field public final b:LZ1/D$c;

.field public final c:LZ1/h$a;


# direct methods
.method public constructor <init>(LZ1/D;LZ1/D$c;LZ1/h$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ1/h$b;->a:LZ1/D;

    .line 5
    .line 6
    iput-object p2, p0, LZ1/h$b;->b:LZ1/D$c;

    .line 7
    .line 8
    iput-object p3, p0, LZ1/h$b;->c:LZ1/h$a;

    .line 9
    .line 10
    return-void
.end method
