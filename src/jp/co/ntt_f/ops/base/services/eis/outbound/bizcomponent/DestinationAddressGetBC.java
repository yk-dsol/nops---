package jp.co.ntt_f.ops.base.services.eis.outbound.bizcomponent;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
// III-V1-5-1 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 指定サーバ種別のIPアドレス取得処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/07/13 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 友彦
 * @author 2017/07/13 陳 ろ III-V1-5-1 変更。
 */
public final class DestinationAddressGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DestinationAddressGetBC.java,v 1.2 2017/07/13 07:45:26 chin Exp $";

    /**
     * 実行機能名(処理名)です。
     */
    private static final String FUNCTION_NAME = "指定サーバ種別のIPアドレス取得処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "DestinationAddressGetBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(DestinationAddressGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public DestinationAddressGetBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] 指定サーバ種別のIPアドレス取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/13 III-V1-5-1 変更。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            DestinationAddressInfoBO bo = (DestinationAddressInfoBO) context.get(DestinationAddressInfoBO.MAPPING_KEY);
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // III-V1-5-1 追加開始
            int opcSbtCd = NullValueConstants.INT_NULL;
            // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
            opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
            // III-V1-5-1 追加終了
            // 指定サーバ種別のIPアドレス取得
            SelectClause selClause = new SelectClause();
            selClause.column("A_IP_ADDRESS");
            WhereClause where = new WhereClause();
            // III-V1-5-1 変更行
            //where.intColumn("A_OPSSBT_CD").equal(bo.getOpcSbtCd());
            where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
            where.stringColumn("A_SERVER_SBT").equal(bo.getServerSbt());
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PG_NAME));
            Iterator it = SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, hint).iterator();
            List ipList = new ArrayList();
            while (it.hasNext()) {
                ipList.add(((HashMap)it.next()).get("A_IP_ADDRESS"));
            }
            bo.setIpList(ipList);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

}

/*
 * $Log: DestinationAddressGetBC.java,v $
 * Revision 1.2  2017/07/13 07:45:26  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
