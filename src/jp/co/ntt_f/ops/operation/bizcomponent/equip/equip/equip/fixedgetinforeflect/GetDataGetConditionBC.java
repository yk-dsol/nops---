package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得処理の条件を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 県域支店コードリストの取得を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坪井 誠
 */
public final class GetDataGetConditionBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataGetConditionBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(GetDataGetConditionBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "条件取得機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataGetConditionBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 取得した県域支店リストをコンテキストに格納します。</p>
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

        GetDataReflectMdbMessageBO reqBo =
                (GetDataReflectMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = null;

        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            int opcSbtCd = reqBo.getOpcSbtCd();
            if (MHH.isDebug()) {
                MHH.debug("★東西OPC識別CD★★★OpcSbtCd = " + opcSbtCd);
            }

            // 検索条件の設定
            EEigyoSelectBO bo = new EEigyoSelectBO();
            bo.setOpcSbtCd(opcSbtCd);                              // 東西OPC識別CD
            // 県域支店取得
            EEigyoSelectDAO dao = new EEigyoSelectDAO(reqBo.getUserId());
            ArrayList eigyoList = (ArrayList) dao.select(conn, bo);

            if (MHH.isDebug()) {
                MHH.debug("◇県域支店(E_EIGYO)◇取得件数 = " + eigyoList.size());
            }

            EEigyoBO eigyoBO = new EEigyoBO();
            eigyoBO.setEigyoCdList(eigyoList);

            context.put(EEigyoBO.PARAM_KEY, eigyoBO);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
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
 * $Log: GetDataGetConditionBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
