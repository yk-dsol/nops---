package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;
import java.util.Iterator;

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
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.message.eis.common.items.OndoSet;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.UnitNo;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReqMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.AirconTemptSetupValChgReqMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.AirconTemptSetupValChgReqMsgGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiKbnCd;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.ntt_f.ops.message.eis.node.items.YoukyukId;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.MessageSendBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 空調温度設定値変更処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 空調温度設定値変更処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/03 CWK2-0148 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/10/03 野崎 啓史 CWK2-0148 FC2 故障対応
 */
final class AirconTemptSetupValChgBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "空調温度設定値変更処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AirconTemptSetupValChgBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValChgBC(BusinessComponentContext context) {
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
     * <p>[概 要] 空調温度設定値変更処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調温度設定値変更処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調温度設定値変更処理に失敗した場合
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
            Iterator it = edtDao.select(conn, edtBo).iterator();

            String minZoneNo = null;
            String centerDivId = null;
            int cnt = 0;

            String recUpdateId = bo.getPersonalUserId();
            if (recUpdateId == null) {
                recUpdateId = RemoteCtrlConstants.FUNCTION_ID;
            }

            // シリアル制御要求電文の編集
            AirconTemptSetupValChgReqMsgBO sendBo = new AirconTemptSetupValChgReqMsgBO();
            AirconTemptSetupValChgReqMsgGroupList list = new AirconTemptSetupValChgReqMsgGroupList();
            while (it.hasNext()) {
                MsgEditInfoGetBO row = (MsgEditInfoGetBO) it.next();
                if (cnt == 0) {
                    minZoneNo = row.getZoneNo();
                    centerDivId = row.getCenterDivId();
                    sendBo.setCenterDivId(new CenterDivId(centerDivId));
                    sendBo.setSotiKbnCd(new SotiKbnCd((short)row.getSotikbnCd()));
                    sendBo.setXferuaNo(new XferuaNo((short) row.getReUaNo()));
                    sendBo.setSerialChNo(new SerialChNo((short) row.getSerialChNo()));
                    sendBo.setShoriNo(new ShoriNo(row.getShoriNo()));
                    sendBo.setZoneNo(new ZoneNo(row.getZoneNo()));
                    sendBo.setUketuke(new Uketuke(row.getUketuke()));
                    sendBo.setYoukyukId(new YoukyukId(row.getYoukyukId()));
                }
                if (!minZoneNo.equals(row.getZoneNo())) {
                    break;
                }
                AirconTemptSetupValChgReqMsgGroup grp = new AirconTemptSetupValChgReqMsgGroup();
                grp.setUnitNo(new UnitNo(row.getUnitNo()));
                grp.setOndoSet(new OndoSet(row.getOndoSet()));
                list.add(grp);

                // 制御依頼情報の更新
                CtrlReqInfoReqDuringUpdBO updBo = new CtrlReqInfoReqDuringUpdBO();
                CtrlReqInfoReqDuringUpdDAO updDao = new CtrlReqInfoReqDuringUpdDAO(bo.getUserId());
                updBo.setSeigyoGid(bo.getSeigyoGid());
                updBo.setSeigyoMdt(row.getSeigyoMdt());
                updBo.setEnkseId(bo.getEnkseId());
                updBo.setZoneNo(minZoneNo);
                updBo.setUnitNo(null);
                updBo.setIraiStsCd(IraiStsCdConstants.REQUEST);
                updBo.setRecUpdateId(recUpdateId);
                updBo.setContlKbn(bo.getContlKbn());
                updDao.update(conn, updBo, true);

                cnt++;
            }

            sendBo.setGroupList(list);

            sendBo.setOpcSbtCd(new OpcSbtCd(bo.getOpcSbtCd()));
            sendBo.setSenderFunctionId(new SenderFunctionId(RemoteCtrlConstants.FUNCTION_ID));
            sendBo.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

            // 通信サーバのIPアドレスを取得
            String ipAddress = MediationServerResolver.resolveByCenterDivId(conn, centerDivId);

            MessageSendBO mSendBo = new MessageSendBO();
            mSendBo.setFunctionId(RemoteCtrlConstants.FUNCTION_ID);
            mSendBo.setFunctionName(FUNCTION_NAME);
            mSendBo.setIpAddress(ipAddress);
            mSendBo.setMessage(sendBo);
            mSendBo.setUserId(bo.getUserId());
            context.put(MessageSendBO.PARAM_KEY, mSendBo);

            // CWK2-0148FC2 追加開始
            if (ipAddress == null) {
                RemoteCtrlLogUtil.writeErrorLogNoMediationServerIp(FUNCTION_NAME, bo.getUserId(), centerDivId);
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
 * $Log: AirconTemptSetupValChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
