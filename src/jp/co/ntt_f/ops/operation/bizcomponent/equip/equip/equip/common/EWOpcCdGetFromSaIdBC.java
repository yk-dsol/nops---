package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 東西OPC識別コード取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松村 康右
 */
public final class EWOpcCdGetFromSaIdBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EWOpcCdGetFromSaIdBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(EWOpcCdGetFromSaIdBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC識別コード取得機能(データ作成ID使用)";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EWOpcCdGetFromSaIdBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        EWOpcCdGetBO req =
            (EWOpcCdGetBO) context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        EWOpcCdGetBO res = null;

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {

            // データ作成要求管理のデータを作成する。
            ISelectDataAccessObject dao = new EWOpcCdSelectFromSaIdDAO(null);
            Collection lst = dao.select(conn, req);
            for (Iterator ite = lst.iterator(); ite.hasNext();) {
                res = (EWOpcCdGetBO) ite.next();
            }
            if (res == null) {
                res = new EWOpcCdGetBO();
                res.setOpcSbtCd(NullValueConstants.INT_NULL);
            }
            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: EWOpcCdGetFromSaIdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
