package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.SQLException;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.InputHistoryGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.InputHistoryGetResMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.ListInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 入力履歴ボタン押下制御処理ビジネスコンポネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public class InputHistoryButtonPushCtrlProcBC extends
    AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InputHistoryButtonPushCtrlProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(DropDownListItemGetProcBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "入力履歴ボタン押下制御処理ビジネスコンポネント";

    /**
     * ビル情報の取得処理結果が該当データなしの場合
     */
    private static final String MESSAGE_ID_CD02011 = "CD02011";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public InputHistoryButtonPushCtrlProcBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 入力履歴ボタン押下制御処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }
        try {

            // 入力履歴処理要求電文取得
            InputHistoryGetReqMsgBO requestBO =
                (InputHistoryGetReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 入力履歴処理応答電文取得
            InputHistoryGetResMsgBO responseBO =
                (InputHistoryGetResMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ビル情報取得処理
            // ビル情報取得データアクセスオブジェクト
            BilInfoGetDAO bilInfoGetDAO = new BilInfoGetDAO(requestBO.getUserId());

            if (MHH.isDebug()) {
                MHH.debug("ビル情報の取得 開始");
            }

            // ビル情報の取得実行
            Collection resultBilInfoGet = bilInfoGetDAO.select(conn, requestBO);

            if (MHH.isDebug()) {
                MHH.debug("ビル情報の取得 終了");
            }

            int size = resultBilInfoGet.size();

            if (MHH.isDebug()) {
                MHH.debug("ビル情報の取得 件数[" + size + "]");
            }

            if (0 == size) {
                // ビル情報の取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CD02011);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CD02011));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            Object[] objBilInfo = resultBilInfoGet.toArray();
            // 最初の一件のみ取得
            // ビル情報を設定
            responseBO.setBillInfoBO((BillInfoBO)objBilInfo[0]);


            // 対象設備一覧を取得
            // 対象設備情報取得データアクセスオブジェクト
            TargetEquipInfoGetDAO targetEquipInfoGetDAO = new TargetEquipInfoGetDAO(
                requestBO.getUserId());

            MHH.debug("対象設備情報の取得 開始");

            // 対象設備情報の取得実行
            Collection resultEquipInfoGet = targetEquipInfoGetDAO.select(conn,
                requestBO);

            MHH.debug("対象設備情報の取得 終了");

            int sizeEquipInfo = resultEquipInfoGet.size();

            if (MHH.isDebug()) {

                MHH.debug("対象設備情報の取得 件数[" + sizeEquipInfo + "]");
            }

            Object[] objEquipInfo = resultEquipInfoGet.toArray();
            EquipInfoBO[] equipInfoBO = new EquipInfoBO[sizeEquipInfo];
            System.arraycopy(objEquipInfo, 0, equipInfoBO, 0, sizeEquipInfo);

            responseBO.setEquipInfoNum(sizeEquipInfo);
            responseBO.setEquipInfoBO(equipInfoBO);

            // 設備群リスト取得データアクセスオブジェクト
            EquipGroupListGetDAO equipGroupListGetDAO = new EquipGroupListGetDAO(
                requestBO.getUserId());

            MHH.debug("設備群リストの取得 開始");

            // 設備群リストの取得実行
            Collection resultEquipGroupList = equipGroupListGetDAO.select(conn,
                requestBO);

            MHH.debug("設備群リストの取得 終了");

            int sizeSotignList = resultEquipGroupList.size();
            if (MHH.isDebug()) {

                MHH.debug("設備群リストの取得 件数[" + sizeSotignList + "]");
            }

            Object[] objEquipGroupList = resultEquipGroupList.toArray();
            ListInfoBO[] groupList = new ListInfoBO[sizeSotignList];
            System.arraycopy(objEquipGroupList, 0, groupList, 0, sizeSotignList);

            responseBO.setSotignListNum(sizeSotignList);
            responseBO.setSotignList(groupList);

            // データアクセスオブジェクトの作成
            InstFloorListGetDAO instFloorListGetDAO = new InstFloorListGetDAO(
                requestBO.getUserId());

            MHH.debug("設置フロアリストの取得 開始");

            // 設置フロアリストの取得実行
            Collection resultInstFloorList = instFloorListGetDAO.select(conn,
                requestBO);

            MHH.debug("設置フロアリストの取得 終了");

            int sizeFloorList = resultInstFloorList.size();
            if (MHH.isDebug()) {

                MHH.debug("設置フロアリストの取得 件数[" + sizeFloorList + "]");
            }

            Object[] objInstFloorList = resultInstFloorList.toArray();
            ListInfoBO[] instFloorList = new ListInfoBO[sizeFloorList];
            System.arraycopy(objInstFloorList, 0, instFloorList, 0,
                sizeFloorList);

            responseBO.setFloorListNum(sizeFloorList);
            responseBO.setFloorList(instFloorList);

            // データアクセスオブジェクトの作成
            EquipAsstManageCOListGetDAO equipAsstManageCOListGetDAO = new EquipAsstManageCOListGetDAO(
                requestBO.getUserId());

            MHH.debug("設備資産管理会社リストの取得 開始");

            // 設備資産管理会社リストの取得実行
            Collection resultEquipAsstManageCOList = equipAsstManageCOListGetDAO.select(
                conn, requestBO);

            MHH.debug("設備資産管理会社リストの取得 終了");

            int sizeSisnkaiList = resultEquipAsstManageCOList.size();

            if (MHH.isDebug()) {

                MHH.debug("設備資産管理会社リストの取得 件数[" + sizeSisnkaiList + "]");
            }

            Object[] objEquipAsstManageCOList = resultEquipAsstManageCOList.toArray();
            ListInfoBO[] equipAsstManageCOList = new ListInfoBO[sizeSisnkaiList];
            System.arraycopy(objEquipAsstManageCOList, 0,
                equipAsstManageCOList, 0, sizeSisnkaiList);

            responseBO.setSisnkaiListNum(sizeSisnkaiList);
            responseBO.setSisnkaiList(equipAsstManageCOList);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }
    }

    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }

}

/*
 * $Log: InputHistoryButtonPushCtrlProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */