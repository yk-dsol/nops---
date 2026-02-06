package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 制御依頼情報の依頼中更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0078 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 廣瀬 直之
 * @author 2006/06/19 梅崎 聡 CWK2-0078 PT2 故障対応
 */
final class CtrlReqInfoReqDuringUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoReqDuringUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "CtrlReqInfoReqDuringUpdDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "CtrlReqInfoReqDuringUpdDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の依頼中更新";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoReqDuringUpdDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_SEL);
        sql.append(" A_SEIGYO_GID");
        sql.append(" FROM E_SEIGYO_REQ");
        sql.append(createWhere(bo));
        // CWK2-0078 PT2 修正開始
//      sql.append(" FOR UPDATE NOWAIT");
        sql.append(" FOR UPDATE");
        // CWK2-0078 PT2 修正終了

        return sql.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("UPDATE ");
        sql.append(HINT_UPD);
        sql.append(" E_SEIGYO_REQ");
        sql.append(" SET");
        sql.append(" A_IRAI_STS_CD = ?");
        sql.append(", A_REC_TIMESTAMP = SYSDATE");
        sql.append(", A_REC_UPDATE_ID = ?");
        sql.append(createWhere(bo));

        return sql.toString();
    }

    /**
     * <p>[概 要] WHERE条件を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return WHERE句
     */
    private String createWhere(IBusinessObject bo) {

        CtrlReqInfoReqDuringUpdBO paramBO = (CtrlReqInfoReqDuringUpdBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append(" WHERE A_SEIGYO_GID = ?");
        sql.append(" AND A_SEIGYO_MDT = ?");
        sql.append(" AND A_ENKSE_ID = ?");
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE) {
            sql.append(" AND A_ZONE_NO = ?");
        }
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {
            sql.append(" AND A_UNIT_NO = ?");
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

        CtrlReqInfoReqDuringUpdBO paramBO = (CtrlReqInfoReqDuringUpdBO) bo;

        int index = 0;
        ps.setInt(++index, paramBO.getIraiStsCd()); // 依頼状態CD
        ps.setString(++index, paramBO.getRecUpdateId()); // レコード更新者
        ps.setLong(++index, paramBO.getSeigyoGid()); // 制御依頼グループID
        ps.setString(++index, paramBO.getSeigyoMdt()); // 制御依頼日時
        ps.setLong(++index, paramBO.getEnkseId()); // 遠隔制御設定ID
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE) {
            ps.setString(++index, paramBO.getZoneNo()); // ゾーン番号
        }
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {
            ps.setString(++index, paramBO.getUnitNo()); // MACS空調ユニット番号
        }

        return ps;
    }

    /**
     * <p>[概 要] テーブルロック用のSQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {
        CtrlReqInfoReqDuringUpdBO paramBO = (CtrlReqInfoReqDuringUpdBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getSeigyoGid()); // 制御依頼グループID
        ps.setString(++index, paramBO.getSeigyoMdt()); // 制御依頼日時
        ps.setLong(++index, paramBO.getEnkseId()); // 遠隔制御設定ID
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET
                        || paramBO.getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE) {
            ps.setString(++index, paramBO.getZoneNo()); // ゾーン番号
        }
        if (paramBO.getContlKbn() == ContlKbnCdConstants.SERIAL_MACS) {
            ps.setString(++index, paramBO.getUnitNo()); // MACS空調ユニット番号
        }

        return ps;
    }
}

/*
 * $Log: CtrlReqInfoReqDuringUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
