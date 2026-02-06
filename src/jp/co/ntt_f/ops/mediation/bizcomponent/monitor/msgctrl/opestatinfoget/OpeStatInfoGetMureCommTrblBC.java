package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.opestatinfoget;

import java.sql.SQLException;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KekkaConstants;
import jp.co.ntt_f.ops.common.constants.KizokuFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;


/**
 * <p>[概 要] 運転状態情報取得MURE通信異常処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class OpeStatInfoGetMureCommTrblBC extends
                AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetMureCommTrblBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "運転状態情報取得MURE通信異常処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1855";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoGetMureCommTrblBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpeStatInfoGetMureCommTrblBC(BusinessComponentContext context) {
        super(context);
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 運転状態情報取得MURE通信異常処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 運転状態情報取得MURE通信異常処理に失敗した場合
     * @throws EscapeBusinessComponentException 運転状態情報取得MURE通信異常処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        IEisMessage eisMessage = (IEisMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {
                // MURE通信異常通知電文
                MureCommTrblNoticeBO recvBO = (MureCommTrblNoticeBO) context
                                .get(IEisMessage.RECEIVED_MESSAGE_KEY);
                if (recvBO.getHeHuFlg().isGen()) {

                    // 処理を終了する
                    return;
                }
            } else if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {
                // SNMP通信異常通知電文取得
                SnmpCommTrblNoticeBO recvBO = (SnmpCommTrblNoticeBO) context
                                .get(IEisMessage.RECEIVED_MESSAGE_KEY);
                if (recvBO.getHeHuFlg().isGen()) {
                    // SNMP装置を処理
                    executeSnmp(conn, context);
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] MURE装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeMure(DBConnection conn, BusinessComponentContext context)
                    throws SQLException {
        // MURE通信異常通知電文取得
        MureCommTrblNoticeBO recvBo = (MureCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        OpeStatCommTrblTimeEntryBO paramBo = new OpeStatCommTrblTimeEntryBO();
        // 登録項目
        paramBo.setReUaNo(0);
        paramBo.setKekka(KekkaConstants.ERROR);
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        paramBo.setRecUpdateId(FUNCTION_ID);
        // 検索条件
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        // センタ接続装置ＩＤに設定がある場合
        if (recvBo.getCenterDivId().getValue() != null) {
            // 検索条件にセンタ接続装置ＩＤを設定
            paramBo.setCenterDivId(recvBo.getCenterDivId().getValue());
            // 登録項目にエラーＣＤ（ＭＵＲＥ通信異常）を設定
            paramBo.setErrorCd(ErrorCdConstants.MURE_COMM_ERROR);
        }

        // 情報転送装置ＩＤに設定がある場合
        if (recvBo.getXferId().getValue() != null) {
            // 検索条件に情報転送装置ＩＤを設定
            paramBo.setXferId(recvBo.getXferId().getValue());

            // 警報識別詳細ＣＤが業務規制の場合
            if (recvBo.getKeihoSistCd().getValue() == KeihoSistCdConstants.BIZ_RGLT) {
                // 登録項目にエラーＣＤ（業務規制中）を設定
                paramBo.setErrorCd(ErrorCdConstants.BIZ_RGLT);
            } else {
                // 登録項目にエラーＣＤ（該当ＲＥ通信異常）を設定
                paramBo.setErrorCd(ErrorCdConstants.RE_COMM_ERROR);
            }
        }

        // 情報転送装置ユニットＩＤに設定がある場合
        if (recvBo.getXferunitId().getValue() != null) {
            // 検索条件に情報転送装置ユニットＩＤを設定
            paramBo.setXferunitId(recvBo.getXferunitId().getValue());
            // 登録項目にエラーＣＤ（該当ＲＥ通信異常）を設定
            paramBo.setErrorCd(ErrorCdConstants.RE_COMM_ERROR);
        }

        // 監視装置ＩＤに設定がある場合
        if (recvBo.getSotiId().getValue() != null) {
            // 検索条件に情報転送装置ユニットＩＤを設定
            paramBo.setSotiId(recvBo.getSotiId().getValue());
            // 登録項目にエラーＣＤ（該当ＲＥ通信異常）を設定
            paramBo.setErrorCd(ErrorCdConstants.SOTI_COMM_ERROR);
        }

        // 運転状態通信異常登録
        OpeStatCommTrblTimeEntryDAO opeTrblDao = new OpeStatCommTrblTimeEntryDAO(recvBo
                        .getUserId());
        opeTrblDao.insert(conn, paramBo);
    }

    /**
     * <p>[概 要] SNMP装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, BusinessComponentContext context)
                    throws SQLException {
        // SNMP通信異常通知電文取得
        SnmpCommTrblNoticeBO recvBo = (SnmpCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        OpeStatCommTrblTimeEntryBO paramBo = new OpeStatCommTrblTimeEntryBO();
        paramBo.setSnmpFlg(true);
        // 登録項目
        paramBo.setReUaNo(0);
        paramBo.setKekka(KekkaConstants.ERROR);
        paramBo.setErrorCd(ErrorCdConstants.SOTI_COMM_ERROR);
        paramBo.setKizokuFlg(KizokuFlgConstants.FLAG_OFF);
        paramBo.setRecUpdateId(FUNCTION_ID);
        // 検索条件
        paramBo.setSotiId(recvBo.getSotiId().getValue());
        paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        // 運転状態通信異常登録
        OpeStatCommTrblTimeEntryDAO opeTrblDao = new OpeStatCommTrblTimeEntryDAO(recvBo
                        .getUserId());
        opeTrblDao.insert(conn, paramBo);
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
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
 * $Log: OpeStatInfoGetMureCommTrblBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
