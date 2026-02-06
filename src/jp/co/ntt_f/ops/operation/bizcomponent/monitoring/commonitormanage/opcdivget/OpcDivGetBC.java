package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.commonitormanage.opcdivget;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetReqBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetRsltBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetRsltListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 東西OPC区分取得コンポーネントです。</p>
 * <p>[詳 細] 東西OPC区分取得処理を担うクラスです。</p>
 * <p>[備 考] 東西OPC区分取得トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public class OpcDivGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcDivGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "東西OPC区分取得処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OpcDivGetBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "OpcDivGetBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public OpcDivGetBC(BusinessComponentContext context) {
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
                MHH.debug("東西OPC区分取得処理を開始します。");
            }

            // 画面からの要求
            OpcDivGetReqBO req = (OpcDivGetReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            OpcDivGetRsltBO rslt = new OpcDivGetRsltBO(req);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);


            // 東西OPC区分情報格納用リストの生成
            List list = new ArrayList();

            // 東西OPC区分情報取得
            WhereClause where = new WhereClause();
            SelectClause selClause = new SelectClause();
            HintClause hintClauseSel = new HintClause();
            hintClauseSel.setComment(HINT_SEL);

            // 取得項目
            // ブロック支店CD
            selClause.column("A_SITEN_CD");
            // 東西OPC識別CD
            selClause.column("A_OPSSBT_CD");
            // 検索条件
            // 現用フラグが"1"
            where.longColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

            // 処理実行
            Iterator it = SimpleSQLExecuter.select(conn, "E_SITEN", selClause, where, hintClauseSel).iterator();
            HashMap data = null;

            // 東西OPC区分情報の取得結果を電文にセットし、リストに格納
            while (it.hasNext()) {
                data = (HashMap) it.next();

                // 東西OPC区分取得の結果電文
                OpcDivGetRsltListBO opcListBo = new OpcDivGetRsltListBO();
                opcListBo.setSitenCd(((BigDecimal) data.get("A_SITEN_CD")).intValue());
                opcListBo.setOpssbtCd(((BigDecimal) data.get("A_OPSSBT_CD")).intValue());

                // 東西OPC区分情報をリストに格納
                list.add(opcListBo);
            }

            // 東西OPC区分情報のリストを設定
            rslt.setOpcDivGetRsltListBO(list);

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

            if (MHH.isDebug()) {
                MHH.debug("東西OPC区分取得処理を終了しました。");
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
 * $Log: OpcDivGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
