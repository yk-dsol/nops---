package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.common.items.RelayNo;
import jp.co.ntt_f.ops.message.eis.common.items.SeigyoRelayNo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReqInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReqInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.items.EnkseId;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.MessageSendBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 一般設備遠隔制御処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 一般設備遠隔制御処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/03 CWK2-0148 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/10/03 野崎 啓史 CWK2-0148 FC2 故障対応
 */
final class GeneralEquipRemoteCtrlBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(GeneralEquipRemoteCtrlBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlBC(BusinessComponentContext context) {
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
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = null;
        if (req != null) {
            userId = req.getUserId();
        } else {
            AbstractNodeMessage node = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            userId = node.getUserId();
        }
        RemoteCtrlLogUtil.writeStartLog(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 一般設備遠隔制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 一般設備遠隔制御処理に失敗した場合
     * @throws EscapeBusinessComponentException 一般設備遠隔制御処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // FROM 制御依頼実行処理
            RemoteCtrlSendCommonBO bo = (RemoteCtrlSendCommonBO) context.get(RemoteCtrlSendCommonBO.PARAM_KEY);

            // 電文編集情報の取得
            MsgEditInfoGetBO edtBo = new MsgEditInfoGetBO();
            MsgEditInfoGetDAO edtDao = new MsgEditInfoGetDAO(bo.getUserId());
            edtBo.setSeigyoGid(bo.getSeigyoGid());
            edtBo.setEnkseId(bo.getEnkseId());
            edtBo.setContlKbn(bo.getContlKbn());
            edtBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

            // 1レコード
            MsgEditInfoGetBO row = (MsgEditInfoGetBO) edtDao.select(conn, edtBo).iterator().next();

            String recUpdateId = bo.getPersonalUserId();
            if (recUpdateId == null) {
                recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
            }

            // 制御依頼情報の更新
            CtrlReqInfoReqDuringUpdBO updBo = new CtrlReqInfoReqDuringUpdBO();
            CtrlReqInfoReqDuringUpdDAO updDao = new CtrlReqInfoReqDuringUpdDAO(bo.getUserId());
            updBo.setSeigyoGid(bo.getSeigyoGid());
            updBo.setSeigyoMdt(row.getSeigyoMdt());
            updBo.setEnkseId(bo.getEnkseId());
            updBo.setZoneNo(null);
            updBo.setUnitNo(null);
            updBo.setIraiStsCd(IraiStsCdConstants.REQUEST);
            updBo.setRecUpdateId(recUpdateId);
            updBo.setContlKbn(bo.getContlKbn());
            updDao.update(conn, updBo, true);

            AbstractNodeMessage sendBo = null;
            if (bo.getContlKbn() == ContlKbnCdConstants.RELAY) {
                // リレー制御要求電文の編集
                RelayCtrlReqInfoMsgBO msgBo = new RelayCtrlReqInfoMsgBO();

                msgBo.setCenterDivId(new CenterDivId(row.getCenterDivId()));
                msgBo.setXferuaNo(new XferuaNo((short) row.getReUaNo()));
                msgBo.setRelayNo(new RelayNo((new ShoriNo(row.getShoriNo())).getValue()));
                msgBo.setEnkseId(new EnkseId(bo.getEnkseId()));

                sendBo = msgBo;

            } else if (bo.getContlKbn() == ContlKbnCdConstants.SERIAL) {
                // シリアル制御要求電文の編集
                SerialCtrlReqInfoMsgBO msgBo = new SerialCtrlReqInfoMsgBO();

                // 処理番号(HEX)⇒制御・リレー番号(DEC)の変換
                int seigyoRelayNo = Integer.parseInt(row.getShoriNo(), 16);

                msgBo.setCenterDivId(new CenterDivId(row.getCenterDivId()));
                msgBo.setXferuaNo(new XferuaNo((short) row.getReUaNo()));
                msgBo.setSerialChNo(new SerialChNo((short)row.getSerialChNo()));
                msgBo.setSeigyoRelayNo(new SeigyoRelayNo(seigyoRelayNo));
                // ※制御・リレー番号及び処理番号の変換に注意！(CommServerSpecifyBC 参照)

                sendBo = msgBo;
            }
            sendBo.setOpcSbtCd(new OpcSbtCd(bo.getOpcSbtCd()));
            sendBo.setSenderFunctionId(new SenderFunctionId(RemoteCtrlConstants.FUNCTION_ID));
            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            // 通信サーバのIPアドレスを取得
            String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, row.getCenterDivId());

            MessageSendBO mSendBo = new MessageSendBO();
            mSendBo.setFunctionId(RemoteCtrlConstants.FUNCTION_ID);
            mSendBo.setFunctionName(FUNCTION_NAME);
            mSendBo.setIpAddress(ipAddress);
            mSendBo.setMessage(sendBo);
            mSendBo.setUserId(bo.getUserId());
            context.put(MessageSendBO.PARAM_KEY, mSendBo);

            // CWK2-0148FC2 追加開始
            if (ipAddress == null) {
                RemoteCtrlLogUtil.writeErrorLogNoMediationServerIp(
                        FUNCTION_NAME, bo.getUserId(), row.getCenterDivId());
            }
            // CWK2-0148FC2 追加終了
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
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = null;
        if (req != null) {
            userId = req.getUserId();
        } else {
            AbstractNodeMessage node = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            userId = node.getUserId();
        }
        RemoteCtrlLogUtil.writeEndLog(FUNCTION_NAME, userId);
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
 * $Log: GeneralEquipRemoteCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
