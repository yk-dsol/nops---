package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ピンポイント端末設定画面の端末グループ情報取得DAOクラスです。</p>
 * <p>[詳 細] 登録されているすべてのピンポイント端末情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SelectSetupPpntTermGrpNmDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupPpntTermGrpNmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_PPNT_TERM_GRP_NM_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetUpPpntTermGrpNmDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupPpntTermGrpNmDAO.class);

    /**
     * カウンタです。
     */
    private int dataCnt = 0;

    /**
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param dataCnt カウンタ
     */
    public SelectSetupPpntTermGrpNmDAO(String userId, int dataCnt) {
        super(FUNCTION_NAME, userId);
        this.dataCnt = dataCnt;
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

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        //取得項目
        sb.append(" EKA.A_TERM_GID        AS A_TERM_GID, ");
        sb.append(" RTRIM(ETG.A_TERM_GNM) AS A_TERM_GNM ");
        //結合エンティティ
        sb.append(" FROM ");
        sb.append(" E_KANSI_AREA EKA, ");
        sb.append(" E_TERM_GRP ETG ");
        //抽出条件
        sb.append(" WHERE ");
        sb.append("     EKA.A_SC_CD = ? ");
        sb.append(" AND EKA.A_KANSIP_CD = ? ");
        sb.append(" AND EKA.A_TERM_GID = ETG.A_TERM_GID ");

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

        List result        = new ArrayList();
        List resultDetail  = new ArrayList();

        while (rs.next()) {
            resultDetail.add(new Long(rs.getLong("A_TERM_GID")));
            resultDetail.add(rs.getString("A_TERM_GNM"));
            result.add(resultDetail);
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

        List billDataList = param.getFromBillSrchScrnInfo();
        // SCコード取得(端末グループIDと端末グループ名称を引いたもの)
        Integer scCd = (Integer)((List)billDataList.get(dataCnt)).get(SetupPpntTermBO.B_SC_CD_POSITION - 2);

        //埋め込み文字設定
        ps.setInt(index++, scCd.intValue());
        ps.setString(index++, KansipCdConstants.USINGPATTERN);

        return ps;
    }
}

/*
 * $Log: SelectSetupPpntTermGrpNmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
