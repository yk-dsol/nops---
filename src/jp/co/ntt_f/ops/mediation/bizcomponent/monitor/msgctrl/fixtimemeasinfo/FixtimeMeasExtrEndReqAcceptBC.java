package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.fixtimemeasinfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.mure.FixtimeMeasEndReqBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrEndReqBO;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定時計測情報終了要求受付処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定時計測情報終了要求受付処理を実行します。</p>
 * <p>[備 考] 計測情報収集サーバー ⇒ 通信サーバー(*)</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/13 CWK2-0101 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 * @author 2006/09/13 山口 優 CWK2-0101 FC2 ログ改善
 */
final class FixtimeMeasExtrEndReqAcceptBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrEndReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測情報終了要求受付処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrEndReqAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public FixtimeMeasExtrEndReqAcceptBC(BusinessComponentContext context) {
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
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 定時計測情報終了要求受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定時計測情報終了要求受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 定時計測情報終了要求受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // 定時計測採取終了要求電文
        FixtimeMeasExtrEndReqBO recvBo = (FixtimeMeasExtrEndReqBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 定時計測終了要求電文
        FixtimeMeasEndReqBO sendBo = new FixtimeMeasEndReqBO();

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String recUpdateId = recvBo.getPersonalUserId().getValue();
            if (recUpdateId == null) {
                recUpdateId = FixtimeMeasInfoConstants.FUNCTION_ID;
            }

            try {

                sendBo.setYoukyuId(new YoukyuId(recvBo.getTeijiYoukyuId().getValue()));
                sendToMureIndirectly(recvBo.getCenterDivId().getValue(), sendBo);

            } catch (ComwareEisConnectionException e) {

                // 送信異常
                // CWK2-0101 FC2 修正行
//                writeFatalErrorLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);
                writeWarningLog(recvBo.getUserId(), ERR_COMMUNICATION, new String[] {"通信サーバ～ＭＵＲＥ"}, e);

            }

            // 定時計測要求管理更新
            FixtimeMeasValReqManageUpdBO reqMBo = new FixtimeMeasValReqManageUpdBO();
            FixtimeMeasValReqManageUpdDAO reqMDao = new FixtimeMeasValReqManageUpdDAO(recvBo
                            .getUserId());
            reqMBo.setTeijiYoukyuId(recvBo.getTeijiYoukyuId().getValue());
            reqMBo.setJyotaisbtFlg(JyotaiSbtFlgConstants.FIN);
            reqMBo.setRecUpdateId(recUpdateId);
            reqMDao.update(conn, reqMBo, true);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
 * $Log: FixtimeMeasExtrEndReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
