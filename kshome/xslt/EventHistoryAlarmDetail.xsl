<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!-- 初期設定項目 -->
<xsl:param name="STR_NULL" select="'－'"/>
<xsl:param name="FirstRestriction" select="100"/>   <!-- 画面最大表示件数１画面目     -->
<xsl:param name="SecondRestriction" select="110"/>  <!-- 画面最大表示件数２画面目以降 -->
<xsl:param name="SindanAramPattarn" select="'5'"/>  <!-- アラームパターン５（警報診断情報） -->
<xsl:param name="ShindanErrorNm1" select="'診断情報取得エラーのため、以降の診断情報が取得できませんでした。'"/>
<xsl:param name="ShindanErrorNm2" select="'エラー内容：'"/>

    <!--
    [概要] イベント履歴帳票を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2005/XX/XX 新規
           2010/12/03 v4-02 対応
           2015/11/05 IE11化対応
    Copyright(c) 2005,2015 NTT FACILITIES. All rights reserved
    @author 2005/XX/XX XXXX XXXX 初版
    @author 2010/12/03 宋   正訓 v4-02 対応
    @author 2015/11/05 飯島 健一 IE11化対応
    -->
    <!--v4-02 追加開始-->
    <xsl:output method="html" encoding="Shift_JIS"/>
    <!--v4-02 追加終了-->

    <xsl:template match="/">
    <html>
        <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Shift_JIS"></meta>
        <title>イベント履歴情報表示</title>
            <style type="text/css">
                p.pageBreak {page-break-before: always; }
                p.pageBreakAfter {page-break-before: always; page-break-after: always; }
                .10pt {
                    font-size:10pt;
                    font-family:'ＭＳ ゴシック',monospace;
                }
                td{font-size:8px;font-family:'ＭＳ ゴシック',monospace;}
                .7pt {font-size:7px;font-family:'ＭＳ ゴシック',monospace;}
                /* IE11化対応 追加開始 */
                td.minheight { min-height: 8em; }
                td.minwidth { min-width: 8em; }
                /* IE11化対応 追加終了 */
            </style>
        </head>

        <body bgcolor="#ffffff">
            <table width="100%" border="1" borderColor="#999999">
                <tr>
                    <td width="5%">検索条件１</td>
                    <td width="17%">エリア：<xsl:value-of select="/main/condition/srharea" /></td>
                    <td width="15%">県域：<xsl:value-of select="/main/condition/srheigyocd" /></td>
                    <td width="15%">サービスセンタ：<xsl:value-of select="/main/condition/srhsccd" /></td>
                    <td width="15%">ビル：<xsl:value-of select="/main/condition/srhbill" /></td>
                    <td width="10%">設置フロア：<xsl:value-of select="/main/condition/srhfloorcd" /></td>
                    <td width="23%">設備・号器：<xsl:value-of select="/main/condition/srhsotiid" /></td>
                </tr>
                <tr>
                    <td>検索条件２</td>
                    <td>設備資産管理会社：<xsl:value-of select="/main/condition/srhsisnkaicd" /></td>
                    <td>設備資産管理事業所：<xsl:value-of select="/main/condition/srhsisnjgshcd" /></td>
                    <td>設備群：<xsl:value-of select="/main/condition/srhsotigncd" /></td>
                    <td colspan="3">イベント区分：<xsl:value-of select="/main/condition/srhevtkbn" /></td>
                </tr>
                <tr>
                    <td>検索期間</td>
                    <td>開始：<xsl:value-of select="/main/condition/srhstartmdt" /></td>
                    <td>終了：<xsl:value-of select="/main/condition/srhendmdt" /></td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                    <td>&#160;</td>
                </tr>
            </table><br/>
        <!-- 明細表示のテンプレート -->
        <xsl:apply-templates select="/main/syousai" />

        </body>
        </html>
    </xsl:template>

    <!--
    [概要] イベント履歴帳票の詳細部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="dtllist">
        <table width="100%" border="1" borderColor="#999999">
            <!-- 明細ヘッダ -->
            <xsl:apply-templates select="dtlhead" />
            <!-- 明細データ -->
            <xsl:apply-templates select="OperationInf" />
        </table>
        <!-- 改ページ -->
        <xsl:apply-templates select="pagebreak1" />
    </xsl:template>

    <!--
    [概要] イベント履歴帳票の詳細部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="syousai">
        <xsl:apply-templates select="dtllist" />
    </xsl:template>

    <!--
    [概要] イベント履歴帳票のタイトル部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="dtlhead">
        <tr bgcolor="#c0c0c0" VALIGN="TOP" ALIGN="CENTER"> 
            <td width="4%" rowspan="2">
                イベント<br/>
                日時<br/>
            </td>
            <td width="6%" rowspan="2">
                エリア<br/>
                県域<br/>
                サービスセンタ<br/>
            </td>
            <!-- IE11化対応 修正行 -->
            <!-- <td width="17%" rowspan="2"> -->
            <td class="minheight" width="17%" rowspan="2">
                ビル<br/>
                資産管理会社<br/>
                フロア<br/>
                RE状態<br/>
                設備・号器<br/>
                資産管理会社<br/>
                設備状態<br/>
            </td>
            <td width="10%" rowspan="2">
                警報種別<br/>
                警報内容<br/>
                対応分類<br/>
                発生/復旧
            </td>
            <td width="18%" rowspan="2">
                詳細情報<br/>
            </td>
            <td width="4%" rowspan="2">
                診断<br/>
                情報<br/>
            </td>
            <!-- IE11化対応 修正行 -->
            <!-- <td width="6%" rowspan="2"> -->
            <td class="minwidth" width="6%" rowspan="2">
                警報 マスク<br/>
                停電 マスク<br/>
                遠隔試験 マスク<br/>
                放電中 マスク<br/>
                通信異常 マスク<br/>
                <!-- CWK2-0028PT2追加行 -->
                Ｂ系 マスク<br/>
            </td>
            <td width="4%" rowspan="2">
                警報画面<br/>
                表示日時
            </td>
            <td width="5%" rowspan="2">
                停電原因
            </td>
            <td width="26%" colspan="3">
                警報確認
            </td>
        </tr>
        <tr bgcolor="#c0c0c0" VALIGN="TOP" ALIGN="CENTER"> 
            <td width="4%"> 
                確認日時</td>
            <td width="8%" >
                端末種別<br/>
                IPアドレス
            </td>
            <td width="14%">
                会社<br/>
                部署<br/>
                担当者
            </td>
        </tr>
    </xsl:template>

    <!--
    [概要] 詳細部分の値を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="comdtldata">
        <td align="left">
            <xsl:value-of select="eventmd"/><br/>
            <xsl:value-of select="eventt"/>
        </td>
        <td align="left">
            <xsl:value-of select="sitennm"/><br/>
            <xsl:value-of select="eigyonm"/><br/>
            <xsl:value-of select="scnm"/>
        </td>
        <td align="left">
            <xsl:value-of select="billnm"/><br/>
            <xsl:value-of select="sisnkainmbil"/><br/>
            <xsl:value-of select="floornm"/><br/>
            <xsl:value-of select="resiken"/><br/>
            <xsl:value-of select="subinmgoki"/><br/>
            <xsl:value-of select="sisnkainmset"/><br/>
            <xsl:value-of select="siken"/><br/>
        </td>
        <td align="left">
            <xsl:value-of select="keihousbtnm"/><br/>
            <xsl:value-of select="keihounm"/><br/>
            <xsl:value-of select="taioubunruinm"/><br/>
            <xsl:value-of select="hehu"/>
        </td>
    </xsl:template>

    <!--
    [概要] ページ跨りの場合の詳細部分の値を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="extend_comdtldata">
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
    </xsl:template>

    <!--
    [概要] テーブルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 診断情報表示用。
    -->
    <xsl:template match="OperationInf">
        <tr valign="top">
        <!-- 共通詳細情報 -->
        <xsl:choose>
            <!-- 通常表示の場合 -->
            <xsl:when test="pageextendflg = 'false'">
                <xsl:call-template name ="comdtldata"/>
            </xsl:when>
            <!-- ページ跨りの場合 -->
            <xsl:otherwise>
                <xsl:call-template name ="extend_comdtldata"/>
            </xsl:otherwise>
        </xsl:choose>

        <xsl:choose>
            <!-- 診断情報表示の場合 -->
            <xsl:when test="alarmpattern = $SindanAramPattarn">
                <xsl:call-template name ="sindandtldata">
                    <xsl:with-param name="TableSu" select="ceiling((count(Form) + $SecondRestriction - $FirstRestriction ) div $SecondRestriction )"/>
                    <xsl:with-param name="TableCount" select="0"/>
                    <xsl:with-param name="LineSu" select="count(Form)"/>
                </xsl:call-template>
            </xsl:when>
            <!-- 警報履歴、警報マスクの場合 -->
            <xsl:otherwise>
                <xsl:choose>
                    <!-- 通常表示の場合 -->
                    <xsl:when test="pageextendflg = 'false'">
                        <xsl:call-template name ="dtldata"/>
                    </xsl:when>
                    <!-- ページ跨りの場合 -->
                    <xsl:otherwise>
                        <xsl:call-template name ="extend_dtldata"/>
                    </xsl:otherwise>
                </xsl:choose>
            </xsl:otherwise>
      </xsl:choose>
      </tr>
    </xsl:template>

    <!--
    [概要] 詳細情報を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="strdetails_info">
        <xsl:value-of select="strdetails" />
        <xsl:element name="br"/>
    </xsl:template>

    <!--
    [概要] 改ページ制御を行うテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="pagebreak1">
        <xsl:call-template name ="pageBreak"/>
    </xsl:template>

    <!--
    [概要] 警報履歴、警報マスクの表示を行うテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="dtldata">
        <td width="18%" align="left">
            <!-- イベント内容 -->
            <xsl:apply-templates select="strdetails_info" />
        </td>
        <td align="left">
            <xsl:value-of select="sindaninfolist"/><br/>
        </td>
        <td align="left">
            <xsl:value-of select="keihomskmsk"/><br/>
            <xsl:value-of select="tidenmskmsk"/><br/>
            <xsl:value-of select="ensikenmsk"/><br/>
            <xsl:value-of select="houdenmsk"/><br/>
            <xsl:value-of select="tushincmsk"/><br/>
            <!-- CWK2-0028PT2追加行 -->
            <xsl:value-of select="bkeimsk"/><br/>
        </td>
        <td align="left">
            <xsl:value-of select="yokukaimd"/><br/>
            <xsl:value-of select="yokukait"/>
        </td>
        <td align="left">
            <xsl:value-of select="tidengein"/><br/>
        </td>
        <td align="left">
            <!-- 警報確認（警報年月日、警報時間） -->
            <xsl:apply-templates select="kikaku1_info" />
        </td>
        <td align="left">
            <!-- 警報確認（警報確認端末名称、ＩＰアドレス） -->
            <xsl:apply-templates select="kikaku2_info" />
        </td>
        <td align="left">
            <!-- 警報確認（警報会社、部署、担当者） -->
            <xsl:apply-templates select="kikaku3_info" />
        </td>
    </xsl:template>

    <!--
    [概要] 警報履歴、警報マスクページ跨りの場合の表示を行うテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="extend_dtldata">
        <td width="18%" align="left">
            <!-- イベント内容 -->
            <xsl:apply-templates select="strdetails_info" />
        </td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left"><xsl:element name="br"/></td>
        <td align="left">
            <!-- 警報確認（警報年月日、警報時間） -->
            <xsl:apply-templates select="kikaku1_info" />
        </td>
        <td align="left">
            <!-- 警報確認（警報確認端末名称、ＩＰアドレス） -->
            <xsl:apply-templates select="kikaku2_info" />
        </td>
        <td align="left">
            <!-- 警報確認（警報会社、部署、担当者） -->
            <xsl:apply-templates select="kikaku3_info" />
        </td>
    </xsl:template>

    <!--
    [概要] 警報確認（警報確認日付、警報確認時間）を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="kikaku1_info">
        <xsl:value-of select="kikaku1" />
        <xsl:element name="br"/>
    </xsl:template>

    <!--
    [概要] 警報確認（警報確認端末名称、ＩＰアドレス）を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="kikaku2_info">
        <xsl:value-of select="kikaku2" />
        <xsl:element name="br"/>
    </xsl:template>

    <!--
    [概要] 警報確認（警報会社、部署、担当者）を設定するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template match="kikaku3_info">
        <xsl:value-of select="kikaku3" />
        <xsl:element name="br"/>
    </xsl:template>

    <!--
    [概要] 診断情報の表示を行うテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="sindandtldata">
        <xsl:param name="TableSu"/>
        <xsl:param name="TableCount"/>
        <xsl:param name="LineSu"/>

        <td align="left" colSpan="8">
            <xsl:choose>
                <!-- 診断情報２が存在しない場合 -->
                <xsl:when test="$LineSu = 0">
                    <!--<font size="4px"><xsl:value-of select="$STR_NULL"/></font>-->
                    <xsl:element name="br"/>
                </xsl:when>
                <!-- 診断情報２が存在する場合 -->
                <xsl:otherwise>
                    <xsl:choose>
                        <xsl:when test="$TableCount = 0">
                            <xsl:call-template name="GeneRow">
                                <xsl:with-param name="StrRowNo" select="1"/>
                                <xsl:with-param name="EndRowNo" select="$FirstRestriction"/>
                                <xsl:with-param name="LineSu" select="$LineSu"/>
                            </xsl:call-template>
                        </xsl:when>
                        <xsl:otherwise>
                            <xsl:call-template name="GeneRow">
                                <xsl:with-param name="StrRowNo" select="$FirstRestriction + 1+($SecondRestriction * ($TableCount - 1 ))"/>
                                <xsl:with-param name="EndRowNo" select="$FirstRestriction + $SecondRestriction + ($SecondRestriction * ($TableCount - 1 ))"/>
                                <xsl:with-param name="LineSu" select="$LineSu"/>
                            </xsl:call-template>
                        </xsl:otherwise>
                    </xsl:choose>
                </xsl:otherwise>
            </xsl:choose>
        </td>
    </xsl:template>

    <!--
    [概要] 列を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="GeneRow">
        <xsl:param name="StrRowNo" select="1"/>
        <xsl:param name="EndRowNo" select="2"/>
        <xsl:param name="PreLen" select="0"/>
        <xsl:param name="PrePosi" select="0"/>
        <xsl:param name="LineSu" select="0"/>

        <xsl:if test="$StrRowNo &lt; $EndRowNo and $StrRowNo &lt;= $LineSu">
            <xsl:for-each select="Form[$StrRowNo]/*">
                <xsl:variable name="err1" select="SindanError1"/>
                <xsl:variable name="err2" select="SindanError2"/>

                <xsl:choose>
                    <xsl:when test="$err1 != '' or $err2 != ''">
                    <!-- 診断情報エラーが存在する場合 -->
                        <xsl:call-template name ="sindanErrorMsg">
                            <xsl:with-param name="err1" select="$err1"/>
                            <xsl:with-param name="err2" select="$err2"/>
                        </xsl:call-template>
                    </xsl:when>
                    <xsl:otherwise>
                    <!-- 診断情報エラーが存在しない場合 -->
                        <xsl:element name="font">
                            <xsl:attribute name="color">
                                <xsl:choose>
                                <xsl:when test="@Color='9'">red</xsl:when>
                                <xsl:when test="@Color='10'">green</xsl:when>
                                <!-- v2_2-21 変更開始 -->
                                <!--
                                <xsl:when test="@Color='11'">yellow</xsl:when>
                                -->
                                <xsl:when test="@Color='11'">a52a2a</xsl:when>
                                <!-- v2_2-21 変更終了 -->
                                <xsl:otherwise>black</xsl:otherwise>
                                </xsl:choose>
                            </xsl:attribute>
                            <xsl:variable name="Ichi" select="position()"/>
                            <xsl:attribute name="face">ＭＳ ゴシック</xsl:attribute>

                            <xsl:if test="$Ichi != 1">
                                <xsl:call-template name="Padding">
                                    <xsl:with-param name="RowText" select="."/>
                                    <xsl:with-param name="PreLen" select="$PreLen + (preceding-sibling::*)[$Ichi - 1]/@Length"/>
                                    <xsl:with-param name="PrePosi" select="$PrePosi + (preceding-sibling::*)[$Ichi - 1]/@Position"/>
                              </xsl:call-template>
                            </xsl:if>
                            <xsl:if test="$Ichi = 1">
                                <xsl:call-template name="Padding">
                                    <xsl:with-param name="RowText" select="."/>
                                    <xsl:with-param name="PreLen" select="0"/>
                                    <xsl:with-param name="PrePosi" select="1"/>
                                </xsl:call-template>
                            </xsl:if>
                        </xsl:element>
                    </xsl:otherwise>
                </xsl:choose>
            </xsl:for-each>

            <xsl:element name="br"/>

            <xsl:call-template name="GeneRow">
                <xsl:with-param name="StrRowNo" select="$StrRowNo + 1"/>
                <xsl:with-param name="EndRowNo" select="$EndRowNo"/>
                <xsl:with-param name="LineSu" select="$LineSu"/>
            </xsl:call-template>
        </xsl:if>

    </xsl:template>

    <!--
    [概要] 列位置を調整するテンプレートです。
    [詳細] 特にありません。
    [備考] 診断情報表示用。
    -->
    <xsl:template name="Padding">
        <xsl:param name="PreLen" select="0"/>
        <xsl:param name="PrePosi" select="1"/>
        <xsl:param name="PadCount" select="0"/>
        <xsl:param name="PadText"></xsl:param>
        <xsl:param name="Chousei" select="1"/>

        <xsl:if test="$PadCount &lt; @Position - $PreLen - $PrePosi">
            <xsl:call-template name="Padding">
                <xsl:with-param name="PreLen" select="$PreLen"/>
                <xsl:with-param name="PrePosi" select="$PrePosi"/>
                <xsl:with-param name="PadCount" select="$PadCount  + 1"/>
                <xsl:with-param name="PadText" select="concat('&amp;nbsp;',$PadText )"/>
            </xsl:call-template>
        </xsl:if>

        <xsl:if test="$PadCount = @Position  - $PreLen - $PrePosi ">
            <!-- 文字列置換のテンプレートを呼び出す -->
            <xsl:call-template name="replace">
                <xsl:with-param name="str" select="concat($PadText,.)"/>
                <xsl:with-param name="match" select="' '"/>
                <xsl:with-param name="replace" select="'&amp;nbsp;'"/>
            </xsl:call-template>
        </xsl:if>

    </xsl:template>

    <!--
    [概要] 文字列を置換するテンプレートです。
    [詳細] 対象の文字列で指定された文字列が存在する場合に変換を行います。
    [備考] 特にありません。
    -->
    <xsl:template name="replace">
        <xsl:param name="str"/>
        <xsl:param name="match"/>
        <xsl:param name="replace"/>

        <xsl:choose>
            <xsl:when test="contains($str,$match)">
                <xsl:value-of select="substring-before($str,$match)" disable-output-escaping="yes"/>
                <xsl:value-of select="$replace" disable-output-escaping="yes"/>

                <xsl:call-template name="replace">
                    <xsl:with-param name="str" select="substring-after($str,$match)"/>
                    <xsl:with-param name="match" select="$match"/>
                    <xsl:with-param name="replace" select="$replace"/>
                </xsl:call-template>
            </xsl:when>
            <xsl:otherwise>
                <xsl:value-of select="$str" disable-output-escaping="yes"/>
            </xsl:otherwise>
        </xsl:choose>

    </xsl:template>

    <!--
    [概要] 段落を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="pageBreak">
        <xsl:element name="p">
            <xsl:attribute name="class">pageBreak</xsl:attribute>
        </xsl:element>
    </xsl:template>

    <!--
    [概要] 診断情報のエラーメッセージを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    -->
    <xsl:template name="sindanErrorMsg">
        <xsl:param name="err1"/>
        <xsl:param name="err2"/>

        <xsl:if test="$err1 != '' or $err2 != ''">
            <xsl:element name="font">
                <xsl:attribute name="color">red</xsl:attribute>
                <xsl:attribute name="face">ＭＳ ゴシック</xsl:attribute>
                <xsl:choose>
                    <xsl:when test="$err1 != '' and $err2 != ''">
                        <xsl:attribute name="face">ＭＳ ゴシック</xsl:attribute>
                        <xsl:value-of select="$ShindanErrorNm1"/>
                        <xsl:element name="br"/>
                        <xsl:value-of select="$ShindanErrorNm2"/>
                        <xsl:value-of select="$err2"/>
                    </xsl:when>
                    <xsl:when test="$err1 != ''">
                        <xsl:value-of select="$ShindanErrorNm1"/>
                    </xsl:when>
                    <xsl:when test="$err2 != ''">
                        <xsl:value-of select="$ShindanErrorNm2"/>
                        <xsl:value-of select="$err2"/>
                    </xsl:when>
                </xsl:choose>
            </xsl:element>
        </xsl:if>
    </xsl:template>

</xsl:stylesheet> 