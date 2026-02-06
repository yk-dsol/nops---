package jp.co.ntt_f.ops.publishing.common.services.util;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternSaveBC;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectUnyoKansipCdLockDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 激甚切替画面との排他制御を行うためためのユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class DRChangeExclusCtrlUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DRChangeExclusCtrlUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エラーメッセージＩＤ「運用中の監視パターンには登録できません。」
     */
    public static final String UNYO_KANSIP_INSERT_ERR_MSG_ID = "CB00001";

    /**
     * エラーメッセージＩＤ「運用中の監視パターンは削除できません。」
     */
    public static final String UNYO_KANSIP_DELETE_ERR_MSG_ID = "CB00002";

    /**
     * エラーメッセージＩＤ「運用中の監視パターンは変更できません。」
     */
    public static final String UNYO_KANSIP_UPDATE_ERR_MSG_ID = "CB00003";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SaveMonitorPatternSaveBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private DRChangeExclusCtrlUtil() {
    }

    /**
     * <p>[概 要] 渡された監視パターンＣＤが運用中かを確認します。</p>
     * <p>[詳 細] 運用中の場合は、EscapeBusinessComponentException をスローします。<br>
     *            運用中の監視パターンＣＤの取得は、SELECT ～ FOR UPDATE NOWAIT でロックします。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msg メッセージ
     * @param kansipCd 監視パターンＣＤ
     * @param messageId エラーメッセージＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public static void checkUnyoKansipCd(
            BusinessComponentContext context,
            AbstractCsMessage msg,
            String kansipCd,
            String messageId)
        throws SQLException, EscapeBusinessComponentException {

        checkUnyoKansipCd(context, msg, kansipCd, kansipCd, messageId);

    }

    /**
     * <p>[概 要] 渡された監視パターンＣＤが運用中かを確認します。</p>
     * <p>[詳 細] 運用中の場合は、EscapeBusinessComponentException をスローします。<br>
     *            運用中の監視パターンＣＤの取得は、SELECT ～ FOR UPDATE NOWAIT でロックします。<br>
     *            保存先と保存元がちがう場合（監視パターンＣＤ １ ⇒ ３ に複写など）はこのメソットを利用します。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param msg メッセージ
     * @param baseKansipCd 監視パターンＣＤ（保存元）
     * @param kansipCd 監視パターンＣＤ（保存先）
     * @param messageId エラーメッセージＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public static void checkUnyoKansipCd(
                BusinessComponentContext context,
                AbstractCsMessage msg,
                String baseKansipCd,
                String kansipCd,
                String messageId)
            throws SQLException, EscapeBusinessComponentException {

        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        // 運用フラグを取得します。
        String unyoKansipCd = getUnyoKansipCdNoWait(conn);

        if (MHH.isDebug()) {
            MHH.debug("運用中パターンＣＤ = " + unyoKansipCd
                    + ",監視パターンＣＤ（保存元） = " + baseKansipCd
                    + ",監視パターンＣＤ（保存先） = " + kansipCd);
        }
        // 監視パターンＣＤ（保存元）<>"ＮＵＬＬ" かつ、
        // 監視パターンＣＤ（保存元）<>"０" かつ、
        // 監視パターンＣＤ（保存先）＝"運用中の監視パターンＣＤ"の場合
        // EscapeBusinessComponentException をスローします。
        if (baseKansipCd != null && !baseKansipCd.equals(KansipCdConstants.USINGPATTERN)
                && kansipCd.equals(unyoKansipCd)) {

            if (MHH.isDebug()) {
                MHH.debug("監視パターンＣＤ（保存先） = " + kansipCd + " が運用中のため処理を終了します。");
            }
            // 監視パターンＣＤ（保存先）が運用中のため EscapeBusinessComponentException をスローします。
            msg.setDialogMessageId(messageId);
            msg.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
            msg.setProcessResult(ProcessResultConstants.ERROR);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, msg);
            throw new EscapeBusinessComponentException();

        }
    }

    /**
     * <p>[概 要] 運用中の監視パターンＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @return 運用中監視パターンＣＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String getUnyoKansipCd(DBConnection conn)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("運用中の監視パターンＣＤの取得を行います。");
        }
        // 運用フラグを取得します。
        return getUnyoKansipCd(conn, null);
    }

    /**
     * <p>[概 要] 運用中の監視パターンＣＤを返します。</p>
     * <p>[詳 細] SELECT ～ FOR UPDATE ロックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @return 運用中監視パターンＣＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String getUnyoKansipCdWait(DBConnection conn)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("運用中の監視パターンＣＤのロック(WAIT)と取得を行います。");
        }
        // 運用フラグを取得します。
        return getUnyoKansipCd(conn, SelectUnyoKansipCdLockDAO.FOR_UPDATE);
    }

    /**
     * <p>[概 要] 運用中の監視パターンＣＤを返します。</p>
     * <p>[詳 細] SELECT ～ FOR UPDATE NOWAIT ロックします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @return 運用中監視パターンＣＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static String getUnyoKansipCdNoWait(DBConnection conn)
        throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("運用中の監視パターンＣＤのロック(NOWAIT)と取得を行います。");
        }
        // 運用フラグを取得します。
        return getUnyoKansipCd(conn, SelectUnyoKansipCdLockDAO.FOR_UPDATE_NOWAIT);
    }

    /**
     * <p>[概 要] 運用中の監視パターンＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newForUpdate ロック用文字列
     * @param conn コネクション
     * @return 運用中監視パターンＣＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private static String getUnyoKansipCd(DBConnection conn, String newForUpdate)
        throws SQLException {

        SelectUnyoKansipCdLockDAO lockDao =
            new SelectUnyoKansipCdLockDAO(newForUpdate);

        List list = (List)lockDao.select(conn, null);

        if (!list.isEmpty()) {
            return ((String)list.get(0)).trim();
        } else {
            return null;
        }
    }


}

/*
 * $Log: DRChangeExclusCtrlUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */