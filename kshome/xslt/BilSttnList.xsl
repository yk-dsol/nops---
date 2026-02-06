<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <!--
    [概要] ビル状況一覧帳票を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
    [履歴] 2005/XX/XX 新規
           2007/11/27 v3_1-99 変更
           2010/12/03 v4-02 対応
           2015/11/05 IE11化対応
    Copyright(c) 2005,2015 NTT FACILITIES. All rights reserved
    @author 2005/XX/XX XX XX 初版
    @author 2007/11/27 方 頴慧 v3_1-99 変更
    @author 2010/12/03 宋 正訓 v4-02 対応
    @auther 2015/11/05 小柳 光平 IE11化対応
  -->
  <!--v4-02 追加開始-->
  <xsl:output method="html" encoding="Shift_JIS"/>
  <!--v4-02 追加終了-->

  <xsl:template match="/">

    <html>
      <head>
        <title>ビル状況一覧</title>
        <style type="text/css">

          p.pageBreak {page-break-before: always; }
          p.pageBreakAfter {page-break-before: always; page-break-after: always; }

          * {
            font-size:10pt ;
            font-family: 'ＭＳ ゴシック',monospace;
          }

          /* IE11化対応 修正行 */
          /* .8pt { */
          .pt8 {
            font-size:8pt;
            font-family: 'ＭＳ ゴシック',monospace;
          }

          .10pt {
            font-size: 10pt;
            font-family: 'ＭＳ ゴシック',monospace;
          }

        </style>
      </head>
      <body bgcolor="#ffffff">
        <xsl:apply-templates />
      </body>
    </html>
  </xsl:template>


  <!--
    [概要] ビル状況一覧帳票の本体情報を生成するテンプレートです。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="syousai">
    <xsl:apply-templates select="keihou" />
  </xsl:template>

  <xsl:template match="keihou">
    <table width="975" height="100" border="1" bordercolor="#999999">
      <xsl:apply-templates select="keihou_header" />
      <xsl:apply-templates select="keihou_detail" />
    </table>
    <xsl:apply-templates select="pagebreak1" />
  </xsl:template>

  <!--
    [概要] 明細行のタイトルヘッダを生成します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_header">
    <tr bgcolor="#C0C0C0">
      <!-- IE11化対応 修正開始 -->
      <!-- <td align="center" width="129" rowspan="3"><p class="8pt">エリア<br/>県域<br/>サービスセンタ</p></td> -->
      <!-- <td align="center" width="401" rowspan="3"><p class="8pt">ビル読み仮名<br/>ビル<br/>資産管理会社<br/></p></td> -->
      <!-- <td align="center" width="8" rowspan="3"><p class="8pt">特<br/>定<br/>作<br/>業</p></td> -->
      <!-- <td align="center" width="8" rowspan="3"><p class="8pt">入<br/>局</p></td> -->
      <!-- <td align="center" width="8" rowspan="3"><p class="8pt">警<br/>報<br/>マ<br/>ス<br/>ク</p></td> -->
      <!-- <td align="center" width="8" rowspan="3"><p class="8pt"><br/></p></td> -->
      <!-- <td align="center" width="0" rowspan="2" colspan="3" ><p class="8pt">故障</p></td> -->
      <!-- <td align="center" width="43" rowspan="3"><p class="8pt">通信<br/>異常<br/></p></td> -->
      <!-- <td align="center" width="0" rowspan="1" colspan="2" ><p class="8pt">停電<br/></p></td> -->
      <!-- <td align="center" width="0" colspan="4"><p class="8pt">ＥＮＧ状態</p></td> -->
      <!-- <td align="center" width="0" colspan="2"><p class="8pt">蓄電池状態</p></td> -->
      <td align="center" width="129" rowspan="3"><p class="pt8">エリア<br/>県域<br/>サービスセンタ</p></td>
      <td align="center" width="401" rowspan="3"><p class="pt8">ビル読み仮名<br/>ビル<br/>資産管理会社<br/></p></td>
      <td align="center" width="8" rowspan="3"><p class="pt8">特<br/>定<br/>作<br/>業</p></td>
      <td align="center" width="8" rowspan="3"><p class="pt8">入<br/>局</p></td>
      <td align="center" width="8" rowspan="3"><p class="pt8">警<br/>報<br/>マ<br/>ス<br/>ク</p></td>
      <td align="center" width="8" rowspan="3"><p class="pt8"><br/></p></td>
      <td align="center" width="0" rowspan="2" colspan="3" ><p class="pt8">故障</p></td>
      <td align="center" width="43" rowspan="3"><p class="pt8">通信<br/>異常<br/></p></td>
      <td align="center" width="0" rowspan="1" colspan="2" ><p class="pt8">停電<br/></p></td>
      <td align="center" width="0" colspan="4"><p class="pt8">ＥＮＧ状態</p></td>
      <td align="center" width="0" colspan="2"><p class="pt8">蓄電池状態</p></td>
      <!-- IE11化対応 修正終了 -->
    </tr>
    <tr bgcolor="#C0C0C0">
      <!-- IE11化対応 修正開始 -->
      <!-- <td align="center" width="7" rowspan="2"><p class="8pt"><br/></p></td> -->
      <!-- <td align="center" width="89" rowspan="1"><p class="8pt">発生日時</p></td> -->
      <!-- <td align="center" width="8" rowspan="2"><p class="8pt">台<br/>数</p></td> -->
      <!-- <td align="center" width="8" rowspan="2"><p class="8pt">運<br/>転</p></td> -->
      <!-- <td align="center" width="8" rowspan="2"><p class="8pt">故<br/>障</p></td> -->
      <!-- <td align="center" width="59" rowspan="2"><p class="8pt">運転可能<br/>時間</p></td> -->
      <!-- <td align="center" width="8" rowspan="2"><p class="8pt">充<br/>電</p></td> -->
      <td align="center" width="7" rowspan="2"><p class="pt8"><br/></p></td>
      <td align="center" width="89" rowspan="1"><p class="pt8">発生日時</p></td>
      <td align="center" width="8" rowspan="2"><p class="pt8">台<br/>数</p></td>
      <td align="center" width="8" rowspan="2"><p class="pt8">運<br/>転</p></td>
      <td align="center" width="8" rowspan="2"><p class="pt8">故<br/>障</p></td>
      <td align="center" width="59" rowspan="2"><p class="pt8">運転可能<br/>時間</p></td>
      <td align="center" width="8" rowspan="2"><p class="pt8">充<br/>電</p></td>
      <!-- IE11化対応 修正終了 -->
      <!--v3_1-99 削除開始
      <td align="center" width="59" rowspan="2"><p class="8pt">放電<br/>残時間</p></td>
      v3_1-99 削除終了-->
      <!--v3_1-99 追加開始-->
      <!-- IE11化対応 修正行 -->
      <!-- <td align="center" width="59" rowspan="2"><p class="8pt">最短保持<br/>時間</p></td> -->
      <td align="center" width="59" rowspan="2"><p class="pt8">最短保持<br/>時間</p></td>
      <!--v3_1-99 追加終了-->
    </tr>
    <tr bgcolor="#C0C0C0">
      <!-- IE11化対応 修正開始 -->
      <!-- <td align="center" width="43" rowspan="1"><p class="8pt">ＳＭＪ</p></td> -->
      <!-- <td align="center" width="43" rowspan="1"><p class="8pt">ＭＪ</p></td> -->
      <!-- <td align="center" width="43" rowspan="1"><p class="8pt">ＭＮ</p></td> -->
      <!-- <td align="center" width="82" rowspan="1"><p class="8pt">経過時間</p></td> -->
      <td align="center" width="43" rowspan="1"><p class="pt8">ＳＭＪ</p></td>
      <td align="center" width="43" rowspan="1"><p class="pt8">ＭＪ</p></td>
      <td align="center" width="43" rowspan="1"><p class="pt8">ＭＮ</p></td>
      <td align="center" width="82" rowspan="1"><p class="pt8">経過時間</p></td>
      <!-- IE11化対応 修正終了 -->
    </tr>
  </xsl:template>

  <!--
    [概要] 行の生成を制御します。
    [詳細] 特にありません。
    [備考] 特にありません。
  -->
  <xsl:template match="keihou_detail">
    <tr valign="upper">
      <td rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- エリア -->
          <xsl:value-of select="area" /><br/>
          <!-- 県域 -->
          <xsl:value-of select="keniki" /><br/>
          <!-- サービスセンタ -->
          <xsl:value-of select="serviceCenter" />
        </p>
      </td>
      <td rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ビル読み仮名 -->
          <xsl:value-of select="bildnmkana" /><br/>
          <!-- ビル -->
          <xsl:value-of select="bild" /><br/>
          <!-- 資産管理会社 -->
          <xsl:value-of select="sisan" />
        </p>
      </td>
      <td align="center" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 特定作業中 -->
          <xsl:value-of select="tokutei" /><br/>
        </p>
      </td>
      <td align="center" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 入局 -->
          <xsl:value-of select="nyuukyoku" /><br/>
        </p>
      </td>
      <td align="center" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 警報マスク -->
          <xsl:value-of select="alarmmask" /><br/>
        </p>
      </td>
      <td align="center">
        <p style="font: 10pt,ＭＳ ゴシック">
          <!-- 故障M -->
          <xsl:value-of select="trblm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＳＭＪ -->
          <xsl:value-of select="smjm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＭＪ -->
          <xsl:value-of select="mjm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＭＮ -->
          <xsl:value-of select="mnm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 通信異常 -->
          <xsl:value-of select="commtrblm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 停電 -->
          <xsl:value-of select="powerm" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- Ｍ系発生日時 -->
          <xsl:value-of select="maingentim" /><br/>
        </p>
      </td>
      <td align="right" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 台数 -->
          <xsl:value-of select="engnum" /><br/>
        </p>
      </td>
      <td align="right" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 運転 -->
          <xsl:value-of select="engopt" /><br/>
        </p>
      </td>
      <td align="right" valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 故障 -->
          <xsl:value-of select="engtbl" /><br/>
        </p>
      </td>
      <td rowspan="2" align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 運転可能時間 -->
          <xsl:value-of select="engtbltim" /><br/>
        </p>
      </td>
      <td valign="middle" rowspan="2">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 充電 -->
          <xsl:value-of select="discharge" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 放電残時間V48系 -->
          <xsl:value-of select="dischartim" /><br/>
        </p>
      </td>
    </tr>
    <tr valign="upper">
      <td align="center">
        <p style="font: 10pt,ＭＳ ゴシック">
          <!-- 故障B -->
          <xsl:value-of select="trblb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＳＭＪ -->
          <xsl:value-of select="smjb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＭＪ -->
          <xsl:value-of select="mjb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- ＭＮ -->
          <xsl:value-of select="mnb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 通信異常 -->
          <xsl:value-of select="commtrblb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 停電 -->
          <xsl:value-of select="powerb" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- Ｍ系経過時間 -->
          <xsl:value-of select="maingentib" /><br/>
        </p>
      </td>
      <td align="right">
      <!-- IE11化対応 修正行 -->
        <!-- <p class="8pt"> -->
        <p class="pt8">
          <!-- 放電残時間その他 -->
          <xsl:value-of select="dischartie" /><br/>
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
