package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoassteng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] コンボボックス遷移時、エンジン検索時にDBリンクの使用可否を判定するために東西OPC識別CDをチェックするDAOクラスです。</p>
 * <p>[詳 細] 通常運用時に冗長的なDBLINKアクセスを制限するためにチェックするデータを取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀧宮 善正
 */
public final class SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO extends
        AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_OTHER_CO_ASST_ENG_CHECK_SITEN_OPCSBT_DAO";

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {
        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT DISTINCT ");
        sb.append(HINT); //ヒント句
        sb.append("     E_SITEN.A_OPSSBT_CD ");
        sb.append(" FROM ");
        sb.append("     E_SITEN ");
        sb.append(" WHERE ");
        sb.append("     E_SITEN.A_SITEN_CD = ? ");
        sb.append("     AND E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" ORDER BY A_OPSSBT_CD ASC ");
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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {
        int index = 1;
        SetupOtherCoAsstEngBO param = (SetupOtherCoAsstEngBO)ibo;

        ps.setInt(index++, param.getSitenCd());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List result = new ArrayList();

        while (newRs.next()) {
            SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
            row.setCheckOpcSbt(newRs.getInt("A_OPSSBT_CD"));
            result.add(row);
        }
        return result;
    }
}

/*
 * $Log: SelectSetupOtherCoAsstEngCheckSitenOpcsbtDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */