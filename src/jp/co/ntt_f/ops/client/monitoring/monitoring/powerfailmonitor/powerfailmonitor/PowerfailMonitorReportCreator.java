package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitor;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.ExcelHelper;
import jp.co.ntt_f.ops.client.base.util.ExcelHelperException;
import jp.co.ntt_f.ops.client.common.util.misc.FileNameMaker;

/**
 * <p>[概 要] 停電監視用の帳票出力処理をするクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - なし。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/22 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/22 浅野 智博 初版
 */
final class PowerfailMonitorReportCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorReportCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 停電監視の帳票テンプレート名称です。
     */
    private static final String TEMPLATE_NAME = "teidenkanshi_format.xls";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からインスタンスを生成することはできません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private PowerfailMonitorReportCreator() {
    }

    /**
     * <p>[概 要] 停電監視用の帳票出力処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowGroupList 停電監視機能で使用する行グループリスト
     * @param parentFrame 親フレーム
     * @throws ExcelHelperException 帳票出力に失敗した場合
     */
    public static void outputReport(List rowGroupList, AbstractFrame parentFrame) throws ExcelHelperException {

        // 帳票全体のデータを格納するリスト
        ArrayList dataList = new ArrayList();
        // 1行分のデータを格納するリスト
        ArrayList record = new ArrayList();

        // データ部
        record = new ArrayList();
        int rowGroupListCount = rowGroupList.size();
        for (int i = 0; i < rowGroupListCount; i++) {

            record = new ArrayList();

            PowerfailMonitorAlarmInfo alarmInfo = ((PowerfailMonitorRowGroup) rowGroupList.get(i)).getAlarmInfo();

            // !!帳票へ出力する順番でリストへaddすること!!
            // 県域
            record.add(alarmInfo.getTableEigyoNm());
            // サービスセンタ
            record.add(alarmInfo.getTableScNm());
            // ビル
            record.add(alarmInfo.getTableBillNm());
            // ビルランク
            record.add(alarmInfo.getCsvBillRk());
            // 特定作業有無
            record.add(alarmInfo.getCsvTokuteiOnFlg());
            // ビル資産管理会社
            record.add(alarmInfo.getTableKSisnkaiNm());
            // 対応分類
            record.add(alarmInfo.getCsvTaioubunruiNm());
            // 受電形態
            record.add(alarmInfo.getReceivedTypeNm());
            // 入局有無
            record.add(alarmInfo.getCsvEnterStat());
            // 業拡有無
            record.add(alarmInfo.getCsvGyokakuFlg());
            // 初回発生/日時
            if (alarmInfo.getFirstGenDate() == null) {
                record.add("");
                // 初回発生/識別
                record.add("");
            } else {
                record.add(alarmInfo.getCsvFirstGenDays() + " "
                        + alarmInfo.getCsvFirstGenHours());
                // 初回発生/識別
                record.add(alarmInfo.getCsvFirstGenDateSbt());
            }
            // 回数
            record.add(alarmInfo.getCsvTeidenNum());
            // 発生/日時
            if (alarmInfo.getLatestGenDate() == null) {
                record.add("");
                // 発生/識別(最新発生日時識別)
                record.add("");
            } else {
                record.add(alarmInfo.getCsvLatestGenDateDays() + " "
                        + alarmInfo.getCsvLatestGenDateHours());
                // 発生/識別(最新発生日時識別)
                record.add(alarmInfo.getCsvLatestGenDateSbt());
            }
            // 復旧/日時
            if (alarmInfo.getLatestRestDate() == null) {
                record.add("");
                // 復旧/識別(最新復旧日時識別)
                record.add("");
            } else {
                record.add(alarmInfo.getCsvLatestRestDateDays() + " "
                        + alarmInfo.getCsvLatestRestDateHours());
                // 復旧/識別(最新復旧日時識別)
                record.add(alarmInfo.getCsvLatestRestDateSbt());
            }
            // 経過/時間
            record.add(alarmInfo.getCsvKeikaTime());
            // 経過時間/識別
            record.add(alarmInfo.getCsvKeikaTimeSbt());
            // 累計経過/時間
            record.add(alarmInfo.getCsvTotalSec());
            // 累計経過/識別
            record.add(alarmInfo.getCsvTotalDtSbt());
            // ＥＮＧ状態/ENG台数
            record.add(alarmInfo.getCsvEngCnt());
            // ＥＮＧ状態/運転台数
            record.add(alarmInfo.getCsvEngOpeCnt());
            // ＥＮＧ状態/故障台数
            record.add(alarmInfo.getCsvEngTrblCnt());
            // ＥＮＧ状態/運転可能時間
            record.add(alarmInfo.getTableEngOpeEnableTm());
            // 蓄電池放電残時間/-48V系
            record.add(alarmInfo.getTableDischargeRemainderTmV48());
            // 蓄電池放電残時間/その他系
            record.add(alarmInfo.getTableDischargeRemainderTmOther());
            // 記事
            record.add(alarmInfo.getCsvKiji());

            dataList.add(record);
        }

        // 出力日時
        String[] option = new String[]{
                ClientUtil.SYSTEM_DATE_FORMAT.format(Calendar.getInstance().getTime())
        };

        // 帳票出力
        ExcelHelper.execReport(dataList, TEMPLATE_NAME, FileNameMaker.makeCsvFileName(parentFrame.getTitle()), option);
    }
}

/*
 * $Log: PowerfailMonitorReportCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */