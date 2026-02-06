package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 制御待ちタイムアウト処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/18 CWK2-0083 SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class CtrlWaitTimeoutBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlWaitTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "制御待ちタイムアウト処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CtrlWaitTimeoutBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CtrlWaitTimeoutBC(BusinessComponentContext context) {
        super(context);

    }

    /**
     * <p>[概 要] 制御待ちタイムアウト処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 制御待ちタイムアウト処理に失敗した場合
     * @throws EscapeBusinessComponentException 制御待ちタイムアウト処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 遠隔制御レコード検索結果
            Iterator it = null;
            // 遠隔制御処理レコード
            CtrlReqInfoNextInfoGetBO row = new CtrlReqInfoNextInfoGetBO();

            // タイマ管理機能より遠隔制御待ちタイムアウト通知電文を受信する
            CtrlWaitTimeoutBO recvBo = (CtrlWaitTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // 制御依頼情報に通知された遠隔制御待ち情報を取得する
            CtrlReqInfoNextInfoGetBO nextBo = new CtrlReqInfoNextInfoGetBO();
            nextBo.setSeigyoGid(recvBo.getSeigyoGid());
            nextBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
            CtrlReqInfoNextInfoGetDAO nextDao = new CtrlReqInfoNextInfoGetDAO(recvBo.getUserId());
            it = nextDao.select(conn, nextBo).iterator();

            // 遠隔制御Enに制御依頼グループIDでの検索結果が0件の場合、エラーログを出力する。
            if (!it.hasNext()) {

                StringBuffer keys = new StringBuffer();
                keys.append("A_SEIGYO_GID = " + recvBo.getSeigyoGid());
                keys.append(", A_IRAI_STS_CD = " + IraiStsCdConstants.CONNECTION);
                RemoteCtrlLogUtil.writeNoDataLog(FUNCTION_NAME, recvBo.getUserId(), "E_SEIGYO_REQ", keys.toString());
                throw new EscapeBusinessComponentException();
            }

            // 1レコードのみ取得(1応答に対して複数送信はNG)
            row = (CtrlReqInfoNextInfoGetBO) it.next();

            RemoteCtrlSendCommonBO paramBo = new RemoteCtrlSendCommonBO();
            paramBo.setSeigyoGid(row.getSeigyoGid());
            paramBo.setEnkseId(row.getEnkseId());
            paramBo.setContlKbn(row.getContlKbn());
            paramBo.setPersonalUserId(recvBo.getPersonalUserId());
            paramBo.setOpcSbtCd(recvBo.getOpcSbtCd());

            // 制御区分により各処理を呼び出す
            bcAction(conn, context, paramBo, row.getContlKbn());

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
        }
    }

    /**
     * <p>[概 要] 各処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param bo ビジネスオブジェクト
     * @param contlKbn 制御区分CD
     * @throws BusinessComponentException 制御依頼実行処理に失敗した場合
     * @throws EscapeBusinessComponentException 制御依頼実行処理に失敗した場合
     */
    private void bcAction(DBConnection conn, BusinessComponentContext context, RemoteCtrlSendCommonBO bo, int contlKbn)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        context.put(RemoteCtrlSendCommonBO.PARAM_KEY, bo);
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, bo);

        IBusinessComponent bc = null;
        switch (contlKbn) {
            case ContlKbnCdConstants.RELAY:
                bc = new GeneralEquipRemoteCtrlBC(context);
                break;
            case ContlKbnCdConstants.SERIAL:
                bc = new GeneralEquipRemoteCtrlBC(context);
                break;
            case ContlKbnCdConstants.SERIAL_MACS:
                bc = new AirconSerialCtrlBC(context);
                break;
            case ContlKbnCdConstants.TEMPT_GET:
                bc = new AirconTemptSetupValGetBC(context);
                break;
            case ContlKbnCdConstants.TEMPT_CHANGE:
                bc = new AirconTemptSetupValChgBC(context);
                break;
            default:
                if (MHH.isDebug()) {
                    MHH.debug("想定外！" + this.getClass().getName());
                }
                break;
        }
        bc.action();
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
 * $Log: CtrlWaitTimeoutBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
