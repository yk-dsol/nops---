package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 情報転送装置、情報転送装置ユニットの装置情報取得オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class XferEquipAndXFerunitEquipInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferEquipAndXFerunitEquipInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置、情報転送装置ユニットの装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "XferEquipAndXFerunitEquipInfoDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public XferEquipAndXFerunitEquipInfoDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_SOTI_ID, ");
        sql.append(" A.A_FLOOR_CD, ");
        sql.append(" NVL(B.A_FLOOR_NM, '？？？？？') A_FLOOR_NM, ");
        sql.append(" A.A_KIKI_CD, ");
        sql.append(" A.A_SOT_NM1, ");
        sql.append(" A.A_SOT_NM2, ");
        sql.append(" A.A_GOKI, ");
        sql.append(" A.A_SOTIGN_CD, ");
        sql.append(" NVL(C.A_SOTIGN_NM, '？？？？？？？？？？？？') A_SOTIGN_NM, ");
        sql.append(" A.A_UNIT_SU, ");
        sql.append(" A.A_UNIT_SYU_MDT, ");
        sql.append(" A.A_SOTI_IF_CD ");

        sql.append("FROM ");
        sql.append(" E_SOTI A, ");
        sql.append(" E_STFOOR B, ");
        sql.append(" E_SOTIGN C ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(",");
            sql.append(" E_OK_KAN_SET_SISN D ");
        }

        sql.append("WHERE ");
        sql.append(" A.A_BILL_ID = ? ");
        sql.append(" AND A.A_GENYOU_FLG = ? ");
        sql.append(" AND (A.A_XFER_ID = A.A_SOTI_ID ");
        sql.append(" OR A.A_XFERUNIT_ID = A.A_SOTI_ID) ");
        sql.append(" AND C.A_SOTIGN_CD(+) = A.A_SOTIGN_CD ");
        sql.append(" AND B.A_FLOOR_CD(+) = A.A_FLOOR_CD ");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND D.A_TERM_ID = ? ");
            sql.append(" AND D.A_SISNKAI_CD = A.A_SISNKAI_CD ");
        }

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        int index = 1;
        // ビルID
        ps.setString(index++, paramBO.getBillId());
        // 現用フラグ
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合

            // 端末管理ID
            ps.setString(index++, paramBO.getTermId());
        }

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();

        if (rs != null) {

            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rs.next()) {

                // 情報転送装置、情報転送装置ユニットの装置情報取得結果を作成
                XferEquipAndXFerunitEquipInfoBO bo = new XferEquipAndXFerunitEquipInfoBO();

                // 監視装置ID
                bo.setSotiId(rs.getString("A_SOTI_ID"));
                // 設置フロアCD
                bo.setFloorCd(rsw.getIntNull("A_FLOOR_CD"));
                // 設置フロア名称
                bo.setFloorNm(rs.getString("A_FLOOR_NM"));
                // 機器品名CD
                bo.setKikiCd(rsw.getLongNull("A_KIKI_CD"));
                // 監視装置名称（共有）
                bo.setSotNm1(rs.getString("A_SOT_NM1"));
                // 監視装置名称（個別）
                bo.setSotNm2(rs.getString("A_SOT_NM2"));
                // 号器
                bo.setGoki(rsw.getIntNull("A_GOKI"));
                // 装置群CD
                bo.setSotignCd(rsw.getIntNull("A_SOTIGN_CD"));
                // 装置群名称
                bo.setSotignNm(rs.getString("A_SOTIGN_NM"));
                // ユニット数
                bo.setUnitSu(rsw.getIntNull("A_UNIT_SU"));
                // ユニット数取得日時
                bo.setUnitSyuMdt(rs.getTimestamp("A_UNIT_SYU_MDT"));
                // 設備I/F種別
                bo.setSotiIfCd(rsw.getIntNull("A_SOTI_IF_CD"));

                list.add(bo);
            }
        }
        return list;
    }
}

/*
 * $Log: XferEquipAndXFerunitEquipInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */