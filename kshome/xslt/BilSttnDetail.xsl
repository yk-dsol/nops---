<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <!--
  [概要] ビル状況詳細帳票を生成するテンプレートです。
  [詳細] 特にありません。
  [備考] 特にありません。
  [履歴] 2005/XX/XX 新規
         2007/02/07 v2_2-14 変更
         2007/02/15 CWK2-0030S後 変更
         2010/12/03 v4-02 対応
  Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved
  @author 2005/XX/XX XX XX 初版
  @author 2007/02/07 田中 久夫 v2_2-14 変更
  @author 2007/02/15 梶村 健太 CWK2-0030S後 変更
  @author 2010/12/03 宋   正訓 v4-02 対応
  
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">

    <html>
      <head>
        <title>ビル状況詳細</title>

        <style type="text/css">

          * {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

          p.pageBreak {page-break-before: always; }
          p.pageBreakAfter {page-break-before: always; page-break-after: always; }

          p.td {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

        </style>
      </head>
      <body topmargin="0" bgcolor="#ffffff">
        <div align="center">
          <xsl:apply-templates select="syousai" />
        </div>
      </body>
    </html>
  </xsl:template>

  <!--
    [概要] ビル状況詳細帳票の本体情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="syousai">
    <xsl:apply-templates select="page" />
  </xsl:template>

  <xsl:template match="page">
    <xsl:apply-templates select="bil" />
    <xsl:apply-templates select="keiho" />
    <xsl:apply-templates select="pagebreak1" />
  </xsl:template>

  <xsl:template match="keiho">
    <table width="810" border="1" borderColor="#999999">
      <xsl:apply-templates select="keihou_header" />
      <xsl:apply-templates select="keihou_detail" />
    </table>
  </xsl:template>

  <!--
    [概要] ビル状況詳細帳票のタイトルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="bil">

    <table border="1" width="810" height="100"  bgcolor="#ffffff" BORDERCOLOR="#999999">
      <tr>
        <td align="left" colspan="2">
          <p>
              エリア： <xsl:value-of select="area" />
          </p>
        </td>
        <td align="left" colspan="3">
          <p>
              県域： <xsl:value-of select="keniki" />
          </p>
        </td>
        <td align="left" colspan="3">
          <p>
              サービスセンタ： <xsl:value-of select="sc" />
          </p>
        </td>
      </tr>
      <tr>
        <td align="left" colspan="3">
          <p>
              ビル： <xsl:value-of select="bild" />
          </p>
        </td>
        <td align="left" colspan="5">
          <p>
            <xsl:value-of select="yomi" />
          </p>
        </td>
      </tr>
      <tr>
        <td align="left" colspan="5">
          <p>
              資産管理会社： <xsl:value-of select="sisan" />
          </p>
        </td>
        <td align="left" colspan="3">
          <p>
              ＥＮＧ装置： <xsl:value-of select="engsetti" />
          </p>
        </td>
      </tr>
      <tr>
        <td align="center" width="97.5">
          <p>
              共有警報 
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="tuusin" />
          </b>
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="teiden" />
          </b>
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="eng" />
          </b>
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="bkei" />
          </b>
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
              ビル状態
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="nyukyoku" />
          </b>
          </p>
        </td>
        <td align="center" width="97.5">
          <p>
          <b>
              <xsl:value-of select="tokutei" />
          </b>
          </p>
        </td>
      </tr>
    </table>
  </xsl:template>

  <!--
    [概要] 明細行のタイトルヘッダを生成します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_header">
    <tr bgcolor="#C0C0C0">
      <td align="center" width="130" rowspan="2"><p class="td">フロア<br/>ＲＥ状態</p></td>
      <td align="center" width="310" rowspan="2"><p class="td">設備・号器<br/>ユニット台数<br/>資産管理会社<br/>資産管理事業所<br/>設備状態</p></td>
      <td align="center" width="270" rowspan="2"><p class="td">警報種別・発生日時<br/>警報内容<br/>対応分類</p></td>
      <td align="center" width="15" rowspan="2"><p class="td">診<br/>断</p></td>
      <td align="center" width="70" colspan="4"><p class="td">マスク情報</p></td>
    </tr>
    <tr bgcolor="#C0C0C0">
      <td align="center"><p class="td">警報</p></td>
      <td align="center"><p class="td">停電</p></td>
      <td align="center"><p class="td">多発</p></td>
      <td align="center"><p class="td">遠試</p></td>
    </tr>
  </xsl:template>

  <!--
    [概要] 行の生成を制御します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_detail">

    <tr valign="upper">
      <td width="120">
        <p class="td">
          <xsl:value-of select="floor" /><br/>
	<!--v2_2-14 削除開始
          <xsl:value-of select="test" />
          <xsl:value-of select="mtrbl" />
	v2_2-14 削除終了-->
	<!--v2_2-14 追加開始-->
          <xsl:value-of select="mtrbl" />
          <xsl:value-of select="test" />
	<!--v2_2-14 追加終了-->
        </p>
      </td>
      <td>
        <p class="td">
          <xsl:if test="kyouyou != ''">
            <xsl:value-of select="kyouyou" />
          </xsl:if>
          <xsl:if test="gouki != ''">
            <xsl:value-of select="gouki" /><br/>
          </xsl:if>
          <xsl:if test="kobetu != ''">
            <xsl:value-of select="kobetu" /><br/>
          </xsl:if>
          <xsl:if test="unit != ''">
            <xsl:value-of select="unit" /><br/>
          </xsl:if>
          <xsl:if test="kaisya != ''">
            <xsl:value-of select="kaisya" /><br/>
          </xsl:if>
          <xsl:if test="jigyousyo != ''">
            <xsl:value-of select="jigyousyo" /><br/>
          </xsl:if>
          <xsl:value-of select="siken" />
          <xsl:value-of select="sinsetu" /><br/>
        </p>
      </td>
      <td>
        <p class="td">
          <xsl:if test="syubetu != ''">
            <xsl:value-of select="syubetu" />
          </xsl:if>
          <xsl:if test="hassei != ''">
            <xsl:value-of select="hassei" /><br/>
          </xsl:if>
          <xsl:if test="naiyou != ''">
            <xsl:value-of select="naiyou" /><br/>
          </xsl:if>
          <xsl:if test="bunnrui != ''">
            <xsl:value-of select="bunnrui" /><br/>
          </xsl:if>
          <xsl:for-each select="jyouhou/jyouhou_s">
            <xsl:value-of select="."/><br/>
          </xsl:for-each>
        </p>
      </td>
      <!--CWK2-0030S後 削除開始
      <td>
      CWK2-0030S後 削除終了-->
      <!--CWK2-0030S後 追加開始-->
      <td align="center">
      <!--CWK2-0030S後 追加終了-->
        <p class="td">
          <xsl:value-of select="sindan" />
        </p>
      </td>
      <!--CWK2-0030S後 削除開始
      <td>
      CWK2-0030S後 削除終了-->
      <!--CWK2-0030S後 追加開始-->
      <td align="center">
      <!--CWK2-0030S後 追加終了-->
        <p class="td">
          <xsl:value-of select="keihou" />
        </p>
      </td>
      <!--CWK2-0030S後 削除開始
      <td>
      CWK2-0030S後 削除終了-->
      <!--CWK2-0030S後 追加開始-->
      <td align="center">
      <!--CWK2-0030S後 追加終了-->
        <p class="td">
          <xsl:value-of select="teiden" />
        </p>
      </td>
      <!--CWK2-0030S後 削除開始
      <td>
      CWK2-0030S後 削除終了-->
      <!--CWK2-0030S後 追加開始-->
      <td align="center">
      <!--CWK2-0030S後 追加終了-->
        <p class="td">
          <xsl:value-of select="tahatu" />
        </p>
      </td>
      <!--CWK2-0030S後 削除開始
      <td>
      CWK2-0030S後 削除終了-->
      <!--CWK2-0030S後 追加開始-->
      <td align="center">
      <!--CWK2-0030S後 追加終了-->
        <p class="td">
          <xsl:value-of select="ensi" />
        </p>
      </td>
    </tr>

  </xsl:template>

  <!--
    [概要] 改頁を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="pagebreak1">
    <xsl:call-template name ="pageBreak"/>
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

</xsl:stylesheet> 
