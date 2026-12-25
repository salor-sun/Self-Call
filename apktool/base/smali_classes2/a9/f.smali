.class public final La9/f;
.super La9/a;
.source "SourceFile"


# instance fields
.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, La9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "vnd.android.cursor.item/im"

    .line 5
    .line 6
    iput-object v0, p0, La9/f;->g:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "username"

    .line 9
    .line 10
    iput-object v0, p0, La9/f;->h:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method private final x(I)Ljava/lang/String;
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const-string p1, "unknown"

    .line 5
    .line 6
    return-object p1

    .line 7
    :pswitch_0
    const-string p1, "netmeeting"

    .line 8
    .line 9
    return-object p1

    .line 10
    :pswitch_1
    const-string p1, "jabber"

    .line 11
    .line 12
    return-object p1

    .line 13
    :pswitch_2
    const-string p1, "icq"

    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_3
    const-string p1, "googleTalk"

    .line 17
    .line 18
    return-object p1

    .line 19
    :pswitch_4
    const-string p1, "qq"

    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_5
    const-string p1, "skype"

    .line 23
    .line 24
    return-object p1

    .line 25
    :pswitch_6
    const-string p1, "yahoo"

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_7
    const-string p1, "msn"

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_8
    const-string p1, "aim"

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_9
    const-string p1, "custom"

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Landroid/database/Cursor;)V
    .locals 2

    .line 1
    const-string v0, "cursor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, La9/a;->n()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "data5"

    .line 14
    .line 15
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-direct {p0, p1}, La9/f;->x(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v1, "service"

    .line 28
    .line 29
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/f;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Landroid/content/ContentValues;
    .locals 3

    .line 1
    invoke-super {p0}, La9/a;->d()Landroid/content/ContentValues;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "service"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, La9/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "data5"

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/f;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
