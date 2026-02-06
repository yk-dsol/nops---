package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 県域支店の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class EEigyoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EEigyoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EEigyoSelectDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EEigyoSelectDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "県域支店の取得";

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
            + HINT + " "
            +   "DISTINCT(A_EIGYO_CD) A_EIGYO_CD "
            + "FROM "
            +    "E_EIGYO EG, "
            +    "E_SITEN ST "
            + "WHERE "
            +   "EG.A_GENYOU_FLG = ? AND "
            +   "ST.A_GENYOU_FLG = ? AND "
            +   "ST.A_OPSSBT_CD =? AND "
            +   "EG.A_SITEN_CD = ST.A_SITEN_CD ";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EEigyoSelectDAO(String userId) {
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
        int index = 0;
        EEigyoSelectBO selectBo = (EEigyoSelectBO)bo;
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, selectBo.getOpcSbtCd());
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
            list.add(new Integer(0));
            while (rs.next()) {
                Integer eigyoCd = new Integer(rs.getInt("A_EIGYO_CD"));
                list.add(eigyoCd);
            }
            if (MHH.isDebug()) {
                for (int i = 0; i < list.size(); i++) {
                    MHH.debug("県域支店コード [" + list.get(i) + ']');
                }
            }
        }

        return list;
    }
}

/*
 * $Log: EEigyoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
