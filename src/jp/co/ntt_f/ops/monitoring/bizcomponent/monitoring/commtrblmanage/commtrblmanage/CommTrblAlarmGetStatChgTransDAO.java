package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常警報取得処理（状態変化あり・情報転送装置）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CommTrblAlarmGetStatChgTransDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblAlarmGetStatChgTransDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常警報取得処理（状態変化あり・情報転送装置）";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "CommTrblAlarmGetStatChgTransDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "       EK.A_KEIHO_ID,"               //発生中警報.警報ＩＤ
        + "       EK.A_SOTI_ID,"                //発生中警報.監視装置ＩＤ
        + "       EK.A_KEIHOU_CD,"              //発生中警報.警報内容ＣＤ
        + "       EK.A_KEIHOUSBT_CD,"           //発生中警報.警報種別ＣＤ
        + "       EK.A_KEIHO_SIBT_CD,"          //発生中警報.警報識別ＣＤ
        + "       EK.A_KEIHO_SIST_CD,"          //発生中警報.警報識別詳細ＣＤ
        + "       EK.A_TIKITANSISBT_CD,"        //発生中警報.地気端子種別ＣＤ
        + "       EK.A_SINSETU_FLG,"            //発生中警報.新設中試験モードフラグ
        + "       ET.A_KEIHOR_GEN_ID,"          //通信異常管理.警報履歴発生警報ＩＤ
        + "       ET.A_KEIHOR_RECV_ID,"         //通信異常管理.警報履歴復旧警報ＩＤ
        + "       ET.A_HE_HU_FLG,"              //通信異常管理.発生・復旧フラグ
        + "       ET.A_MSK_END_DT,"             //通信異常管理.マスク終了日時
        + "       ES.A_SISNKAI_CD"              //情報転送装置.資産管理会社ＣＤ
        + "  FROM E_KEIHO EK,"
        + "       (SELECT A_KEIHO_ID,"
        + "               A_KEIHOR_GEN_ID,"
        + "               A_KEIHOR_RECV_ID,"
        + "               A_HE_HU_FLG,"
        + "               A_MSK_END_DT"
        + "          FROM E_TUSHIN_MNG) ET,"
        + "       (SELECT A_XFER_ID,"
        + "               A_SISNKAI_CD"
        + "          FROM E_XFER"
        + "         WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ES"
        + " WHERE EK.A_SOTI_ID = ?"
        + "   AND EK.A_KEIHOU_CD = ?"
        + "   AND EK.A_KEIHOUSBT_CD = ?"
        + "   AND EK.A_KEIHO_SIBT_CD = ?"
        + "   AND EK.A_KEIHO_SIST_CD = ?"
        + "   AND EK.A_KEIHO_ID = ET.A_KEIHO_ID"
        + "   AND EK.A_SOTI_ID = ES.A_XFER_ID";

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CommTrblAlarmGetStatChgTransDAO(String newUserId) {

        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        //BOの作成
        CommTrblAlarmGetBO commTrblAlarmGetBO = (CommTrblAlarmGetBO)bo;

        ps.setString(1, commTrblAlarmGetBO.getSotiId());
        ps.setLong(2, commTrblAlarmGetBO.getKeihouCd());
        ps.setInt(3, commTrblAlarmGetBO.getKeihouSbtCd());
        ps.setInt(4, commTrblAlarmGetBO.getKeihoSibtCd());
        ps.setInt(5, commTrblAlarmGetBO.getKeihoSistCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
        throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            CommTrblAlarmGetBO row = new CommTrblAlarmGetBO();

            row.setKeihoId(rsW.getLong("A_KEIHO_ID"));                  //警報ＩＤ
            row.setSotiId(rsW.getString("A_SOTI_ID"));                  //監視装置ＩＤ
            row.setKeihouCd(rsW.getInt("A_KEIHOU_CD"));                 //警報内容ＣＤ
            row.setKeihouSbtCd(rsW.getInt("A_KEIHOUSBT_CD"));           //警報種別ＣＤ
            row.setKeihoSibtCd(rsW.getInt("A_KEIHO_SIBT_CD"));          //警報識別ＣＤ
            row.setKeihoSistCd(rsW.getInt("A_KEIHO_SIST_CD"));          //警報識別詳細ＣＤ
            row.setTikitansiSbtCd(rsW.getInt("A_TIKITANSISBT_CD"));     //地気端子種別ＣＤ
            row.setSinsetuFlg(rsW.getInt("A_SINSETU_FLG"));             //新設中試験モードフラグ
            row.setKeihorGenId(rsW.getLong("A_KEIHOR_GEN_ID"));         //警報履歴発生警報ＩＤ
            row.setKeihorRecvId(rsW.getLong("A_KEIHOR_RECV_ID"));       //警報履歴復旧警報ＩＤ
            row.setHeHuFlg(rsW.getInt("A_HE_HU_FLG"));                  //発生・復旧フラグ
            row.setMskEndDt(rsW.getTimestamp("A_MSK_END_DT"));          //マスク終了日時
            row.setSisnkaiCd(rsW.getInt("A_SISNKAI_CD"));               //資産管理会社ＣＤ
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: CommTrblAlarmGetStatChgTransDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

