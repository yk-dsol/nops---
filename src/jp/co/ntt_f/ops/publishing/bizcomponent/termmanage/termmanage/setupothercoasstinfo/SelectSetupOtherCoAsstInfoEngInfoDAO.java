package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoasstinfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] エンジン解除情報取得処理DAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 平田 幸士
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @see AbstractDisableStatementCacheSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupOtherCoAsstInfoEngInfoDAO extends AbstractSelectDAO {
public final class SelectSetupOtherCoAsstInfoEngInfoDAO extends AbstractDisableStatementCacheSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupOtherCoAsstInfoEngInfoDAO.java,v 1.3 2017/06/26 09:43:39 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_INFO_ENG_INFO_DAO";

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectSetupOtherCoAsstInfoEngInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstInfoEngInfoDAO.class);

    /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザＩＤ
    */
    public SelectSetupOtherCoAsstInfoEngInfoDAO(String userId) {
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

        SetupOtherCoAsstInfoBO asstBo = (SetupOtherCoAsstInfoBO)bo;

        if (PublishingUtil.isSvreOpretion()) {
            //激甚時は自センタのViewを検索
            sb.append("SELECT ");
            sb.append(HINT + " ");
            sb.append(" RTRIM(A.A_SISNKAI_CD)  A_SISNKAI_CD ");  //資産管理会社CD
            sb.append(",RTRIM(B.A_BILL_ID)     A_BILL_ID ");     //ビルID
            sb.append(",RTRIM(B.A_SOTI_ID)     A_SOTI_ID ");     //監視装置ID
            sb.append("FROM ");
            sb.append(" (SELECT A_SOTI_ID, A_SISNKAI_CD, A_BILL_ID ");
            sb.append("  FROM V_SOTI ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") A, ");          //監視装置View
            sb.append(" (SELECT A_BILL_ID, A_SOTI_ID ");
            sb.append("  FROM E_TAS_SISENG_KAI ");
            sb.append("  WHERE A_TERM_ID = ?) B ");             //他社資産エンジン設定解除En
            sb.append("WHERE ");
            sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
            sb.append(" AND A.A_BILL_ID = B.A_BILL_ID ");

        } else {
            //通常時は東西のセンタをUNIONで検索
            sb.append("SELECT ");
            sb.append(HINT + " ");
            sb.append(" RTRIM(A.A_SISNKAI_CD)  A_SISNKAI_CD ");  //資産管理会社CD
            sb.append(",RTRIM(B.A_BILL_ID)     A_BILL_ID ");     //ビルID
            sb.append(",RTRIM(B.A_SOTI_ID)     A_SOTI_ID ");     //監視装置ID
            sb.append("FROM ");
            sb.append(" (SELECT A_SOTI_ID, A_SISNKAI_CD, A_SITEN_CD, A_BILL_ID ");
            sb.append("  FROM E_SOTI ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") A, ");          //監視装置En
            sb.append(" (SELECT A_BILL_ID, A_SOTI_ID ");
            sb.append("  FROM E_TAS_SISENG_KAI ");
            sb.append("  WHERE A_TERM_ID = ?) B, ");             //他社資産エンジン設定解除En
            sb.append(" (SELECT A_SITEN_CD ");
            sb.append("  FROM E_SITEN ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND A_OPSSBT_CD = ? ");
            sb.append(" ) C ");                                  //ブロック支店En
            sb.append("WHERE ");
            sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
            sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD ");
            sb.append(" AND A.A_BILL_ID = B.A_BILL_ID ");
            sb.append("UNION ");
            sb.append("SELECT ");
            sb.append(" RTRIM(A.A_SISNKAI_CD)  A_SISNKAI_CD ");  //資産管理会社CD
            sb.append(",RTRIM(B.A_BILL_ID)     A_BILL_ID ");     //ビルID
            sb.append(",RTRIM(B.A_SOTI_ID)     A_SOTI_ID ");     //監視装置ID
            sb.append("FROM ");
            sb.append(" (SELECT A_SOTI_ID, A_SISNKAI_CD, A_SITEN_CD, A_BILL_ID ");
            sb.append("  FROM E_SOTI@" + asstBo.getDbLinkNm() + " ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") A, ");          //監視装置En(対向センタ)
            sb.append(" (SELECT A_BILL_ID, A_SOTI_ID ");
            sb.append("  FROM E_TAS_SISENG_KAI ");
            sb.append("  WHERE A_TERM_ID = ?) B, ");             //他社資産エンジン設定解除En
            sb.append(" (SELECT A_SITEN_CD ");
            sb.append("  FROM E_SITEN ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  AND A_OPSSBT_CD = ? ) C ");                                  //ブロック支店En
            sb.append("WHERE ");
            sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
            sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD ");
            sb.append(" AND A.A_BILL_ID = B.A_BILL_ID ");
        }
        sb.append("ORDER BY ");
        sb.append(" A_SISNKAI_CD ASC ");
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

        if (PublishingUtil.isSvreOpretion()) {
            //激甚時
            ps.setString(++index, bo.getSelectedTermId());
        } else {
            //通常時
            ps.setString(++index, bo.getSelectedTermId());
            ps.setInt(++index, bo.getOpcSbtCd());
            ps.setString(++index, bo.getSelectedTermId());
            //対向センタの東西OPC識別をセットする
            if (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                ps.setInt(++index, OpsSbtCdConstants.WEST);        //東西OPC識別
            } else {
                ps.setInt(++index, OpsSbtCdConstants.EAST);        //東西OPC識別
            }
        }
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
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            list.add(row);
        }
        return list;
    }

}

/*
 * $Log: SelectSetupOtherCoAsstInfoEngInfoDAO.java,v $
 * Revision 1.3  2017/06/26 09:43:39  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */