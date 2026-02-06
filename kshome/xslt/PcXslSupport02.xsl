<?xml version="1.0" encoding="Shift_JIS"?>
<?xml-stylesheet type="text/xml"?>
<xsl:stylesheet version="1.0"
        xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
<!--
 [概 要]対応基本情報帳票を生成するテンプレートです。
 [詳 細]特にありません。
 [備 考]特にありません。
 [履 歴]2007/01/15 変更。
 [履 歴]2007/02/07 v2_2-32 変更
 [履 歴]2010/12/03 v4-02 対応
 Copyright(c)2005,2010 NTT FACILITIES.All right reserved.
 @author 2007/01/15 田中 正晃 v2_2-32 変更
 @author 2007/02/07 小西仁志 v2_2-32変更
 @author 2010/12/03 宋   正訓 v4-02 対応
 -->
<!--v4-02 追加開始-->
<xsl:output method="html" encoding="Shift_JIS"/>
<!--v4-02 追加終了-->

<xsl:param name="FirstRestriction" select="6"/>   <!-- 画面最大表示件数１画面目 -->

<xsl:template match="/">
<html>
<head>
<title>対応基本+履歴情報</title>
  <style type="text/css">
	p.pageBreak {page-break-before: always; }
	p.pageBreakAfter {page-break-before: always; page-break-after: always; }
	.10pt {
		font-size:10pt;
		font-family:'ＭＳ ゴシック',monospace;
	}
	td{font-size:8px;}
  </style>
</head>
<body bgcolor="#ffffff">
	<BR></BR>
    <xsl:apply-templates select="/support/supportinfo" />
</body>
</html>
</xsl:template>

<xsl:template match="supportinfo">
    <xsl:apply-templates select="pagebreak1" />
    <xsl:apply-templates select="support_basic" />
    <xsl:apply-templates select="support_history" />
</xsl:template>

<xsl:template match="support_basic">
    <TABLE width="100%" border="1" borderColor="#999999">
        <xsl:apply-templates select="support_basic_header" />
        <xsl:apply-templates select="support_basic_detail" />
    </TABLE>
</xsl:template>

<xsl:template match="support_basic_detail" >
      <TR VALIGN="TOP" ALIGN="LEFT">
        <TD>
            <xsl:value-of select="taiouNo" /><BR></BR>
            <xsl:value-of select="taiouJyoutai" /><BR></BR>
            <xsl:value-of select="scHikitugiFlg" /><BR></BR>
            <!-- v2_2-32 追加開始 -->
            <xsl:choose>
	            <xsl:when test="functionId='F010200'">
	            	<xsl:value-of select="opcHyojiNm" /><BR></BR>
	            </xsl:when>
	            <xsl:when test="functionId='F010500'">
	            	<xsl:value-of select="opcHyojiNm" /><BR></BR>
	            </xsl:when>
            </xsl:choose>
            <!-- v2_2-32 追加終了 -->
            <xsl:value-of select="taiouYusenCd" /><BR></BR>
            <xsl:value-of select="johokbnCd" /><BR></BR>
            <xsl:value-of select="johosbtNm" />
        </TD>
        <TD>
            <xsl:value-of select="sitenNm" /><BR></BR>
            <xsl:value-of select="eigyoNm" /><BR></BR>
            <xsl:value-of select="scNm" /><BR></BR>
            <xsl:apply-templates select="billKnm_info" />
            <xsl:value-of select="billNm" /><BR></BR>
            <xsl:value-of select="engineFlgNm" /><BR></BR>
            <xsl:value-of select="tokuteiOnFlg" /><BR></BR>
            <xsl:apply-templates select="sisnkaiBkNm_info" />
        </TD>
        <TD>
            <xsl:value-of select="floorTaNm" /><BR></BR>
            <xsl:value-of select="taiouSotNm" /><BR></BR>
            <xsl:value-of select="sotNm2" /><BR></BR>
            <xsl:value-of select="goki" /><BR></BR>
            <xsl:value-of select="unitSu" /><BR></BR>
            <xsl:apply-templates select="sisnkaiTaNm_info" />
            <xsl:value-of select="sisnjgshNm" />
        </TD>
        <TD>
            <xsl:value-of select="keihousbtNm" /><BR></BR>
            <xsl:value-of select="keihouTaNm" /><BR></BR>
            <xsl:value-of select="taioubunruiNm" /><BR></BR>
            <xsl:value-of select="hatuDt" /><BR></BR>
            <xsl:value-of select="hukuDt" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:apply-templates select="zerohou_info" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:value-of select="renDenCd" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:value-of select="kaketukeReCd" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:value-of select="kaketukeCd" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:value-of select="syuuriCd" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:apply-templates select="renend_info" />
        </TD>
        <TD ALIGN="CENTER">
            <xsl:value-of select="eknsaCd" />
        </TD>
        <TD>
            <xsl:apply-templates select="kiji_naiyo" />
        </TD>
        <TD>
            <xsl:value-of select="tidenGeinCd" /><BR></BR>
            <xsl:value-of select="syukeiKbn" />
        </TD>
        <TD>
            <xsl:apply-templates select="fdcNo_info" />
        </TD>
        <TD>
            <xsl:apply-templates select="makerNm_info" />
        </TD>
        <TD>
            <xsl:value-of select="taiouHakkouMdt" /><BR></BR>
			<xsl:apply-templates select="taiouHakkouKnm_info" />
			<xsl:apply-templates select="taiouHakkouBnm_info" />
			<xsl:apply-templates select="taiouHakkouNm_info" />
            <xsl:value-of select="taiouKanMdt" /><BR></BR>
			<xsl:apply-templates select="taiouEndKnm_info" />
			<xsl:apply-templates select="taiouEndBnm_info" />
			<xsl:apply-templates select="taiouEndNm_info" />
        </TD>
    </TR>
</xsl:template>

<xsl:template match="billKnm_info">
    <xsl:value-of select="billKnm" /><BR></BR>
</xsl:template>

<xsl:template match="sisnkaiBkNm_info">
    <xsl:value-of select="sisnkaiBkNm" /><BR></BR>
</xsl:template>

<xsl:template match="sisnkaiTaNm_info">
    <xsl:value-of select="sisnkaiTaNm" /><BR></BR>
</xsl:template>

<xsl:template match="makerNm_info">
    <xsl:value-of select="makerNm" /><BR></BR>
</xsl:template>

<xsl:template match="fdcNo_info">
    <xsl:value-of select="fdcNo" /><BR></BR>
</xsl:template>

<xsl:template match="kiji_naiyo">
    <xsl:value-of select="kiji400" /><BR></BR>
</xsl:template>

<xsl:template match="zerohou_info">
    <xsl:value-of select="zerohouSu" /><BR></BR>
</xsl:template>

<xsl:template match="renend_info">
    <xsl:value-of select="renEndCd" /><BR></BR>
</xsl:template>

<xsl:template match="taiouHakkouKnm_info">
    <xsl:value-of select="taiouHakkouKnm" /><BR></BR>
</xsl:template>

<xsl:template match="taiouHakkouBnm_info">
    <xsl:value-of select="taiouHakkouBnm" /><BR></BR>
</xsl:template>

<xsl:template match="taiouHakkouNm_info">
    <xsl:value-of select="taiouHakkouNm" /><BR></BR>
</xsl:template>

<xsl:template match="taiouEndKnm_info">
    <xsl:value-of select="taiouEndKnm" /><BR></BR>
</xsl:template>

<xsl:template match="taiouEndBnm_info">
    <xsl:value-of select="taiouEndBnm" /><BR></BR>
</xsl:template>

<xsl:template match="taiouEndNm_info">
    <xsl:value-of select="taiouEndNm" /><BR></BR>
</xsl:template>

