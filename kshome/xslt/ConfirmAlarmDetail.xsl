<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <!--
  [概要] 警報確認詳細帳票を生成するテンプレートです。
  [詳細] 特にありません。
  [備考] 特にありません。
  [履歴] 2005/XX/XX 新規
         2006/12/26 v2_2-25 変更
         2007/02/15 CWK2-0030S後 変更
         2010/12/03 v4-02 対応
         2012/04/10 II-V1-4 変更
         2015/11/19 IE11化対応
  Copyright(c) 2005,2015 NTT FACILITIES. All rights reserved
  @author 2005/XX/XX XX XX 初版
  @author 2006/12/26 李 可 v2_2-25 変更
  @author 2007/02/15 梶村 健太 CWK2-0030S後 変更
  @author 2010/12/03 宋   正訓 v4-02 対応
  @author 2012/04/10 水野 陽一 II-V1-4 変更
  @author 2015/11/19 飯島 健一 IE11化対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">

    <html>
      <head>
        <title>警報確認詳細</title>
        <style type="text/css">

          * {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

          /* IE11化対応 追加開始 */
          table {
            border-collapse:collapse;
            border:1px inset silver;
          }

          td {
            border:1px inset silver;
          }
          /* IE11化対応 追加終了 */

          p.pageBreak {page-break-before: always; }
          p.pageBreakAfter {page-break-before: always; page-break-after: always; }

          p.td {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }


        </style>
      </head>
      <body topmargin="0" bgcolor="#ffffff">
        <xsl:apply-templates select="syousai" />
      </body>
    </html>
  </xsl:template>

  <!--
    [概要] 警報確認詳細帳票の本体情報を生成するテンプレートです。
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
    <table align="center" width="976" border="1" cellspacing="0" cellpadding="0">
      <xsl:apply-templates select="keihou_header" />
      <xsl:apply-templates select="keihou_detail" />
    </table>
  </xsl:template>

  <!--
    [概要] 警報確認詳細帳票のタイトルを生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="bil">

    <table align="center" width="976" border="1" cellspacing="0" cellpadding="0">
      <tr valign="upper">
        <td align="left">
          <p class="td">
               　　　エリア　　：<xsl:value-of select="area" />
               　　　　　県域：<xsl:value-of select="keniki" />
               　　　　　サービスセンタ：<xsl:value-of select="sc" />
          </p>
        </td>
        <td char="40" colspan="2">
          <p class="td">
              ＥＮＧ設置：<xsl:value-of select="eng" />
          </p>
        </td>
      </tr>
      <tr height="1">
        <td> 
          <p class="td">
              　　　ビル　　　：<xsl:value-of select="bild" />
              　　　<xsl:value-of select="yomi" />
          </p>
        </td>
        <td char="40" colspan="2">
          <p class="td">
              ビル状態：
          </p>
        </td>
      </tr>
      <tr height="1">
        <td>
          <p class="td">
              　資産管理会社　：<xsl:value-of select="sisan" />
          </p>
        </td>
        <td align="center" width="90">
          <p class="td">
              <xsl:value-of select="tokutei" />
          </p>
        </td>
        <td align="center" width="90">
          <p class="td">
              　<xsl:value-of select="nyukyoku" />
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
      <td align="center" width="71"><p class="td">フロア<br/>ＲＥ状態</p></td>
      <td align="center" width="280"><p class="td">設備・号器<br/>ユニット台数<br/>資産管理会社<br/>資産管理事業所<br/>設備状態</p></td>
      <td align="center" width="224"><p class="td">警報種別<br/>警報内容<br/>対応分類</p></td>
      <td align="center" width="115" style="border-right-style:none"><p class="td">詳細情報</p></td>
      <td align="center" width="110"><p class="td">発生情報</p></td>
      <td align="center" width="110"><p class="td">復旧情報</p></td>
      <td align="center" width="10"><p class="td">診<br/><br/>断</p></td>
      <td align="center" width="29"><p class="td">解除<br/>情報</p></td>
    </tr>
  </xsl:template>

  <!--
    [概要] 行の生成を制御します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_detail">

    <tr valign="upper">
      <td>
        <p class="td">
            <xsl:value-of select="floor" /><br/>
            <xsl:value-of select="re" />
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
              ユニット台数：<xsl:value-of select="unit" /><br/>
            </xsl:if>
            <xsl:if test="kaisya != ''">
              <xsl:value-of select="kaisya" /><br/>
            </xsl:if>
            <xsl:if test="jigyousyo != ''">
              <xsl:value-of select="jigyousyo" /><br/>
            </xsl:if>
            <xsl:if test="siken != ''">
              <xsl:value-of select="siken" />
            </xsl:if>
            <xsl:if test="taiou != ''">
              <xsl:value-of select="taiou" />
            </xsl:if>
            <xsl:if test="sinsetu != ''">
              <xsl:value-of select="sinsetu" />
            </xsl:if>
            <br/>
        </p>
      </td>
      <td>
        <p class="td">
            <xsl:if test="syubetu != ''">
              <xsl:value-of select="syubetu" /><br/>
            </xsl:if>
            <xsl:if test="naiyou != ''">
              <xsl:value-of select="naiyou" /><br/>
            </xsl:if>
            <xsl:if test="bunnrui != ''">
              <xsl:value-of select="bunnrui" />
            </xsl:if><br/>
            <!-- v2_2-25追加開始 -->
	        <xsl:if test="jidouhaisin != ''">
              <xsl:value-of select="jidouhaisin" />
            </xsl:if>
            <br/>
　　　　　　<!-- v2_2-25追加終了 -->
        </p>
      </td>
      <td>
        <p class="td">
            <xsl:for-each select="jyouhou">
                <xsl:value-of select="jyouhou_s"/><br/>
            </xsl:for-each>
        </p>
      </td>
      <td>
        <p class="td">
            <xsl:for-each select="hassei">
                <xsl:value-of select="hassei_s"/><br/>
            </xsl:for-each>
        </p>
      </td>
      <td>
        <p class="td">
            <xsl:for-each select="fukkyuu">
                <xsl:value-of select="fukkyuu_s"/><br/>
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
            <xsl:value-of select="kaijyo1" /><br/>
            <xsl:if test="kaijyo2 != ''">
              <xsl:value-of select="kaijyo2" />
            </xsl:if>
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
