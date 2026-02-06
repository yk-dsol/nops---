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
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設備のビルＩＤを検索するビジネスコンポーネントです。</p>
 * <p>[詳 細] ＷＫＲＥ、ＷＫＩ／Ｆ変換ユニット、ＷＫ監視設備、ＷＫ簡易ＲＥテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応により追加。
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 加奈
 */
public class EquipBillExistGetDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipBillExistGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "対象設備ビル検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EquipBillExistGetDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MakingBillSelectDAO");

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
    public EquipBillExistGetDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer sb = new StringBuffer();
        sb.append(" SELECT RAWTOHEX(RE.C_BILL_ID) C_BILL_ID");
        sb.append(" FROM TW_RE RE");
        sb.append(" WHERE RE.C_DATA_SAKUSEI_ID = ?");
        sb.append(" UNION");
        sb.append(" SELECT RAWTOHEX(UNIT.C_BILL_ID) C_BILL_ID");
        sb.append(" FROM TW_IFUNIT UNIT");
        sb.append(" WHERE UNIT.C_DATA_SAKUSEI_ID = ?");
        sb.append(" UNION");
        sb.append(" SELECT RAWTOHEX(KANSI.C_BILL_ID) C_BILL_ID");
        sb.append(" FROM TW_KANSI_KS KANSI");
        sb.append(" WHERE KANSI.C_DATA_SAKUSEI_ID = ?");
        sb.append(" UNION");
        sb.append(" SELECT RAWTOHEX(SIRU.C_BILL_ID) C_BILL_ID");
        sb.append(" FROM TW_KANIRE SIRU");
        sb.append(" WHERE SIRU.C_DATA_SAKUSEI_ID = ?");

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

        DataSakuseiBO sakuseiBo = (DataSakuseiBO)bo;
        ArrayList billList = new ArrayList();
        int index = 0;
        try {
            stmt = conn.prepareStatement(selectSql);
            // データ作成要求管理ＩＤ
            stmt.setLong(++index, sakuseiBo.getDataSakuseiId());
            // データ作成要求管理ＩＤ
            stmt.setLong(++index, sakuseiBo.getDataSakuseiId());
            // データ作成要求管理ＩＤ
            stmt.setLong(++index, sakuseiBo.getDataSakuseiId());
            // データ作成要求管理ＩＤ
            stmt.setLong(++index, sakuseiBo.getDataSakuseiId());
            rs = stmt.executeQuery();

            while (rs.next()) {
                // ビルＩＤ
                EquipBillExistCheckBO billBo = new EquipBillExistCheckBO();
                billBo.setBillId(rs.getString("C_BILL_ID"));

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
 * $Log: EquipBillExistGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
