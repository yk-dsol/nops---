package jp.co.ntt_f.ops.common.bizcomponent.data;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 重複監視依頼要求チェック用ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/13 広瀬 直之 初版
 */
public final class MonitorDataDoubleReqCheckBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataDoubleReqCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataDoubleReqCheckBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MonitorDataDoubleReqCheckBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備管理接続管理機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataDoubleReqCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 重複した監視依頼要求か判定する処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        MonitorDataDoubleReqCheckBO paramBo =
            (MonitorDataDoubleReqCheckBO) context.get(MonitorDataDoubleReqCheckBO.PARAM_KEY);

        if (paramBo.getDataSaFlg() != DataSaFlgConstants.IF_DELETE) {
            paramBo.setDoubleFlg(false);
            return;
        }

        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            boolean ret = false;
            if (paramBo.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {

                ret = checkExist(conn, "E_KIKIBILL", "A_BILL_ID", paramBo.getDataSatblId());

            } else if (paramBo.getDataSasbtCd() == DataSasbtCdConstants.RE_EN) {

                ret = checkExist(conn, "E_XFER", "A_XFER_ID", paramBo.getDataSatblId());

            } else if (paramBo.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN) {

                ret = checkExist(conn, "E_SOTI", "A_SOTI_ID", paramBo.getDataSatblId());

            } else {
                if (MHH.isDebug()) {
                    MHH.debug("パラメータ不正！" + this.getClass());
                }
            }

            if (ret) {
                paramBo.setDoubleFlg(false);
            } else {
                paramBo.setDoubleFlg(true);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] データの存在をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param tableName テーブル名
     * @param columnName 項目名
     * @param dataSatblId データ作成対象ID
     * @return レコードがあれば true、そうでなければ false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean checkExist(
                    DBConnection conn, String tableName, String columnName, String dataSatblId) throws SQLException {
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        where.clear();
        where.stringColumn(columnName).equal(dataSatblId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        int cnt = SimpleSQLExecuter.selectCount(conn, tableName, where, hint);
        if (cnt > 0) {
            return true;
        }
        return false;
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
 * $Log: MonitorDataDoubleReqCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

