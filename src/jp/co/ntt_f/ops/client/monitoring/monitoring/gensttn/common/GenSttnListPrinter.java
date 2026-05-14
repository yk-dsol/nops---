package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

// CWK2-0089 SI3 削除行
//import java.io.FileOutputStream;
// CWK2-0089 SI3 削除行
//import java.io.IOException;
import java.util.List;

// CWK2-0089 SI3 削除行
//import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
// CWK2-0089 SI3 削除行
//import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0136MA 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0270SI4 追加行
import jp.co.ntt_f.ops.base.util.misc.XMLUtil;
import jp.co.ntt_f.ops.client.base.util.XsltHelper;
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
// CWK2-0089 SI3 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
// CWK2-0089 SI3 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.HtmlUtil;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.SingleSpaceReplace;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlist.BkupAlarmGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bkupalarmgensttnlistfilter.BkupAlarmGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist.CommTrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter.CommTrblGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlist.PowerfailGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.powerfailgensttnlistfilter.PowerfailGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter.TrblGenSttnListFilterCL;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.XslFileNameConstants;
// CWK2-0136MA 追加行
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;

/**
 * <p>[概 要] 発生状況一覧用の印刷処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/06/05 CWK2-0270 SI4 対応。
 *            2006/09/27 CWK2-0136 MA  対応。
 *            2006/12/22 v2_2-14 変更
 *            2007/02/08 CW22-7012SI バグ修正
 *            2007/09/19 v3_1-20 変更
 *            2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/02/17 梶村 健太 CWK2-0089 SI3 バグ修正
 * @author 2006/06/05 梶村 健太 CWK2-0270 SI4 バグ修正
 * @author 2006/09/27 梶村 健太 CWK2-0136 MA  バグ修正
 * @author 2006/12/22 李 可 v2_2-14 変更
 * @author 2007/02/08 李 可 CW22-7012SI バグ修正
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public final class GenSttnListPrinter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListPrinter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * Ｂ系警報発生状況一覧用の明細行数です。
     */
    private static final int BKUPGENSTTNLIST_DETAIL_LINE = 4;

    // CWK2-0136 MA 追加開始
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GenSttnListPrinter.class);

    /**
     * １ページ当たりの行数です。
     */
    private static final int PAGE_LINE = 38;

    /**
     * 全角スペースです。
     */
    private static final String FULLSPACE = "　";

    // CWK2-0136 MA 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private GenSttnListPrinter() {
    }

    /**
     * <p>[概 要] XMLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     * @param functionId   画面ＩＤ
     * @return XML
     */
    public static String getXml(List rowGroupList, String functionId) {

        StringBuffer strXml = new StringBuffer();
        // CWK2-0270 SI4 修正開始
        //// XML作成
        //strXml.append("<?xml version=\"1.0\" encoding=\"Shift-JIS\"?>");
        //strXml.append("<syousai>");
        //// rowGroupListのサイズ取得
        //int rowGroupListSize = rowGroupList.size();
        //for (int i = 0; rowGroupListSize > i; i++) {
        //
        //    // 計測値が表示されるまでに存在する行数を定義する
        //    int rowNumSize = 0;
        //
        //    // 1行分の警報情報取得
        //    AbstractGenSttnListAlarmInfo alarmInfo =
        //        ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //
        //    strXml.append("<keihou>");
        //    strXml.append("<area>");
        //    strXml.append(alarmInfo.getTableSitenNm());
        //    strXml.append("</area>");
        //    strXml.append("<keniki>");
        //    strXml.append(alarmInfo.getTableEigyoNm());
        //    strXml.append("</keniki>");
        //    strXml.append("<sc>");
        //    strXml.append(alarmInfo.getTableScNm());
        //    strXml.append("</sc>");
        //    strXml.append("<yomi>");
        //    strXml.append(alarmInfo.getPrintBillKnm());
        //    strXml.append("</yomi>");
        //    strXml.append("<bil>");
        //    strXml.append(alarmInfo.getTableBillRk());
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getPrintBillNm()));
        //    strXml.append(alarmInfo.getPrintTokuteiOnFlg());
        //    strXml.append("</bil>");
        //    strXml.append("<sisancom>");
        //    strXml.append(alarmInfo.getPrintKSisnkaiNm());
        //    strXml.append("</sisancom>");
        //    strXml.append("<floor>");
        //    strXml.append(alarmInfo.getTableNewestFloorNm());
        //    strXml.append("</floor>");
        //    strXml.append("<re>");
        //    strXml.append(alarmInfo.getTableNewestResikenFlg());
        //    strXml.append(alarmInfo.getTableNewestMTroublecFlg());
        //    strXml.append("</re>");
        //    strXml.append("<setubiGouki>");
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestSotNm1()));
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestGoki()));
        //    strXml.append("</setubiGouki>");
        //    strXml.append("<setubi2>");
        //    strXml.append(alarmInfo.getTableNewestSotNm2());
        //    strXml.append("</setubi2>");
        //    strXml.append("<unit>");
        //    if (alarmInfo.getNewestUnitSu() != NullValueConstants.INT_NULL) {
        //        strXml.append(alarmInfo.getNewestUnitSu());
        //    }
        //    strXml.append("</unit>");
        //    strXml.append("<sisancom2>");
        //    strXml.append(alarmInfo.getCsvNewestSSisnkaiNm());
        //    strXml.append("</sisancom2>");
        //    strXml.append("<sisanoff>");
        //    strXml.append(alarmInfo.getTableNewestSisnjgshNm());
        //    strXml.append("</sisanoff>");
        //    strXml.append("<setubi>");
        //    strXml.append(alarmInfo.getTableNewestSikenFlg());
        //    strXml.append(alarmInfo.getTableNewestSinsetuFlg());
        //    strXml.append("</setubi>");
        //    strXml.append("<syubetu>");
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihousbtNm()));
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableAlarmGenDt()));
        //    strXml.append("</syubetu>");
        //    strXml.append("<naiyou>");
        //    strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihouNm()));
        //    strXml.append("</naiyou>");
        //    strXml.append("<bunrui>");
        //    strXml.append(alarmInfo.getTableNewestTaioubunruiNm());
        //    strXml.append("</bunrui>");
        //    int genMeasValueListCount = alarmInfo.getGenMeasValInfoList().size();
        //    if (genMeasValueListCount > 0) {
        //
        //        strXml.append("<jyouhou>");
        //        for (int j = 0; genMeasValueListCount > j; j++) {
        //            GenSttnListMeasValInfo measValueList
        //                    = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(j);
        //
        //            strXml.append("<jyouhou_s>");
        //            // 計測値取得
        //            String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
        //                                                                    alarmInfo.getSotiIfCd(),
        //                                                                    alarmInfo.getNewestTm1Value(),
        //                                                                    alarmInfo.getNewestTm2Value());
        //            // 1行目計測値設定
        //            strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
        //            strXml.append("</jyouhou_s>");
        //            rowNumSize++;
        //
        //            // 2行目が計測値nullでない場合
        //            if (measValueDisp[1] != null) {
        //
        //                strXml.append("<jyouhou_s>");
        //                // 2行目計測値設定
        //                strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
        //                strXml.append("</jyouhou_s>");
        //                rowNumSize++;
        //            }
        //        }
        //        strXml.append("</jyouhou>");
        //
        //    } else {
        //
        //        String[] measValueDisp = TextHelper.createTimeThrhld(
        //                alarmInfo.getKeihoSibtCd(),
        //                alarmInfo.getSotiIfCd(),
        //                alarmInfo.getNewestSetteisbtCd1(),
        //                alarmInfo.getNewestTm1Value(),
        //                alarmInfo.getNewestSetteisbtCd2(),
        //                alarmInfo.getNewestTm2Value());
        //
        //        strXml.append("<jyouhou>");
        //        for (int j = 0; j < measValueDisp.length; j++) {
        //            // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
        //            if (measValueDisp[j] == null) {
        //                break;
        //            }
        //            strXml.append("<jyouhou_s>");
        //            // 計測値設定
        //            strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
        //            strXml.append("</jyouhou_s>");
        //            rowNumSize++;
        //        }
        //        strXml.append("</jyouhou>");
        //    }
        //
        //    // １明細分の行数設定
        //    strXml.append("<rownum>");
        //    if (functionId.equals(BkupAlarmGenSttnListCL.FUNCTION_ID)
        //        || functionId.equals(BkupAlarmGenSttnListFilterCL.FUNCTION_ID)) {
        //        strXml.append(BKUPGENSTTNLIST_DETAIL_LINE);
        //    } else {
        //        strXml.append(rowNumSize < 3 ? 6 : rowNumSize + 3);
        //    }
        //    strXml.append("</rownum>");
        //
        //    strXml.append("<sindan>");
        //    strXml.append(alarmInfo.getTableGenShindanG());
        //    strXml.append("</sindan>");
        //    strXml.append("<keihou>");
        //    strXml.append(alarmInfo.getTableNewestKeihoMskcFlg());
        //    strXml.append("</keihou>");
        //    strXml.append("<teiden>");
        //    strXml.append(alarmInfo.getTableNewestTidenmskcFlg());
        //    strXml.append("</teiden>");
        //    strXml.append("<tahatu>");
        //    strXml.append(alarmInfo.getTableNewestManyMaskFlg());
        //    strXml.append("</tahatu>");
        //    strXml.append("<ensi>");
        //    strXml.append(alarmInfo.getTableNewestEnsikenFlg());
        //    strXml.append("</ensi>");
        //    strXml.append("</keihou>");
        //}
        //strXml.append("</syousai>");

        // CWK2-0136 MA 修正開始
        //// XML作成
        //strXml.append("<?xml version=\"1.0\" encoding=\"Shift-JIS\"?>");
        //strXml.append("<syousai>");
        //// rowGroupListのサイズ取得
        //int rowGroupListSize = rowGroupList.size();
        //for (int i = 0; rowGroupListSize > i; i++) {
        //
        //    // 計測値が表示されるまでに存在する行数を定義する
        //    int rowNumSize = 0;
        //
        //    // 1行分の警報情報取得
        //    AbstractGenSttnListAlarmInfo alarmInfo =
        //        ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();
        //
        //    strXml.append("<keihou>");
        //    strXml.append("<area>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableSitenNm()));
        //    strXml.append("</area>");
        //    strXml.append("<keniki>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableEigyoNm()));
        //    strXml.append("</keniki>");
        //    strXml.append("<sc>");
        //    strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableScNm()));
        //    strXml.append("</sc>");
        //    strXml.append("<yomi>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintBillKnm()));
        //  strXml.append("</yomi>");
        //  strXml.append("<bil>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableBillRk()));
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getPrintBillNm()));
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintTokuteiOnFlg()));
        //  strXml.append("</bil>");
        //  strXml.append("<sisancom>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintKSisnkaiNm()));
        //  strXml.append("</sisancom>");
        //  strXml.append("<floor>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestFloorNm()));
        //  strXml.append("</floor>");
        //  strXml.append("<re>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestResikenFlg()));
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestMTroublecFlg()));
        //  strXml.append("</re>");
        //  strXml.append("<setubiGouki>");
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestSotNm1()));
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestGoki()));
        //  strXml.append("</setubiGouki>");
        //  strXml.append("<setubi2>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSotNm2()));
        //  strXml.append("</setubi2>");
        //  strXml.append("<unit>");
        //  if (alarmInfo.getNewestUnitSu() != NullValueConstants.INT_NULL) {
        //      strXml.append(alarmInfo.getNewestUnitSu());
        //  }
        //  strXml.append("</unit>");
        //  strXml.append("<sisancom2>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getCsvNewestSSisnkaiNm()));
        //  strXml.append("</sisancom2>");
        //  strXml.append("<sisanoff>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSisnjgshNm()));
        //  strXml.append("</sisanoff>");
        //  strXml.append("<setubi>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSikenFlg()));
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSinsetuFlg()));
        //  strXml.append("</setubi>");
        //  strXml.append("<syubetu>");
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihousbtNm()));
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableAlarmGenDt()));
        //  strXml.append("</syubetu>");
        //  strXml.append("<naiyou>");
        //  strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihouNm()));
        //  strXml.append("</naiyou>");
        //  strXml.append("<bunrui>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestTaioubunruiNm()));
        //  strXml.append("</bunrui>");
        //  int genMeasValueListCount = alarmInfo.getGenMeasValInfoList().size();
        //  if (genMeasValueListCount > 0) {
        //
        //      strXml.append("<jyouhou>");
        //      for (int j = 0; genMeasValueListCount > j; j++) {
        //          GenSttnListMeasValInfo measValueList
        //                  = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(j);
        //
        //          strXml.append("<jyouhou_s>");
        //          // 計測値取得
        //          String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
        //                                                                  alarmInfo.getSotiIfCd(),
        //                                                                  alarmInfo.getNewestTm1Value(),
        //                                                                  alarmInfo.getNewestTm2Value());
        //          // 1行目計測値設定
        //          strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
        //          strXml.append("</jyouhou_s>");
        //          rowNumSize++;
        //
        //          // 2行目が計測値nullでない場合
        //          if (measValueDisp[1] != null) {
        //
        //              strXml.append("<jyouhou_s>");
        //              // 2行目計測値設定
        //              strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
        //              strXml.append("</jyouhou_s>");
        //              rowNumSize++;
        //          }
        //      }
        //      strXml.append("</jyouhou>");
        //
        //  } else {
        //
        //      String[] measValueDisp = TextHelper.createTimeThrhld(
        //              alarmInfo.getKeihoSibtCd(),
        //              alarmInfo.getSotiIfCd(),
        //              alarmInfo.getNewestSetteisbtCd1(),
        //              alarmInfo.getNewestTm1Value(),
        //              alarmInfo.getNewestSetteisbtCd2(),
        //              alarmInfo.getNewestTm2Value());
        //
        //      strXml.append("<jyouhou>");
        //      for (int j = 0; j < measValueDisp.length; j++) {
        //          // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
        //          if (measValueDisp[j] == null) {
        //              break;
        //          }
        //          strXml.append("<jyouhou_s>");
        //          // 計測値設定
        //          strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
        //          strXml.append("</jyouhou_s>");
        //          rowNumSize++;
        //      }
        //      strXml.append("</jyouhou>");
        //  }
        //
        //  // １明細分の行数設定
        //  strXml.append("<rownum>");
        //  if (functionId.equals(BkupAlarmGenSttnListCL.FUNCTION_ID)
        //      || functionId.equals(BkupAlarmGenSttnListFilterCL.FUNCTION_ID)) {
        //      strXml.append(BKUPGENSTTNLIST_DETAIL_LINE);
        //  } else {
        //      strXml.append(rowNumSize < 3 ? 6 : rowNumSize + 3);
        //  }
        //  strXml.append("</rownum>");
        //
        //  strXml.append("<sindan>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableGenShindanG()));
        //  strXml.append("</sindan>");
        //  strXml.append("<keihou>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestKeihoMskcFlg()));
        //  strXml.append("</keihou>");
        //  strXml.append("<teiden>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestTidenmskcFlg()));
        //  strXml.append("</teiden>");
        //  strXml.append("<tahatu>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestManyMaskFlg()));
        //  strXml.append("</tahatu>");
        //  strXml.append("<ensi>");
        //  strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestEnsikenFlg()));
        //  strXml.append("</ensi>");
        //  strXml.append("</keihou>");
        //}
        //strXml.append("</syousai>");
        //// CWK2-0270 SI4 修正終了

        /* XML情報の設定 */
        // 変数の宣言
        int addRowCnt = 0;                          // 各レコードの行数を加算した行数
        int rowGroupListSize = rowGroupList.size(); // 警報の件数取得

        strXml.append("<?xml version=\"1.0\" encoding=\"Shift-JIS\"?>");
        strXml.append("<syousai>");
        strXml.append("<keiho>");
        strXml.append("<keihou_header/>");
        strXml.append("<keihou_detail>");

        // 警報の件数分処理を繰り返す
        for (int i = 0; i < rowGroupListSize; i++) {

            // 変数の宣言
            int rowLineCnt = 0;                 // 1レコード当たりの行数
            boolean lineOverFlg = false;       // 1レコードで規定行数を超えているか判定するフラグ

            // 1レコード分の警報情報取得
            AbstractGenSttnListAlarmInfo alarmInfo =
                ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // 1レコード分の計測情報件数取得
            int genMeasValueListCount = alarmInfo.getGenMeasValInfoList().size();

            // 1レコード分の行数取得
            rowLineCnt = setRowCnt(alarmInfo, functionId, genMeasValueListCount);

            // 1レコードで1頁を超えていないかチェックする
            if (rowLineCnt > PAGE_LINE) {
                if (MHH.isDebug()) {
                    MHH.debug("頁越" + (i + 1) + "頁");
                }
                lineOverFlg = true;
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("頁内" + (i + 1) + "頁");
                }
                lineOverFlg = false;
            }

            // 行数を加算
            addRowCnt = addRowCnt + rowLineCnt;

            // 加算後の行数が規定行数を超えている場合は改頁し、次頁から始める。
            if (addRowCnt > PAGE_LINE && rowLineCnt < PAGE_LINE) {
                if (MHH.isDebug()) {
                    MHH.debug("頁" + (i + 1) + "頁");
                }
                // 改頁処理
                pageBreak(strXml);
                // 行数設定
                addRowCnt = rowLineCnt;
            // 加算する行数も規定行を超えている場合は規定行以下になるまで減算する。
            } else if (addRowCnt > PAGE_LINE && rowLineCnt >= PAGE_LINE) {

                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }

                    // 改頁処理
                    pageBreak(strXml);
                }

                // 加算する行数が規定行以下になるまで減算する。
                int divCnt = rowLineCnt / PAGE_LINE;
                addRowCnt = rowLineCnt * divCnt;

            } else {
                // 初回頁以外は警報詳細情報タグを開く。
                if (i != 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("開始頁" + (i + 1) + "頁");
                    }

                    strXml.append("<keihou_detail>");
                }
            }

            // 1レコードが規定行数を超えている場合
            if (lineOverFlg) {
                // 変数の宣言
                int retryCnt = rowLineCnt / PAGE_LINE + 1; // 1レコードが跨る頁数(少なくとも1以上の値になる)
                int holdCnt = 0;                           // 頁跨りが生じたときのループ開始位置

                // 行数が１頁分ちょうどの場合は減算します。
                int wkCnt = rowLineCnt % PAGE_LINE;
                if (wkCnt == 0) {
                    retryCnt--;
                }
                // 頁跨り分繰り返す
                for (int j = 0; j < retryCnt; j++) {
                    // 単一階層タグを設定
                    if (j == 0) {
                        // 1レコードの初回頁のみ単一階層タグを設定する。
                        //v2_2-14 変更開始
                        //setSingleTag(true, strXml, alarmInfo);
                        setSingleTag(true, strXml, alarmInfo, functionId);
                        //v2_2-14 変更終了
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(strXml, alarmInfo, genMeasValueListCount, holdCnt, j, PAGE_LINE - 3);
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("頁跨り2ページ目以降");
                            MHH.debug("ホールド値" + holdCnt);
                            MHH.debug("件数" + holdCnt);
                        }
                        strXml.append("</keihou_detail>");
                        // 改頁処理
                        pageBreak(strXml);
                        // 1レコードの2頁以降はタグのみ設定する。
                        //CW22-7012SI 変更開始
                        //setSingleTag(true, strXml, alarmInfo);
                        setSingleTag(true, strXml, alarmInfo, functionId);
                        //CW22-7012SI 変更終了
                        // 複数階層タグを設定
                        holdCnt = setMultiTagOver(strXml, alarmInfo, genMeasValueListCount, holdCnt, j, PAGE_LINE);
                    }

                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("規定行以内");
                }
                // 編集処理
                // 単一階層タグ設定
                //CW22-7012SI 変更開始
                //setSingleTag(true, strXml, alarmInfo);
                setSingleTag(true, strXml, alarmInfo, functionId);
                //CW22-7012SI 変更終了
                // 複数階層タグ設定
                setMultiTagIn(strXml, alarmInfo, genMeasValueListCount);
            }

            // 最終頁以外は警報詳細情報タグを閉じる。
            if (i != rowGroupListSize - 1) {
                if (MHH.isDebug()) {
                    MHH.debug("〆頁" + (i + 1) + "頁");
                }

                strXml.append("</keihou_detail>");
            }
        }
        strXml.append("</keihou_detail>");
        strXml.append("</keiho>");
        strXml.append("</syousai>");

        if (MHH.isDebug()) {
            MHH.debug("監視XML情報" + strXml.toString());
        }
        // CWK2-0136 MA 修正終了

        return strXml.toString();
    }

    /**
     * <p>[概 要] 計測情報から1レコード分の行数を返します。</p>
     * <p>[詳 細] 規定行数より計測情報の行数が多い場合は計測情報の行数を返します。</p>
     * <p>[備 考] 規定行数は6行とします。</p>
     * <p>[履 歴] 2006/09/27 CWK2-0136 MA修正により追加</p>
     * @param alarmInfo 警報情報
     * @param functionId 機能ID
     * @param genMeasValueListCount 計測情報件数
     * @return 1レコード当たりの行数
     */
    private static final int setRowCnt(AbstractGenSttnListAlarmInfo alarmInfo,
                                          String functionId,
                                          int genMeasValueListCount) {
        // 変数の宣言
        int rowNumSize = 0;     // 行数カウンタ
        int rowLineCnt = 0;     // 1レコード当たりの行数(return値)

        if (genMeasValueListCount > 0) {

            for (int i = 0; i < genMeasValueListCount; i++) {
                GenSttnListMeasValInfo measValueList
                        = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);
                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
                                                                         alarmInfo.getSotiIfCd(),
                                                                         alarmInfo.getNewestTm1Value(),
                                                                         alarmInfo.getNewestTm2Value());
                // 1行目計測値設定
                rowNumSize++;
                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {
                    rowNumSize++;
                }
            }
        } else {
            String[] measValueDisp = TextHelper.createTimeThrhld(alarmInfo.getKeihoSibtCd(),
                                                                 alarmInfo.getSotiIfCd(),
                                                                 alarmInfo.getNewestSetteisbtCd1(),
                                                                 alarmInfo.getNewestTm1Value(),
                                                                 alarmInfo.getNewestSetteisbtCd2(),
                                                                 alarmInfo.getNewestTm2Value());
            for (int i = 0; i < measValueDisp.length; i++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[i] == null) {
                    break;
                }
                rowNumSize++;
            }
        }

        // １明細分の行数設定
        if (BkupAlarmGenSttnListCL.FUNCTION_ID.equals(functionId)
            || BkupAlarmGenSttnListFilterCL.FUNCTION_ID.equals(functionId)) {
            rowLineCnt = BKUPGENSTTNLIST_DETAIL_LINE;
        } else {
            rowLineCnt = rowNumSize < 3 ? 6 : rowNumSize + 3;
        }

        return rowLineCnt;
    }

    /**
     * <p>[概 要] 単一階層タグの設定をします。</p>
     * <p>[詳 細] 1レコードが2頁に跨る場合は、2頁以降はタグのみ設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/27 CWK2-0136 MA修正により追加</p>
     * @param setFlg 1レコードが複数頁にまたがったときに、2頁以降か判定するフラグ
     * @param strXml XML
     * @param alarmInfo 警報情報
     * @param functionId 画面ＩＤ
     */
    //private static final void setSingleTag(boolean setFlg,
    //                                          StringBuffer strXml,
    //                                          AbstractGenSttnListAlarmInfo alarmInfo) {
    private static final void setSingleTag(boolean setFlg,
                                              StringBuffer strXml,
                                              AbstractGenSttnListAlarmInfo alarmInfo,
                                              String functionId) {

        if (setFlg) {
            strXml.append("<area>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableSitenNm()));
            strXml.append("</area>");
            strXml.append("<keniki>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableEigyoNm()));
            strXml.append("</keniki>");
            strXml.append("<sc>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableScNm()));
            strXml.append("</sc>");
            strXml.append("<yomi>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintBillKnm()));
            strXml.append("</yomi>");
            strXml.append("<bil>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableBillRk()));
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getPrintBillNm()));
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintTokuteiOnFlg()));
            strXml.append("</bil>");
            strXml.append("<sisancom>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getPrintKSisnkaiNm()));
            strXml.append("</sisancom>");
            strXml.append("<floor>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestFloorNm()));
            strXml.append("</floor>");
            strXml.append("<re>");
            //CW22-7012SI 変更開始
            ////v2_2-14 変更開始
            ////strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestResikenFlg()));
            ////strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestMTroublecFlg()));
            //strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestMTroublecFlg()));
            //strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestResikenFlg()));
            ////v2_2-14 変更終了
            if(functionId.equals(TrblGenSttnListCL.FUNCTION_ID)
                    || functionId.equals(TrblGenSttnListFilterCL.FUNCTION_ID)) {
                strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestMTroublecFlg()));
                strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestResikenFlg()));
            } else {
                strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestResikenFlg()));
                strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestMTroublecFlg()));
            }
            //CW22-7012SI 変更終了
            strXml.append("</re>");
            strXml.append("<setubiGouki>");
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestSotNm1()));
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestGoki()));
            strXml.append("</setubiGouki>");
            strXml.append("<setubi2>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSotNm2()));
            strXml.append("</setubi2>");
            strXml.append("<unit>");
            if (alarmInfo.getNewestUnitSu() != NullValueConstants.INT_NULL) {
                strXml.append(alarmInfo.getNewestUnitSu());
            } else {
                strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            }
            strXml.append("</unit>");
            strXml.append("<sisancom2>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getCsvNewestSSisnkaiNm()));
            strXml.append("</sisancom2>");
            strXml.append("<sisanoff>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSisnjgshNm()));
            strXml.append("</sisanoff>");
            strXml.append("<setubi>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSikenFlg()));
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestSinsetuFlg()));
            strXml.append("</setubi>");
            strXml.append("<syubetu>");
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihousbtNm()));
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableAlarmGenDt()));
            strXml.append("</syubetu>");
            strXml.append("<naiyou>");
            strXml.append(SingleSpaceReplace.replace(alarmInfo.getTableNewestKeihouNm()));
            strXml.append("</naiyou>");
            strXml.append("<bunrui>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestTaioubunruiNm()));
            strXml.append("</bunrui>");
            strXml.append("<sindan>");
            //v2_2-22 変更行
            //strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableGenShindanG()));
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getCsvGenShindanG()));
            strXml.append("</sindan>");
            //v3_1-20 追加開始
            strXml.append("<nyukyoku>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableEnterStat()));
            strXml.append("</nyukyoku>");
            //v3_1-20 追加終了
            strXml.append("<keihou>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestKeihoMskcFlg()));
            strXml.append("</keihou>");
            strXml.append("<teiden>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestTidenmskcFlg()));
            strXml.append("</teiden>");
            strXml.append("<tahatu>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestManyMaskFlg()));
            strXml.append("</tahatu>");
            strXml.append("<ensi>");
            strXml.append(XMLUtil.createCDATASection(alarmInfo.getTableNewestEnsikenFlg()));
            strXml.append("</ensi>");
        } else {
            strXml.append("<area>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</area>");
            strXml.append("<keniki>");
            strXml.append("</keniki>");
            strXml.append("<sc>");
            strXml.append("</sc>");
            strXml.append("<yomi>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</yomi>");
            strXml.append("<bil>");
            strXml.append("</bil>");
            strXml.append("<sisancom>");
            strXml.append("</sisancom>");
            strXml.append("<floor>");
            strXml.append("</floor>");
            strXml.append("<re>");
            strXml.append("</re>");
            strXml.append("<setubiGouki>");
            strXml.append("</setubiGouki>");
            strXml.append("<setubi2>");
            strXml.append("</setubi2>");
            strXml.append("<unit>");
            strXml.append("</unit>");
            strXml.append("<sisancom2>");
            strXml.append("</sisancom2>");
            strXml.append("<sisanoff>");
            strXml.append("</sisanoff>");
            strXml.append("<setubi>");
            strXml.append("</setubi>");
            strXml.append("<syubetu>");
            strXml.append("</syubetu>");
            strXml.append("<naiyou>");
            strXml.append("</naiyou>");
            strXml.append("<bunrui>");
            strXml.append("</bunrui>");
            strXml.append("<sindan>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</sindan>");
            //v3_1-20 追加開始
            strXml.append("<nyukyoku>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</nyukyoku>");
            //v3_1-20 追加終了
            strXml.append("<keihou>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</keihou>");
            strXml.append("<teiden>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</teiden>");
            strXml.append("<tahatu>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</tahatu>");
            strXml.append("<ensi>");
            strXml.append(XMLUtil.createCDATASection(FULLSPACE));
            strXml.append("</ensi>");
        }
    }

    /**
     * <p>[概 要] 改頁処理のXML情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/27 CWK2-0136 MA修正により追加</p>
     * @param strXml XML
     */
    public static final void pageBreak(StringBuffer strXml) {

        strXml.append("<pagebreak1/>");
        strXml.append("</keiho>");
        strXml.append("<keiho>");
        strXml.append("<keihou_header/>");
        strXml.append("<keihou_detail>");
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] 2006/09/27 CWK2-0136 MA修正により追加</p>
     * @param strXml XML
     * @param alarmInfo 警報情報
     * @param genMeasValueListCount 計測情報件数
     * @param holdCnt 頁跨りが生じたときのループ開始位置
     * @param j 頁跨りカウント
     * @param breaker ブレイクする件数
     * @return 頁跨りが生じたときのループ開始位置
     */
    private static final int setMultiTagOver(StringBuffer strXml,
                                                 AbstractGenSttnListAlarmInfo alarmInfo,
                                                 int genMeasValueListCount,
                                                 int holdCnt,
                                                 int j,
                                                 int breaker) {
        // 変数の初期化をする。
        int rowNumSize = 0; // 件数カウント

        // 繰り返し分の文字列の設定
        if (genMeasValueListCount > 0) {
            strXml.append("<jyouhou>");
            for (int i = holdCnt; i < genMeasValueListCount; i++) {
                GenSttnListMeasValInfo measValueList
                        = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
                                                                        alarmInfo.getSotiIfCd(),
                                                                        alarmInfo.getNewestTm1Value(),
                                                                        alarmInfo.getNewestTm2Value());

                strXml.append("<jyouhou_s>");
                // 1行目計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
                strXml.append("</jyouhou_s>");
                rowNumSize++;

                if (rowNumSize >= breaker) {
                    holdCnt = i + 1;
                    break;
                }
                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {

                    strXml.append("<jyouhou_s>");
                    // 2行目計測値設定
                    strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
                    strXml.append("</jyouhou_s>");
                    rowNumSize++;
                    if (rowNumSize >= breaker) {
                        holdCnt = i + 1;
                        break;
                    }
                }
            }
            strXml.append("</jyouhou>");

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(alarmInfo.getKeihoSibtCd(),
                                                                 alarmInfo.getSotiIfCd(),
                                                                 alarmInfo.getNewestSetteisbtCd1(),
                                                                 alarmInfo.getNewestTm1Value(),
                                                                 alarmInfo.getNewestSetteisbtCd2(),
                                                                 alarmInfo.getNewestTm2Value());

            strXml.append("<jyouhou>");
            for (int i = holdCnt; i < measValueDisp.length; i++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[i] == null) {
                    break;
                }
                strXml.append("<jyouhou_s>");
                // 計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[i]));
                strXml.append("</jyouhou_s>");
                // 規定行数を超えた場合
                if (i > j * breaker) {
                    holdCnt = i + 1;
                    break;
                }
            }
            strXml.append("</jyouhou>");
        }
        return holdCnt;
    }

    /**
     * <p>[概 要] 計測情報をXMLタグ情報に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 1頁に収まるレコード情報のみ設定します。</p>
     * <p>[履 歴] 2006/09/27 CWK2-0136 MA修正により追加</p>
     * @param strXml XML
     * @param alarmInfo 警報情報
     * @param genMeasValueListCount 計測情報件数
     */
    private static final void setMultiTagIn(StringBuffer strXml,
                                               AbstractGenSttnListAlarmInfo alarmInfo,
                                               int genMeasValueListCount) {
        // 繰り返し分の文字列の設定
        if (genMeasValueListCount > 0) {

            strXml.append("<jyouhou>");
            for (int i = 0; i < genMeasValueListCount; i++) {

                GenSttnListMeasValInfo measValueList
                        = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(i);

                strXml.append("<jyouhou_s>");
                // 計測値取得
                String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
                                                                         alarmInfo.getSotiIfCd(),
                                                                         alarmInfo.getNewestTm1Value(),
                                                                         alarmInfo.getNewestTm2Value());
                // 1行目計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[0]));
                strXml.append("</jyouhou_s>");

                // 2行目が計測値nullでない場合
                if (measValueDisp[1] != null) {

                    strXml.append("<jyouhou_s>");
                    // 2行目計測値設定
                    strXml.append(SingleSpaceReplace.replace(measValueDisp[1]));
                    strXml.append("</jyouhou_s>");
                }
            }
            strXml.append("</jyouhou>");

        } else {

            String[] measValueDisp = TextHelper.createTimeThrhld(alarmInfo.getKeihoSibtCd(),
                                                                 alarmInfo.getSotiIfCd(),
                                                                 alarmInfo.getNewestSetteisbtCd1(),
                                                                 alarmInfo.getNewestTm1Value(),
                                                                 alarmInfo.getNewestSetteisbtCd2(),
                                                                 alarmInfo.getNewestTm2Value());
            strXml.append("<jyouhou>");
            for (int j = 0; j < measValueDisp.length; j++) {
                // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                if (measValueDisp[j] == null) {
                    break;
                }
                strXml.append("<jyouhou_s>");
                // 計測値設定
                strXml.append(SingleSpaceReplace.replace(measValueDisp[j]));
                strXml.append("</jyouhou_s>");
            }
            strXml.append("</jyouhou>");
        }
    }

    /**
     * <p>[概 要] XMLとXSLTを渡してHTMLを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strXml XML
     * @param functionId 画面ＩＤ
     * @return 生成したHTMLの文字型
     * @throws XsltHelperException HTML生成時に失敗した場合
     */

    public static final String getHtml(String strXml, String functionId) throws XsltHelperException {

        // HTMLの生成
        return XsltHelper.transform(strXml.toString(), getXsltName(functionId));
    }

    ///**
    // * <p>[概 要] HTMLの書き込みをしてIEから出力させます。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0089 SI3 該当部分は未使用ロジックであった為削除。</p>
    // * @param strHtml 画面名
    // * @param parentFrame 親フレーム
    // * @throws IOException HTML生成時に失敗した場合
    // */
    //public final void htmlWriter(String strHtml, AbstractFrame parentFrame) throws IOException {
    //
    //    //ファイル名の取得します。
    //    String filename = FileNameMaker.makeHtmlFileName(parentFrame.getTitle());
    //    // FileOutputStreamクラス生成します。
    //    FileOutputStream fos = new FileOutputStream(filename);
    //    fos.write(strHtml.getBytes());
    //    HtmlUtil.showie(filename);
    //}

    /**
     * <p>[概 要] XSLTのファイル名を返します。</p>
     * <p>[詳 細] XSLTのファイル名をファンクションIDで判断して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  functionId 画面ＩＤ
     * @return XSLTファイル名
     */
    private static String getXsltName(String functionId) {

        if (functionId.equals(TrblGenSttnListCL.FUNCTION_ID)
                || functionId.equals(TrblGenSttnListFilterCL.FUNCTION_ID)) {

            return XslFileNameConstants.PC_XSL_MONITOR_02;
        } else if (functionId.equals(PowerfailGenSttnListCL.FUNCTION_ID)
                || functionId.equals(PowerfailGenSttnListFilterCL.FUNCTION_ID)) {

            return XslFileNameConstants.PC_XSL_MONITOR_03;
        } else if (functionId.equals(CommTrblGenSttnListCL.FUNCTION_ID)
                || functionId.equals(CommTrblGenSttnListFilterCL.FUNCTION_ID)) {

            return XslFileNameConstants.PC_XSL_MONITOR_04;
        } else if (functionId.equals(BkupAlarmGenSttnListCL.FUNCTION_ID)
                || functionId.equals(BkupAlarmGenSttnListFilterCL.FUNCTION_ID)) {

            return XslFileNameConstants.PC_XSL_MONITOR_05;
        }

        return "";
    }

}

/*
 * $Log: GenSttnListPrinter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */