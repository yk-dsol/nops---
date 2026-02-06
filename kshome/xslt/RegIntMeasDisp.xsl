<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>

<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!-- 初期設定項目 -->
<xsl:param name="BorderHight" select="1"/>         <!-- １ＴＲタグの行数             -->

  <!--
    [概要] 定間隔計測表示の帳票を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2005/XX/XX 新規
    [履歴] 2010/12/03 v4-02 対応
    Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.
    @author 2005/XX/XX XXXX XXXX 初版
    @author 2010/12/03 宋   正訓 v4-02 対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">
    <html>
      <head>
        <title>定間隔計測表示</title>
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
        </style>
      </head>
      <body topmargin="0" bgcolor="#ffffff">
        <xsl:apply-templates/>
      </body>
    </html>
  </xsl:template>


  <!--
    [概要] 定間隔計測表示のヘッダ情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="RegIntMeasDispPrint/Header">
    <table border="1" width="920" height="100" bgcolor="#ffffff" bordercolor="#999999">
      <tr>
        <td align="left" COLSPAN="2"><p class="10pt" >エリア： <xsl:value-of select="SitenNm"/></p></td>
        <td align="left" COLSPAN="3"><p class="10pt" >県域： <xsl:value-of select="EigyoNm"/></p></td>
        <td align="left" COLSPAN="4"><p class="10pt" >サービスセンタ： <xsl:value-of select="ScNm"/></p></td>
      </tr>
      <tr>
        <td align="left" COLSPAN="3"><p class="10pt" >ビル： <xsl:value-of select="BillNm"/></p></td>
        <td align="left" COLSPAN="6"><p class="10pt" >ビル読み仮名： <xsl:value-of select="BillKnm"/></p></td>
      </tr>
      <tr>
        <td align="left" COLSPAN="5"><p class="10pt" >資産管理会社： <xsl:value-of select="SisnkaiNm"/></p></td>
        <td align="left" COLSPAN="4"><p class="10pt" >ＥＮＧ設置： <xsl:value-of select="EngInst"/></p></td>
      </tr>
      <tr>
        <td align="left"   bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" >共有警報：</p></td>
        <xsl:choose>
          <xsl:when test="string-length(ComInfo1) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" height="10%" COLSPAN="1" ><p class="10pt" ><B><xsl:value-of select="concat(ComInfo1,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" height="10%" COLSPAN="1" ><p class="10pt" ><B><xsl:value-of select="ComInfo1"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <xsl:choose>
          <xsl:when test="string-length(ComInfo2) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(ComInfo2,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="ComInfo2"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <xsl:choose>
          <xsl:when test="string-length(ComInfo3) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(ComInfo3,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="ComInfo3"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <xsl:choose>
          <xsl:when test="string-length(ComInfo4) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(ComInfo4,'&amp;nbsp;')"  disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="ComInfo4"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <td align="left"   bgcolor="#ffffff" width="10%" COLSPAN="1"><p class="10pt" >ビル状態：</p></td>
        <xsl:choose>
          <xsl:when test="string-length(BillStat1) = 0">
            <td align="center" bgcolor="#ffffff" height="15" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(BillStat1,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" height="15" width="10%" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="BillStat1"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <xsl:choose>
          <xsl:when test="string-length(BillStat2) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" height="10" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(BillStat2,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" height="10" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="BillStat2"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
        <xsl:choose>
          <xsl:when test="string-length(BillStat3) = 0">
            <td align="center" bgcolor="#ffffff" width="10%" height="10" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="concat(BillStat3,'&amp;nbsp;')" disable-output-escaping="yes"/></B></p></td>
          </xsl:when>
          <xsl:otherwise>
            <td align="center" bgcolor="#ffffff" width="10%" height="10" COLSPAN="1"><p class="10pt" ><B><xsl:value-of select="BillStat3"/></B></p></td>
          </xsl:otherwise>
        </xsl:choose>
      </tr>
    </table>
  </xsl:template>

  <!--
    [概要] 定間隔計測表示の本体情報を一ページ分生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="Page">
    <table border="1" width="920" bgcolor="#ffffff" bordercolor="#999999" >
      <tr bgcolor="#cccccc">
        <td align="center" valign="bottom" width="126" ><p class="10pt" >フロア<br/>監視収容</p></td>
        <td align="center" valign="bottom" width="252" ><p class="10pt" >設備・号器・システム番号<br/>設備状態</p></td>
        <td align="center" valign="bottom"><p class="10pt" >警報情報・計測情報</p></td>
      </tr>
      <xsl:apply-templates select="Equip" />
    </table>
    <xsl:apply-templates select="PageBreak" />
  </xsl:template>

  <!--
    [概要] 行の生成を制御します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="Equip">
    <xsl:param name="StrRowNo" select="0"/>
    <xsl:param name="EndRowNo" select="0"/>

    <tr align="left">
      <td align="left"><p class="10pt" >
        <xsl:apply-templates select="Form/Row[@No='1']">
          <xsl:with-param name="StrRowNo" select="$StrRowNo"/>
          <xsl:with-param name="EndRowNo" select="$EndRowNo"/>
        </xsl:apply-templates>
      </p></td>
      <td align="left"><p class="10pt" >
        <xsl:apply-templates select="Form/Row[@No='2']">
          <xsl:with-param name="StrRowNo" select="$StrRowNo"/>
          <xsl:with-param name="EndRowNo" select="$EndRowNo"/>
        </xsl:apply-templates>
      </p></td>
      <td align="left"><p class="10pt" >
        <xsl:apply-templates select="Form/Row[@No='3']">
          <xsl:with-param name="StrRowNo" select="$StrRowNo"/>
          <xsl:with-param name="EndRowNo" select="$EndRowNo"/>
        </xsl:apply-templates>
      </p></td>
    </tr>
  </xsl:template>



  <!--
    [概要] １カラムを生成します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="Row">
    <xsl:param name="StrRowNo" select="0"/>
    <xsl:param name="EndRowNo" select="0"/>
    <!-- 実際の出力を行う -->
    <xsl:if test="($StrRowNo = 0) or ($StrRowNo &lt;= position() and position() &lt;= $EndRowNo)">
      <xsl:choose>
        <!-- ＴＤタグの最後の行を編集している場合 -->
        <xsl:when test="position() = $EndRowNo or position() = last()">
          <xsl:choose>
            <xsl:when test="string-length(.) = 0">
              <xsl:value-of select="concat(.,'&amp;nbsp;')" disable-output-escaping="yes"/>
            </xsl:when>
            <xsl:otherwise>
              <!-- 文字列置換のテンプレートを呼び出す -->
              <xsl:call-template name="replace">
                <xsl:with-param name="str" select="."/>
                <xsl:with-param name="match" select="' '"/>
                <xsl:with-param name="replace" select="'&amp;nbsp;'"/>
              </xsl:call-template>
            </xsl:otherwise>
          </xsl:choose>
        </xsl:when>
        <xsl:otherwise>
          <xsl:choose>
            <xsl:when test="string-length(.) = 0">
              <xsl:value-of select="concat('&amp;nbsp;','&lt;br>')" disable-output-escaping="yes"/>
            </xsl:when>
            <xsl:otherwise>
              <!-- 文字列置換のテンプレートを呼び出す -->
              <xsl:call-template name="replace">
                <xsl:with-param name="str" select="concat(.,'&lt;br>')"/>
                <xsl:with-param name="match" select="' '"/>
                <xsl:with-param name="replace" select="'&amp;nbsp;'"/>
              </xsl:call-template>
            </xsl:otherwise>
          </xsl:choose>
        </xsl:otherwise>
      </xsl:choose>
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
  <xsl:template name="pageBreak" match="PageBreak">
    <xsl:element name="p">
      <xsl:attribute name="class">pageBreak</xsl:attribute>
    </xsl:element>
  </xsl:template>

</xsl:stylesheet>
