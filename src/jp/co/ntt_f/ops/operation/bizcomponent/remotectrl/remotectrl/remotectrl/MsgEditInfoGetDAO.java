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
 * <p>[概 要] 電文編集情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class MsgEditInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MsgEditInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MsgEditInfoGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "電文編集情報の取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " RQ.A_SEIGYO_MDT"
                    + ", RQ.A_MACS_SEIGYOS_ID"
                    + ", RQ.A_YOUKYUK_ID"
                    + ", RQ.A_RE_UA_NO"
                    + ", RQ.A_SERIAL_CH_NO"
                    + ", RQ.A_SHORI_NO"
                    + ", RQ.A_UKETUKE"
                    + ", RQ.A_ZONE_NO"
                    + ", RQ.A_UNIT_NO"
                    + ", RQ.A_ONDO_SET"
                    + ", SO.A_SOTIKBN_CD"
                    + ", XF.A_CENTER_DIV_ID"
                    + " FROM E_SEIGYO_REQ RQ"
                    + ", E_SOTI SO"
                    + ", E_XFER XF"
                    + " WHERE RQ.A_SEIGYO_GID = ?"
                    + " AND RQ.A_ENKSE_ID = ?"
                    + " AND RQ.A_CONTL_KBN = ?"
                    + " AND SO.A_SOTI_ID = RQ.A_SOTI_ID"
                    + " AND SO.A_GENYOU_FLG = ?"
                    + " AND XF.A_XFER_ID = SO.A_XFER_ID"
                    + " AND XF.A_GENYOU_FLG = ?"
                    + " ORDER BY RQ.A_SEIGYO_MDT"
                    + ", RQ.A_ZONE_NO"
                    + ", RQ.A_UNIT_NO";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MsgEditInfoGetDAO(String userId) {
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

        MsgEditInfoGetBO paramBO = (MsgEditInfoGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getSeigyoGid()); // 制御依頼グループID
        ps.setLong(++index, paramBO.getEnkseId()); // 遠隔制御設定ID
        ps.setInt(++index, paramBO.getContlKbn()); // 制御区分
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

                MsgEditInfoGetBO rec = new MsgEditInfoGetBO();

                rec.setSeigyoMdt(rs.getString("A_SEIGYO_MDT")); // 制御依頼日時
                rec.setMacsSeigyosId(wrap.getLongNull("A_MACS_SEIGYOS_ID")); // MACS空調遠隔制御設定ID
                rec.setYoukyukId(wrap.getLong("A_YOUKYUK_ID")); // 要求管理ID
                rec.setReUaNo(wrap.getInt("A_RE_UA_NO")); // RE･UA番号
                rec.setSerialChNo(wrap.getInt("A_SERIAL_CH_NO")); // シリアルチャネル番号
                rec.setShoriNo(wrap.getString("A_SHORI_NO")); // 処理番号
                rec.setUketuke(wrap.getString("A_UKETUKE")); // 受付結果
                rec.setZoneNo(wrap.getString("A_ZONE_NO")); // ゾーン番号
                rec.setUnitNo(wrap.getString("A_UNIT_NO")); // MACS空調ユニット番号
                rec.setOndoSet(wrap.getString("A_ONDO_SET")); // 温度設定値
                rec.setSotikbnCd(wrap.getIntNull("A_SOTIKBN_CD")); // 装置区分CD
                rec.setCenterDivId(rs.getString("A_CENTER_DIV_ID")); // センタ接続装置ID

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: MsgEditInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */