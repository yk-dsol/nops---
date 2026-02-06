<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <!--
    [概 要] 診断情報表示帳票を生成するテンプレートです。
    [詳 細] 特にありません。
    [備 考] 特にありません。
    [履 歴] 2007/02/01 v2_2-21,22 変更
    [履 歴] 2007/02/22 CW22-0041 SI 修正
    [履 歴] 2010/12/03 v4-02 対応
    Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.
    @author 福井 紀隆 初版
    @author 2007/02/01 野崎 啓史 v2_2-21,22 変更
    @author 2007/02/22 野崎 啓史 CW22-0041 SI 修正
    @author 2010/12/03 宋   正訓 v4-02 対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">
    <html>
      <body topmargin="0">
      <table border="0">
        <tr>
          <td>
        <xsl:apply-templates  select="CheckInfoDispPrint"/>
        </td></tr></table>
      </body>
    </html>
  </xsl:template>

  <xsl:template match="CheckInfoDispPrint">
    <xsl:apply-templates select="Header" />
    <xsl:apply-templates select="OperationInf" />
  </xsl:template>

  <xsl:template match="Header">
  </xsl:template>

  <xsl:template match="OperationInf">
    <xsl:apply-templates select="Page/*" />
  </xsl:template>

  <!--
    [概要] 一行を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/22 CW22-0041 SI 追加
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
    [概要] 罫線を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2007/02/22 CW22-0041 SI 追加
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
    [履歴] 2007/02/22 CW22-0041 SI 追加
  -->
  <xsl:template match="Block">
    <xsl:element name="br"/>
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

</xsl:stylesheet>
