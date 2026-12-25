.class La8/o$a$a;
.super La8/o$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La8/o$a;->b(La8/o;Ljava/lang/CharSequence;)La8/o$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic x:La8/o$a;


# direct methods
.method constructor <init>(La8/o$a;La8/o;Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, La8/o$a$a;->x:La8/o$a;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, La8/o$b;-><init>(La8/o;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method f(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    return p1
.end method

.method h(I)I
    .locals 2

    .line 1
    iget-object v0, p0, La8/o$a$a;->x:La8/o$a;

    .line 2
    .line 3
    iget-object v0, v0, La8/o$a;->a:La8/c;

    .line 4
    .line 5
    iget-object v1, p0, La8/o$b;->s:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, La8/c;->c(Ljava/lang/CharSequence;I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
