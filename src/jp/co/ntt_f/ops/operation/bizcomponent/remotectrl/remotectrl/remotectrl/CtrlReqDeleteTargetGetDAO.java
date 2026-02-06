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
 * <p>[概 要] 制御依頼削除対象の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class CtrlReqDeleteTargetGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqDeleteTargetGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CtrlReqDeleteTargetGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼削除対象の取得";

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " SRQ.A_SEIGYO_MDT"
        + ", SRQ.A_CONTL_KBN"
        + ", SRQ.A_MACS_SEIGYOS_ID"
        + ", SRQ.A_YOUKYUK_ID"
        + ", SRQ.A_WEB_SIKIBETU"
        + ", SRQ.A_SOTI_ID"
        + ", SRQ.A_RE_UA_NO"
        + ", SRQ.A_SERIAL_CH_NO"
        + ", SRQ.A_ZONE_NO"
        + ", SRQ.A_UNIT_NO"
        + ", SRQ.A_ONDO_SET"
        + ", SRQ.A_SHORI_NO"
        + ", SRQ.A_TEXT_NO"
        + ", SRQ.A_UKETUKE"
        + ", REQ.A_ENKSE_ID"
        + ", OND.A_OND_ID"
        + " FROM E_SEIGYO_REQ SRQ, E_REQUEST REQ, E_ONDO OND"
        + " WHERE SRQ.A_SEIGYO_GID = ?"
        +   " AND SRQ.A_IRAI_STS_CD = ?"
        +   " AND REQ.A_YOUKYUK_ID(+) = SRQ.A_YOUKYUK_ID"
        +   " AND REQ.A_YOUKYU_SBT(+) = ?"
        +   " AND OND.A_ONDG_ID(+) = REQ.A_ONDG_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqDeleteTargetGetDAO(String userId) {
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

        CtrlReqDeleteTargetGetBO paramBO = (CtrlReqDeleteTargetGetBO) bo;

        int index = 0;
        ps.setLong(++index, paramBO.getSeigyoGid()); // 制御依頼グループID
        ps.setInt(++index, paramBO.getIraiStsCd());  // 依頼状態CD
        ps.setInt(++index, paramBO.getYoukyuSbt());  // 要求種別CD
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

                CtrlReqDeleteTargetGetBO rec = new CtrlReqDeleteTargetGetBO();

                rec.setSeigyoMdt(wrap.getString("A_SEIGYO_MDT"));         // 制御依頼日時
                rec.setContlKbn(wrap.getInt("A_CONTL_KBN"));              // 制御区分
                rec.setMacsSeigyosId(wrap.getLongNull("A_MACS_SEIGYOS_ID"));  // MACS空調遠隔制御設定ID
                rec.setYoukyukId(wrap.getLong("A_YOUKYUK_ID"));           // 要求管理ID
                rec.setWebSikibetu(wrap.getString("A_WEB_SIKIBETU"));     // 保守支援WEB識別
                rec.setSotiId(wrap.getString("A_SOTI_ID"));               // 監視装置ID
                rec.setReUaNo(wrap.getInt("A_RE_UA_NO"));                 // RE･UA番号
                rec.setSerialChNo(wrap.getInt("A_SERIAL_CH_NO"));         // シリアルチャネル番号
                rec.setZoneNo(wrap.getString("A_ZONE_NO"));               // ゾーン番号
                rec.setUnitNo(wrap.getString("A_UNIT_NO"));               // MACS空調ユニット番号
                rec.setOndoSet(wrap.getString("A_ONDO_SET"));             // 温度設定値
                rec.setShoriNo(wrap.getString("A_SHORI_NO"));             // 処理番号
                rec.setTextNo(wrap.getIntNull("A_TEXT_NO"));              // テキスト管理番号
                rec.setUketuke(wrap.getString("A_UKETUKE"));              // 受付結果
                rec.setEnkseId(wrap.getLongNull("A_ENKSE_ID"));           // 遠隔制御設定ID
                rec.setOndId(wrap.getLongNull("A_OND_ID"));                     // 温度情報ID

                list.add(rec);
            }
        }
        return list;
    }
}

/*
 * $Log: CtrlReqDeleteTargetGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */