package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔試験マスク中の発生中警報情報を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>監視装置ＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class RemoteTestMaskAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestMaskAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔試験マスク中警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "RemoteTestMaskAlarmGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        +       " E_KEIHO.A_KEIHO_ID,"         //  1 警報ID
        +       " E_KEIHO.A_SOTI_ID,"          //  2 監視装置ID
        +       " E_SOTI.A_SISNKAI_CD,"        //  3 監視設備資産管理会社CD
        +       " E_KEIHO.A_KEIHOU_CD,"        //  4 警報内容CD
        +       " E_KEIHO.A_KEIHOUSBT_CD,"     //  5 警報種別CD
        +       " E_KEIHO.A_KEIHO_SIBT_CD,"    //  6 警報識別CD
        +       " E_KEIHO.A_KEIHO_SIST_CD,"    //  7 警報識別詳細CD
        +       " E_KEIHO.A_TIKITANSISBT_CD,"  //  8 地気端子種別CD
        +       " E_KEIHO.A_HOUDEN_FLG,"       //  9 放電マスク中フラグ
        +       " E_KEIHO.A_TIDENMSKC_FLG,"    // 10 停電マスク中フラグ
        +       " E_KEIHO.A_KEIHO_MSKC_FLG,"   // 11 警報マスク中フラグ
        +       " E_KEIHO.A_SINSETU_FLG,"      // 12 新設試験中モードフラグ
        +       " E_KEIHO.A_SITEN_CD,"         // 13 ブロック支店CD
        +       " E_KEIHO.A_EIGYO_CD,"         // 14 県域支店CD
        +       " E_KEIHO.A_SC_CD,"            // 15 サービスセンタCD
        +       " E_KEIHO.A_BILL_ID"           // 16 ビルID
        +  " FROM E_KEIHO,"
        +       " E_SOTI"
        + " WHERE E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"
        +   " AND E_KEIHO.A_SOTI_ID = ?"
        +   " AND E_KEIHO.A_ENSIKEN_FLG = " + EnsikenFlgConstants.FLG_TEST
        +   " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestMaskAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public RemoteTestMaskAlarmGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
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
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは警報情報です。
        AbstractAlarmInfoGroup param
            = ((AbstractEditAlarmInfoGroup)bo).getAlarmInfoGroup();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getSotiId().getValue());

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

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {

            UdgenAlarmInfoBO row = new UdgenAlarmInfoBO();

            row.setGenId(wrap.getLongNull("A_KEIHO_ID"));                 //  1 警報ID
            row.setSotiId(wrap.getString("A_SOTI_ID"));                   //  2 監視装置ID
            row.setSisnkaiCd(wrap.getIntNull("A_SISNKAI_CD"));            //  3 監視設備資産管理会社CD
            row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CD"));              //  4 警報内容CD
            row.setKeihouSbtCd(wrap.getIntNull("A_KEIHOUSBT_CD"));        //  5 警報種別CD
            row.setKeihoSibtCd(wrap.getIntNull("A_KEIHO_SIBT_CD"));       //  6 警報識別CD
            row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CD"));       //  7 警報識別詳細CD
            row.setTikitansiSbtCd(wrap.getIntNull("A_TIKITANSISBT_CD"));  //  8 地気端子種別CD
            row.setHoudenFlg(wrap.getIntNull("A_HOUDEN_FLG"));            //  9 放電マスク中フラグ
            row.setTidenMskcFlg(wrap.getIntNull("A_TIDENMSKC_FLG"));      // 10 停電マスク中フラグ
            row.setKeihoMskcFlg(wrap.getIntNull("A_KEIHO_MSKC_FLG"));     // 11 警報マスク中フラグ
            row.setSinsetuFlg(wrap.getIntNull("A_SINSETU_FLG"));          // 12 新設試験中モードフラグ
            row.setSitenCd(wrap.getIntNull("A_SITEN_CD"));                // 13 ブロック支店CD
            row.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));                // 14 県域支店CD
            row.setScCd(wrap.getIntNull("A_SC_CD"));                      // 15 サービスセンタCD
            row.setBillId(wrap.getString("A_BILL_ID"));                   // 16 ビルID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: RemoteTestMaskAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
