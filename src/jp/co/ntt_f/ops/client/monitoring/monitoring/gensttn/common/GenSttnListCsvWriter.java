package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.TextHelper;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlist.CommTrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.commtrblgensttnlistfilter.CommTrblGenSttnListFilterCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlist.TrblGenSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.trblgensttnlistfilter.TrblGenSttnListFilterCL;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;


/**
 * <p>[概 要] 発生状況一覧用のＣＳＶ出力処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/12/22 v2_2-14 変更
 *            2007/02/06 CW23-7004SI バグ修正
 *            2007/02/07 CW23-7012SI バグ修正
 *            2007/09/19 v3_1-20 変更
 *            2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2006/12/22 李 可 v2_2-14 変更
 * @author 2007/02/06 李 可 CW23-7004SI バグ修正
 * @author 2007/02/07 中嶋　善夫 CW23-7012SI バグ修正
 * @author 2007/09/19 方 頴慧 v3_1-20 変更
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public final class GenSttnListCsvWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenSttnListCsvWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    //v3_1-20 変更開始
    ///**
    // * 故障発生状況一覧、停電発生状況一覧のテーブルヘッダー項目です。
    // */
    //CW23-7012SI 変更開始
    //private static final String[] ALARMDETAILS = {
    //        "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社",
    //        "ビル状態（特定作業）", "フロア", "ＲＥ状態（試験中）", "ＲＥ状態（Ｍ系異常）", "設備名（共有）",
    //        "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備状態（試験中）",
    //        "設備状態（新設中）", "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値", "診断",
    //        "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）", "マスク情報（遠隔試験）"
    //};
    //CW23-7012SI 変更終了
    //private static final String[] ALARMDETAILS = {
    //        "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社",
    //        "ビル状態（特定作業）", "フロア", "ＲＥ状態（Ｍ系異常）", "ＲＥ状態（試験中）", "設備名（共有）",
    //        "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備状態（試験中）",
    //        "設備状態（新設中）", "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値", "診断",
    //        "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）", "マスク情報（遠隔試験）"
    //};
    /**
     * 故障発生状況一覧のテーブルヘッダー項目です。
     */
    private static final String[] ALARMDETAILS = {
            "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社",
            "ビル状態（特定作業）", "フロア", "ＲＥ状態（Ｍ系異常）", "ＲＥ状態（試験中）", "設備名（共有）",
            "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備状態（試験中）",
            "設備状態（新設中）", "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "計測値", "診断",
            "入局", "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）", "マスク情報（遠隔試験）"
    };
    //v3_1-20 変更終了

    /**
     * 通信異常発生状況一覧のテーブルヘッダー項目です。
     */

    private static final String[] COMM_ALARMDETAILS = {
            "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社",
            "ビル状態（特定作業）", "フロア", "ＲＥ状態（試験中）", "ＲＥ状態（Ｍ系異常）", "設備名（共有）",
            "設備名（個別）", "号器", "ユニット台数", "設備資産管理会社", "設備資産管理事業所", "設備状態（試験中）",
            "設備状態（新設中）", "警報発生日時", "警報種別", "警報内容", "対応分類", "共有フラグ", "診断",
            "マスク情報（警報）", "マスク情報（停電）", "マスク情報（多発）", "マスク情報（遠隔試験）"
    };

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private GenSttnListCsvWriter() {
    }

    /**
     * <p>[概 要] ＣＳＶ出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 発生状況一覧機能で使用する行グループリスト
     * @param parentFrame 親フレーム
     * @throws CsvHelperException CSV出力に失敗した場合
     */
    public static void outputCsv(List rowGroupList, AbstractFrame parentFrame) throws CsvHelperException {

        ArrayList setCsvList = new ArrayList();
        ArrayList csvlist = new ArrayList();

        // 画面名
        csvlist.add(parentFrame.getTitle());
        setCsvList.add(csvlist);
        csvlist = new ArrayList();

        // テーブルヘッダー項目(通信発生状況一覧の場合は計測値をとります)
        if (parentFrame.getFunctionId().equals(CommTrblGenSttnListCL.FUNCTION_ID)
                || parentFrame.getFunctionId().equals(CommTrblGenSttnListFilterCL.FUNCTION_ID)) {

            for (int i = 0; i < COMM_ALARMDETAILS.length; i++) {

                csvlist.add(COMM_ALARMDETAILS[i]);
            }
        } else {

            for (int i = 0; i < ALARMDETAILS.length; i++) {

                csvlist.add(ALARMDETAILS[i]);
            }
        }

        // ヘッダ
        setCsvList.add(csvlist);

        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            csvlist = new ArrayList();

            AbstractGenSttnListAlarmInfo alarmInfo = ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // エリア
            csvlist.add(alarmInfo.getTableSitenNm());
            // 県域
            csvlist.add(alarmInfo.getEigyoNm());
            // サービスセンタ
            csvlist.add(alarmInfo.getScNm());
            // ビルランク
            csvlist.add(alarmInfo.getTableBillRk());
            // ビル
            csvlist.add(alarmInfo.getTableBillNm());
            // ビル読み仮名
            csvlist.add(alarmInfo.getTableBillKnm());
            // ビル資産管理会社
            csvlist.add(alarmInfo.getTableKSisnkaiNm());
            // ビル状態(特定作業)
            csvlist.add(alarmInfo.getCsvTokuteiOnFlg());
            // フロア
            csvlist.add(alarmInfo.getCsvNewestFloorNm());
            //CW23-7004SI 追加開始
            // 故障発生状況一覧とフィルタ機能の場合
            if (parentFrame.getFunctionId().equals(TrblGenSttnListCL.FUNCTION_ID)
                    || parentFrame.getFunctionId().equals(TrblGenSttnListFilterCL.FUNCTION_ID)) {

                // ＲＥ状態(Ｍ系異常)
                csvlist.add(alarmInfo.getCsvNewestMTroublecFlg());
                // ＲＥ状態(試験中)
                csvlist.add(alarmInfo.getCsvNewestResikenFlg());
            } else {
            //CW23-7004SI 追加終了
            
                // ＲＥ状態(試験中)
                csvlist.add(alarmInfo.getCsvNewestResikenFlg());
                // ＲＥ状態(Ｍ系異常)
                csvlist.add(alarmInfo.getCsvNewestMTroublecFlg());
            //CW23-7004SI 追加行
            }
            //CW23-7004SI 変更終了
            // 設備名(共通)
            csvlist.add(alarmInfo.getCsvNewestSotNm1());
            // 設備(個別)
            csvlist.add(alarmInfo.getCsvNewestSotNm2());
            // 号器
            csvlist.add(alarmInfo.getCsvNewestGoki());
            // ユニット台数
            csvlist.add(alarmInfo.getCsvNewestUnitSu());
            // 設備資産管理会社
            csvlist.add(alarmInfo.getNewestSSisnkaiNm());
            // 設備資産管理事業所
            csvlist.add(alarmInfo.getCsvNewestSisnjgshNm());
            // 設備状態(試験中)
            csvlist.add(alarmInfo.getCsvNewestSikenFlg());
            // 設備状態(新設中)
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
            csvlist.add(alarmInfo.getCsvKyoyuFlg());
            // 通信発生状況一覧でない場合
            if (!parentFrame.getFunctionId().equals(CommTrblGenSttnListCL.FUNCTION_ID)
                    && !parentFrame.getFunctionId().equals(CommTrblGenSttnListFilterCL.FUNCTION_ID)) {

                // 計測値
                String stringMeasure = new String();
                int getGenMeasValInfoListCount = alarmInfo.getGenMeasValInfoList().size();
                if (getGenMeasValInfoListCount > 0) {
                    for (int j = 0; j < getGenMeasValInfoListCount; j++) {

                        GenSttnListMeasValInfo measValueList
                                = (GenSttnListMeasValInfo) alarmInfo.getGenMeasValInfoList().get(j);

                        // 計測値取得
                        String[] measValueDisp = measValueList.getTableMeasValue(alarmInfo.getKeihoSibtCd(),
                                                                                alarmInfo.getSotiIfCd(),
                                                                                alarmInfo.getNewestTm1Value(),
                                                                                alarmInfo.getNewestTm2Value());
                        // 1行目計測値設定
                        stringMeasure = stringMeasure + measValueDisp[0] + "　";

                        // 2行目が計測値nullでない場合
                        if (measValueDisp[1] != null) {

                            // 2行目計測値設定
                            stringMeasure = stringMeasure + measValueDisp[1] + "　";
                        }
                    }

                } else {

                    // 時間しきい値を取得
                    String[] measValueDisp = TextHelper.createTimeThrhld(
                            alarmInfo.getKeihoSibtCd(),
                            alarmInfo.getSotiIfCd(),
                            alarmInfo.getNewestSetteisbtCd1(),
                            alarmInfo.getNewestTm1Value(),
                            alarmInfo.getNewestSetteisbtCd2(),
                            alarmInfo.getNewestTm2Value());

                    for (int j = 0; j < measValueDisp.length; j++) {
                        // 計測値がnullの場合は以降もnullのはずなので処理を抜ける
                        if (measValueDisp[j] == null) {
                            break;
                        }
                        // 計測値設定
                        stringMeasure = stringMeasure + measValueDisp[j] + "　";
                    }
                }
                csvlist.add(stringMeasure);
            }
            // 診断
            csvlist.add(alarmInfo.getCsvGenShindanG());
            //v3_1-20 追加開始
            // 入局
            csvlist.add(alarmInfo.getCsvEnterStat());
            //v3_1-20 追加終了
            // マスク情報(警報)
            csvlist.add(alarmInfo.getCsvNewestKeihoMskcFlg());
            // マスク情報(停電)
            csvlist.add(alarmInfo.getCsvNewestTidenmskcFlg());
            // マスク情報(多発)
            csvlist.add(alarmInfo.getCsvNewestManyMaskFlg());
            // マスク情報(遠試)
            csvlist.add(alarmInfo.getCsvNewestEnsikenFlg());

            setCsvList.add(csvlist);
        }

        CsvHelper.saveFile(setCsvList, parentFrame, FileNameMaker.makeCsvFileName(parentFrame.getTitle()));
    }
}

/*
 * $Log: GenSttnListCsvWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */