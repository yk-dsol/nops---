package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ピンポイント端末設定一覧情報取得DAOクラスです。</p>
 * <p>[詳 細] 通常運用の場合の監視区域情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SelectSetUpPpntTermNormalInfoDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetUpPpntTermNormalInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_PPNT_TERM_NORMAL_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetUpPpntTermNormalInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetUpPpntTermNormalInfoDAO.class);

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetUpPpntTermNormalInfoDAO(String userId) {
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
        sb.append(HINT); //ヒント句
        //取得項目
        sb.append("EKA.A_TERM_GID AS A_TERM_GID ");
        sb.append(", NVL(RTRIM(ETG.A_TERM_GNM), '？？？？？？？？？？？？？？？') AS A_TERM_GNM ");
        sb.append(", EPP.A_SITEN_CD AS A_SITEN_CD ");
        sb.append(", NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
        sb.append(", EPP.A_EIGYO_CD AS A_EIGYO_CD ");
        sb.append(", NVL(RTRIM(EE.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
        sb.append(", EPP.A_SC_CD AS A_SC_CD ");
        sb.append(", NVL(RTRIM(ES.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
        sb.append(", RTRIM(EPP.A_BILL_ID) AS A_BILL_ID ");
        sb.append(", NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM ");
        sb.append(", NVL(RTRIM(EMC.A_CODE_PROP_NM), '？') AS A_CODE_PROP_NM ");
        //結合エンティティ
        sb.append("FROM E_PIN_PNT EPP ");

        sb.append("INNER JOIN E_SITEN ESI ");
        sb.append("ON EPP.A_SITEN_CD = ESI.A_SITEN_CD ");
        sb.append("AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ESI.A_OPSSBT_CD = ? ");

        sb.append("INNER JOIN E_EIGYO EE ");
        sb.append("ON EPP.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append("AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_SC ES ");
        sb.append("ON EPP.A_SC_CD = ES.A_SC_CD ");
        sb.append("AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_KIKIBILL VKB ");

        sb.append("  LEFT JOIN E_MULTIPURP_CODE EMC ");
        sb.append("  ON VKB.A_BLRANK_CD = EMC.A_CODE_PROP ");
        sb.append("  AND EMC.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");

        sb.append("ON EPP.A_BILL_ID = VKB.A_BILL_ID ");
        sb.append("AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("INNER JOIN E_KANSI_AREA EKA ");

        sb.append("  INNER JOIN E_TERM_GRP ETG ");
        sb.append("  ON EKA.A_TERM_GID = ETG.A_TERM_GID ");

        sb.append("ON EPP.A_SITEN_CD = EKA.A_SITEN_CD ");
        sb.append("AND EPP.A_EIGYO_CD = EKA.A_EIGYO_CD ");
        sb.append("AND EPP.A_SC_CD = EKA.A_SC_CD ");
        sb.append("AND EKA.A_KANSIP_CD = '" + KansipCdConstants.USINGPATTERN + "' ");
        //抽出条件
        sb.append("WHERE  ");
        sb.append("EPP.A_TERM_ID = ? ");

        sb.append("ORDER BY  ");
        sb.append("A_TERM_GID ");
        sb.append(",A_SITEN_CD ");
        sb.append(",A_EIGYO_CD ");
        sb.append(",A_SC_CD ");
        sb.append(",A_BILL_ID  ");


        return sb.toString();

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

        List result = new ArrayList();

        while (rs.next()) {
            SetupPpntTermBO row = new SetupPpntTermBO();
            row.setTermGId(rs.getLong("A_TERM_GID"));
            row.setTermGNm(rs.getString("A_TERM_GNM"));
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            row.setBillRankName(rs.getString("A_CODE_PROP_NM"));
            result.add(row);
        }
        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
    throws SQLException {

        int index = 1;
        SetupPpntTermBO param = (SetupPpntTermBO)ibo;

        //埋め込み文字設定
        ps.setInt(index++, param.getOpcSbtCd());
        ps.setString(index++, param.getSelectedTermId());
        return ps;
    }

}

/*
 * $Log: SelectSetUpPpntTermNormalInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