<xsl:template match="support_basic_header">
  <TR VALIGN="TOP" bgcolor="#c0c0c0" > 
    <TD WIDTH="8%" ALIGN="CENTER" ROWSPAN="2">
      対応番号<BR></BR>
      対応状態<BR></BR>
      ＳＣ引継<BR></BR>
      <!-- v2_2-32 追加開始 -->
      <xsl:choose>
        <xsl:when test="functionId='F010200'">
    	  ＯＰＣ表示<BR></BR>
        </xsl:when>
        <xsl:when test="functionId='F010500'">
    	  ＯＰＣ表示<BR></BR>
        </xsl:when>
      </xsl:choose>
      <!-- v2_2-32 追加終了 -->
      優先度<BR></BR>
      情報区分<BR></BR>
      情報種別
    </TD>
    <TD WIDTH="16%" ALIGN="CENTER" ROWSPAN="2">
      エリア<BR></BR>
      県域 <BR></BR>
      サービスセンタ<BR></BR>
      ビル読み仮名<BR></BR>
      ビル <BR></BR>
      ＥＮＧ設置 <BR></BR>
      特定作業<BR></BR>
      資産管理会社<BR></BR>
    </TD>
    <TD WIDTH="16%" ALIGN="CENTER" ROWSPAN="2">
      フロア<BR></BR>
      設備<BR></BR>
      号器<BR></BR>
      ユニット台数<BR></BR>
      資産管理会社<BR></BR>
      資産管理事業所<BR></BR>
    </TD>
    <TD WIDTH="8%" ALIGN="CENTER" ROWSPAN="2">
      警報種別<BR></BR>
      警報内容<BR></BR>
      対応分類<BR></BR>
      発生日時<BR></BR>
      復旧日時
    </TD>
    <TD WIDTH="7%" ALIGN="CENTER" COLSPAN="7">
      対応進捗状況
    </TD>
    <TD WIDTH="13%" ALIGN="CENTER" VALIGN="TOP" ROWSPAN="2">
      記事
    </TD>
    <TD WIDTH="6%" ALIGN="CENTER" VALIGN="TOP" ROWSPAN="2">
      停電原因<BR></BR>
      集計区分
    </TD>
    <TD WIDTH="6%" ALIGN="CENTER" VALIGN="TOP" ROWSPAN="2">
      ＦＤＣ
    </TD>
    <TD WIDTH="6%" ALIGN="CENTER" VALIGN="TOP" ROWSPAN="2">
      メーカ公開
    </TD>
    <TD WIDTH="16%" ALIGN="CENTER" VALIGN="TOP" ROWSPAN="2">
      対応発行<BR></BR><BR></BR><BR></BR><BR></BR>
      対応完了
    </TD>
  </TR>
  <TR VALIGN="TOP" bgcolor="#c0c0c0"> 
     <TD WIDTH="1%" ALIGN="CENTER">
      ０<BR></BR>
      報<BR></BR>
      連<BR></BR>
      絡<BR></BR>
      <BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      電<BR></BR>
      力<BR></BR>
      会<BR></BR>
      社<BR></BR>
      連<BR></BR>
      絡<BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      駆<BR></BR>
      付<BR></BR>
      け<BR></BR>
      要<BR></BR>
      請<BR></BR>
      <BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      駆<BR></BR>
      付<BR></BR>
      け<BR></BR>
      <BR></BR>
      <BR></BR>
      <BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      修<BR></BR>
      理<BR></BR>
      ・<BR></BR>
      措<BR></BR>
      置<BR></BR>
      <BR></BR>
      <BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      終<BR></BR>
      報<BR></BR>
      連<BR></BR>
      絡<BR></BR>
      <BR></BR>
      <BR></BR>
    </TD>
    <TD WIDTH="1%" ALIGN="CENTER">
      最<BR></BR>
      終<BR></BR>
      検<BR></BR>
      査<BR></BR>
      <BR></BR>
      <BR></BR>
    </TD>
  </TR>
</xsl:template>

<xsl:template match="support_history">
    <xsl:apply-templates select="pagebreak2" />
    <TABLE width="100%" border="1" borderColor="#999999">
        <xsl:apply-templates select="support_history_header" />
        <xsl:apply-templates select="support_history_detail" />
    </TABLE>
    <xsl:apply-templates select="pagebreak1" />
</xsl:template>

