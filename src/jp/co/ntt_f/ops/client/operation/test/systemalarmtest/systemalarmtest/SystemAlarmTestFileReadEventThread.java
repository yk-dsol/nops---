package jp.co.ntt_f.ops.client.operation.test.systemalarmtest.systemalarmtest;

import java.io.BufferedReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.AbstractEventThread;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.OBLineFlgConstants;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.BilInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] TBSE-B情報ファイルの読込を行う為のスレッドです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, JClass 6.3</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 新規</p>
 * <p>[履 歴] 2008/02/13 CW31-0171 SI 修正</p>
 * <p>[履 歴] 2026/02/26 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2007,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/08 原口 雅則 初版
 * @author 2026/02/26 竹村 昇丸 IV-V1-2-1 削除
 */
final class SystemAlarmTestFileReadEventThread extends AbstractEventThread {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestFileReadEventThread.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(SystemAlarmTestFileReadEventThread.class);

    /**
     * BufferedReader です。
     */
    private BufferedReader br = null;

    /**
     * ダイアログです。
     * 処理中に何らかの異常でダイアログを表示するときに設定されます。
     */
    private BaseDialog dialog = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parentFrame 親フレーム
     * @param newBufferdReader BufferedReader
     */
    SystemAlarmTestFileReadEventThread(SystemAlarmTestCL parentFrame, BufferedReader newBufferdReader) {
        super(parentFrame);
        br = newBufferdReader;
    }

    /**
     * <p>[概 要] イベント処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void action() {

      //IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("ファイル読込開始");
//        }
//
//        String fileLine = null;
//        Map map = new HashMap();
//
//        try {
//
//            SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd");
//            SystemAlarmTestCL frame = (SystemAlarmTestCL) getParentFrame();
//
//            // チェック用の日付を生成
//            Calendar cal = Calendar.getInstance();
//            Date sysdate = cal.getTime();
//
//            // 文字列を日付に変換
//            Date bottomDate = null;
//            try {
//
//                bottomDate = df.parse(frame.getCalendar().getDate());
//            } catch (ParseException e) {
//
//                // 変換に失敗することはありえないはず
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("有効範囲：" + bottomDate + "～" + sysdate);
//            }
//
//            // カンマ区切りで分割
//            while ((fileLine = br.readLine()) != null) {
//
//                // 指定された文字列を "," で分割
//                String[] strArray = fileLine.split(",", -1);
//
//                // 分割した要素数チェック
//                if (strArray.length < 8) {
//                    if (MHH.isDebug()) {
//                        MHH.debug("フォーマット不正 - 要素数=" + strArray.length);
//                    }
//                    continue;
//                }
//
//                // 各行のフォーマットは正しいものとして処理する
//
//                // 対象判定
//                if (!judgeTarget(strArray)) {
//                    continue;
//                }
//
//                String billNm = StringUtil.rtrim(
//                        strArray[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_BILL]);
//
//                // ビル名称をキーにMapへ格納
//                SystemAlarmTestTbseBInfo info = (SystemAlarmTestTbseBInfo) map.get(billNm);
//                if (info == null) {
//                    info = new SystemAlarmTestTbseBInfo();
//                    map.put(billNm, info);
//                    info.setBillNm(billNm);
//                    info.setReceiveDateMj(new ArrayList());
//                    info.setReceiveDateMn(new ArrayList());
//                }
//
//                String receiveDateMj = createReceiveDate(
//                        strArray[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_RECEIVE_MJ],
//                        sysdate,
//                        bottomDate);
//                String receiveDateMn = createReceiveDate(
//                        strArray[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_RECEIVE_MN],
//                        sysdate,
//                        bottomDate);
//
//                info.getReceiveDateMj().add(receiveDateMj);
//                info.getReceiveDateMn().add(receiveDateMn);
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("TBSE-B情報:" + map.toString());
//            }
//
//            // 画面表示されているデータとの突合処理
//            List tableRowList = frame.getVisibleTable().getSnapShotGroupRowList();
//            int size = tableRowList.size();
//
//            for (int i = 0; i < size; i++) {
//
//                SystemAlarmTestTableRow row = (SystemAlarmTestTableRow) tableRowList.get(i);
//
//                // CW31-0171 SI 削除開始
//                //row.setTbseBInfo(new SystemAlarmTestTbseBInfo());
//                // CW31-0171 SI 削除終了
//
//                // 旧Ｂ系接続有り以外の場合、処理しない
//                if (row.getInfoTransEquipInfoBO().getObLineFlg() != OBLineFlgConstants.FLAG_ON) {
//                    continue;
//                }
//
//                String billNm = StringUtil.rtrim(row.getInfoTransEquipInfoBO().getBillNm());
//
//                // 突合情報が存在しない場合、処理しない
//                SystemAlarmTestTbseBInfo info = (SystemAlarmTestTbseBInfo) map.get(billNm);
//                if (info == null) {
//                    continue;
//                }
//
//                // 行グループのTBSE-B情報をクリア
//                row.clearTbseB();
//
//                // 行グループにTBSE-B情報を設定
//                row.setTbseBInfo(info);
//
//                if (info.isAlarmNoticeUm()) {
//                    // 警報通知有りの場合、画面に「警報通知有り」を設定
//                    row.setAlarmNoticeBKei();
//                } else {
//                    // 警報通知有り以外の場合、画面の「警報通知有り」を消去
//                    row.clearAlarmNoticeBKei();
//                }
//            }
//
//            // 画面更新
//            frame.getVisibleTable().repaint();
//
//        } catch (IOException e) {
//
//            // ダイアログ表示
//            dialog = BaseDialog.createDialog(
//                    this.getParentFrame(), SystemAlarmTestCL.FUNCTION_NAME,
//                    (String) null,
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    SystemAlarmTestConstants.MESSAGE_ID_FILE_NOT_FOUND);
//
//        } finally {
//
//            if (br != null) {
//                try {
//                    br.close();
//                } catch (IOException ioe) {
//                    // closeに失敗した場合は何もできないので処理しない
//                }
//            }
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("ファイル読込終了");
//        }
      //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 必要な場合のみ使用します。</p>
     * <p>[備 考] 処理中ダイアログを消去後の処理です。</p>
     */
    protected void terminate() {

      //IV-V1-2-1 削除開始
//        if (this.dialog != null) {
//            // ダイアログが存在するとき
//            // AWTイベントディスパッチスレッドで非同期的に実行
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // ダイアログを表示
//                    dialog.showDialog();
//                }
//            });
//        }
        //IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] TBSE-B情報対象の判定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvList TBSE-B情報ファイルの１行分のレコード
     * @return 対象の場合 true 対象外の場合 false
     */
    private boolean judgeTarget(String[] csvList) {

      //IV-V1-2-1 変更開始
//        String siten = StringUtil.rtrim(csvList[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_SITEN]);
//        String eigyo = StringUtil.rtrim(csvList[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_EIGYO]);
//        String sc = StringUtil.rtrim(csvList[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_SC]);
//        String billNm = StringUtil.rtrim(csvList[SystemAlarmTestConstants.TBSE_B_FILE_INDEX_BILL]);
//
//        SystemAlarmTestCL frame = (SystemAlarmTestCL) getParentFrame();
//        BilInfoBO checkBo = frame.getBilInfoBO();
//
//        boolean checker = false;
//
//        do {
//
//            // エリアのチェック
//            if ("".equals(siten)) {
//                break;
//            }
//            if (!StringUtil.rtrim(checkBo.getSitenNm()).equals(siten)) {
//                break;
//            }
//
//            // 県域支店のチェック
//            if (!StringUtil.rtrim(checkBo.getEigyoNm()).equals(eigyo)) {
//                break;
//            }
//
//            // サービスセンタのチェック
//            if (!StringUtil.rtrim(checkBo.getScNm()).equals(sc)) {
//                break;
//            }
//
//            // ビルのチェック（ビル選択時のみ）
//            if (checkBo.getBillId() != null
//                && !StringUtil.rtrim(checkBo.getBillNm()).equals(billNm)) {
//                break;
//            }
//
//            checker = true;
//
//        } while (false);
//
//        return checker;
      return false;
      //IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 受信日時を生成します。</p>
     * <p>[詳 細] 日付のチェックを行い、未設定・範囲外の場合にnullを返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dateString TBSE-B情報ファイルのMJ,MN受信日時
     * @param sysdate システム日時
     * @param bottomDate 日付有効範囲の下限値
     * @return 設定する受信日時
     */
    private String createReceiveDate(String dateString, Date sysdate, Date bottomDate) {

      //IV-V1-2-1 変更開始
//        if ("".equals(dateString)) {
//            // 空文字の場合はnullを返却
//            return null;
//        }
//
//        if ("－".equals(dateString)) {
//            // "－" の場合はnullを返却
//            return null;
//        }
//
//        // 受信日時を日付型へ変換
//        SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm");
//        df.setLenient(true);
//        Date inputDate = null;
//        try {
//            inputDate = df.parse(dateString);
//        } catch (ParseException e) {
//            // 変換に失敗した場合、nullを返却
//            return null;
//        }
//
//        // 日付が有効範囲外の場合
//        if (bottomDate.compareTo(inputDate) > 0
//                || sysdate.compareTo(inputDate) < 0) {
//
//            // nullを返却
//            return null;
//        }
//
//        // チェックＯＫの場合、そのまま返却
//        return dateString;
      return null;
      //IV-V1-2-1 変更終了
    }
}

/*
 * $Log: SystemAlarmTestFileReadEventThread.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
