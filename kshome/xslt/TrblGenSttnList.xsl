<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<!-- 初期設定項目 -->
<xsl:param name="BorderHight" select="1"/>         <!-- １ＴＲタグの行数             -->


  <!--
  [概要] 故障発生状況一覧帳票を生成するテンプレートです。
  [詳細] 特にありません。
  [備考] 特にありません。
  [履歴] 2005/XX/XX 新規
         2007/11/27 v3_1-20 変更
         2010/12/03 v4-02 対応
         2015/11/05 IE11化対応
  Copyright(c) 2005,2015 NTT FACILITIES. All rights reserved
  @author 2005/XX/XX XX XX 初版
  @author 2007/11/27 方 頴慧 v3_1-20 変更  
  @author 2010/12/03 宋 正訓 v4-02 対応
  @auther 2015/11/05 小柳 光平 IE11化対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">

    <html>
      <head>
        <title>故障発生状況一覧</title>
        <style type="text/css">

          * {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

          p.pageBreak {page-break-before: always; }
          p.pageBreakAfter {page-break-before: always; page-break-after: always; }

          /* IE11化対応 修正行 */
          /* p.8pt { */
          p.pt8 {
            font-size:8pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

          p.10pt {
            font-size:10pt ;
            font-family:'ＭＳ ゴシック', monospace;
          }

        </style>
      </head>
      <body>
        <xsl:apply-templates select="syousai" />
      </body>
    </html>
  </xsl:template>


  <!--
    [概要] 故障発生状況一覧帳票の本体情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="syousai">
      <xsl:apply-templates select="keiho" />
  </xsl:template>

  <xsl:template match="keiho">
    <table width="975" border="1" borderColor="#999999">
        <xsl:apply-templates select="keihou_header" />
        <xsl:apply-templates select="keihou_detail" />
    </table>
    <xsl:apply-templates select="pagebreak1" />
  </xsl:template>

  <!--
    [概要] 故障発生状況一覧帳票のヘッダ情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_header">
    <tr bgcolor="#C0C0C0">
      <!-- IE11化対応 修正開始 -->
      <!-- <td align="center" width="110" rowspan="2"><p class="8pt">エリア<br/>県域<br/>サービスセンタ</p></td> -->
      <!-- <td align="center" width="300" rowspan="2"><p class="8pt">ビル読み仮名<br/>ビル<br/>資産管理会社<br/>フロア<br/>ＲＥ状態</p></td> -->
      <!-- <td align="center" width="280" rowspan="2"><p class="8pt">設備・号器<br/>ユニット台数<br/>資産管理会社<br/>資産管理事業所<br/>設備状態</p></td> -->
      <!-- <td align="center" width="210" rowspan="2"><p class="8pt">警報種別・発生日時<br/>警報内容<br/>対応分類<br/>計測値</p></td> -->
      <!-- <td align="center" width="15" rowspan="2"><p class="8pt">診<br/><br/><br/>断</p></td> -->
      <td align="center" width="110" rowspan="2"><p class="pt8">エリア<br/>県域<br/>サービスセンタ</p></td>
      <td align="center" width="300" rowspan="2"><p class="pt8">ビル読み仮名<br/>ビル<br/>資産管理会社<br/>フロア<br/>ＲＥ状態</p></td>
      <td align="center" width="280" rowspan="2"><p class="pt8">設備・号器<br/>ユニット台数<br/>資産管理会社<br/>資産管理事業所<br/>設備状態</p></td>
      <td align="center" width="210" rowspan="2"><p class="pt8">警報種別・発生日時<br/>警報内容<br/>対応分類<br/>計測値</p></td>
      <td align="center" width="15" rowspan="2"><p class="pt8">診<br/><br/><br/>断</p></td>
      <!-- IE11化対応 修正終了 -->
      <!--v3_1-20 追加開始 -->
      <!-- IE11化対応 修正行 -->
      <!-- <td align="center" width="15" rowspan="2"><p class="8pt">入<br/><br/><br/>局</p></td> -->
      <td align="center" width="15" rowspan="2"><p class="pt8">入<br/><br/><br/>局</p></td>
      <!--v3_1-20 追加終了 -->
      <!-- IE11化対応 修正行 -->
      <!-- <td align="center" width="*" colspan="4"><p class="8pt">マスク情報</p></td> -->
      <td align="center" width="*" colspan="4"><p class="pt8">マスク情報</p></td>
    </tr>
    <tr bgcolor="#C0C0C0">
      <!-- IE11化対応 修正開始 -->
      <!-- <td align="center"><p class="8pt">警<br/><br/>報</p></td> -->
      <!-- <td align="center"><p class="8pt">停<br/><br/>電</p></td> -->
      <!-- <td align="center"><p class="8pt">多<br/><br/>発</p></td> -->
      <!-- <td align="center"><p class="8pt">遠<br/><br/>試</p></td> -->
      <td align="center"><p class="pt8">警<br/><br/>報</p></td>
      <td align="center"><p class="pt8">停<br/><br/>電</p></td>
      <td align="center"><p class="pt8">多<br/><br/>発</p></td>
      <td align="center"><p class="pt8">遠<br/><br/>試</p></td>
      <!-- IE11化対応 修正終了 -->
    </tr>
  </xsl:template>

  <!--
    [概要] 故障発生状況一覧帳票のヘッダ情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_detail">
      <tr valign="upper">
      <td>
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:if test="area != ''">
            <xsl:value-of select="area" /><br/>
          </xsl:if>
          <xsl:if test="keniki != ''">
            <xsl:value-of select="keniki" /><br/>
          </xsl:if>
          <xsl:if test="sc != ''">
            <xsl:value-of select="sc" />
          </xsl:if>
        </p>
      </td>
      <td>
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:if test="yomi != ''">
            <xsl:value-of select="yomi" /><br/>
          </xsl:if>
          <xsl:if test="bil != ''">
            <xsl:value-of select="bil" /><br/>
          </xsl:if>
          <xsl:if test="sisancom != ''">
            <xsl:value-of select="sisancom" /><br/>
          </xsl:if>
          <xsl:if test="floor != ''">
            <xsl:value-of select="floor" /><br/>
          </xsl:if>
          <xsl:if test="re != ''">
            <xsl:value-of select="re" />
          </xsl:if>
       </p>
      </td>
      <td>
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:if test="setubiGouki != ''">
            <xsl:value-of select="setubiGouki" /><br/>
          </xsl:if>
          <xsl:if test="setubi2 != ''">
            <xsl:value-of select="setubi2" /><br/>
          </xsl:if>
          <xsl:if test="unit != ''">
            <xsl:value-of select="unit" /><br/>
          </xsl:if>
          <xsl:if test="sisancom2 != ''">
            <xsl:value-of select="sisancom2" /><br/>
          </xsl:if>
          <xsl:if test="sisanoff != ''">
            <xsl:value-of select="sisanoff" /><br/>
          </xsl:if>
          <xsl:value-of select="setubi" /><br/>
        </p>
      </td>
      <td>
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:if test="syubetu != ''">
            <xsl:value-of select="syubetu" /><br/>
          </xsl:if>
          <xsl:if test="naiyou != ''">
            <xsl:value-of select="naiyou" /><br/>
          </xsl:if>
          <xsl:if test="bunrui != ''">
            <xsl:value-of select="bunrui" /><br/>
          </xsl:if>
          <xsl:for-each select="jyouhou/jyouhou_s">
            <xsl:value-of select="."/><br/>
          </xsl:for-each>
        </p>
      </td>
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:value-of select="sindan" />
        </p>
      </td>
      <!-- v3_1-20 追加開始-->
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:value-of select="nyukyoku" />
        </p>
      </td>
      <!-- v3_1-20 追加終了-->
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:value-of select="keihou" />
        </p>
      </td>
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:value-of select="teiden" />
        </p>
      </td>
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <xsl:value-of select="tahatu" />
        </p>
      </td>
      <td align="center">
        <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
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
