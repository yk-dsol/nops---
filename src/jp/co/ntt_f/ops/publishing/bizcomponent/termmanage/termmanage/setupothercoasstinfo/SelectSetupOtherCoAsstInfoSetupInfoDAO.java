package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoasstinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;

/**
 * <p>[概 要] 他社資産情報取得DAOクラスです。</p>
 * <p>[詳 細] 他社資産情報の検索クラスです。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public final class SelectSetupOtherCoAsstInfoSetupInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupOtherCoAsstInfoSetupInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_INFO_SETUP_INFO_DAO";

    /**
     * 停電エンジン資産識別チェックフラグです。
     */
    private static final int CHECK_ON = 1;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstInfoSetupInfoDAO.class);

    /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザＩＤ
    */
    public SelectSetupOtherCoAsstInfoSetupInfoDAO(String userId) {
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
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupOtherCoAsstInfoSetupInfoDAO") + " ");
        sb.append(" RTRIM(A.A_SISNKAI_CD)   A_SISNKAI_CD ");    //資産管理会社CD
        sb.append(",NVL(RTRIM(A.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");    //資産管理会社名称
        sb.append(",RTRIM(B.TIDEN_SBT)      TIDEN_SBT ");       //停電エンジン資産識別（停電）
        sb.append(",RTRIM(C.ENG_SBT)        ENG_SBT ");         //停電エンジン資産識別（エンジン）
        sb.append("FROM ");
        sb.append(" (SELECT A_SISNKAI_CD, A_SISNKAI_NM ");
        sb.append("  FROM E_SISNKAI ");
        sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") A, ");             //資産管理会社En
        sb.append(" (SELECT A_TERM_ID, A_SISNKAI_CD, " + CHECK_ON + " TIDEN_SBT ");
        sb.append("  FROM E_TAS_SIS ");
        sb.append("  WHERE A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.POWER_FAILURE + " ");
        sb.append("   AND A_TERM_ID = ?) B, ");                 //他社資産設定（停電）En
        sb.append(" (SELECT A_TERM_ID, A_SISNKAI_CD, " + CHECK_ON + " ENG_SBT ");
        sb.append("  FROM E_TAS_SIS ");
        sb.append("  WHERE A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.ENGINE + " ");
        sb.append("  AND A_TERM_ID = ?) C ");                   //他社資産設定（エンジン）En
        sb.append("WHERE ");
        sb.append(" A.A_SISNKAI_CD = B.A_SISNKAI_CD(+) ");
        sb.append(" AND A.A_SISNKAI_CD = C.A_SISNKAI_CD(+) ");
        sb.append(" AND NOT EXISTS( ");
        sb.append("  SELECT A_SISNKAI_CD ");
        sb.append("  FROM E_OK_KAN_SET_SISN ");
        sb.append("  WHERE A_TERM_ID = ? ");
        sb.append("   AND A_SISNKAI_CD = A.A_SISNKAI_CD ) ");   //お客様用監視設備資産管理会社En
        sb.append("ORDER BY ");
        sb.append("A.A_SISNKAI_CD ASC ");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
        //BOを取得をセット
        SetupOtherCoAsstInfoBO bo = (SetupOtherCoAsstInfoBO)ibo;
        //パラメータをセット
        int index = 0;
        ps.setString(++index, bo.getSelectedTermId());
        ps.setString(++index, bo.getSelectedTermId());
        ps.setString(++index, bo.getSelectedTermId());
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

        while (rs.next()) {
            SetupOtherCoAsstInfoBO row = new SetupOtherCoAsstInfoBO();
            row.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setTidenSbt(rs.getInt("TIDEN_SBT"));
            row.setEngSbt(rs.getInt("ENG_SBT"));
            list.add(row);
        }
        return list;
    }

}

/*
 * $Log: SelectSetupOtherCoAsstInfoSetupInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */