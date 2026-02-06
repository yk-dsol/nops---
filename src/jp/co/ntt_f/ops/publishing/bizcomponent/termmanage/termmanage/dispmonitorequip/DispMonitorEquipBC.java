package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorequip;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorequip.DispMonitorEquipBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

import java.sql.SQLException;
import java.util.List;

/**
 * <p>[概 要] 監視設備表示初期表示情報取得ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 服部 真一
 */
public final class DispMonitorEquipBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorEquipBC.java,v 1.3 2017/06/26 09:49:50 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_EQUIP_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorEquipBC.class);

    /**
     * ヒント句 (INSERT) です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public DispMonitorEquipBC(BusinessComponentContext newContext) {
        super(newContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            DispMonitorEquipBO equipBo = new DispMonitorEquipBO();
            equipBo = (DispMonitorEquipBO)req;
            // 激甚フラグの取得
            boolean svreFlg = PublishingUtil.isSvreOpretion();

            if (req != null) {
                equipBo.setUserId(req.getUserId());
            }

            //ユーザ区分ＣＤが監視端末・統制措置者端末の場合
            if (equipBo.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                    || equipBo.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {

                //監視区域表示（監視端末）から遷移してきた場合
                if (equipBo.getSelectedUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {

                    if (MHH.isDebug()) {
                        MHH.debug("START >>> 監視端末用設備取得開始");
                    }

                    //詳細行を取得
                    SelectDispMonitorEquipDAO equipDAO = new SelectDispMonitorEquipDAO(req.getPersonalUserId());
                    equipBo.setDetail((List)equipDAO.select(conn, equipBo));

                //監視区域表示（お客様端末）から遷移してきた場合
                } else {

                    if (MHH.isDebug()) {
                        MHH.debug("START >>> お客様端末用設備取得開始");
                    }

                    if (!svreFlg) {
                        // 対象ビルの所属OPCを取得
                        SelectDispMonitorEquipOpcDAO opcDAO = new SelectDispMonitorEquipOpcDAO(req.getPersonalUserId());
                        equipBo.setBillOpsKbn(
                                ((DispMonitorEquipBO)((List)opcDAO.select(conn, equipBo)).get(0)).getBillOpsKbn());

                        if (equipBo.getBillOpsKbn() != equipBo.getOpcSbtCd()) {
                            // DBLINKフラグの更新
                            dblinkFlg = new Boolean(true);
                        }
                        // 通常運用時に設備を取得
                        SelectDispMonitorCustEquipDAO equipDAO = new SelectDispMonitorCustEquipDAO(
                                 req.getPersonalUserId());
                        equipBo.setDetail((List)equipDAO.select(conn, equipBo));
                    } else {
                        // 激甚運用時に設備を取得
                        SelectDispMonitorCustEquipSvreDAO equipDAO
                                = new SelectDispMonitorCustEquipSvreDAO(req.getPersonalUserId());
                        equipBo.setDetail((List)equipDAO.select(conn, equipBo));
                    }
                }

            //ユーザ区分ＣＤが災対端末・情報表示端末・お客様監視端末の場合
            } else if (equipBo.getUserKbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || equipBo.getUserKbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || equipBo.getUserKbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {

                if (MHH.isDebug()) {
                    MHH.debug("START >>> 災対系端末用設備取得開始");
                }

                if (!svreFlg) {
                    // 対象ビルの所属OPCを取得
                    SelectDispMonitorEquipOpcDAO opcDAO = new SelectDispMonitorEquipOpcDAO(req.getPersonalUserId());
                    equipBo.setBillOpsKbn(
                            ((DispMonitorEquipBO)((List)opcDAO.select(conn, equipBo)).get(0)).getBillOpsKbn());

                    if (equipBo.getBillOpsKbn() != equipBo.getOpcSbtCd()) {
                        // DBLINKフラグの更新
                        dblinkFlg = new Boolean(true);
                    }

                    // 通常運用時に設備を取得
                    SelectDispMonitorMesrEquipDAO equipDAO = new SelectDispMonitorMesrEquipDAO(req.getPersonalUserId());
                    equipBo.setDetail((List)equipDAO.select(conn, equipBo));
                } else {
                    // 激甚運用時に設備を取得
                    SelectDispMonitorMesrEquipSvreDAO equipDAO = new SelectDispMonitorMesrEquipSvreDAO(
                          req.getPersonalUserId());
                    equipBo.setDetail((List)equipDAO.select(conn, equipBo));
                }
            }

            // 初期情報取得出来なかった場合はエラー電文を生成
            if (equipBo.getDetail().isEmpty()) {
                setErrDialogMessage(equipBo, context, "CB21001");
            }

            // 監視設備表示情報をコンテキストにPUT
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, equipBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] エラー電文を生成する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  bo        ビジネスオブジェクト
     * @param  context   共有オブジェクト格納オブジェクト
     * @param  messageId ダイアログメセージID
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setErrDialogMessage(DispMonitorEquipBO bo,
                                        BusinessComponentContext context,
                                        String messageId)
                                        throws EscapeBusinessComponentException {
        bo.setDialogMessageId(messageId);
        bo.setDialogMessage(MessageHandlerUtil.getMessage(messageId));
        bo.setProcessResult(ProcessResultConstants.ERROR);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
        throw new EscapeBusinessComponentException();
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
 * $Log: DispMonitorEquipBC.java,v $
 * Revision 1.3  2017/06/26 09:49:50  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */