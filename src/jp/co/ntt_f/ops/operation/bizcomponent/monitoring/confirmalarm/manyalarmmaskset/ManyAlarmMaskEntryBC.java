package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.confirmalarm.manyalarmmaskset;

import java.sql.SQLException;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MonitoringProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報設定登録コンポーネントです。</p>
 * <p>[詳 細] 多発警報設定に登録を担うクラスです。
 *            各DAOクラスを呼び出し、登録処理を行います。</p>
 * <p>[備 考] 多発警報設定に登録トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class ManyAlarmMaskEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskEntryBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定登録処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ManyAlarmMaskEntryBC.class);

    /**
     * 警報確認IDを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME = "A_CHATTERING_ID_SEQ";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ManyAlarmMaskEntryBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            if (MHH.isDebug()) {
                MHH.debug("多発警報設定登録処理実行:Start");
            }

            // 画面からの要求
            ManyAlarmMaskBO req = (ManyAlarmMaskBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 多発警報設定IDのチェックを行います。
            ChatteringIdCheckDAO manyAlarmMaskIdCheckDAO = new ChatteringIdCheckDAO();
            List manyAlarmMaskIdCheckList = (List) manyAlarmMaskIdCheckDAO.select(conn, req);

            if (MHH.isDebug()) {
                MHH.debug("多発警報設定レコード確認");
            }

            // 多発警報設定ID
            long chatteringId = ((Long)manyAlarmMaskIdCheckList.get(0)).longValue();
            if (chatteringId != NullValueConstants.LONG_NULL) {
                // 既に多発警報設定IDが設定されている場合

                if (MHH.isDebug()) {
                    MHH.debug("同類警報にマスクは設定済み");
                }
                // 既に多発警報マスク設定がされている状態に処理結果を設定
                req.setProcessResult(MonitoringProcessResultConstants.ALREADY_SET);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
                // コンポーネント実行例外スロー処理で終了
                throw new EscapeBusinessComponentException();
            }

            // 個人氏名がセットされていない場合ユーザ名称取得します。
            if (req.getPersonalUserName() == null) {

                // ユーザ名称取得処理実行
                ManyAlarmMaskUsrNmGetDAO manyAlarmUserNameGetDAO = new ManyAlarmMaskUsrNmGetDAO();
                List manyAlarmUserNameGetList = (List) manyAlarmUserNameGetDAO.select(conn, req);
                String userName = manyAlarmUserNameGetList.get(0).toString();

                // ユーザ名称取得処理実行結果受け取り
                req.setPersonalUserName(userName);

            // 個人氏名がセットされている場合はユーザＩＤに個人ユーザＩＤをセットします。
            } else if (req.getPersonalUserName() != null) {
                req.setUserId(req.getPersonalUserId());
            }

            // 多発警報設定ＩＤを採番します。
            long chatteringID = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME);
            req.setChatteringID(chatteringID);    // 多発警報設定ＩＤ

            // 多発警報設定登録処理実行
            ManyAlarmMaskEntryDAO manyAlarmMaskEntryDAO = new ManyAlarmMaskEntryDAO(null);
            manyAlarmMaskEntryDAO.insert(conn, req);

            // 処理ステータスを結果電文へ格納
            req.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);

            if (MHH.isDebug()) {
                MHH.debug("多発警報設定登録処理実行:End");
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:ManyAlarmMaskInsBC Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException escEx) {
            throw escEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: ManyAlarmMaskEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */