package jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.CsvHelper;
import jp.co.ntt_f.ops.client.base.util.CsvHelperException;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.common.jtable.AbstractGenSttnListRowGroup;

/**
 * <p>[概 要] B系発生状況一覧用のＣＳＶ出力処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] JDK21.0.8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2026/02/20 IV-V1-2-1 変更。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武藤 達彦
 * @author 2026/02/20 申 晙燮 IV-V1-2-1 変更
 */
public final class BkupAlarmGenSttnListCsvWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupAlarmGenSttnListCsvWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BkupAlarmGenSttnListCsvWriter.class);

    /**
     * テーブルヘッダー項目です。
     */
    private static final String[] ALARMDETAILS = {
            "エリア", "県域", "サービスセンタ", "ビルランク", "ビル", "ビル読み仮名", "ビル資産管理会社"
            , "ビル状態（特定作業）", "フロア", "設備名（共有）", "設備名（個別）", "号器", "設備資産管理会社"
            , "設備資産管理事業所", "警報発生日時", "警報種別", "警報内容", "共有フラグ"
            , "マスク情報（多発）"
    };

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private BkupAlarmGenSttnListCsvWriter() {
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

        // テーブルヘッダー項目
        for (int i = 0; i < ALARMDETAILS.length; i++) {
            csvlist.add(ALARMDETAILS[i]);
        }
        setCsvList.add(csvlist);

        int rowGroupListCount = rowGroupList.size();
        // テーブル詳細項目
        for (int i = 0; i < rowGroupListCount; i++) {

            csvlist = new ArrayList();

            AbstractGenSttnListAlarmInfo alarmInfo = ((AbstractGenSttnListRowGroup) rowGroupList.get(i)).getAlarmInfo();
            // エリア
            csvlist.add(alarmInfo.getTableSitenNm());
            // 県域
            csvlist.add(alarmInfo.getTableEigyoNm());
            // サービスセンタ
            csvlist.add(alarmInfo.getTableScNm());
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
            // 設備名(共有)
            csvlist.add(alarmInfo.getCsvNewestSotNm1());
            // 設備(個別)
            csvlist.add(alarmInfo.getCsvNewestSotNm2());
            // 号器
            csvlist.add(alarmInfo.getCsvNewestGoki());
            // 設備資産管理会社
            csvlist.add(alarmInfo.getCsvNewestSSisnkaiNm());
            // 設備資産管理事業所
            csvlist.add(alarmInfo.getCsvNewestSisnjgshNm());
            // 警報発生日時
            csvlist.add(alarmInfo.getCsvAlarmGenDt());
            // 警報種別
            csvlist.add(alarmInfo.getCsvNewestKeihousbtNm());
            // 警報内容
            csvlist.add(alarmInfo.getCsvNewestKeihouNm());
            // 共有フラグ
            csvlist.add(alarmInfo.getCsvKyoyuFlg());
            // マスク情報(多発)
            csvlist.add(alarmInfo.getCsvNewestManyMaskFlg());

            setCsvList.add(csvlist);
        }

        if (MHH.isDebug()) {
            MHH.debug("CVS出力内容：" + setCsvList);
        }
        CsvHelper.saveFile(setCsvList, parentFrame, FileNameMaker.makeCsvFileName(parentFrame.getTitle()));

    }
}

/*
 * $Log: BkupAlarmGenSttnListCsvWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */