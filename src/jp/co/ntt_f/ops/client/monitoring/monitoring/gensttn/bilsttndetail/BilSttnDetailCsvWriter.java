package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttndetail;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;

/**
 * <p>[概 要] ビル状況詳細用のＣＳＶ出力処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/1/09 v2_2-14変更</p>
 * <p>[履 歴] 2007/2/07 CW22-7012SIバグ修正</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 辻本 雅章
 * @author 2007/1/09 田中 久夫 v2_2-14変更
 * @author 2007/2/07 田中 久夫 CW22-7012SIバグ修正
 */
final class BilSttnDetailCsvWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BilSttnDetailCsvWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ビル状況詳細用の警報・端子種別設定情報です。
     */
    private static final BilSttnDetailComAlarmKindInfo AKI
            = BilSttnDetailComAlarmKindInfo.getInstance();

    /**
     * 機能名にビル状況詳細の画面名を設定します。
     */
    private static final String FUNCTION_NAME = "ビル状況詳細";

    /**
     * ビル詳細項目です。
     */
    private static final String[] BUILDINGDETAILS = {
            "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名",
            "ビル資産管理会社", "ＥＮＧ設置", "ビル状態（入局）", "ビル状態（特定作業）",
            "通信異常（共有）", "停電（共有）", "ＥＮＧ（共有）", "Ｂ系（共有）"
    };

    /**
     * 警報詳細項目です。
     */
    //CW22-7012 SI 修正開始
//    private static final String[] ALARMDETAILS = {
//            "フロア", "ＲＥ状態（試験中）", "ＲＥ状態（Ｍ系異常）", "設備名（共有）",
//            "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社",
//            "設備資産管理事務所", "設備状態（試験中）", "設備状態（新設中）",
//            "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値",
//            "診断", "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）",
//            "マスク情報（遠隔試験）"
//    };
    private static final String[] ALARMDETAILS = {
            "フロア", "ＲＥ状態（Ｍ系異常）", "ＲＥ状態（試験中）", "設備名（共有）",
            "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社",
            "設備資産管理事務所", "設備状態（試験中）", "設備状態（新設中）",
            "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値",
            "診断", "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）",
            "マスク情報（遠隔試験）"
    };
    //CW22-7012 SI 修正終了
 
    /**
     * フラグがONの場合を表す文字列です。
     */
    private static final String FLAG_ON = "有";

    /**
     * フラグがOFFの場合を表す文字列です。
     */
    private static final String FLAG_OFF = "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private BilSttnDetailCsvWriter() {
    }

    /**
     * <p>[概 要] CSVファイルを生成するためのリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-14 変更</p>
     * @param frame 呼び出し元画面
     * @param rowGroupList ビル状況詳細機能で使用する行グループリスト
     * @return CSVファイルを生成するためのリスト
     * @throws CsvHelperException CSV出力に失敗した場合
     */

    static List getCsvList(final BilSttnDetailCL frame, final List rowGroupList) throws CsvHelperException {

        // 画面が保持しているビル情報を取得
        final BilSttnDetailBillInfo bilInfo = frame.getBilSttnDetailBillInfo();

        // 全体を現す結果リスト
        List setCsvList = new ArrayList();
        // 一行を表すリスト
        List csvlist = new ArrayList();

        // 画面名
        csvlist.add(FUNCTION_NAME);
        setCsvList.add(csvlist);

        csvlist = new ArrayList();
        // ビル詳細データ項目
        for (int i = 0; i < BUILDINGDETAILS.length; i++) {
            csvlist.add(BUILDINGDETAILS[i]);
        }
        setCsvList.add(csvlist);

        // ビル詳細データ
        csvlist = new ArrayList();
        // エリア
        csvlist.add(bilInfo.getCsvSitenNm());
        // 県域
        csvlist.add(bilInfo.getCsvEigyoNm());
        // サービスセンタ
        csvlist.add(bilInfo.getCsvScNm());
        // ビルランク記号
        csvlist.add(bilInfo.getBillRkMark());
        // ビル
        csvlist.add(bilInfo.getCsvBillNm());
        // ビル読み仮名
        csvlist.add(bilInfo.getCsvBillKnm());
        // 資産管理会社
        csvlist.add(bilInfo.getCsvKSisnkaiNm());

        // ■ビル状態
        // ＥＮＧ設置
        csvlist.add(bilInfo.getEngEstabl());
        // 入局
        csvlist.add(!AKI.isNyukyokuFlg() && bilInfo.getEnterStat() > 0 ? FLAG_ON : FLAG_OFF);
        // 特定作業計画
        csvlist.add(!AKI.isTokuteiSagyouFlg() && bilInfo.getTokuteiOnFlg() == TokuteiOnFlgConstants.FLAG_ON
                ? FLAG_ON : FLAG_OFF);

        // ■共有警報インジケータ
        // 通信異常（共有）
        csvlist.add(!AKI.isCommTroubleKyoyuFlg()
                && (bilInfo.getCommTrblCnt() + frame.getSelfCommTrblCnt()
                        + bilInfo.getCommTrblComCnt() + frame.getSelfCommTrblComCnt()) > 0 ? FLAG_ON : FLAG_OFF);
        // 停電（共有）
        csvlist.add(!AKI.isPowerFailureKyoyuFlg()
                && (bilInfo.getPowerFailCnt() + frame.getSelfPowerFailCnt()
                        + bilInfo.getPowerFailComCnt() + frame.getSelfPowerFailComCnt()) > 0 ? FLAG_ON : FLAG_OFF);
        //ＥＮＧ（共有）
        // 故障の場合
        if (!AKI.isEngineTroubleFlgKyoyuFlg()
                && (bilInfo.getEngTrblCnt() + frame.getSelfEngTrblCnt()
                        + bilInfo.getEngTrblComCnt() + frame.getSelfEngTrblComCnt()) > 0) {
            csvlist.add("故障");
        // 運転の場合
        } else if (!AKI.isEngineOperationKyoyuFlg()
                && (bilInfo.getEngOpeCnt() + frame.getSelfEngOpeCnt()
                        + bilInfo.getEngOpeComCnt() + frame.getSelfEngOpeComCnt()) > 0) {
            csvlist.add("運転");
        // 異常がない場合
        } else {
            csvlist.add("");
        }
        // Ｂ系（共有）
        csvlist.add(!AKI.isMbKyoyuFlg()
                && (bilInfo.getBcCnt() + frame.getSelfBcCnt()
                        + bilInfo.getBcComCnt() + frame.getSelfBcComCnt()) > 0 ? FLAG_ON : FLAG_OFF);
        setCsvList.add(csvlist);

        //警報詳細項目
        csvlist = new ArrayList();
        for (int i = 0; i < ALARMDETAILS.length; i++) {
            csvlist.add(ALARMDETAILS[i]);
        }
        setCsvList.add(csvlist);

        //警報詳細
        for (int i = 0; i < rowGroupList.size(); i++) {

            // 行リスト作成及び詳細行取得
            csvlist = new ArrayList();
            BilSttnDetailRowGroup row = (BilSttnDetailRowGroup) rowGroupList.get(i);
            BilSttnDetailAlarmInfo alarmInfo = row.getAlarmInfo();

            //フロア
            csvlist.add(alarmInfo.getCsvNewestFloorNm());
            //v2_2-14変更開始
            //ＲＥ状態（RE試験中フラグ）
            //csvlist.add(alarmInfo.getCsvNewestResikenFlg());
            //ＲＥ状態（Ｍ系異常）
            //csvlist.add(alarmInfo.getCsvNewestMTroublecFlg());
            //ＲＥ状態（Ｍ系異常）
            csvlist.add(alarmInfo.getCsvNewestMTroublecFlg());
            //ＲＥ状態（RE試験中フラグ）
            csvlist.add(alarmInfo.getCsvNewestResikenFlg());
            //v2_2-14変更終了

            //設備（共有）
            csvlist.add(alarmInfo.getCsvNewestSotNm1());
            //設備（個別）
            csvlist.add(alarmInfo.getCsvNewestSotNm2());
            //号器
            csvlist.add(String.valueOf(alarmInfo.getCsvNewestGoki()));
            //ユニット台数
            if (alarmInfo.getNewestUnitSu() == NullValueConstants.INT_NULL) {
                csvlist.add("");
            } else {
                csvlist.add(String.valueOf(alarmInfo.getNewestUnitSu()));
            }

            //資産管理会社
            csvlist.add(alarmInfo.getCsvNewestSSisnkaiNm());
            //資産管理事務所
            csvlist.add(alarmInfo.getCsvNewestSisnjgshNm());
            //設備状態（装置試験中）
            csvlist.add(alarmInfo.getCsvNewestSikenFlg());
            //設備状態（新設中試験モードフラグ）
            csvlist.add(alarmInfo.getCsvNewestSinsetuFlg());
            // 発生日時
            csvlist.add(alarmInfo.getCsvAlarmGenDt());
            // 警報種別
            csvlist.add(alarmInfo.getCsvNewestKeihousbtNm());
            // 警報内容
            csvlist.add(alarmInfo.getCsvNewestKeihouNm());
            // 対応分類
            csvlist.add(alarmInfo.getCsvNewestTaioubunruiNm());
            // 共有フラグ
            csvlist.add(alarmInfo.getKyoyuFlg() == KyoyuFlgConstants.EXIST ? "（共有）" : "");
            // 計測値：計測が存在する場合
            StringBuffer keisokuchi = new StringBuffer();
            if (row.getGroupRowCount() > BilSttnDetailRowGroup.DISP_ROW_BOUND) {
                for (int j = BilSttnDetailRowGroup.DISP_ROW_BOUND; j < row.getGroupRowCount(); j++) {
                    BilSttnDetailRowGroup.FifthTableRow keisokuRow
                            = (BilSttnDetailRowGroup.FifthTableRow) row.getTableRow(j);

                    // 計測値を設定
                    keisokuchi.append(keisokuRow.getMeasValueInfo());
                    keisokuchi.append(PaddingCharConstants.DOUBLE_PADDING_CHAR);
                }
            }
            csvlist.add(keisokuchi.toString());

            //診断
            csvlist.add(alarmInfo.getCsvGenShindanG());
            //マスク情報（警報）
            csvlist.add(alarmInfo.getCsvNewestKeihoMskcFlg());
            //マスク情報（停電）
            csvlist.add(alarmInfo.getCsvNewestTeidenmskcFlg());
            //マスク情報（多発）
            csvlist.add(alarmInfo.getCsvNewestManyMaskFlg());
            //マスク情報（遠試）
            csvlist.add(alarmInfo.getCsvNewestEnsikenFlg());

            setCsvList.add(csvlist);
        }

        return setCsvList;
    }
}

/*
 * $Log: BilSttnDetailCsvWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
