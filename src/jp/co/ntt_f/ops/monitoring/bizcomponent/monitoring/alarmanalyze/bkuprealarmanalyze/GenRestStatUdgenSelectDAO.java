package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報の発生・復旧状態を取得するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>ビルＩＤ</li><li>監視装置ＩＤ</li>
 *            <li>警報内容ＣＤ</li><li>警報識別ＣＤ</li><li>警報識別詳細ＣＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class GenRestStatUdgenSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GenRestStatUdgenSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生・復旧状態（発生中警報Ｅ）取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "GenRestStatUdgenSelectDAO");

    /**
     * 発生・復旧状態（発生中警報Ｅ）検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        + "       E_KEIHO.A_KEIHO_ID,"
        + "       E_KEIHOR.A_BKEI_FLG"
        + "  FROM E_KEIHO,"
        + "       E_KEIHOR"
        + " WHERE E_KEIHO.A_BILL_ID = ?"
        + "   AND E_KEIHO.A_SOTI_ID = ?"
        + "   AND E_KEIHO.A_KEIHOU_CD = ?"
        + "   AND E_KEIHO.A_KEIHOUSBT_CD = ?"
        + "   AND E_KEIHO.A_KEIHO_SIBT_CD = ?"
        + "   AND E_KEIHO.A_KEIHO_ID = E_KEIHOR.A_KEIHO_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GenRestStatUdgenSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public GenRestStatUdgenSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 発生・復旧状態（発生中警報Ｅ）を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 発生・復旧状態（発生中警報Ｅ）検索ビジネスオブジェクト
     * @return 発生・復旧状態（発生中警報Ｅ）検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {

        GenRestStatUdgenSelectBO selectBO = (GenRestStatUdgenSelectBO) newBo;
        String keihoSistCdSql = null;
        if (selectBO.getKeihoSistCd() != NullValueConstants.BYTE_NULL) {
            keihoSistCdSql = " AND E_KEIHO.A_KEIHO_SIST_CD =" + selectBO.getKeihoSistCd();
        } else if (selectBO.getKeihoSistCd() == NullValueConstants.BYTE_NULL) {
            keihoSistCdSql = " AND E_KEIHO.A_KEIHO_SIST_CD IS NULL";
        }

            return SELECT_SQL + keihoSistCdSql;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 検索キーは ビルＩＤ、監視装置ＩＤ、警報内容ＣＤ、
     *            警報識別ＣＤ、警報識別詳細ＣＤ です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramBilId = 1;
        final int paramSotiId = 2;
        final int paramKeihouCd = 3;
        final int paramKeihouSbtCd = 4;
        final int paramKeihoSibtCd = 5;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        GenRestStatUdgenSelectBO selectBO = (GenRestStatUdgenSelectBO) newBo;
        wrap.setString(paramBilId, selectBO.getBilId());
        wrap.setString(paramSotiId, selectBO.getSotiId());
        wrap.setShortNull(paramKeihouSbtCd, selectBO.getKeihouSbtCd());
        wrap.setIntNull(paramKeihouCd, selectBO.getKeihouCd());
        wrap.setByteNull(paramKeihoSibtCd, selectBO.getKeihoSibtCd());
        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] 発生・復旧状態（発生中警報Ｅ）を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {

            GenRestStatUdgenSelectBO selectBO = new GenRestStatUdgenSelectBO();
            selectBO.setKeihoId(wrap.getLongNull("A_KEIHO_ID"));
            selectBO.setBkeiFlg(wrap.getIntNull("A_BKEI_FLG"));

            list.add(selectBO);
        }

        return list;
    }

}

/*
 * $Log: GenRestStatUdgenSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */