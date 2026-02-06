package jp.co.ntt_f.ops.mediation.common.bizcomponent.seigyoreq;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public class SeigyoReqGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeigyoReqGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SeigyoReqGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SeigyoReqGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SeigyoReqGetDAO(String userId) {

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

        SeigyoReqGetBO paramBO = (SeigyoReqGetBO) bo;
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_ENKSE_ID");
        sql.append(" ,A.A_CONTL_KBN");
        sql.append(" ,A.A_ZONE_NO");
        sql.append(" ,A.A_UNIT_NO");
        sql.append(" ,A.A_MACS_SEIGYOS_ID");
        sql.append(" ,A.A_SOTI_ID");
        sql.append(" ,A.A_SEIGYO_MDT");
        sql.append(" ,A.A_SHORI_NO");
        sql.append(" ,A.A_SERIAL_CH_NO");
        sql.append(" ,B.A_ONDG_ID");
        sql.append(" FROM");
        sql.append(" E_SEIGYO_REQ A,");
        sql.append(" E_REQUEST B");
        sql.append(" WHERE");
        sql.append(" A.A_SEIGYO_GID = ?");
        if (paramBO.getSeigyoMdt() != null) {
            sql.append(" AND A.A_SEIGYO_MDT = ?");
        }
        sql.append(" AND A.A_YOUKYUK_ID = B.A_YOUKYUK_ID");
        sql.append(" AND A.A_IRAI_STS_CD = ?");
        if (paramBO.getSeigyoMdt() == null) {
            sql.append(" ORDER BY");
            sql.append(" A_SEIGYO_MDT");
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        SeigyoReqGetBO paramBO = (SeigyoReqGetBO) bo;
        int index = 0;
        ps.setLong(++index, paramBO.getSeigyoGid());   // 制御依頼グループID
        if (paramBO.getSeigyoMdt() != null) {
            ps.setString(++index, paramBO.getSeigyoMdt()); // 制御依頼日時
        }
        ps.setInt(++index, IraiStsCdConstants.REQUEST); // 制御中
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

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            ResultSetWrap wrap = new ResultSetWrap(rs);
            SeigyoReqGetBO record = new SeigyoReqGetBO();
            record.setEnkseId(wrap.getLong("A_ENKSE_ID"));
            record.setContlKbn(wrap.getInt("A_CONTL_KBN"));
            record.setZoneNo(wrap.getString("A_ZONE_NO"));
            record.setUnitNo(wrap.getString("A_UNIT_NO"));
            record.setMacsSeigyosId(wrap.getLong("A_MACS_SEIGYOS_ID"));
            record.setSotiId(wrap.getString("A_SOTI_ID"));
            record.setSeigyoMdt(wrap.getString("A_SEIGYO_MDT"));
            record.setShoriNo(wrap.getString("A_SHORI_NO"));
            record.setSerialChNo(wrap.getInt("A_SERIAL_CH_NO"));
            record.setOndgId(wrap.getLongNull("A_ONDG_ID"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: SeigyoReqGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
