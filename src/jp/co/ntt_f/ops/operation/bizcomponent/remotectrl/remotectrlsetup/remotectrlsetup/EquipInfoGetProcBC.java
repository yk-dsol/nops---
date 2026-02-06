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
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoGetResMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.ListInfoBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備情報取得処理ビジネスコンポネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class EquipInfoGetProcBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetProcBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(EquipInfoGetProcBC.class);

    /**
     * ビル情報の取得処理結果が該当データなしの場合
     */
    private static final String MESSAGE_ID_CD02001 = "CD02001";

    /**
     * 対象設備情報の取得結果が“存在なし”の場合
     */
    private static final String MESSAGE_ID_CD02003 = "CD02003";

    /**
     * 各ドロップダウンリスト設定用情報の取得結果が“存在なし”の場合
     */
    private static final String MESSAGE_ID_CZ00106 = "CZ00106";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備情報取得処理ビジネスコンポネント";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public EquipInfoGetProcBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 設備情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }
        try {

            // 設備情報取得要求電文取得
            EquipInfoGetReqMsgBO requestBO = (EquipInfoGetReqMsgBO) componentContext
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 設備情報取得応答電文取得
            EquipInfoGetResMsgBO responseBO = (EquipInfoGetResMsgBO) componentContext
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) componentContext
                            .get(DB_CONNECTION_KEY);

            // ビル情報取得データアクセスオブジェクト
            BilInfoGetDAO bilInfoGetDAO = new BilInfoGetDAO(requestBO
                            .getUserId());

            MHH.debug("ビル情報の取得 開始");

            // ビル情報の取得実行
            Collection resultBilInfoGet = bilInfoGetDAO.select(conn, requestBO);

            MHH.debug("ビル情報の取得 終了");

            int size = resultBilInfoGet.size();

            if (MHH.isDebug()) {
                MHH.debug("ビル情報の取得 件数[" + size + "]");
            }

            if (0 == size) {
                // ビル情報の取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CD02001);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CD02001));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
            }

            Object[] objBilInfo = resultBilInfoGet.toArray();
            // 最初の一件のみ取得
            // ビル情報を設定
            responseBO.setBillInfoBO( (BillInfoBO)objBilInfo[0]);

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

            if (0 == sizeEquipInfo) {
                // 設備情報の取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CD02003);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CD02003));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();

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
            if (sizeSotignList == 0) {
                // リストの取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00106);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00106));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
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
            if (sizeFloorList == 0) {
                // リストの取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00106);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00106));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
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
            Collection resultEquipAsstManageCOList = equipAsstManageCOListGetDAO
                            .select(conn, requestBO);

            MHH.debug("設備資産管理会社リストの取得 終了");

            int sizeSisnkaiList = resultEquipAsstManageCOList.size();

            if (MHH.isDebug()) {

                MHH.debug("設備資産管理会社リストの取得 件数[" + sizeSisnkaiList + "]");
            }

            if (sizeSisnkaiList == 0) {
                // リストの取得が０件のとき

                // 警告情報を結果電文へ格納
                responseBO.setDialogMessageId(MESSAGE_ID_CZ00106);
                responseBO.setDialogMessage(MessageHandlerUtil
                                .getMessage(MESSAGE_ID_CZ00106));
                responseBO.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY,
                                responseBO);
                // 失敗
                throw new EscapeBusinessComponentException();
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
            MHH.debug(FUNCTION_NAME + "終了");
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
 * $Log: EquipInfoGetProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */