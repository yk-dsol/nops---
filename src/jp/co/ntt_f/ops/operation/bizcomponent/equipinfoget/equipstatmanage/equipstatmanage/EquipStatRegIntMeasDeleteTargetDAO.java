package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定間隔計測処理要求管理削除対象取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/2/27 CWK2-0097 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/2/27 藤本 薫 CWK2-0097 SI3 SQL改善
 */
class EquipStatRegIntMeasDeleteTargetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatRegIntMeasDeleteTargetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // CWK2-0097 SI3 修正行
    // private static final String HINT = DBUtil.createSelHint("", "EquipStatRegIntMeasDeleteTargetDAO");
    private static final String HINT = DBUtil.createSelHint
        ("USE_NL(RQ XF) INDEX(RQ E_REQUEST_N2) INDEX(XF E_XFER_N7)", "EquipStatRegIntMeasDeleteTargetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測処理要求管理削除対象取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " RQ.A_YOUKYU_ID,"
                    + " RQ.A_XFER_ID,"
                    + " RQ.A_SOTI_ID,"
                    + " XF.A_CENTER_DIV_ID"
                    + " FROM E_REQUEST RQ, E_XFER XF"
                    + " WHERE RQ.A_TEIKAN_KID = ?"
                    + " AND RQ.A_YOUKYU_SBT = ?"
                    + " AND RQ.A_XFER_ID = XF.A_XFER_ID(+)"
                    + " AND XF.A_GENYOU_FLG(+) = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatRegIntMeasDeleteTargetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            ResultSetWrap wrap = new ResultSetWrap(rs);
            while (wrap.next()) {

                EquipStatRegIntMeasDeleteTargetBO rec = new EquipStatRegIntMeasDeleteTargetBO();

                rec.setYoukyuId(wrap.getLongNull("A_YOUKYU_ID")); // 要求ID
                rec.setXferId(wrap.getString("A_XFER_ID")); // 情報転送装置ID
                rec.setSotiId(wrap.getString("A_SOTI_ID")); // 監視装置ID
                rec.setCenterDivId(wrap.getString("A_CENTER_DIV_ID")); // センタ接続装置ID

                list.add(rec);
            }
        }
        return list;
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

        EquipStatRegIntMeasDeleteTargetBO paramBO = (EquipStatRegIntMeasDeleteTargetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getTeikanKid()); // 定間隔計測管理ID
        ps.setInt(++index, paramBO.getYoukyuSbt()); // 要求種別CD
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        return ps;
    }
}

/*
 * $Log: EquipStatRegIntMeasDeleteTargetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */