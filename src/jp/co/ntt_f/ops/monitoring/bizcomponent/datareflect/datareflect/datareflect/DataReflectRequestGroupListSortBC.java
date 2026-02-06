package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映依頼格納電文の繰り返し部のリストをソートします。</p>
 * <p>[詳 細] センタ接続装置の追加がある場合のみ追加します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/13 広瀬 直之 初版
 */
public final class DataReflectRequestGroupListSortBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectRequestGroupListSortBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectRequestGroupListSortBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映機能(電文繰返し部ソート)";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "DataReflectRequestGroupListSortBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectRequestGroupListSortBC(BusinessComponentContext context) {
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

        DataReflectRequestBO reqBo = (DataReflectRequestBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (reqBo.getGroupList() == null) {
                return;
            }

            if (reqBo.getGroupList().size() == 0) {
                return;
            }

            DataReflectRequestGroupList list = reqBo.getGroupList();
            long dataSaId = ((DataReflectRequestGroup) list.get(0)).getDataSaId().getValue();

            // センタ接続装置ID(追加分)リスト
            ArrayList mureList = (ArrayList) getAddCenterDivIdList(conn, dataSaId);
            if (mureList.size() == 0) {
                return;
            }

            // 繰り返し部リスト
            DataReflectRequestGroupList newList = new DataReflectRequestGroupList();
            // データ反映依頼格納電文繰り返し部(センタ接続装置(追加分))リスト
            DataReflectRequestGroupList tmpList = new DataReflectRequestGroupList();

            for (int i = 0; i < list.size(); i++) {
                DataReflectRequestGroup grp = (DataReflectRequestGroup) list.get(i);
                String dataSatblId = grp.getDataSatblId().getValue();
                if (mureList.contains(dataSatblId)) {
                    tmpList.add(grp);
                } else {
                    newList.add(grp);
                }
            }
            for (int i = 0; i < tmpList.size(); i++) {
                newList.add(tmpList.get(i));
            }
            reqBo.setGroupList(newList);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] データ反映更新イベントを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn データコネクション
     * @param  dataSaId データ作成要求ID
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection getAddCenterDivIdList(DBConnection conn, long dataSaId)
            throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause order = new OrderByClause();
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        ArrayList mureList = new ArrayList();

        select.column("A_DATA_SATBL_ID");
        where.longColumn("A_DATA_SA_ID").equal(dataSaId);
        where.intColumn("A_DATA_SAKBN_CD").equal(DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP);

        List ret = (List) SimpleSQLExecuter.select(conn, "E_DATA_SA_EVENT", select, where, order, hint);
        for (int i = 0; i < ret.size(); i++) {
            HashMap hash = (HashMap) ret.get(i);
            mureList.add(hash.get("A_DATA_SATBL_ID"));
        }
        return mureList;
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
 * $Log: DataReflectRequestGroupListSortBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
