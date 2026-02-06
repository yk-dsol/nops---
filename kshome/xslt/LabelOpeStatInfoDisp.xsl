<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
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
      <body topmargin="0">
        <xsl:apply-templates />
      </body>
    </html>
  </xsl:template>

  <xsl:template match="OpeStatInfoDispPrint/Header">
  </xsl:template>

  <!--
    [概要] 詳細部分を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="OpeStatInfoDispPrint/OperationInf">
    <div align="center">

      <!-- 詳細を生成するテンプレートを呼び出す -->
      <!--故障管理ID:0000051修正開始-->
      <!--
      <xsl:call-template name="GeneTable">
        <xsl:with-param name="TableSu" select="count(Form)"/>
      </xsl:call-template>
      -->
      <table border="0" height="130" bordercolor="#999999">
        <tr>
          <td align="left" valign="bottom" rowspan="1">
            <xsl:apply-templates select="Page/*" />
          </td>
        </tr>
      </table>
      <!--故障管理ID:0000051修正終了-->
    </div>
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

    <xsl:if test="$TableCount &lt; $TableSu">
      <table border="0" height="130" bordercolor="#999999">
        <tr>
          <td align="left" valign="bottom" rowspan="1">
            <xsl:call-template name="GeneRow">
              <xsl:with-param name="StrRowNo" select="1"/>
              <xsl:with-param name="EndRowNo" select="$TableSu+1"/>
            </xsl:call-template>
          </td>
        </tr>
      </table>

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

      <xsl:if test="$StrRowNo &lt; $EndRowNo">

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
        </xsl:call-template>
      </xsl:if>

  </xsl:template>
  -->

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