<xsl:template match="support_history_detail" >
      <TR VALIGN="TOP">
        <TD>
            <xsl:value-of select="taiouMdt" /><BR></BR>
            <xsl:value-of select="taiouKbnNm" />
        </TD>
        <TD>
            <xsl:value-of select="sitenNm" /><BR></BR>
            <xsl:value-of select="eigyoNm" /><BR></BR>
            <xsl:value-of select="scNm" /><BR></BR>
            <xsl:apply-templates select="billKnm_info" />
            <xsl:value-of select="billNm" /><BR></BR>
            <xsl:apply-templates select="sisnkaiBkNm_info" />
        </TD>
        <TD>
            <xsl:value-of select="floorTaNm" /><BR></BR>
            <xsl:value-of select="reSiken" /><BR></BR>
            <xsl:value-of select="taiouSotNm" /><BR></BR>
            <xsl:value-of select="sotNm2" /><BR></BR>
            <xsl:value-of select="goki" /><BR></BR>
            <xsl:value-of select="unitSu" /><BR></BR>
            <xsl:apply-templates select="sisnkaiTaNm_info" />
            <xsl:value-of select="sisnjgshNm" /><BR></BR>
            <xsl:value-of select="setSiken" />
        </TD>
        <TD>
            <xsl:value-of select="keihousbtNm" /><BR></BR>
            <xsl:value-of select="keihouTaNm" /><BR></BR>
            <xsl:value-of select="taioubunruiNm" /><BR></BR>
            <xsl:value-of select="heHuflg" />
        </TD>
        <TD>
            <xsl:apply-templates select="audiCompNm_info" />
			<xsl:apply-templates select="audiBumnNm_info" />
			<xsl:apply-templates select="audiTaioTaNm_info" />
			<xsl:apply-templates select="audiTel_info" />
            <xsl:value-of select="renrakuDom" /><BR></BR>
            <xsl:apply-templates select="jisya_info" />
			<xsl:apply-templates select="jibmn_info" />
			<xsl:apply-templates select="taiouNm_info" />
        </TD>
        <TD>
            <xsl:apply-templates select="taiou_naiyo" />
        </TD>
        <TD>
            <xsl:value-of select="renrakusNm" /><BR></BR>
            <xsl:value-of select="renrakuKekaNm" /><BR></BR>
            <xsl:value-of select="audiJryoDt" /><BR></BR>
            <xsl:value-of select="relatedFileCnt" />
        </TD>
        <TD>
            <xsl:apply-templates select="mask_info" />
        </TD>
    </TR>
</xsl:template>

<xsl:template match="mask_info">
    <xsl:value-of select="maskdata" /><BR></BR>
</xsl:template>

<xsl:template match="taiou_naiyo">
    <xsl:value-of select="taiouNaiyo" /><BR></BR>
</xsl:template>

<xsl:template match="audiCompNm_info">
    <xsl:value-of select="audiCompNm" /><BR></BR>
</xsl:template>

<xsl:template match="audiBumnNm_info">
    <xsl:value-of select="audiBumnNm" /><BR></BR>
</xsl:template>

<xsl:template match="audiTaioTaNm_info">
    <xsl:value-of select="audiTaioTaNm" /><BR></BR>
</xsl:template>

<xsl:template match="audiTel_info">
    <xsl:value-of select="audiTel" /><BR></BR>
</xsl:template>

<xsl:template match="jisya_info">
    <xsl:value-of select="jisya" /><BR></BR>
</xsl:template>

<xsl:template match="jibmn_info">
    <xsl:value-of select="jibmn" /><BR></BR>
</xsl:template>

<xsl:template match="taiouNm_info">
    <xsl:value-of select="taiouNm" /><BR></BR>
</xsl:template>

<xsl:template match="support_history_header">
  <TR VALIGN="TOP" bgcolor="#c0c0c0"> 
    <TD  WIDTH="8%"  ALIGN="CENTER">
      対応日時<BR></BR>
      対応区分
    </TD>
    <TD WIDTH="16%" ALIGN="CENTER">
      エリア<BR></BR>
      県域 <BR></BR>
      サービスセンタ<BR></BR>
      ビル読み仮名<BR></BR>
      ビル <BR></BR>
      資産管理会社<BR></BR>
    </TD>
    <TD WIDTH="16%" ALIGN="CENTER">
      フロア<BR></BR>
      ＲＥ状態<BR></BR>
      設備<BR></BR>
      号器<BR></BR>
      ユニット台数<BR></BR>
      資産管理会社<BR></BR>
      資産管理事業所<BR></BR>
      設備状態<BR></BR>
    </TD>
    <TD WIDTH="8%" ALIGN="CENTER">
      警報種別<BR></BR>
      警報内容<BR></BR>
      対応分類<BR></BR>
      発生／復旧<BR></BR>
    </TD>
    <TD WIDTH="19%" ALIGN="CENTER">
      対応先<BR></BR><BR></BR><BR></BR><BR></BR>
      連絡方向<BR></BR>
      対応元
    </TD>
    <TD WIDTH="15%" ALIGN="CENTER">
      対応内容
     </TD>
    <TD WIDTH="9%" ALIGN="CENTER">
      連絡手段<BR></BR>
      連絡結果<BR></BR>
      メール受領確認日時<BR></BR>
      関連ファイル
    </TD>
    <TD WIDTH="10%" ALIGN="CENTER">
      計測情報<BR></BR>
      診断情報<BR></BR>
      マスク状態<BR></BR>
    </TD>
  </TR>
</xsl:template>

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
