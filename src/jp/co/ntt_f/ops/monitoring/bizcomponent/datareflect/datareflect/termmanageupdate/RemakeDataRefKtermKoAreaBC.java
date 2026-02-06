package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.util.ArrayList;
import java.sql.SQLException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;

/**
 * <p>[概 要] 監視端末の配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/04/16 故障管理ID:0000550 新規</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/04/16 方 頴慧 初版
 * @see AbstractMonitoringBusinessComponent
 */
public final class RemakeDataRefKtermKoAreaBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeDataRefKtermKoAreaBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用配信情報更新処理";

    /**
     * コネクションです。
     */
    private DBConnection conn = null;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "RemakeDataRefKtermKoAreaBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(RemakeDataRefKtermKoAreaBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemakeDataRefKtermKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視端末用配信情報更新処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractNodeMessage reqMessage = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        AddDelBillBO param = (AddDelBillBO)context.get(AddDelBillBO.ADDDEL_BILL);
        // 更新者ＩＤ設定
        param.setRecUpdateId(FunctionConstants.TERM_MANAGE_UPDATE_ID);

        if (MHH.isDebug()) {
            MHH.debug(param.toString());
        }

        try {

            if (param.isAddBill()) {
                // ビル追加の場合

                // 2.1　監視端末用個別区域Ｅｎに追加
                InsertKtermKoareaMonitoringDAO insKtermKoareaMon
                    = new InsertKtermKoareaMonitoringDAO(FUNCTION_NAME, reqMessage.getUserId());
                insKtermKoareaMon.insert(conn, param);

                // 2.2 追加されたビルを監視している監視端末の端末管理Ｅｎ更新
                UpdateInsBillTermManageMonitoringDAO updInsBilTermManageMon
                    = new UpdateInsBillTermManageMonitoringDAO(FUNCTION_NAME, reqMessage.getUserId());
                updInsBilTermManageMon.update(conn, param);

                // 2.3 追加されたビルを監視している予備端末の端末管理Ｅｎを更新
                UpdateInsBillTermManageBackUpDAO updInsBilTermManageBackUp
                   = new UpdateInsBillTermManageBackUpDAO(FUNCTION_NAME, reqMessage.getUserId());
                updInsBilTermManageBackUp.update(conn, param);
                // 2.4 追加されたビルを監視している端末の警報配信先Ｅｎの配信先データを登録
                InsertHaisinsakiBillDAO insHaisinsakiBill
                   = new InsertHaisinsakiBillDAO(FUNCTION_NAME, reqMessage.getUserId());
                insHaisinsakiBill.insert(conn, param);

            }

            if (param.isDeleteBill()) {
                // ビル削除の場合
                // 3.1 削除されたビルを監視しているピンポイント端末検索
                SelectDelBillPinpointTermDAO delBillPTermDAO
                        = new SelectDelBillPinpointTermDAO(FUNCTION_NAME, reqMessage.getUserId());

                ArrayList resultPinTerm = (ArrayList)delBillPTermDAO.select(conn, param);

                if (resultPinTerm.size() > 0) {
                    //3.2:  3.1の検索結果ある場合

                    UpdateDelBillTermManagePinDAO  updDelBilTerPin
                         = new UpdateDelBillTermManagePinDAO(FUNCTION_NAME, reqMessage.getUserId());

                    // 3.2.1 削除ビルを監視しているピンポイント端末の端末管理情報を更新
                    updDelBilTerPin.update(conn, param);

                } else {
                    // 3.3:  3.1の検索結果ない場合
                    // 3.3.1 削除されたビルを監視している監視端末の端末管理Ｅｎを更新
                    UpdateDelBillTermManageMonitoringDAO updDelBilTerMon
                            = new UpdateDelBillTermManageMonitoringDAO(FUNCTION_NAME, reqMessage.getUserId());
                    updDelBilTerMon.update(conn, param);

                    // 3.3.2 削除されたビルを監視している予備端末の端末管理Ｅｎを更新
                    UpdateDelBillTermManageBackUpDAO updDelBilTerBackUp
                         = new UpdateDelBillTermManageBackUpDAO(FUNCTION_NAME, reqMessage.getUserId());
                    updDelBilTerBackUp.update(conn, param);
                }
                // 3.4 削除されたビルを監視している端末の警報配信先Ｅｎの配信先データを削除
                DeleteHaisinsakiBillDAO delHaisinBil
                      = new DeleteHaisinsakiBillDAO(FUNCTION_NAME, reqMessage.getUserId());
                delHaisinBil.delete(conn, param);

                // 3.5 監視端末用個別区域Ｅｎから削除対象のビルを削除
                DeleteKtermKoareaDAO delKtermKoareaMon
                      = new DeleteKtermKoareaDAO(FUNCTION_NAME, reqMessage.getUserId());
                delKtermKoareaMon.delete(conn, param);

            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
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
 * $Log: RemakeDataRefKtermKoAreaBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
