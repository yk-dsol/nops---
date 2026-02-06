package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.message.eis.node.DataReflectRequestBO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通常監視依頼処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 警報再評価処理を取得件数分実施します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public final class NormalMonitoringAcceptBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitoringAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NormalMonitoringAcceptBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通常監視依頼処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public NormalMonitoringAcceptBC(BusinessComponentContext context) {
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

        // 通常監視依頼処理指示BOを取得します。
        DataSakuseiBO dbo =
            (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        NormalMonitoringAcceptBO acceptBo = new NormalMonitoringAcceptBO(dbo);

        // 監視装置ＩＤを格納します。
        DataReflectRequestBO reqBo =
            (DataReflectRequestBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        DataReflectRequestGroupList gList = reqBo.getGroupList();
        acceptBo.setKansiSoti(gList);

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 監視装置テーブルよりビルIDを取得します。
            List lst = (List)getBillIdList(conn, acceptBo);

            if (MHH.isDebug()) {
                MHH.debug("＜通常監視依頼処理実施＞");
            }

            BillIdGetBO resBo = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);

            int index = 0;
            for (Iterator ite = lst.iterator(); ite.hasNext();) {
                resBo.setInitLdbillId((Map)ite.next());
                // ビルＩＤ格納電文に格納します。
                context.put(BillIdGetBO.PARAM_KEY, resBo);

                if (MHH.isDebug()) {
                    MHH.debug("＜警報再評価依頼処理実施＞");
                }

                index++;
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 監視装置テーブルよりビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn データコネクション
     * @param  dbo 検索条件
     * @return ビルIDリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection getBillIdList(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        NormalMonitoringAcceptBilIdGetDAO selectDao =
            new NormalMonitoringAcceptBilIdGetDAO(getBusinessComponentContext(), dbo.getUserId());
        // 検索
        return selectDao.select(conn, dbo);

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
 * $Log: NormalMonitoringAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
