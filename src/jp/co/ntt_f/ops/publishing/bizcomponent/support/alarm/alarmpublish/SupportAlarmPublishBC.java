package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム配信機能（該当アラーム情報検索）のコンポーネントクラスです。</p>
 * <p>[詳 細] アラームタイマ管理から通知されたアラーム設定IDをキーにアラーム設定情報を検索します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/06/14 CWK2-0163SP 対応。<br>
 *            2006/09/20 CWK2-0142FC2 対応<br>
 *            2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 武正 貴嗣
 * @author 2006/06/14 藤本 勇人 CWK2-0163SP 対応
 * @author 2006/09/20 藤本 勇人 CWK2-0142FC2 対応
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 */
public final class SupportAlarmPublishBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAlarmPublishBC.java,v 1.2 2017/06/01 01:49:01 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム配信機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportAlarmPublishBC.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    // CWK2-0163SP 修正終了
    // private static final String RELEASE_ERROR = "LZ00102";
    private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0163SP 修正終了

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "SupportAlarmPublishBC");

    /**
     * 削除用の SQL 文です。
     */
    private static final String DELETE_SQL =
        "DELETE "
        + HINT
        + " FROM E_ALM "
        + " WHERE E_ALM.A_ALMS_ID = ? ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SupportAlarmPublishBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 依頼電文の取得
        AlarmPublishBO reqBO = (AlarmPublishBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 結果情報の取得領域
        List resultAl = new ArrayList();

        // 該当アラーム情報をを検索
        AlarmCheckDAO selectAlarmSetting
                = new AlarmCheckDAO();
        try {
            resultAl = (ArrayList)selectAlarmSetting.select(conn, reqBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 該当のアラーム情報が無い場合
        if (resultAl.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("該当の通知対象端末がありません");
            }
            // CWK2-0142FC2 修正開始
            //writeFatalErrorLog("LZ00108", new String[] {"E_ALM", reqBO.getAlmsId()}, null);
            writeWarningLog("LZ00108", new String[] {"E_ALM", reqBO.getAlmsId()}, null);
            // CWK2-0142FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        // 該当データを取得
        AlarmDataGetBO bo = (AlarmDataGetBO)resultAl.get(0);
        // III-V1-5-1 追加
        bo.setWeOpcFlg(reqBO.getAlarmOpcKbn());

        // 該当データをBusinessComponentContextに設定
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);

        // アラーム通知画面起動を要求
        PublishTerminalCheckBC publishTerminalCheck = new PublishTerminalCheckBC(context);
        publishTerminalCheck.action();

        // アラーム設定Enの繰り返しフラグが０(繰り返さない)場合は、Enを削除します。
        if (MHH.isDebug()) {
            MHH.debug("●●● アラーム設定Enの繰り返しフラグが０(繰り返さない)場合は、Enを削除します。");
        }
        try {
            if (0 == bo.getOrikaeFlg()) {
                // 繰り返さないのでEnを削除します。
                this.delete(conn, bo);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 指定したタスクＩＤにマッチするEnを削除するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param alarmDataGetBO アラーム設定情報BO
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int delete(DBConnection conn, AlarmDataGetBO alarmDataGetBO)
            throws SQLException {
        PreparedStatement pstmt = null;
        int count = 0;

        try {
            if (MHH.isDebug()) {
                MHH.debug("●●● アラーム設定Enを削除します。アラーム設定ＩＤ:" + alarmDataGetBO.getAlmsId());
            }

            pstmt = conn.prepareStatement(DELETE_SQL);
            // SQLのパラメータ
            pstmt.setString(1, alarmDataGetBO.getAlmsId()); // アラーム設定ＩＤ

            count = pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    this.writeWarningLog(e, FUNCTION_NAME, RELEASE_ERROR);
                }
            }
        }
        return count;
    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    public void writeFatalErrorLog(String messageId, String[] messageValues, Throwable e) {
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    // CWK2-0142FC2 追加開始
    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param messageValues メッセージのプレースホルダに埋め込む値の配列
     * @param e 出力する例外
     */
    public void writeWarningLog(String messageId, String[] messageValues, Throwable e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(e);
        logHelper.writeLog();
    }
    // CWK2-0142FC2 追加終了

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名。
     * @param messageId　メッセージID
     */
    public void writeWarningLog(Exception e, String functionName, String messageId) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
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

}

/*
 * $Log: SupportAlarmPublishBC.java,v $
 * Revision 1.2  2017/06/01 01:49:01  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
