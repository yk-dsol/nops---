package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設備ビルの存在チェックを行うビジネスコンポーネントです。</p>
 * <p>[詳 細] ビルテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 加奈
 */
public class EquipBillExistCheckDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipBillExistCheckDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設備ビル存在チェック機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EquipBillExistCheckDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ExistBillCheckDAO");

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
    public EquipBillExistCheckDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer sb = new StringBuffer();
        sb.append(" SELECT RAWTOHEX(C_REC_ID) AS A_BILL_ID");
        sb.append(" FROM TW_KIKIBILL");
        sb.append(" WHERE C_REC_ID = ?");
        sb.append(" AND C_DATA_SAKUSEI_ID = ?");
        sb.append(" UNION");
        sb.append(" SELECT A_BILL_ID AS A_BILL_ID");
        sb.append(" FROM E_KIKIBILL");
        sb.append(" WHERE A_BILL_ID = ?");
        sb.append(" AND A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);

        selectSql = sb.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement stmt = null;
        ResultSet rs = null;

        EquipBillExistCheckBO reqBo = (EquipBillExistCheckBO)bo;
        ArrayList billList = new ArrayList();
        int index = 0;
        try {
            stmt = conn.prepareStatement(selectSql);
            // ビルＩＤ
            stmt.setString(++index, reqBo.getBillId());
            // データ作成要求管理ＩＤ
            stmt.setLong(++index, reqBo.getDataSakuseiId());
            // ビルＩＤ
            stmt.setString(++index, reqBo.getBillId());
            rs = stmt.executeQuery();

            while (rs.next()) {
                EquipBillExistCheckBO billBo = new EquipBillExistCheckBO();
                // ビルＩＤ
                billBo.setBillId(rs.getString("A_BILL_ID"));

                billList.add(billBo);
            }

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return billList;
    }

}

/*
 * $Log: EquipBillExistCheckDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
