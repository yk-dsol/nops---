package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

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
 * <p>[概 要] 遠隔制御対象装置の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class RemoteCtrlTargetEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlTargetEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RemoteCtrlTargetEquipGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御対象装置の取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " A_SERIAL_CH_NO"
                    + ", A_SOTIKBN_CD"
                    + ", A_XFERUA_NO"
                    + ", A_ONDG_ID"
                    + " FROM E_REQUEST RQ"
                    + ", E_SOTI SO"
                    + ", E_XFER XF"
                    + " WHERE RQ.A_YOUKYUK_ID = ?"
                    + " AND RQ.A_YOUKYU_SBT = ?"
                    + " AND SO.A_SOTI_ID = RQ.A_SOTI_ID"
                    + " AND SO.A_GENYOU_FLG = ?"
                    + " AND XF.A_XFER_ID = SO.A_XFER_ID"
                    + " AND XF.A_GENYOU_FLG = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public RemoteCtrlTargetEquipGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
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

        RemoteCtrlTargetEquipGetBO paramBO = (RemoteCtrlTargetEquipGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getYoukyukId()); // 要求管理ID
        ps.setInt(++index, paramBO.getYoukyuSbt()); // 要求種別CD
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        ps.setInt(++index, paramBO.getGenyouFlg()); // 現用フラグ
        return ps;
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
            while (rs.next()) {

                RemoteCtrlTargetEquipGetBO rec = new RemoteCtrlTargetEquipGetBO();

                rec.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO")); // シリアルチャネル番号
                rec.setSotikbnCd(wrap.getIntNull("A_SOTIKBN_CD")); // 装置区分CD
                rec.setXferuaNo(wrap.getInt("A_XFERUA_NO")); // 情報転送装置UA
                rec.setOndgId(wrap.getLongNull("A_ONDG_ID")); // 温度情報グループID

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: RemoteCtrlTargetEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */