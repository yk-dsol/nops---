package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測端子登録クラスです。</p>
 * <p>[詳 細] 定時計測端子テーブルに登録するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasTermInsDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasTermInsDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
         = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasTermInsDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定時計測端子登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "FixtimeMeasTermInsDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
        "INSERT "
        + HINT
        + " INTO"
        +   " E_TEIJI_TANSI"
        +   " ("
        +     " A_TEIJI_KEISOKU_TERM_ID"
        +     ", A_TEIJI_SCHE_ID"
        +     ", A_BILL_ID"
        +     ", A_BILL_RID"
        +     ", A_FLOOR_CD"
        +     ", A_FLOOR_NM"
        +     ", A_SOTI_ID"
        +     ", A_KSOUCHI_RID"
        +     ", A_SISNKAI_BK_RID"
        +     ", A_SISNKAI_SO_CD"
        +     ", A_SISNKAI_SO_RID"
        +     ", A_SISNJGHB_CD"
        +     ", A_SISNJGBU_CD"
        +     ", A_SISNJGSH_CD"
        +     ", A_KEISOKU_NO"
        +     ", A_KEISOKU_CD"
        +     ", A_KEISOKU_NM"
        +     ", A_KEISOKUTANSISBT_CD"
        +     ", A_KEISOKUTANI_CD"
        +     ", A_KEISOKUTANI_NM"
        +     ", A_KYOKUSEI"
        +     ", A_BAIRITU"
        +     ", A_HOSEI"
        +     ", A_TEIKAKU"
        +     ", A_MIN"
        +     ", A_MIN_DT"
        +     ", A_MIN_YUKO_FLG"
        +     ", A_MAX"
        +     ", A_MAX_DT"
        +     ", A_MAX_YUKO_FLG"
        +     ", A_KEISOKU_SUM"
        +     ", A_KEISOKU_KEI"
        +     ", A_REC_TIMESTAMP"
        +     ", A_REC_UPDATE_ID"
        +   ") VALUES ("
        +     " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
        +     " SYSDATE, ?"
        +   ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public FixtimeMeasTermInsDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // 定時計測端子情報
        FixtimeMeasTermBO insBO = (FixtimeMeasTermBO)bo;

        int index = 1;
        // パラメータを設定
        ps.setLong(index++, insBO.getTeijiKeisokuTermId());
        ps.setLong(index++, insBO.getTeijiScheId());
        ps.setString(index++, insBO.getBillId());
        ps.setLong(index++, insBO.getBillRid());
        ps.setInt(index++, insBO.getFloorCd());
        ps.setString(index++, insBO.getFloorNm());
        ps.setString(index++, insBO.getSotiId());
        ps.setLong(index++, insBO.getKsouchiRid());
        ps.setLong(index++, insBO.getSisnkaiBkRid());
        ps.setInt(index++, insBO.getSisnkaiSoCd());
        ps.setLong(index++, insBO.getSisnkaiSoRid());
        ps.setInt(index++, insBO.getSisnjghbCd());
        ps.setInt(index++, insBO.getSisnjgbuCd());
        ps.setInt(index++, insBO.getSisnjgshCd());
        psWrap.setIntNull(index++, insBO.getKeisokuNo());
        psWrap.setIntNull(index++, insBO.getKeisokuCd());
        ps.setString(index++, insBO.getKeisokuNm());
        psWrap.setIntNull(index++, insBO.getKeisokutansisbtCd());
        psWrap.setIntNull(index++, insBO.getKeisokutaniCd());
        ps.setString(index++, insBO.getKeisokutaniNm());
        ps.setString(index++, insBO.getKyokusei());
        ps.setBigDecimal(index++, insBO.getBairitu());
        ps.setBigDecimal(index++, insBO.getHosei());
        ps.setBigDecimal(index++, insBO.getTeikaku());
        ps.setBigDecimal(index++, insBO.getMin());
        ps.setTimestamp(index++, insBO.getMinDt());
        ps.setInt(index++, insBO.getMinYukoFlg());
        ps.setBigDecimal(index++, insBO.getMax());
        ps.setTimestamp(index++, insBO.getMaxDt());
        ps.setInt(index++, insBO.getMaxYukoFlg());
        ps.setBigDecimal(index++, insBO.getKeisokuSum());
        psWrap.setIntNull(index++, insBO.getKeisokuKei());
        ps.setString(index++, insBO.getRecUpdateId());

        return ps;
    }

}

/*
 * $Log: FixtimeMeasTermInsDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
