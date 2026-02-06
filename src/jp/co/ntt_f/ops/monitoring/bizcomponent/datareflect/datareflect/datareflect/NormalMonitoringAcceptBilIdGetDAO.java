package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DataReflectRequestGroupList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置テーブルよりビルIDを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 中村 哲也
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
final class NormalMonitoringAcceptBilIdGetDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NormalMonitoringAcceptBilIdGetDAO.java,v 1.2 2017/06/20 04:33:11 h-koike Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NormalMonitoringAcceptBilIdGetDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通常監視依頼処理監視装置ビルID取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "NormalMonitoringAcceptBilIdGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public NormalMonitoringAcceptBilIdGetDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT " + HINT);
        bf.append(" DISTINCT ");
        bf.append   ("A_BILL_ID ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_SOTI "));
        bf.append("WHERE ");
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        NormalMonitoringAcceptBO acceptBo = (NormalMonitoringAcceptBO)bo;
        Map map = new HashMap();

        // 検索に使用する条件を選定します。
        try {
            StringBuffer sbuf = new StringBuffer();
            sbuf.append(selectSql);
            sbuf.append("(A_SOTI_ID = ");
            sbuf.append(getKansiSotiOrJyoken(acceptBo.getKansiSoti()));
            sbuf.append(") AND ");
            sbuf.append("A_GENYOU_FLG = 1");
            pstmt = conn.prepareStatement(sbuf.toString());

            rs = pstmt.executeQuery();
            String bilId = "";
            while (rs.next()) {
                bilId = rs.getString("A_BILL_ID");
                map.put(bilId, bilId);
                if (MHH.isDebug()) {
                    MHH.debug("→ビルＩＤ：" + bilId);
                }

            }
            lst.add(map);

        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

    /**
     * <p>[概 要] 監視装置検索OR条件を生成するメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param gList 監視装置IDリスト
     * @return OR条件文字列
     */
    private String getKansiSotiOrJyoken(DataReflectRequestGroupList gList) {
        StringBuffer sbJyoken = new StringBuffer();
        DataReflectRequestGroup group = null;
        for (int index = 0; index < gList.size(); index++) {
            group = (DataReflectRequestGroup)gList.get(index);
            // データ作成対象ＩＤ
            if (index != 0) {
                sbJyoken.append(" OR A_SOTI_ID = ");
            }
            sbJyoken.append("'");
            sbJyoken.append(group.getDataSatblId().getValue());
            sbJyoken.append("'");
        }
        return sbJyoken.toString();

    }

}

/*
 * $Log: NormalMonitoringAcceptBilIdGetDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:11  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
