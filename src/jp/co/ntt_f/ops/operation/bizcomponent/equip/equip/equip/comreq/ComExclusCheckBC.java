package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0026S後 削除開始
// import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0026S後 削除終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// CWK2-0026S後 削除開始
// import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
// CWK2-0026S後 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 排他制御チェック用ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/10 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/10/10 広瀬 直之 初版
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 */
public class ComExclusCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComExclusCheckBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComExclusCheckBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "排他制御チェック処理";

    /**
     * ロック不可時のオラクルエラーコードです。
     */
    private static final int[] LOCK_ORACLE_ERROR_CODES = {54};

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComExclusCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // CWK2-0026S後 削除開始
        // ComDataCreateMdbMessageBO reqBo = (ComDataCreateMdbMessageBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // CWK2-0026S後 削除終了
        ComExclusCheckBO rspBo = (ComExclusCheckBO) context.get(ComExclusCheckBO.PARAM_KEY);
        // CWK2-0026S後 修正開始
        String userId = rspBo.getUserId();
        // String userId = reqBo.getUserId();
        // CWK2-0026S後 修正終了

        DBConnection conn = null;
        try {

            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            ComMultipurpCodeExclusGetDAO dao = new ComMultipurpCodeExclusGetDAO(userId);
            // CWK2-0026S後 修正開始
            // ArrayList list = (ArrayList) dao.select(conn, null);
            ArrayList list = (ArrayList) dao.select(conn, rspBo);
            // CWK2-0026S後 修正終了
            if (list.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("【汎用コードマスタにデータがない為 排他制御が出来ません。】");
                }
                rspBo.setContinueFlg(false);
                context.put(ComExclusCheckBO.PARAM_KEY, rspBo);
                return;
            }

            rspBo.setContinueFlg(true);
            context.put(ComExclusCheckBO.PARAM_KEY, rspBo);

        } catch (SQLException e) {
            int errCode = e.getErrorCode();
            for (int i = 0; i < LOCK_ORACLE_ERROR_CODES.length; i++) {
                if (errCode == LOCK_ORACLE_ERROR_CODES[i]) {
                    rspBo.setContinueFlg(false);
                    context.put(ComExclusCheckBO.PARAM_KEY, rspBo);
                    return;
                }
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
 * $Log: ComExclusCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
