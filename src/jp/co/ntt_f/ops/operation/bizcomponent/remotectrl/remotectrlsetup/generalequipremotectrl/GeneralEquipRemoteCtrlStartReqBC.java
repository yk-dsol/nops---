package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.DivSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRemoteCtrlStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRemoteCtrlStartParamBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlSetupStartReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetupoutsdconnect.RemoteCtrlStartReqBC;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御開始処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class GeneralEquipRemoteCtrlStartReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlStartReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御開始処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("GeneralEquipRemoteCtrlStartReqBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlStartReqBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlStartReqBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        // クライアント要求電文（共通ヘッダ）の取得
        AbstractGeneralEquipRemoteCtrlReqMsgBO commonHeader =
            (AbstractGeneralEquipRemoteCtrlReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 画面ＩＤ
        String gamenId = commonHeader.getGamenId();

        // 遠隔制御開始要求パラメータの取得
        IReqRemoteCtrlStartParamBO reqParam = (IReqRemoteCtrlStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String sotiId = reqParam.getSotiId();
        int startKbn = reqParam.getStartKbn();

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int count = 0;
            if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_ACTBUTTONPUSH) {
                // 起動元区分が「実行ボタン押下」の場合

                // 遠隔制御設定の存在チェック条件格納オブジェクトを生成
                RemoteCtrlExistCheckBO remoteCtrlExistCheckBO = new RemoteCtrlExistCheckBO();
                remoteCtrlExistCheckBO.setSotiId(sotiId);
                // 遠隔制御設定の存在チェック実行
                RemoteCtrlExistCheckDAO remoteCtrlExistCheckDAO = new RemoteCtrlExistCheckDAO(commonHeader.getUserId());
                List remoteCtrlExistCheckList = (List) remoteCtrlExistCheckDAO.select(conn, remoteCtrlExistCheckBO);
                count = ((BigDecimal) remoteCtrlExistCheckList.get(0)).intValue();
            }

            if (count == 0) {
                // ０件の場合

                // 遠隔制御開始要求電文の生成
                RemoteCtrlSetupStartReqBO remoteCtrlSetupStartReqBO = new RemoteCtrlSetupStartReqBO(commonHeader);
                remoteCtrlSetupStartReqBO.setHWebFlg(HWebFlgConstants.FLAG_OFF); // 保守Web識別フラグ
                remoteCtrlSetupStartReqBO.setSotiId(sotiId); // 監視装置ＩＤ
                remoteCtrlSetupStartReqBO.setContlKbn(ContlKbnCdConstants.INITIAL_VALUE); // 制御区分(初期値)
                remoteCtrlSetupStartReqBO.setSeigyoRelayNo(
                                RemoteCtrlSetupStartReqBO.SEIGYORELAYNO_IINITIAL_VALUE); // 制御・リレー番号(初期値)
                remoteCtrlSetupStartReqBO.setSeigyoKomoku(
                                RemoteCtrlSetupStartReqBO.SEIGYOKOMOKU_IINITIAL_VALUE); // 遠隔制御項目(初期値)
                remoteCtrlSetupStartReqBO.setDivSbtFlg(DivSbtFlgConstants.INITIAL_VALUE); // デバイス識別フラグ(初期値)
                remoteCtrlSetupStartReqBO.setJissiKaiNm(reqParam.getJissiKaiNm()); // 実施者所属会社名称
                remoteCtrlSetupStartReqBO.setJissiBunmNm(reqParam.getJissiBunmNm()); // 制御用部署名称
                remoteCtrlSetupStartReqBO.setJissiNm(reqParam.getJissiNm()); // 制御用担当者名
                remoteCtrlSetupStartReqBO.setJissiId(reqParam.getJissiId()); // 制御用担当者ＩＤ
                remoteCtrlSetupStartReqBO.setTermSbtNm(reqParam.getTermSbtNm()); // 端末種別名称
                remoteCtrlSetupStartReqBO.setGamenId(gamenId); // 画面ＩＤ
                remoteCtrlSetupStartReqBO.setYoukyukId(reqParam.getYoukyukId()); // 要求管理ＩＤ
                context.put(RemoteCtrlSetupStartReqBO.PARAM_KEY, remoteCtrlSetupStartReqBO);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 遠隔制御設定開始要求電文 ***** [" + remoteCtrlSetupStartReqBO.toString() + "]");
                }

                // 遠隔制御設定(外部接続)機能 遠隔制御開始要求処理実行
                RemoteCtrlStartReqBC remoteCtrlStartReqBC = new RemoteCtrlStartReqBC(context);
                remoteCtrlStartReqBC.action();

                // コンポーネントコンテキストから遠隔制御設定(外部接続)機能差出応答電文を抽出
                RemoteCtrlSetupStartReplyBO remoteCtrlSetupStartReplyBO =
                    (RemoteCtrlSetupStartReplyBO) context.get(RemoteCtrlSetupStartReplyBO.PARAM_KEY);

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 遠隔制御設定開始応答電文 ***** [" + remoteCtrlSetupStartReplyBO.toString() + "]");
                }

                String status = remoteCtrlSetupStartReplyBO.getStatus();
                int statusKbn = remoteCtrlSetupStartReplyBO.getStatusKbn();
                if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_NORMAL)) {
                    // 処理ステータスが正常の場合

                    // 遠隔制御開始応答パラメータの取得
                    IReplyRemoteCtrlStartParamBO replyParam =
                        (IReplyRemoteCtrlStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    replyParam.setYoukyukId(remoteCtrlSetupStartReplyBO.getYoukyukId()); // 要求管理ＩＤ
                    replyParam.setEnkseId(remoteCtrlSetupStartReplyBO.getEnkseId()); // 遠隔制御設定ＩＤ

                    // コンポーネントコンテキストに遠隔制御開始応答パラメータをセット
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

                } else if (status.equals(RemoteCtrlSetupStartReplyBO.STATUS_ERROR)) {
                    // 処理ステータスが異常の場合

                    // 状態区分名称を取得
                    String statusKbnNm = MultipurpCodeManager.getMultipurpCode(conn,
                                    MultipurpCodeManager.REMOTE_CTRL_REPLY_CONTENTS, Integer.toString(statusKbn),
                                    MultipurpCodeManager.CODE_PROP_NM);

                    // エラー情報をクライアント応答電文へ格納
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                    GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
                                    new String[] {statusKbnNm}, ProcessResultConstants.ERROR);
                    throw new EscapeBusinessComponentException();
                }
            }
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {

            AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            String processResult = reply.getProcessResult();
            if (!(ProcessResultConstants.ERROR).equals(processResult)) {
                // エラー情報をクライアント応答電文へ格納
                GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                GeneralEquipRemoteCtrlDialogMsgSetter.NODATA_ERROR, ProcessResultConstants.ERROR);
            }
            throw e;
        } finally {

            // ログ出力
            if (MHH.isDebug()) {
                AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
        }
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
 * $Log: GeneralEquipRemoteCtrlStartReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
