.class LF3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH3/a$b;


# instance fields
.field private final a:LD3/d;

.field private final b:Ljava/lang/Object;

.field private final c:LD3/h;


# direct methods
.method constructor <init>(LD3/d;Ljava/lang/Object;LD3/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF3/e;->a:LD3/d;

    .line 5
    .line 6
    iput-object p2, p0, LF3/e;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LF3/e;->c:LD3/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/io/File;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LF3/e;->a:LD3/d;

    .line 2
    .line 3
    iget-object v1, p0, LF3/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LF3/e;->c:LD3/h;

    .line 6
    .line 7
    invoke-interface {v0, v1, p1, v2}, LD3/d;->b(Ljava/lang/Object;Ljava/io/File;LD3/h;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
