package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.alarmtimemanage;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.supportalarmanalyze.alarmtimemanage.AlarmPublish;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLogUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] タイムアウト機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。
 *            2006/09/20 CWK2-0142FC2 対応</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 * @author 2006/09/20 藤本 勇人 CWK2-0142FC2 対応
 */
public class AlarmTimeoutBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "BF4108";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "タイムアウト機能";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END = "LZ00107";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "AlarmTimeoutBC";

    /**
     * ヒント句
     */
    private static final String HINT = DBUtil.createSelHintComment("AlarmTimeoutBC");

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public AlarmTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] タイマアウト処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);
        // CWK2-0030MA追加行
        AlarmTimeoutBO resBo = null;
        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // コンテキストからタイムアウト電文を取得
            AlarmTimeoutBO message = (AlarmTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            if (MHH.isDebug()) {
                MHH.debug(context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY).getClass().getName() + "ビオを取得します。");
                MHH.debug(context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY).getClass().getName() + "の情報は"
                        + context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY).toString());
            }

            /*
             * アラーム消去処理
             */
            if (deleteAlarm(conn, message)) {
                // 終了ログを出力する。
                log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

                // 当処理を終了する。
                return;
            }

            /*
             * アラームキャンセル確認処理
             */
            // CWK2-0030MA 修正開始
            //if (cancelAlarm(conn, message)) {
            Map taskAlarm = cancelAlarm(conn, message);
            if (taskAlarm == null) {
            // CWK2-0030MA 修正終了
                // 終了ログを出力する。
                log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);

                // 当処理を終了する。
                return;
            }

            /*
             * アラームの属する東西OPC区分を取得
             */
            AlarmOpcSbtGetDAO dao = new AlarmOpcSbtGetDAO(message.getUserId());
            // daoを実行
            List opcGetResult = (List)dao.select(conn, message);
            // 結果を取得
            int almOpcSbtCd = NullValueConstants.INT_NULL;
            if (!opcGetResult.isEmpty()) {
                almOpcSbtCd = ((Integer)opcGetResult.get(0)).intValue();
            }

            /*
             * 配信サーバへの電文オブジェクトを作成
             */
            AlarmPublish publishingSrvrReq = new AlarmPublish();
            // アラーム設定ID
            publishingSrvrReq.setAlmsId(message.getAlmsId());
            // アラームの属するOPC区分
            publishingSrvrReq.setAlarmOpcKbn(almOpcSbtCd);
            // 機能 ID
            publishingSrvrReq.setSenderFunctionId(FUNCTION_ID);
            // メッセージＩＤ
            publishingSrvrReq.setMessageId("CF4102");

            if (MHH.isDebug()) {
                MHH.debug(publishingSrvrReq.getClass().getName() + "の情報は" + publishingSrvrReq.toString());
            }

            /*
             * 配信サーバへ電文送信
             */
            sendToPublishingServer(publishingSrvrReq);

            // アラーム再設定確認を行う。
            alarmSaiKakuning(conn, message);

            // CWK2-0030MA 追加開始
            // レスポンスの編集を行なう
            // アラーム名称
            message.setAlmNm((String)taskAlarm.get("A_ALM_NM"));
            // 対応基本ＩＤ
            message.setTaiouId(Long.parseLong(taskAlarm.get("A_TAIOU_ID").toString()));
            // CWK2-0030MA 追加終了
            resBo = message;
            
        } catch (SQLException sqlEx) {
            // 終了ログを出力する。
            log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        // CWK2-0030MA 追加開始
        } finally {
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
        // CWK2-0030MA 追加終了
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
    }

    /**
     * <p>[概 要] アラーム消去処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param message リクエストBO
     * @return 検索結果
     * @throws SQLException データベースアクセス例外
     */
    public boolean deleteAlarm (DBConnection conn, AlarmTimeoutBO message) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("アラーム消去処理を始めます。");
        }

        // 判定処理の結果を格納
        boolean flg = false;

        SupportBasicEndChkBO endChkBo = new SupportBasicEndChkBO();
        endChkBo.setTaskId(message.getCurrentTaskId());

        SupportBasicEndChkDAO endChkDao = new SupportBasicEndChkDAO();
        // 対応進捗消去処理を行う
        int deleteInt = endChkDao.delete(conn, endChkBo);

        if (deleteInt == 0) {
            if (MHH.isDebug()) {
                MHH.debug("対応進捗消去処理が失敗します。");
            }
        } else {
            flg = true;
            if (MHH.isDebug()) {
                MHH.debug("対応進捗消去処理をします。");
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("アラーム消去処理を終了します。");
        }
        return flg;

    }

    /**
     * <p>[概 要] アラームキャンセル確認処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param message リクエストBO
     * @return 検索結果 タスクが存在しない場合:NULL
     * @throws SQLException データベースアクセス例外
     */
    // CWK2-0030MA 修正開始
    //public boolean cancelAlarm (DBConnection conn, AlarmTimeoutBO message) throws SQLException {
    public Map cancelAlarm (DBConnection conn, AlarmTimeoutBO message) throws SQLException {
    // CWK2-0030MA 修正終了

        if (MHH.isDebug()) {
            MHH.debug("アラームキャンセル確認処理を始めます。");
        }
        // CWK2-0030MA 修正開始
        // 判定処理の結果を格納
        //boolean flg = false;
        Map result;
        // CWK2-0030MA 修正終了

        ArrayList lst = new ArrayList();

        // ヒント句の設定
        HintClause hintClause = new HintClause();
        hintClause.clear();
        hintClause.setComment(HINT);

        // where節
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.stringColumn("A_TASK_ID").equal(message.getCurrentTaskId());

        // select節
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.setDistinct(true);
        selClause.column("A_ALMS_ID");
        selClause.column("A_TAIOU_ID");
        selClause.column("A_ALM_SBT");
        selClause.column("A_ALM_NM");
        selClause.column("A_ALM_KIDO_FLG");
        selClause.column("A_KEIHOU_CD");
        selClause.column("A_KEIHOUSBT_CD");
        selClause.column("A_KEIHO_SIBT_CD");
        selClause.column("A_KEIHO_SIST_CD");
        selClause.column("A_SINCYOKU_S_CD");
        selClause.column("A_ST_ED_S_FLG");
        selClause.column("A_SINCYOKU_E_CD");
        selClause.column("A_ST_ED_E_FLG");
        selClause.column("A_KANNI_KIDO_MDT");
        selClause.column("A_TUCHI_INTVAL");
        selClause.column("A_TUCHI_MTM");
        selClause.column("A_ORIKAE_FLG");
        selClause.column("A_TERM_TUCHI");
        selClause.column("A_TERM_ID");
        selClause.column("A_TUCHI_NM");
        selClause.column("A_TASK_ID");
        selClause.column("A_SERVERM_ID");
        selClause.column("A_REC_TIMESTAMP");
        selClause.column("A_REC_UPDATE_ID");

        lst = (ArrayList)SimpleSQLExecuter.select(conn, "E_ALM", selClause, whereClause, hintClause);

        if (lst.size() == 0) {

            // CWK2-0030MA 修正開始
            //flg = true;
            result = null;
            // CWK2-0030MA 修正終了

            // タイマ管理機能からアラームキャンセルをします。
            TimerService timer = TimerService.getInstance();
            if (MHH.isDebug()) {
                MHH.debug("タイマ管理機能からタスク管理IDの一致するタイマタスクの消去を行う");
            }

            if (timer.cancel(message.getCurrentTaskId(), conn)) {
                if (MHH.isDebug()) {
                    MHH.debug("アラームキャンセルを行う");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("アラームキャンセルを失敗します。");
                }
            }

        // CWK2-0030MA 修正開始
        } else {
            result = (Map)lst.get(0);
        }
        //}
        // CWK2-0030MA 修正終了
        if (MHH.isDebug()) {
            MHH.debug("アラームキャンセル確認処理を終了します。");
        }
        // CWK2-0030MA 修正開始
        //return flg;
        return result;
        // CWK2-0030MA 修正終了

    }

    /**
     * <p>[概 要] アラーム再設定確認の処理します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param message リクエストBO
     * @throws SQLException データベースアクセス例外
     */
    public void alarmSaiKakuning (DBConnection conn, AlarmTimeoutBO message) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("アラーム再設定確認の処理を始めます。");
        }

        ArrayList lst = new ArrayList();
        HashMap rs = null;

        //ヒント句の設定
        HintClause hintClause = new HintClause();
        hintClause.clear();
        hintClause.setComment(HINT);

        // where節
        WhereClause whereClause = new WhereClause();
        whereClause.clear();
        whereClause.stringColumn("A_TASK_ID").equal(message.getCurrentTaskId());

        // select節
        SelectClause selClause = new SelectClause();
        selClause.clear();
        // SELECT文の項目です。
        selClause.setDistinct(true);
        selClause.column("A_ALMS_ID");
        selClause.column("A_ORIKAE_FLG");
        selClause.column("A_TUCHI_INTVAL");

        lst = (ArrayList)SimpleSQLExecuter.select(conn, "E_ALM", selClause, whereClause, hintClause);
        // CWK2-0142FC2 修正開始
        //rs = (HashMap)lst.get(0);
        if (lst.size() > 0) {
            rs = (HashMap)lst.get(0);
        } else {
            return;
        }
        // CWK2-0142FC2 修正終了

        // 取得したデータの格納
        long alaramId = ((BigDecimal)rs.get("A_ALMS_ID")).longValue();        // アラーム設定ＩＤ
        int kurikaeFlg = ((BigDecimal)rs.get("A_ORIKAE_FLG")).intValue();     // 繰り返し有効フラグ
        String kankaku = (String)rs.get("A_TUCHI_INTVAL");                // 通知間隔

        if (MHH.isDebug()) {
            MHH.debug("繰り返し有効フラグ : " + rs.get("A_ORIKAE_FLG"));
        }

        if (kurikaeFlg == 1) {

            if (MHH.isDebug()) {
                MHH.debug("繰り返し有効フラグが有効  ");
            }

            int count = 0; // 更新結果件数

            // 現在時刻＋上記処理で通知間隔
            SupportBasicEndChkBO endChkBo = new SupportBasicEndChkBO();
            endChkBo.setAlmsId(alaramId);
            endChkBo.setTuchiMtm(startTimer(kankaku));

            SupportBasicEndChkDAO endChkDao = new SupportBasicEndChkDAO();
            count = endChkDao.update(conn, endChkBo);

            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("アラーム設定の通知時間の再計算が失敗します。");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("アラーム設定の通知時間の再計算をします。");
                }
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("繰り返し有効フラグが無効。");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("アラーム再設定確認の処理を終了します。");
        }
    }

  /**
   * <p>[概 要] アラーム通知のタイマーを設定します。</p>
   * <p>[詳 細] 特にありません。</p>
   * <p>[備 考] 特にありません。</p>
   * @param time 通知間隔
   * @return 現在の時間＋通知間隔
   */
  public String startTimer(String time) {

      Timestamp rslt = null;

      Calendar cal = Calendar.getInstance();

      cal.set(Calendar.HOUR_OF_DAY, cal.get(Calendar.HOUR_OF_DAY) + Integer.parseInt(time.substring(0, 2)));
      cal.set(Calendar.MINUTE, cal.get(Calendar.MINUTE) + Integer.parseInt(time.substring(2, 4)));

      rslt = new Timestamp(cal.getTimeInMillis());

      String times = rslt.toString();
      times = times.substring(0, 19);

      return times;

    }

}

/*
 * $Log: AlarmTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
