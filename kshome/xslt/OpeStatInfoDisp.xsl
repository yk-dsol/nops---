<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!-- 初期設定項目 -->
<!--故障管理ID:0000051削除開始-->
<!--<xsl:param name="FirstRestriction" select="30"/>-->   <!-- 画面最大表示件数１画面目     -->
<!--<xsl:param name="SecondRestriction" select="42"/>-->  <!-- 画面最大表示件数２画面目以降 -->
<!--故障管理ID:0000051削除終了-->

<xsl:strip-space elements="font"/>
  <!--
    [概要] 運転状態情報表示を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/06 v2_2-21 変更
    [履歴] 2007/02/28 故障管理ID:0000051 修正
    [履歴] 2010/12/03 v4-02 対応
    Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.
    @author 鎌田 佳代子 初版
    @author 2007/02/06 服部 俊平 v2_2-21 変更
    @author 2007/02/28 野崎 啓史 故障管理ID:0000051 修正
    @author 2010/12/03 宋   正訓 v4-02 対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">

    <html>
      <head>
        <title>運転状態情報表示</title>
        <style type="text/css">
          p.pageBreak {page-break-before: always; }
          p.pageBreakAfter {page-break-before: always; page-break-after: always; }

          * {
          font-size:10pt ;
          font-family:'ＭＳ ゴシック',monospace;
          }

          .10pt {
          font-size:10pt;
          font-family:'ＭＳ ゴシック',monospace;
          }

          table.sp {
          table-layout:fixed;
          }

        </style>
      </head>
      <body topmargin="0" bgcolor="#ffffff">
        <xsl:apply-templates />
      </body>
    </html>
  </xsl:template>

  <!--
    [概要] 運転状態情報表示のタイトルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="OpeStatInfoDispPrint/Header">
    <div align="center">
      <table border="1" class="sp" width="920" height="150"  bgcolor="#ffffff" bordercolor="#999999">
        <tr>
          <td align="left" COLSPAN="26">エリア： <xsl:value-of select="SitenNm" /></td>
          <td align="left" COLSPAN="22">県域： <xsl:value-of select="EigyoNm" /></td>
          <td align="left" COLSPAN="52">サービスセンタ： <xsl:value-of select="ScNm" /></td>
        </tr>
        <tr>
          <td align="left" COLSPAN="35">ビル： <xsl:value-of select="BillNm" /></td>
          <td align="left" COLSPAN="65">ビル読み仮名： <xsl:value-of select="BillKnm" /></td>
        </tr>
        <tr>
          <td align="left" COLSPAN="100">ビル資産管理会社： <xsl:value-of select="SisnkaiNm" /></td>
        </tr>
        <tr>
          <td align="left" COLSPAN="26">フロア： <xsl:value-of select="FloorNm" /></td>
          <td align="left" COLSPAN="74">設備・号器： <xsl:value-of select="EquipGoki" /></td>
        </tr>
        <tr>
          <td align="left" COLSPAN="48">設備資産管理会社： <xsl:value-of select="SisnkaiNm2" /></td>
          <td align="left" COLSPAN="52">設備資産管理事業所： <xsl:value-of select="SisnjgshNm" /></td>
        </tr>
        <tr>
          <td align="left" COLSPAN="35">運転状態情報項目： <xsl:value-of select="OpeStatInfoItem"/></td>
          <td align="left" COLSPAN="65">　</td>
        </tr>
      </table>
    </div>
    <br/>
  </xsl:template>


  <!--
    [概要] 詳細部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="OpeStatInfoDispPrint/OperationInf">
    <div align="center">
      <!-- 詳細を生成するテンプレートを呼び出す -->
      <!--故障管理ID:0000051削除開始-->
      <!--
      <xsl:call-template name="GeneTable">
        <xsl:with-param name="TableSu" select="ceiling( ( count(Form) + $SecondRestriction - $FirstRestriction ) div $SecondRestriction )"/>
        <xsl:with-param name="LineSu" select="count(Form)"/>
      </xsl:call-template>
      -->
      <!--故障管理ID:0000051削除終了-->
      <xsl:apply-templates select="Page" />
    </div>
  </xsl:template>

  <!--
    [概要] ページを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/28 故障管理ID:0000051 追加
  -->
  <xsl:template match="Page">
    <xsl:if test="position() != 1">
      <xsl:element name="p">
        <xsl:attribute name="class">pageBreak</xsl:attribute>
      </xsl:element>
    </xsl:if>
    <table border="1" width="920"  bgcolor="#ffffff" bordercolor="#999999">
      <xsl:if test="position() = 1">
        <tr bgcolor="#cccccc">
          <td align="left" valign="bottom" width="920" rowspan="1">
            運転状態情報
          </td>
        </tr>
      </xsl:if>
      <tr>
        <td align="left" valign="bottom" width="920" rowspan="1">
            <xsl:apply-templates select="*" />
        </td>
      </tr>
    </table>
  </xsl:template>

  <!--
    [概要] 一行を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/28 故障管理ID:0000051 追加
  -->
  <xsl:template match="Form">
    <xsl:apply-templates select="*" />
    <xsl:element name="br"/>
  </xsl:template>

  <xsl:template match="Detail|Time|Unusual">
    <xsl:element name="font">
      <xsl:attribute name="color">
        <xsl:choose>
          <xsl:when test="@Color='9'">red</xsl:when>
          <xsl:when test="@Color='10'">green</xsl:when>
          <xsl:when test="@Color='11'">#A52A2A</xsl:when>
          <xsl:otherwise>black</xsl:otherwise>
        </xsl:choose>
      </xsl:attribute>
      <xsl:attribute name="face">ＭＳ ゴシック</xsl:attribute>
      <xsl:variable name="Ichi" select="position()"/>
        <xsl:if test="$Ichi != 1">
          <xsl:call-template name="Padding">
            <xsl:with-param name="RowText" select="."/>
            <xsl:with-param name="PreLen" select="(preceding-sibling::*)[$Ichi - 1]/@Length"/>
            <xsl:with-param name="PrePosi" select="(preceding-sibling::*)[$Ichi - 1]/@Position"/>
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
  </xsl:template>

  <!--
    [概要] テーブルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 故障管理ID:0000051 対応により削除
  -->
  <!--
  <xsl:template name="GeneTable">
    <xsl:param name="TableSu" select="0"/>
    <xsl:param name="TableCount" select="0"/>
    <xsl:param name="LineSu" select="0"/>


    <xsl:if test="$TableCount &lt; $TableSu">
      <table border="1" width="920"  bgcolor="#ffffff" bordercolor="#999999">

        <xsl:if test="$TableCount = 0">
          <tr bgcolor="#cccccc">
            <td align="left" valign="bottom" width="920" rowspan="1">
              運転状態情報
            </td>
          </tr>
        </xsl:if>

        <tr>
          <td align="left" valign="bottom" width="920" rowspan="1">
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
                  <xsl:with-param name="StrRowNo" select="$FirstRestriction +1 + ($SecondRestriction * ($TableCount - 1 ))"/>
                  <xsl:with-param name="EndRowNo" select="$FirstRestriction + $SecondRestriction + ($SecondRestriction * ($TableCount - 1 ))"/>
                  <xsl:with-param name="LineSu" select="$LineSu"/>
                </xsl:call-template>
              </xsl:otherwise>
            </xsl:choose>
            
          </td>
        </tr>
      </table>
      <xsl:if test="$TableCount +1 != $TableSu">
        <xsl:call-template name ="pageBreak"/>
      </xsl:if>

      <xsl:call-template name="GeneTable">
        <xsl:with-param name="TableSu" select="$TableSu"/>
        <xsl:with-param name="TableCount" select="$TableCount + 1"/>
        <xsl:with-param name="LineSu" select="$LineSu"/>
      </xsl:call-template>

    </xsl:if>
  </xsl:template>
  -->

  <!--
    [概要] 列を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 故障管理ID:0000051 対応により削除
  -->
  <!--
  <xsl:template name="GeneRow">
    <xsl:param name="StrRowNo" select="1"/>
    <xsl:param name="EndRowNo" select="2"/>
    <xsl:param name="PreLen" select="0"/>
    <xsl:param name="PrePosi" select="0"/>
    <xsl:param name="LineSu" select="0"/>

      <xsl:if test="$StrRowNo &lt;= $EndRowNo and $StrRowNo &lt;= $LineSu">

        <xsl:choose>

          <xsl:when test="Form[$StrRowNo]/Block">
            <xsl:element name="br"/>
          </xsl:when>
          <xsl:when test="Form[$StrRowNo]/Line">
            <xsl:element name="hr">
              <xsl:attribute name="size">1</xsl:attribute>
              <xsl:attribute name="color">#000000</xsl:attribute>
              <xsl:attribute name="noshade">noshade</xsl:attribute>
            </xsl:element>
          </xsl:when>

          <xsl:otherwise>

            <xsl:for-each select="Form[$StrRowNo]/*"><xsl:element name="font">
                <xsl:attribute name="color">
                  <xsl:choose>
                    <xsl:when test="@Color='9'">red</xsl:when>
                    <xsl:when test="@Color='10'">green</xsl:when>
  -->
                    <!-- v2_2-21変更行 -->
                    <!--<xsl:when test="@Color='11'">yellow</xsl:when>-->
  <!--
                    <xsl:when test="@Color='11'">#A52A2A</xsl:when>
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
              </xsl:element></xsl:for-each>
            <xsl:element name="br"></xsl:element>
          </xsl:otherwise>
        </xsl:choose>

        <xsl:call-template name="GeneRow">
          <xsl:with-param name="StrRowNo" select="$StrRowNo + 1"/>
          <xsl:with-param name="EndRowNo" select="$EndRowNo"/>
          <xsl:with-param name="LineSu" select="$LineSu"/>
        </xsl:call-template>
      </xsl:if>

  </xsl:template>
  -->

  <!--
    [概要] 列位置を調整するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template name="Padding">
    <xsl:param name="RowText" select="row"/>
    <xsl:param name="PreLen" select="0"/>
    <xsl:param name="PrePosi" select="0"/>
    <xsl:param name="PadCount" select="0"/>
    <xsl:param name="PadText"></xsl:param>

    <xsl:if test="$PadCount &lt; @Position - $PreLen - $PrePosi">
      <xsl:call-template name="Padding">
        <xsl:with-param name="RowText" select="$RowText"/>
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
    [詳細] 特にありません。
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
    [概要] 罫線を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/28 故障管理ID:0000051 追加
  -->
  <xsl:template match="Line">
    <xsl:element name="hr">
      <xsl:attribute name="size">1</xsl:attribute>
      <xsl:attribute name="color">#000000</xsl:attribute>
      <xsl:attribute name="noshade">noshade</xsl:attribute>
    </xsl:element>
  </xsl:template>

  <!--
    [概要] 空白行を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/28 故障管理ID:0000051 追加
  -->
  <xsl:template match="Block">
    <xsl:element name="br"/>
  </xsl:template>

</xsl:stylesheet>
