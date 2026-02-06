package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasreq.regintmeasreq;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測タイムアウト処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/09 CWK2-0051 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/09 野崎 啓史 CWK2-0051 PT3 故障対応
 */
public final class RegIntMeasTimeoutBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = RegIntMeasReqConstants.FUNCTION_NAME_TIMEOUT;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasTimeoutBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
                = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public RegIntMeasTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeStartLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ITimeoutMessage message = (ITimeoutMessage)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

        RegIntMeasReqLogUtil.writeEndLog(FUNCTION_NAME, message.getUserId());
    }

    /**
     * <p>[概 要] 定間隔計測タイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // 定間隔計測タイムアウト通知取得
            RegIntMeasTimeoutNoticeBO timeoutBO = (RegIntMeasTimeoutNoticeBO)
                                                   context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);
            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 定間隔計測値テーブルから対象の定間隔計測管理IDすべての件数を取得
            int allCount = countRegIntMeasVal(conn, timeoutBO, true);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測値件数：" + allCount);
            }
            if (allCount == 0) {
                // 対象レコードなしの場合
                // 処理終了
                return;
            }

            // 定間隔計測値テーブルから対象の定間隔計測管理IDで、時計情報が更新されている件数を取得
            int updCount = countRegIntMeasVal(conn, timeoutBO, false);
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測値件数(時計情報更新あり)：" + updCount);
            }

            // 定間隔計測値チェック
            if (allCount - updCount > 0) {
                // チェック異常の場合
                // 定間隔計測値通信異常更新
                updateRegIntMeasVal(conn, timeoutBO.getTeikanKids(), timeoutBO.getTimeout(), timeoutBO.getUserId());

                if (updCount == 0) {
                    // 全レコードが異常の場合
                    // 処理終了
                    return;
                }
            }

            // CWK2-0051PT3 削除開始
            //// 定間隔計測タイムアウト通知
            //RegIntMeasTimeoutNoticeBO noticeBO = new RegIntMeasTimeoutNoticeBO();
            //noticeBO.setOpcSbtCd(timeoutBO.getOpcSbtCd());
            //noticeBO.setUserId(timeoutBO.getUserId());
            //noticeBO.setTeikanKids(timeoutBO.getTeikanKids());
            //noticeBO.setTimeout(timeoutBO.getTimeout());
            //// タイマ管理機能へ設定
            //RegIntMeasReqCommonUtil.scheduleTimeoutNotice(conn, noticeBO);
            // CWK2-0051PT3 削除終了

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 定間隔計測値テーブルから対象の定間隔計測値の件数を取得して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isAllがfalseの場合は、時計情報を検索対象に含めます。</p>
     * @param conn DBコネクション
     * @param timeoutBO 定間隔計測タイムアウト通知
     * @param isAll 定間隔計測タイムアウト通知に設定されている定間隔計測管理IDをすべて検索対象とするかどうか
     * @return 件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int countRegIntMeasVal(DBConnection conn, RegIntMeasTimeoutNoticeBO timeoutBO, boolean isAll)
                                                                                     throws SQLException  {

        RegIntMeasValCountBO countBO = new RegIntMeasValCountBO();
        countBO.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE, KeisokuErrCdConstants.NORMAL});
        countBO.setTeikanKid(timeoutBO.getTeikanKids());
        if (!isAll) {
            countBO.setTimeout(timeoutBO.getTimeout());
        }
        RegIntMeasValCountDAO countDAO = new RegIntMeasValCountDAO(timeoutBO.getUserId());

        return ((RegIntMeasValCountBO)((List)countDAO.select(conn, countBO)).get(0)).getCount();

    }

    /**
     * <p>[概 要] 定間隔計測値テーブルを更新します。</p>
     * <p>[詳 細] 計測値エラーコードを「通信異常」に更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teikanKids 定間隔計測管理ID
     * @param timeout タイムアウト時間
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRegIntMeasVal(DBConnection conn, long[] teikanKids, int timeout, String userId)
                                                                                    throws SQLException {

        RegIntMeasValUpdBO updBO = new RegIntMeasValUpdBO();

        updBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        updBO.setRecUpdateId(RegIntMeasReqCommonUtil.getRecUpdateId(userId));
        updBO.setKeisokuErrCds(new int[]{KeisokuErrCdConstants.INITIAL_VALUE, KeisokuErrCdConstants.NORMAL});
        updBO.setTeikanKids(teikanKids);
        updBO.setTimeout(timeout);

        RegIntMeasValUpdDAO updDAO = new RegIntMeasValUpdDAO(userId);
        updDAO.update(conn, updBO, true);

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
 * $Log: RegIntMeasTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
