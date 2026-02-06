package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.commonitormanage.commonitormanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetReqBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetReqListBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetRsltBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage.SpecifyWorkFlgGetRsltListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 特定作業中状態取得コンポーネントです。</p>
 * <p>[詳 細] 特定作業中状態取得処理を担うクラスです。</p>
 * <p>[詳 細] 各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] 特定作業中状態取得トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class SpecifyWorkFlgGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecifyWorkFlgGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "特定作業中状態取得処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SpecifyWorkFlgGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SpecifyWorkFlgGetBC(BusinessComponentContext context) {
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
                MHH.debug("特定作業中状態取得処理実行:start");
            }

            // 画面からの要求
            SpecifyWorkFlgGetReqBO req = (SpecifyWorkFlgGetReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            SpecifyWorkFlgGetRsltBO rslt = new SpecifyWorkFlgGetRsltBO(req);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ビル状態情報リストの取得
            List specifyList = (req.getSpecifyWorkFlgGetReqListBO());

            // 特定作業中状態情報取得ＤＡＯの宣言
            SpecifyWorkFlgGetDAO specifyWorkFlgGetDAO = new SpecifyWorkFlgGetDAO();

            // 特定作業中状態情報格納用リストの生成
            List specifyFlgGetList = new ArrayList();

            // 画面から取得したビル状態情報リストの件数分だけ検索処理を実行します。
            for (int i = 0; i < specifyList.size(); i++) {
                SpecifyWorkFlgGetReqListBO specifyReqBO = (SpecifyWorkFlgGetReqListBO)specifyList.get(i);

                // 特定作業中状態情報の取得処理実行
                List specifyWorkFlgGetList = (List) specifyWorkFlgGetDAO.select(conn, specifyReqBO);
                SpecifyWorkFlgGetRsltListBO specifyRsltBO = (SpecifyWorkFlgGetRsltListBO)specifyWorkFlgGetList.get(0);

                // 結果が取得出来た場合、結果を格納する。
                if (specifyRsltBO.getBillID() != null) {
                    specifyFlgGetList.add(specifyRsltBO);
                }
            }

            // 取得した特定作業中状態情報を結果電文に追加
            rslt.setSpecifyWorkFlgGetRsltListBO(specifyFlgGetList);

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

            if (MHH.isDebug()) {
                MHH.debug("特定作業中状態取得処理実行:end");
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:SpecifyWorkFlgGetBC Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: SpecifyWorkFlgGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
