package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0075FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0075FC2 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
//CWK2-0075FC2 追加開始
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0075FC2 追加終了

/**
 * <p>[概 要] 激甚切替管理コンポーネントクラスです。</p>
 * <p>[詳 細] DBから激甚状態を取得し、激甚状態管理クラスに渡します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/8/7 CWK2-0075FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/8/7 上間 祐芳 CWK2-0075FC2 メッセージ種別修正
 * @see AbstractPublishingBC
 */
public final class SevereDestructionManagerBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionManagerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚状態検索処理";

    /**
     * ヒント句出力用クラス名です。
     */
    private static final String CLASSNAME = "SevereDestructionManagerBC";

    //CWK2-0075FC2 追加開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SevereDestructionManagerBC.class);
    //CWK2-0075FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionManagerBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SevereDestructionManagerBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 激甚状態検索処理を実行します。</p>
     * <p>[詳 細] DBから激甚状態を取得し、激甚状態管理クラスに渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        HintClause hintClauseSel = new HintClause();
        hintClauseSel.clear();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASSNAME));
        SelectClause selectClause = new SelectClause();
        selectClause.clear();
        selectClause.column("A_GEKIJIN_FLG");
        WhereClause whereClause = new WhereClause();
        whereClause.clear();

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        whereClause.intColumn("A_OPSSBT_CD").equal(dscProxy.getPrimaryOpcSbtCd());

        Collection collection = null;
        try {
            collection = SimpleSQLExecuter.select(conn, "E_EW_OPC", selectClause, whereClause, hintClauseSel);
        } catch (SQLException e) {
            //CWK2-0075FC2 修正開始
//            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            if (MHH.isDebug()) {
                MHH.debug("激甚状態検索処理時、SQLExceptionが発生しました");
            }
            WarningLogHelper logHelper = new WarningLogHelper();
            //CWK2-0075FC2 修正開始
            logHelper.setException(e);
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setMessageId("LZ00101");
            logHelper.setMessageValues(new String[] {String.valueOf(e.getErrorCode())});
            logHelper.writeLog();
        }
        Iterator it = collection.iterator();


        SevereDestructionManager manager = SevereDestructionManager.getInstance();
        while (it.hasNext()) {

            Map map = (HashMap)it.next();
            manager.setGekijinFlg(((BigDecimal)map.get("A_GEKIJIN_FLG")).intValue());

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
 * $Log: SevereDestructionManagerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */