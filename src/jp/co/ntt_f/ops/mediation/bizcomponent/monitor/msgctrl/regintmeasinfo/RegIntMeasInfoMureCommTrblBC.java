package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.SQLException;
// 故障管理ID:0001094 追加開始
import java.util.Iterator;
import java.util.Map;
// 故障管理ID:0001094 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// 故障管理ID:0001094 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
// 故障管理ID:0001094 追加開始
import jp.co.ntt_f.ops.common.util.db.DBLockCheckUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
// 故障管理ID:0001094 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測情報ＭＵＲＥ通信異常処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測情報ＭＵＲＥ通信異常処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/27 CWK2-0413PT 対応。</p>
 * <p>[履 歴] 2010/02/17 故障管理ID:0001094 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2005/12/27 藤本 薫 CWK2-0413 PT 故障対応
 * @author 2010/02/17 原口 雅則 故障管理ID:0001094 故障対応
 */
public final class RegIntMeasInfoMureCommTrblBC extends
                AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1851";

    /**
     * 実行機能名（処理名）：定間隔計測情報ＭＵＲＥ通信異常処理
     */
    private static final String FUNCTION_NAME = "定間隔計測情報 MURE 通信異常処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    // 故障管理ID:0001094 追加開始
    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のデフォルトのリトライ回数です。
     */
    private static final int RETRY_COUNT = 10;

    /**
     * DB 障害オラクルエラーコード(リソース・ビジー)時のデフォルトのリトライ間隔(ミリ秒)です。
     */
    private static final int RETRY_INTERVAL = 1000;

    /**
     * リソース・ビジー時のメッセージIDです。
     */
    private static final String MESSAGE_ID_RESOURCE_BUSY = "LC11001";

    /**
     * 汎用コードマスタ検索用のコード値です。
     */
    private static final String CODE_PROP = "1";
    // 故障管理ID:0001094 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasInfoMureCommTrblBC.class);

    /**
     * プログラム名です。
     */
    // 故障管理ID:0001094 削除行
    //private static final String PG_NAME = "RegIntMeasInfoMureCommTrblBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasInfoMureCommTrblBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasInfoMureCommTrblBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 定間隔計測情報ＭＵＲＥ通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // メッセージ ID を取得
        IEisMessage eisMessage = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // MURE 装置を処理
                executeMure(conn, context);

            } else if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // SNMP 装置を処理
                executeSnmp(conn, context);

            }

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] MURE 装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeMure(DBConnection conn, BusinessComponentContext context)
                               throws SQLException {

        // MURE 通信異常通知電文取得
        MureCommTrblNoticeBO recvMureBO = (MureCommTrblNoticeBO) context
                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("MURE 通信異常通知電文：" + recvMureBO.toString());
        }

        String centerDivId = recvMureBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得

        // 定間隔計測値通信異常更新
        RegIntMeasValMureCommTrblUpdBO updBO = new RegIntMeasValMureCommTrblUpdBO();
        updBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        updBO.setCenterDivId(centerDivId);
        updBO.setRecUpdateId(FUNCTION_ID);
        updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        updBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        RegIntMeasValMureCommTrblUpdDAO updDAO =
                    new RegIntMeasValMureCommTrblUpdDAO(recvMureBO.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値通信異常更新条件：" + updBO.toString());
        }

        // 故障管理ID:0001094 修正開始
        //int updCount = updDAO.update(conn, updBO, true);
        //if (MHH.isDebug()) {
        //    MHH.debug("定間隔計測値通信異常更新件数：" + updCount);
        //}

        // リトライ間隔
        int interval = RETRY_INTERVAL;
        // リトライ回数
        int count = RETRY_COUNT;
        // 汎用コードマスタより、リトライ間隔及びリトライ回数を取得
        Iterator rows = MultipurpCodeManager.getMultipurpCodeIt(conn,
                MultipurpCodeManager.REGINTMEASVAL_COMMTRBL_RETRY_COUNT, CODE_PROP);

        if (rows != null) {
            Map row = (Map) rows.next();
            // 数値以外、負数、nullの場合はデフォルト値を設定
            interval = stringToInt((String) row.get(MultipurpCodeManager.CODE_PROP1),
                    RETRY_INTERVAL);
            count = stringToInt((String) row.get(MultipurpCodeManager.CODE_PROP2),
                    RETRY_COUNT);
        }

        if (MHH.isDebug()) {
            MHH.debug("リトライ間隔：" + interval);
            MHH.debug("リトライ回数：" + count);
        }

        int updCount = 0;
        for (int i = 0; i < count; i++) {
            try {

                updCount = updDAO.update(conn, updBO, true);
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測値通信異常更新件数：" + updCount);
                }
                break;

            } catch (SQLException se) {
                if (!DBLockCheckUtil.isCauseDbLock(se)) {
                    // リソース・ビジー以外は例外をスローする
                    throw se;
                }

                // リトライ回数の最後までリソース・ビジーの場合は警告ログを出力して終了
                if (i == (count - 1)) {
                    writeResourceBusyLog(recvMureBO.getUserId());
                    return;
                }

                try {
                    // リソース・ビジーの場合に指定ミリ秒待機させる
                    if (MHH.isDebug()) {
                        MHH.debug("リソース･ビジーのため" + interval + "ミリ秒待機します");
                    }
                    Thread.sleep(interval);
                } catch (InterruptedException ie) {
                    // falls through
                }
            }
        }
        // 故障管理ID:0001094 修正終了

        if (updCount > 0) {
            // 更新対象が存在する場合
            // 定間隔計測値削除
            RegIntMeasValMureDeleteBO delBO = new RegIntMeasValMureDeleteBO();

            delBO.setCenterDivId(centerDivId);
            delBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            delBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

            RegIntMeasValMureDeleteDAO delDAO =
                        new RegIntMeasValMureDeleteDAO(recvMureBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測値削除条件：" + delBO.toString());
            }

            delDAO.delete(conn, delBO);
        }
    }

    /**
     * <p>[概 要] SNMP 装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, BusinessComponentContext context)
                               throws SQLException {

        // SNMP 通信異常通知電文取得
        SnmpCommTrblNoticeBO recvSnmpBO = (SnmpCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("SNMP 通信異常通知電文：" + recvSnmpBO.toString());
        }

        String sotiId = recvSnmpBO.getSotiId().getValue(); // 監視装置 ID を取得

        // 定間隔計測値通信異常更新
        RegIntMeasValSnmpCommTrblUpdBO updBO = new RegIntMeasValSnmpCommTrblUpdBO();
        updBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        updBO.setSotiId(sotiId);
        updBO.setRecUpdateId(FUNCTION_ID);
        updBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        RegIntMeasValSnmpCommTrblUpdDAO updDAO =
                    new RegIntMeasValSnmpCommTrblUpdDAO(recvSnmpBO.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値通信異常更新条件：" + updBO.toString());
        }

        updDAO.update(conn, updBO, true);

        // 定間隔計測値削除
        RegIntMeasValSnmpDeleteBO delBO = new RegIntMeasValSnmpDeleteBO();

        delBO.setSotiId(sotiId);
        delBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値削除条件：" + delBO.toString());
        }

        RegIntMeasValSnmpDeleteDAO delDAO =
                    new RegIntMeasValSnmpDeleteDAO(recvSnmpBO.getUserId());

        delDAO.delete(conn, delBO);
    }

    /**
     * <p>[概 要] 文字列を数値に変換します。</p>
     * <p>[詳 細] 指定された列名の値を整数値に変換して返します。
     *            以下に該当する場合は指定された省略値を返します。
     * <ol>
     * <li>指定された列の値が null の場合</li>
     * <li>指定された列の値を整数値に変換できない場合</li>
     * <li>指定された列の値がゼロ以下の場合</li>
     * </ol></p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/02/17 故障管理ID:0001094 対応により追加。</p>
     * @param textValue 文字列
     * @param defaultValue 省略値
     */
    private int stringToInt(String textValue, int defaultValue) {

        if (textValue == null) {
            return defaultValue;
        }

        int value = 0;

        try {
            value = Integer.parseInt(textValue);
        } catch (NumberFormatException e) {
            return defaultValue;
        }

        return (value > 0) ? value : defaultValue;
    }

    /**
     * <p>[概 要] リソース・ビジー時の警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/02/17 故障管理ID:0001094 対応により追加。</p>
     * @param userId ユーザID
     */
    private void writeResourceBusyLog(String userId) {

        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(MESSAGE_ID_RESOURCE_BUSY);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
        infoLogHelper.writeLog();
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
 * $Log: RegIntMeasInfoMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
